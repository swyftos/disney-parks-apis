package com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate;

import com.disney.wdpro.bookingservices.SettablePersonName;
import com.disney.wdpro.bookingservices.checkout.UserDataContainer;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.disney.wdpro.bookingservices.model.annualpass.PrecheckoutSelectedAPItem;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.model.response.AnnualPass;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.bookingservices.product.AffiliationType;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.bookingservices.product.DemographicData;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.AnnualPassesGuestModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassDemographicsHandler;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassesUpgradesDelegate;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.factory.AnnualPassesGuestListFactory;
import com.disney.wdpro.commercecheckout.ui.views.PassHolderViewItem;
import com.disney.wdpro.commercecheckout.util.AnnualPassGuestUtils;
import com.disney.wdpro.commercecheckout.util.MocksUtil;
import com.disney.wdpro.commercecheckout.util.SerializablePair;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Media;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes35.dex */
public class AnnualPassesUpgradesDelegate implements AnnualPassGuestDelegate {
    private static final int GUEST_SORT_OPTION = -1;
    private AnnualPassDemographicsHandler annualPassDemographicsHandler;
    private AnnualPassesGuestListFactory annualPassesGuestListFactory;
    private AnnualPassesGuestModuleView annualPassesGuestModuleView;
    private AuthenticationManager authenticationManager;
    private AnnualPassesCheckoutBody checkoutBody;
    private n parkAppConfiguration;
    private CommerceCheckoutResourceProvider resourceProvider;
    private List<SerializablePair<UserDataContainer, p<String>>> userDataContainerList = new ArrayList();

    public AnnualPassesUpgradesDelegate(AnnualPassesGuestModuleView annualPassesGuestModuleView, CheckoutBody checkoutBody, AnnualPassDemographicsHandler annualPassDemographicsHandler, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, AuthenticationManager authenticationManager, n nVar) {
        this.annualPassesGuestModuleView = annualPassesGuestModuleView;
        this.checkoutBody = (AnnualPassesCheckoutBody) checkoutBody;
        this.annualPassDemographicsHandler = annualPassDemographicsHandler;
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.authenticationManager = authenticationManager;
        this.parkAppConfiguration = nVar;
        annualPassDemographicsHandler.setDisallowEditFirstName(true);
        annualPassDemographicsHandler.setDisallowEditLastName(true);
    }

    public static /* synthetic */ int a(PrecheckoutSelectedAPItem precheckoutSelectedAPItem, PrecheckoutSelectedAPItem precheckoutSelectedAPItem2) {
        if ("swid".equals(precheckoutSelectedAPItem.getGuestIdType())) {
            return -1;
        }
        return precheckoutSelectedAPItem2.getAgeGroup().getMaxAge().intValue() - precheckoutSelectedAPItem.getAgeGroup().getMaxAge().intValue();
    }

    private void addAddress(PrecheckoutSelectedAPItem precheckoutSelectedAPItem, UserDataContainer.UserDataContainerBuilder userDataContainerBuilder, CreateOrderModel.GuestInOrder guestInOrder, Profile profile, boolean z) {
        CreateOrderModel.GuestInOrder.Address address = guestInOrder.getAddress();
        DemographicData userDataFromProfileData = AnnualPassesDelegateUtils.getUserDataFromProfileData(profile);
        ArrayList arrayListL = userDataFromProfileData.getAddress() != null ? q1.l(new Address[]{userDataFromProfileData.getAddress()}) : null;
        ArrayList arrayListL2 = address != null ? q1.l(new Address[]{AnnualPassesDelegateUtils.buildAddress(address)}) : null;
        if ("swid".equals(precheckoutSelectedAPItem.getGuestIdType())) {
            userDataContainerBuilder.setSwid(precheckoutSelectedAPItem.getGuestId());
            userDataContainerBuilder.setIsMe(this.authenticationManager.getUserSwid().equals(precheckoutSelectedAPItem.getGuestId()));
            if (address != null) {
                arrayListL = arrayListL2;
            }
            userDataContainerBuilder.setAddresses(arrayListL);
            return;
        }
        if (arrayListL2 != null) {
            userDataContainerBuilder.setAddresses(arrayListL2);
        } else {
            if (!z || arrayListL == null) {
                return;
            }
            userDataContainerBuilder.setAddresses(arrayListL);
        }
    }

    private void addBirthDate(PrecheckoutSelectedAPItem precheckoutSelectedAPItem, UserDataContainer.UserDataContainerBuilder userDataContainerBuilder, CreateOrderModel.GuestInOrder guestInOrder, Profile profile) {
        if ("swid".equals(precheckoutSelectedAPItem.getGuestIdType())) {
            Calendar birthdateCalendar = getBirthdateCalendar(precheckoutSelectedAPItem.getBirthdate());
            if (birthdateCalendar == null && !y.b(profile.getDateOfBirth())) {
                birthdateCalendar = getBirthdateCalendar(profile.getDateOfBirth());
            }
            userDataContainerBuilder.setSwid(precheckoutSelectedAPItem.getGuestId());
            userDataContainerBuilder.setBirthDate(birthdateCalendar);
            userDataContainerBuilder.setIsMe(this.authenticationManager.getUserSwid().equals(precheckoutSelectedAPItem.getGuestId()));
            return;
        }
        if (guestInOrder.getBirthDate() != null) {
            userDataContainerBuilder.setBirthDate(guestInOrder.getBirthDate());
            return;
        }
        Calendar birthdateCalendar2 = getBirthdateCalendar(precheckoutSelectedAPItem.getBirthdate());
        if (birthdateCalendar2 != null) {
            userDataContainerBuilder.setBirthDate(birthdateCalendar2);
        }
    }

    public static /* synthetic */ int b(SerializablePair serializablePair, SerializablePair serializablePair2) {
        if (((UserDataContainer) serializablePair.first).isMe()) {
            return -1;
        }
        return ((UserDataContainer) serializablePair2.first).getAgeGroup().getMaxAge().intValue() - ((UserDataContainer) serializablePair.first).getAgeGroup().getMaxAge().intValue();
    }

    private p<String> createPassNameWithExpiry(CreateOrderModel.OrderItem orderItem, Map<String, String> map, CreateOrderModel.GuestInOrder guestInOrder, PrecheckoutSelectedAPItem precheckoutSelectedAPItem) {
        String name;
        AnnualPass annualPass = orderItem.getAnnualPass();
        if (annualPass == null) {
            return p.a();
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM dd, yyyy");
        Calendar birthdateCalendar = getBirthdateCalendar(map.get(guestInOrder.getAssignedEntitlementId()));
        String strH = this.parkAppConfiguration.h();
        strH.getClass();
        switch (strH) {
            case "Walt Disney World":
            case "WDW":
                name = (annualPass.getWdproName() != null ? annualPass.getWdproName() : annualPass.getStandardName()) + " " + AnnualPassGuestUtils.getAgeRangeDescription(AgeGroup.findByCategory(precheckoutSelectedAPItem.getAgeGroup().getCategory()));
                break;
            case "Disneyland Resort":
            case "DLR":
                name = annualPass.getName();
                break;
            default:
                name = "";
                break;
        }
        return birthdateCalendar != null ? p.e(this.annualPassesGuestModuleView.getApTitleString(name, simpleDateFormat.format(birthdateCalendar.getTime()))) : p.a();
    }

    private void createSingleUserDataPassholder(List<CreateOrderModel.OrderItem> list, Map<String, CreateOrderModel.GuestInOrder> map, List<PrecheckoutSelectedAPItem> list2, Profile profile) {
        boolean z = true;
        for (PrecheckoutSelectedAPItem precheckoutSelectedAPItem : list2) {
            for (CreateOrderModel.OrderItem orderItem : list) {
                List<String> guestParticipantIdsWithThisOrderItem = orderItem.getGuestParticipantIdsWithThisOrderItem();
                Collections.sort(guestParticipantIdsWithThisOrderItem);
                HashMap mapT = t1.t();
                AnnualPass annualPass = orderItem.getAnnualPass();
                if (annualPass != null) {
                    Map ticketUpgradeDataMap = annualPass.getTicketUpgradeDataMap();
                    if (!d.b(ticketUpgradeDataMap)) {
                        for (Map.Entry entry : ticketUpgradeDataMap.entrySet()) {
                            mapT.put((String) entry.getKey(), ((AnnualPass.TicketUpgradeData) entry.getValue()).getExpirationDate());
                        }
                    }
                }
                boolean z2 = z;
                for (String str : guestParticipantIdsWithThisOrderItem) {
                    if (map.get(str) != null && map.get(str).getAssignedEntitlementId().equals(precheckoutSelectedAPItem.getEntitlementId())) {
                        createSingleUserDataPassholderFromGuestsInOrder(map.get(str), precheckoutSelectedAPItem, orderItem, mapT, z2, profile, this.authenticationManager.getUserSwid().equals(precheckoutSelectedAPItem.getGuestId()) && (AgeGroup.CHILD != precheckoutSelectedAPItem.getAgeGroup()));
                        z2 = false;
                    }
                }
                z = z2;
            }
        }
    }

    private void createSingleUserDataPassholderFromGuestsInOrder(CreateOrderModel.GuestInOrder guestInOrder, PrecheckoutSelectedAPItem precheckoutSelectedAPItem, CreateOrderModel.OrderItem orderItem, Map<String, String> map, boolean z, Profile profile, boolean z2) {
        HashMap map2 = new HashMap();
        map2.put(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.toString(), new Media(guestInOrder.getAvatarImageUrl()));
        UserDataContainer.UserDataContainerBuilder canUseMasterData = new UserDataContainer.UserDataContainerBuilder().setPersonName(SettablePersonName.fromPersonName(guestInOrder.getPersonName() != null ? guestInOrder.getPersonName() : new PersonName("", "", "", "", ""))).setAssignedEntitlementId(orderItem.getAnnualPass().getProductInstanceId()).setAvatar(new Avatar("id", f0.NAME_PROPERTY, map2)).setGender("").setEmail(guestInOrder.getEmail()).setIdWithType(guestInOrder.getIdWithType()).setPhones(q1.l(new Phone[]{guestInOrder.getPhone()})).setGuestLocalId(guestInOrder.getParticipantId()).setCanUseMasterData(!z2);
        if (precheckoutSelectedAPItem != null) {
            canUseMasterData.setXid(precheckoutSelectedAPItem.getXid());
            if (precheckoutSelectedAPItem.getDemographicData() != null && precheckoutSelectedAPItem.getDemographicData().d()) {
                canUseMasterData.setDemographicData((DemographicData) precheckoutSelectedAPItem.getDemographicData().c());
            }
            p guestName = precheckoutSelectedAPItem.getGuestName();
            if (guestName != null && guestName.d()) {
                canUseMasterData.setPersonName(SettablePersonName.fromPersonName((PersonName) guestName.c()));
            }
            AgeGroup ageGroup = precheckoutSelectedAPItem.getAgeGroup();
            if (ageGroup != null) {
                canUseMasterData.setAgeGroup(ageGroup);
            }
            addBirthDate(precheckoutSelectedAPItem, canUseMasterData, guestInOrder, profile);
            addAddress(precheckoutSelectedAPItem, canUseMasterData, guestInOrder, profile, z);
            if (precheckoutSelectedAPItem.getAffiliationType().d()) {
                canUseMasterData.setAffiliationType((AffiliationType) precheckoutSelectedAPItem.getAffiliationType().c());
            }
        }
        DemographicData userDataFromProfileData = AnnualPassesDelegateUtils.getUserDataFromProfileData(profile);
        this.annualPassDemographicsHandler.setUseMasterData(userDataFromProfileData);
        if (z2) {
            useMasterData(canUseMasterData, userDataFromProfileData);
        }
        this.userDataContainerList.add(new SerializablePair<>(canUseMasterData.build(), createPassNameWithExpiry(orderItem, map, guestInOrder, precheckoutSelectedAPItem)));
    }

    private PrecheckoutSelectedAPItem getAssignedTicketItem(String str, List<PrecheckoutSelectedAPItem> list) {
        for (PrecheckoutSelectedAPItem precheckoutSelectedAPItem : list) {
            if (str.equals(precheckoutSelectedAPItem.getEntitlementId())) {
                return precheckoutSelectedAPItem;
            }
        }
        return null;
    }

    private static Calendar getBirthdateCalendar(String str) {
        if (y.b(str)) {
            return null;
        }
        try {
            Date date = new SimpleDateFormat(MocksUtil.SERVICE_DATE_FORMAT).parse(str);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            return calendar;
        } catch (ParseException unused) {
            return null;
        }
    }

    private void sortUserDataContainerList() {
        Collections.sort(this.userDataContainerList, new Comparator() { // from class: tm.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AnnualPassesUpgradesDelegate.b((SerializablePair) obj, (SerializablePair) obj2);
            }
        });
    }

    private void useMasterData(UserDataContainer.UserDataContainerBuilder userDataContainerBuilder, DemographicData demographicData) {
        userDataContainerBuilder.setEmail(demographicData.getEmail());
        if (demographicData.getAddress() != null) {
            userDataContainerBuilder.setAddresses(q1.l(new Address[]{demographicData.getAddress()}));
        }
        if (demographicData.getPhone() != null) {
            userDataContainerBuilder.setPhones(q1.l(new Phone[]{demographicData.getPhone()}));
        }
        userDataContainerBuilder.setBirthDate(demographicData.getBirthDate());
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<SerializablePair<UserDataContainer, p<String>>> buildUserDataPassholders(CreateOrderModel createOrderModel, Profile profile) {
        this.userDataContainerList = new ArrayList();
        Map<String, CreateOrderModel.GuestInOrder> guests = createOrderModel.getGuests();
        if (guests.isEmpty()) {
            throw new IllegalStateException("There aren't guests for Ap upgrades flow.");
        }
        if (!d.a(this.checkoutBody.getPrecheckoutSelectedAPItemList()) && !d.a(createOrderModel.getOrderItems())) {
            createSingleUserDataPassholder(createOrderModel.getOrderItems(), guests, g0.q(this.checkoutBody.getPrecheckoutSelectedAPItemList()).x(new Comparator() { // from class: tm.f
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AnnualPassesUpgradesDelegate.a((PrecheckoutSelectedAPItem) obj, (PrecheckoutSelectedAPItem) obj2);
                }
            }), profile);
        }
        return this.userDataContainerList;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<String> getGuestFirstNames() {
        return this.annualPassesGuestListFactory.getGuestFirstNames();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<String> getGuestLastNames() {
        return this.annualPassesGuestListFactory.getGuestLastNames();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<ExpressCheckoutRequest.Guest> getGuestListForExpressCheckout() {
        return this.annualPassesGuestListFactory.getGuestList();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<ExpressCheckoutRequest.Guest> getGuestListForPaymentValidation() {
        return this.annualPassesGuestListFactory.getGuestListForPaymentValidation();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public DemographicData getMasterUserDataContainer() {
        if (this.userDataContainerList.isEmpty() || !this.userDataContainerList.get(0).first.getUserDataFromContainer().isUserDemographicDataAvailable()) {
            return null;
        }
        return AnnualPassesDelegateUtils.getDemographicData(this.userDataContainerList.get(0).first.getUserDataFromContainer());
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public boolean purchaseRequirementSatisfied(List<SerializablePair<UserDataContainer, p<String>>> list) {
        Iterator<SerializablePair<UserDataContainer, p<String>>> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().first.getUserDataFromContainer().isUserDemographicDataAvailable()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public void setAnnualPassesGuestListFactory(AnnualPassesGuestListFactory annualPassesGuestListFactory) {
        this.annualPassesGuestListFactory = annualPassesGuestListFactory;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public void setAssignTicketList(AnnualPassesGuestModuleView annualPassesGuestModuleView, List<SerializablePair<UserDataContainer, p<String>>> list) {
        annualPassesGuestModuleView.clear();
        for (SerializablePair<UserDataContainer, p<String>> serializablePair : list) {
            boolean zIsUserDemographicDataAvailable = serializablePair.first.getUserDataFromContainer().isUserDemographicDataAvailable();
            PassHolderViewItem passHolderViewItemCreatePassHolderViewItemWithCustomDetails = annualPassesGuestModuleView.createPassHolderViewItemWithCustomDetails(serializablePair, this.resourceProvider.getChangePassholderDetailsStringText(), this.resourceProvider.getApHelpDeskPhoneNumber(), this.parkAppConfiguration);
            annualPassesGuestModuleView.showError(!zIsUserDemographicDataAvailable);
            if (zIsUserDemographicDataAvailable) {
                annualPassesGuestModuleView.setupPassholderDetailsView(passHolderViewItemCreatePassHolderViewItemWithCustomDetails, serializablePair.first);
            } else {
                annualPassesGuestModuleView.setupAddPassholderView(passHolderViewItemCreatePassHolderViewItemWithCustomDetails);
            }
        }
    }
}
