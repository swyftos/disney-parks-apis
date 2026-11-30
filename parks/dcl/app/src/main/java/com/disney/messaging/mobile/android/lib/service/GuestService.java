package com.disney.messaging.mobile.android.lib.service;

import com.disney.messaging.mobile.android.lib.config.DeviceIdProvider;
import com.disney.messaging.mobile.android.lib.config.SettingsProvider;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.disney.messaging.mobile.android.lib.model.guest.Channel;
import com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile;
import com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfileImpl;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;
import com.disney.messaging.mobile.android.lib.model.guest.GuestOptions;
import com.disney.messaging.mobile.android.lib.model.guest.ProfileOptions;
import com.disney.messaging.mobile.android.lib.model.guest.Subscription;
import com.disney.messaging.mobile.android.lib.model.guest.impl.GuestImpl;
import com.disney.messaging.mobile.android.lib.util.AddressBuilder;
import com.disney.messaging.mobile.android.lib.util.GuestWriteOperation;
import com.disney.messaging.mobile.android.lib.util.ObjectUtils;
import com.disney.messaging.mobile.android.lib.util.OutdatedGuestException;
import com.disney.messaging.mobile.android.lib.util.ResponseUtils;
import com.disney.messaging.mobile.android.lib.util.ValidationUtil;
import com.disney.messaging.mobile.android.lib.webService.WebServiceFactory;
import com.disney.messaging.mobile.android.lib.webService.guest.GuestWebService;
import com.disney.messaging.mobile.android.lib.webService.session.SessionHolder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class GuestService {
    private DeviceIdProvider deviceIdProvider;
    private DeviceService deviceService;
    private ProfileService profileService;
    private SessionHolder sessionHolder;
    private SettingsProvider settingsProvider;
    private WebServiceFactory webServiceFactory;

    public GuestService(WebServiceFactory webServiceFactory, ProfileService profileService, DeviceIdProvider deviceIdProvider, DeviceService deviceService, SettingsProvider settingsProvider, SessionHolder sessionHolder) {
        this.webServiceFactory = webServiceFactory;
        this.profileService = profileService;
        this.deviceIdProvider = deviceIdProvider;
        this.deviceService = deviceService;
        this.settingsProvider = settingsProvider;
        this.sessionHolder = sessionHolder;
    }

    private GuestImpl doGetGuest(String str, boolean z, boolean z2) {
        Response<GuestImpl> responseExecute;
        ValidationUtil.validateExternalId(str);
        boolean zCompareAndSet = this.sessionHolder.etagChanged.compareAndSet(true, false);
        boolean z3 = (this.sessionHolder.hasGuest() && this.sessionHolder.getExternalId().equals(str)) ? false : true;
        boolean z4 = System.currentTimeMillis() - this.sessionHolder.getLastUpdate() > TimeUnit.HOURS.toMillis(4L);
        if (z4) {
            LogInstrumentation.v("UM Lib", "Determined that the guest hasn't been updated in the last 4 hours, will attempt to update");
        }
        if (!zCompareAndSet && !z3 && !z && !z4) {
            return this.sessionHolder.getGuest();
        }
        try {
            responseExecute = ((GuestWebService) this.webServiceFactory.getWebService(GuestWebService.class)).getGuest(str, this.sessionHolder.getEtag()).execute();
        } catch (IOException e) {
            ResponseUtils.handleException(e);
            responseExecute = null;
        }
        ResponseUtils.handleHttpError(responseExecute);
        if (responseExecute.code() == 200) {
            LogInstrumentation.v("UM Lib", "GetGuest returned new guest because old etag: " + this.sessionHolder.getEtag() + " didn't match");
            this.sessionHolder.holdGuest(responseExecute.body(), responseExecute.headers().get("ETag"));
        } else if (responseExecute.code() == 304) {
            this.sessionHolder.markLastUpdate();
            LogInstrumentation.v("UM Lib", "GetGuest returned 304 not modified with etag " + this.sessionHolder.getEtag());
        } else {
            LogInstrumentation.w("UM Lib", "Unexpected response code from get guest: " + responseExecute.code());
        }
        ValidationUtil.validateGuest(this.sessionHolder.getGuest());
        if (z2) {
            refreshGuestProfiles(5);
        }
        return this.sessionHolder.getGuest();
    }

    public GuestImpl getGuest(String str, boolean z) {
        return doGetGuest(str, z, true);
    }

    private GuestImpl refreshGuestProfiles(int i) {
        GuestImpl guest = this.sessionHolder.getGuest();
        String deviceToken = this.deviceIdProvider.getDeviceToken();
        DeliveryProfile profileThatUsedThisDevice = this.deviceService.getProfileThatUsedThisDevice(guest);
        try {
            createInboxProfileIfGuestDoesntHaveOne();
            addNewGcmProfileIfTheDeviceIsNew(deviceToken, profileThatUsedThisDevice);
            updateGcmProfileIfVersionChanged(deviceToken, profileThatUsedThisDevice);
        } catch (OutdatedGuestException unused) {
            int i2 = i - 1;
            if (i <= 0) {
                throw new UmError("Failed to refresh guest profiles!");
            }
            doGetGuest(guest.getExternalId(), true, false);
            refreshGuestProfiles(i2);
        }
        return this.sessionHolder.getGuest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createInboxProfileIfGuestDoesntHaveOne() throws OutdatedGuestException {
        GuestImpl guest = this.sessionHolder.getGuest();
        if (!hasInboxDomainId() || guest.hasInboxProfileForDomainId(this.settingsProvider.getInboxDomainId())) {
            return;
        }
        createNewProfile(new ProfileOptions.Builder().address(AddressBuilder.newAddress(Channel.INBOX, AddressBuilder.attr(AddressBuilder.Attr.inboxDomainId, this.settingsProvider.getInboxDomainId()), AddressBuilder.attr(AddressBuilder.Attr.guestId, guest.getExternalId()))).build());
    }

    private boolean hasInboxDomainId() {
        return this.settingsProvider.hasInboxDomainId();
    }

    private void addNewGcmProfileIfTheDeviceIsNew(String str, DeliveryProfile deliveryProfile) throws OutdatedGuestException {
        DeliveryProfile profileThatContainsDeviceId = this.sessionHolder.getGuest().getProfileThatContainsDeviceId(str);
        if (deliveryProfile == null && profileThatContainsDeviceId == null) {
            createGcmProfileForGuest();
        }
    }

    private void updateGcmProfileIfVersionChanged(String str, DeliveryProfile deliveryProfile) throws OutdatedGuestException {
        GuestImpl guest = this.sessionHolder.getGuest();
        boolean zDeviceIdChangedForProfile = deviceIdChangedForProfile(str, deliveryProfile);
        if (deliveryProfile != null && zDeviceIdChangedForProfile) {
            updatedGcmAttributesForGuest(deliveryProfile, str);
        }
        guest.setCurrentDevice(str);
    }

    private boolean deviceIdChangedForProfile(String str, DeliveryProfile deliveryProfile) {
        return (deliveryProfile == null || deliveryProfile.getDeviceId().equals(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> Response<T> handleEtagChanges(Response<T> response) throws OutdatedGuestException {
        if (response != null) {
            ResponseUtils.handleGuestWriteError(response);
            String etag = ResponseUtils.getEtag(response);
            if (etag != null) {
                this.sessionHolder.setEtag(etag);
            }
        }
        return response;
    }

    public Guest createGuest(GuestOptions guestOptions) {
        Response<Void> responseExecute;
        GuestWebService guestWebService = (GuestWebService) this.webServiceFactory.getWebService(GuestWebService.class);
        GuestImpl guestImpl = new GuestImpl();
        guestOptions.applyToGuest(guestImpl);
        try {
            responseExecute = guestWebService.createGuest(guestImpl).execute();
        } catch (IOException e) {
            ResponseUtils.handleException(e);
            responseExecute = null;
        }
        ResponseUtils.handleHttpError(responseExecute);
        String etag = ResponseUtils.getEtag(responseExecute);
        String newRecordId = ResponseUtils.getNewRecordId(responseExecute);
        LogInstrumentation.d("UMLib", "Successfully created guest " + newRecordId);
        guestImpl.setExternalId(newRecordId);
        this.sessionHolder.holdGuest(guestImpl, etag);
        ResponseUtils.handleGuestWriteOperation(5, new GuestWriteOperation() { // from class: com.disney.messaging.mobile.android.lib.service.GuestService.1
            @Override // com.disney.messaging.mobile.android.lib.util.GuestWriteOperation
            public void doWrite(boolean z) throws OutdatedGuestException {
                if (z) {
                    LogInstrumentation.w("UMLib", "Need to reload guest because of a conflict");
                    GuestService guestService = GuestService.this;
                    guestService.getGuest(guestService.sessionHolder.getExternalId(), true);
                }
                GuestService.this.createInboxProfileIfGuestDoesntHaveOne();
                GuestService.this.createGcmProfileForGuest();
            }
        });
        return guestImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GuestImpl createGcmProfileForGuest() throws OutdatedGuestException {
        GuestImpl guest = this.sessionHolder.getGuest();
        String deviceToken = this.deviceIdProvider.getDeviceToken();
        if (deviceToken != null) {
            createNewProfile(new ProfileOptions.Builder().address(AddressBuilder.newAddress(Channel.GCM, AddressBuilder.attr(AddressBuilder.Attr.applicationId, this.settingsProvider.getApplicationId()), AddressBuilder.attr(AddressBuilder.Attr.deviceId, deviceToken))).build());
            guest.setCurrentDevice(deviceToken);
            this.deviceService.saveProfile(guest.getCurrentGcmProfile());
        }
        return guest;
    }

    private void updatedGcmAttributesForGuest(DeliveryProfile deliveryProfile, String str) throws OutdatedGuestException {
        Map<String, String> attributes = deliveryProfile.getAddress().getAttributes();
        AddressBuilder.Attr attr = AddressBuilder.Attr.applicationId;
        String str2 = attributes.get(attr.name());
        ObjectUtils.requireNonNull(str2);
        this.profileService.updateProfile(deliveryProfile.getId(), new ProfileOptions.Builder().address(AddressBuilder.newAddress(Channel.GCM, AddressBuilder.attr(attr, str2), AddressBuilder.attr(AddressBuilder.Attr.deviceId, str))).build());
        this.deviceService.updateCurrentDevice(deliveryProfile);
    }

    private Guest createNewProfile(ProfileOptions profileOptions) throws OutdatedGuestException {
        GuestImpl guest = this.sessionHolder.getGuest();
        DeliveryProfileImpl deliveryProfileImpl = new DeliveryProfileImpl();
        profileOptions.applyToProfile(deliveryProfileImpl);
        Iterator<DeliveryProfile> it = guest.getDeliveryProfiles().iterator();
        while (it.hasNext()) {
            if (it.next().getAddress().equals(deliveryProfileImpl.getAddress())) {
                throw new UmError("This guest already has a profile with address " + deliveryProfileImpl.getAddress());
            }
        }
        this.profileService.createProfile(deliveryProfileImpl);
        this.sessionHolder.getGuest().addDeliveryProfile(deliveryProfileImpl);
        return this.sessionHolder.getGuest();
    }

    public void setProfileEnabledHandleOutdated(final String str, final boolean z) {
        ResponseUtils.handleGuestWriteOperation(5, new GuestWriteOperation() { // from class: com.disney.messaging.mobile.android.lib.service.GuestService.4
            @Override // com.disney.messaging.mobile.android.lib.util.GuestWriteOperation
            public void doWrite(boolean z2) throws OutdatedGuestException {
                GuestService guestService = GuestService.this;
                guestService.getGuest(guestService.sessionHolder.getExternalId(), z2);
                GuestService.this.profileService.setProfileEnabled(str, z);
            }
        });
    }

    public void updateProfileLocation(String str, JsonObject jsonObject) throws Exception {
        this.profileService.updateProfileLocation(str, jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Subscription createSubscription(String str) {
        Subscription subscription = new Subscription();
        subscription.setRecipientListId(str);
        subscription.setEnabled(true);
        subscription.setSubscriptionDate(new Date().getTime());
        return subscription;
    }

    public void unsubscribe(final String str, final String str2) {
        ObjectUtils.requireNonNull(str2);
        final GuestWebService guestWebService = (GuestWebService) this.webServiceFactory.getWebService(GuestWebService.class);
        ResponseUtils.handleGuestWriteOperation(5, new GuestWriteOperation() { // from class: com.disney.messaging.mobile.android.lib.service.GuestService.6
            @Override // com.disney.messaging.mobile.android.lib.util.GuestWriteOperation
            public void doWrite(boolean z) throws OutdatedGuestException {
                GuestService guestService = GuestService.this;
                GuestImpl guest = guestService.getGuest(guestService.sessionHolder.getExternalId(), z);
                DeliveryProfileImpl deliveryProfileImplFindProfileBy = guest.findProfileBy(str2);
                Iterator<Subscription> it = deliveryProfileImplFindProfileBy.getMemberships().iterator();
                while (it.hasNext()) {
                    if (it.next().getRecipientListId().equals(str)) {
                        try {
                            GuestService.this.handleEtagChanges(guestWebService.unsubscribeFromList(guest.getExternalId(), str2, str, GuestService.this.sessionHolder.getEtag()).execute());
                        } catch (IOException e) {
                            ResponseUtils.handleException(e);
                        }
                        deliveryProfileImplFindProfileBy.removeMembership(str);
                        return;
                    }
                }
            }
        });
    }

    public void enableDeliveryProfileMembershipListForGuestId(final String str, final String str2) {
        ResponseUtils.handleGuestWriteOperation(5, new GuestWriteOperation() { // from class: com.disney.messaging.mobile.android.lib.service.GuestService.7
            @Override // com.disney.messaging.mobile.android.lib.util.GuestWriteOperation
            public void doWrite(boolean z) throws OutdatedGuestException {
                GuestService guestService = GuestService.this;
                GuestImpl guest = guestService.getGuest(guestService.sessionHolder.getExternalId(), z);
                GuestWebService guestWebService = (GuestWebService) GuestService.this.webServiceFactory.getWebService(GuestWebService.class);
                Subscription membership = guest.findProfileBy(str).getMembership(str2);
                if (membership == null) {
                    throw new UmError("No subscription exists for list " + str2 + " for profile " + str);
                }
                if (membership.isEnabled()) {
                    return;
                }
                try {
                    GuestService guestService2 = GuestService.this;
                    guestService2.handleEtagChanges(guestWebService.enableGuestProfileMembershipList(guestService2.sessionHolder.getExternalId(), str, str2, GuestService.this.sessionHolder.getEtag()).execute());
                    membership.setEnabled(true);
                } catch (IOException e) {
                    ResponseUtils.handleException(e);
                }
            }
        });
    }

    public void disableDeliveryProfileMembershipListForGuestId(final String str, final String str2) {
        ResponseUtils.handleGuestWriteOperation(5, new GuestWriteOperation() { // from class: com.disney.messaging.mobile.android.lib.service.GuestService.8
            @Override // com.disney.messaging.mobile.android.lib.util.GuestWriteOperation
            public void doWrite(boolean z) throws OutdatedGuestException {
                GuestService guestService = GuestService.this;
                GuestImpl guest = guestService.getGuest(guestService.sessionHolder.getExternalId(), z);
                GuestWebService guestWebService = (GuestWebService) GuestService.this.webServiceFactory.getWebService(GuestWebService.class);
                Subscription membership = guest.findProfileBy(str).getMembership(str2);
                if (membership == null) {
                    throw new UmError("No subscription exists for list " + str2 + " for profile " + str);
                }
                if (membership.isEnabled()) {
                    try {
                        GuestService guestService2 = GuestService.this;
                        guestService2.handleEtagChanges(guestWebService.disableGuestProfileMembershipList(guestService2.sessionHolder.getExternalId(), str, str2, GuestService.this.sessionHolder.getEtag()).execute());
                    } catch (IOException e) {
                        ResponseUtils.handleException(e);
                    }
                    membership.setEnabled(false);
                }
            }
        });
    }

    public void bulkSubscribeDeliveryProfileToLists(final String str, final ArrayList<String> arrayList) {
        final GuestWebService guestWebService = (GuestWebService) this.webServiceFactory.getWebService(GuestWebService.class);
        ResponseUtils.handleGuestWriteOperation(5, new GuestWriteOperation() { // from class: com.disney.messaging.mobile.android.lib.service.GuestService.9
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.disney.messaging.mobile.android.lib.util.GuestWriteOperation
            public void doWrite(boolean z) throws OutdatedGuestException {
                GuestService guestService = GuestService.this;
                GuestImpl guest = guestService.getGuest(guestService.sessionHolder.getExternalId(), z);
                DeliveryProfileImpl deliveryProfileImplFindProfileBy = guest.findProfileBy(str);
                if (deliveryProfileImplFindProfileBy == null) {
                    return;
                }
                ArrayList<String> arrayList2 = new ArrayList();
                for (String str2 : arrayList) {
                    if (deliveryProfileImplFindProfileBy.getMembership(str2) == null) {
                        arrayList2.add(str2);
                    }
                }
                if (arrayList2.size() > 0) {
                    JsonObject jsonObject = new JsonObject();
                    JsonArray jsonArray = new JsonArray();
                    for (String str3 : arrayList2) {
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty("recipientListId", str3);
                        jsonArray.add(jsonObject2);
                    }
                    jsonObject.add("listMemberships", jsonArray);
                    try {
                        GuestService.this.handleEtagChanges(guestWebService.bulkSubscribeDeliveryProfileToLists(guest.getExternalId(), str, GuestService.this.sessionHolder.getEtag(), jsonObject).execute());
                    } catch (Exception e) {
                        ResponseUtils.handleException(e);
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        deliveryProfileImplFindProfileBy.addMembership(GuestService.this.createSubscription((String) it.next()));
                    }
                }
            }
        });
    }
}
