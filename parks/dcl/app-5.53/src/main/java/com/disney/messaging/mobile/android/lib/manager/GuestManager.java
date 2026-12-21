package com.disney.messaging.mobile.android.lib.manager;

import android.location.Location;
import com.braze.models.IBrazeLocation;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfileImpl;
import com.disney.messaging.mobile.android.lib.model.guest.ExternalIdType;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;
import com.disney.messaging.mobile.android.lib.model.guest.GuestOptions;
import com.disney.messaging.mobile.android.lib.service.GuestService;
import com.disney.messaging.mobile.android.lib.service.GuestSessionService;
import com.disney.messaging.mobile.android.lib.service.Task;
import com.disney.messaging.mobile.android.lib.service.TaskPreExecutor;
import com.disney.messaging.mobile.android.lib.util.DefaultProfileSelector;
import com.disney.messaging.mobile.android.lib.util.ResponseUtils;
import com.disney.messaging.mobile.android.lib.util.UmLog;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class GuestManager implements UmGuestManager {
    private DefaultProfileSelector defaultProfileSelector;
    private GuestService guestService;
    private GuestSessionService sessionService;
    private TaskPreExecutor taskExecutor;

    public GuestManager(TaskPreExecutor taskPreExecutor, GuestService guestService, GuestSessionService guestSessionService, DefaultProfileSelector defaultProfileSelector) {
        this.taskExecutor = taskPreExecutor;
        this.guestService = guestService;
        this.sessionService = guestSessionService;
        this.defaultProfileSelector = defaultProfileSelector;
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void selectGuest(String str, Callback<Guest> callback) {
        UmLog.apiCall("selectGuest " + str, new Object[0]);
        this.taskExecutor.runGuestSelectionTask(str, callback);
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void getGuest(Callback<Guest> callback) {
        UmLog.apiCall("getGuest", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Guest>(callback) { // from class: com.disney.messaging.mobile.android.lib.manager.GuestManager.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Guest execute() {
                return GuestManager.this.guestService.getGuest(GuestManager.this.getCurrentGuest().getExternalId(), false);
            }
        });
    }

    public void registerGuest(final GuestOptions guestOptions, Callback<Guest> callback) {
        UmLog.apiCall("registerGuestBy", new Object[0]);
        this.taskExecutor.runTask(new Task<Guest>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.GuestManager.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Guest execute() {
                return GuestManager.this.guestService.createGuest(guestOptions);
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void registerGuest(Callback<Guest> callback) {
        UmLog.apiCall("registerGuest without externalId", new Object[0]);
        registerGuest(new GuestOptions.Builder().build(), callback);
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void registerGuestById(String str, Callback<Guest> callback) {
        UmLog.apiCall("registerGuestById", new Object[0]);
        registerGuest(new GuestOptions.Builder().externalId(str).build(), callback);
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void registerGuestWithSwid(String str, Callback<Guest> callback) {
        UmLog.apiCall("registerGuestWithSwid", new Object[0]);
        registerGuest(new GuestOptions.Builder().externalId(str).externalIdType(ExternalIdType.SWID).build(), callback);
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void enableProfile(String str, Callback<Void> callback) {
        setProfileEnabled(str, true, callback);
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void disableProfile(String str, Callback<Void> callback) {
        setProfileEnabled(str, false, callback);
    }

    private void setProfileEnabled(final String str, final boolean z, Callback<Void> callback) {
        UmLog.apiCall("setProfileEnabled for profile " + str + ", enabled = " + z, new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.GuestManager.4
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                if (GuestManager.this.getCurrentGuest().findProfileBy(str) != null) {
                    GuestManager.this.guestService.setProfileEnabledHandleOutdated(str, z);
                    return null;
                }
                throw new UmError("No profile exists with ID " + str + " for the current guest.");
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void unsubscribeFromList(final String str, Callback<Void> callback) {
        UmLog.apiCall("unsubscribeFromList", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.GuestManager.7
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                DeliveryProfileImpl deliveryProfileImpl = (DeliveryProfileImpl) GuestManager.this.getCurrentGuest().getCurrentGcmProfile();
                if (deliveryProfileImpl != null) {
                    GuestManager.this.guestService.unsubscribe(str, deliveryProfileImpl.getId());
                    return null;
                }
                throw new UmError("No current GCM profile for current guest exists");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Guest getCurrentGuest() {
        return this.sessionService.getGuest();
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void enableDeliveryProfileMembershipListForGuestId(final String str, final String str2, Callback<Void> callback) {
        UmLog.apiCall("enableDeliveryProfileMembershipListForGuestId", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.GuestManager.17
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                if (GuestManager.this.getCurrentGuest().findProfileBy(str) != null) {
                    GuestManager.this.guestService.enableDeliveryProfileMembershipListForGuestId(str, str2);
                    return null;
                }
                throw new UmError("No profile exists with ID " + str + " for the current guest");
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void disableDeliveryProfileMembershipListForGuestId(final String str, final String str2, Callback<Void> callback) {
        UmLog.apiCall("disableDeliveryProfileMembershipListForGuestId", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.GuestManager.18
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                if (GuestManager.this.getCurrentGuest().findProfileBy(str) != null) {
                    GuestManager.this.guestService.disableDeliveryProfileMembershipListForGuestId(str, str2);
                    return null;
                }
                throw new UmError("No profile exists with ID " + str + " for the current guest");
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void updateDeliveryProfileLocation(final String str, final Location location, Callback<Void> callback) {
        UmLog.apiCall("updateDeliveryProfileLocation", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.GuestManager.19
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                if (GuestManager.this.getCurrentGuest().findProfileBy(str) == null) {
                    throw new UmError("No profile exists with ID " + str + " for the current guest");
                }
                JsonObject jsonObject = new JsonObject();
                JsonObject jsonObject2 = new JsonObject();
                LogInstrumentation.d("UmGuestManager", "[updateDeliveryProfileLocation][" + str + "], Latitude: " + location.getLatitude() + ", Longitude: " + location.getLongitude());
                jsonObject2.addProperty(IBrazeLocation.LATITUDE, Double.valueOf(location.getLatitude()));
                jsonObject2.addProperty(IBrazeLocation.LONGITUDE, Double.valueOf(location.getLongitude()));
                jsonObject.add("coordinates", jsonObject2);
                try {
                    GuestManager.this.guestService.updateProfileLocation(str, jsonObject);
                    return null;
                } catch (Exception e) {
                    ResponseUtils.handleException(e);
                    return null;
                }
            }
        });
    }

    @Override // com.disney.messaging.mobile.android.lib.manager.UmGuestManager
    public void bulkSubscribeDeliveryProfileToLists(final String str, final ArrayList<String> arrayList, Callback<Void> callback) {
        UmLog.apiCall("bulkSubscribeDeliveryProfileToLists", new Object[0]);
        this.taskExecutor.runGuestTask(new Task<Void>(new Callback[]{callback}) { // from class: com.disney.messaging.mobile.android.lib.manager.GuestManager.20
            @Override // com.disney.messaging.mobile.android.lib.service.Task
            public Void execute() {
                if (GuestManager.this.getCurrentGuest().findProfileBy(str) != null) {
                    GuestManager.this.guestService.bulkSubscribeDeliveryProfileToLists(str, arrayList);
                    return null;
                }
                throw new UmError("No profile exists with ID " + str + " for the current guest.");
            }
        });
    }
}
