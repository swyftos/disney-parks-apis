package com.disney.wdpro.ap_commerce_checkout;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Media;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.ticket_sales_base_lib.business.Pricing;
import com.disney.wdpro.ticket_sales_base_lib.business.SettablePersonName;
import com.disney.wdpro.ticket_sales_base_lib.business.TotalDepositDue;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.IdWithType;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.MonthlyPaymentAmount;
import com.disney.wdpro.ticket_sales_base_lib.utils.SerializablePair;
import com.disney.wdpro.ticket_sales_base_lib.utils.ServiceDateFormatter;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiSession;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.ListServiceApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.GuestInOrder;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.TicketOrderResponse;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.annualPass.AnnualPassOrderItemComponent;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.ProductAssemblerApiClient;
import com.disney.wdpro.ticket_sales_managers.BookingApiSessionStore;
import com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManagerImpl;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.collect.f1;
import com.google.common.collect.g0;
import com.google.common.collect.i3;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class APCommerceCheckoutManagerImpl extends GeneralTicketSalesCheckoutManagerImpl implements APCommerceCheckoutManager {
    private boolean userNeedsToValidateResidency;

    /* JADX INFO: renamed from: com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManagerImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType;

        static {
            int[] iArr = new int[ProductCategoryType.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType = iArr;
            try {
                iArr[ProductCategoryType.ANNUAL_PASS_RENEWALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.ANNUAL_PASS_UPGRADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.ANNUAL_PASS_SALES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Inject
    public APCommerceCheckoutManagerImpl(Context context, GeneralTicketSalesCheckoutManagerImpl.Creator creator, BookingApiSessionStore bookingApiSessionStore, o oVar, ProductAssemblerApiClient productAssemblerApiClient, ListServiceApiClient listServiceApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        super(context, creator, bookingApiSessionStore, oVar, productAssemblerApiClient, listServiceApiClient, remoteConfiguration, aVar);
    }

    private ArrayList<SerializablePair<UserDataContainer, p<String>>> getAPSalesPassHolderItems(TicketOrderForm ticketOrderForm, List<TicketItem> list) {
        s.t(ticketOrderForm, "TicketOrderForm == null");
        BookingApiSession bookingApiSession = getBookingApiSession(ticketOrderForm.getFormId());
        ArrayList<SerializablePair<UserDataContainer, p<String>>> arrayListI = q1.i();
        List<TicketOrderResponse.OrderItem> orderItems = bookingApiSession.getOrderItems();
        for (int i = 0; i < list.size(); i++) {
            TicketItem ticketItem = list.get(i);
            UserDataContainer aPSalesUserDataContainer = getAPSalesUserDataContainer(ticketOrderForm.getFormId(), ticketItem);
            p pVarA = p.a();
            for (TicketOrderResponse.OrderItem orderItem : orderItems) {
                if (orderItem.getProductInstanceIds().contains(ticketItem.getProductInstanceId())) {
                    pVarA = orderItem.getItemName();
                    break;
                }
            }
            arrayListI.add(i, new SerializablePair<>(aPSalesUserDataContainer, pVarA));
        }
        return arrayListI;
    }

    private UserDataContainer getAPSalesUserDataContainer(long j, TicketItem ticketItem) {
        HashMap map = new HashMap();
        map.put(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.toString(), new Media(ticketItem.getAvatarImageUrl()));
        UserDataContainer.UserDataContainerBuilder ageGroup = new UserDataContainer.UserDataContainerBuilder().setPersonName(SettablePersonName.fromPersonName((PersonName) ticketItem.getGuestName().c())).setAvatar(new Avatar("id", PassesResourceConstants.AffiliationConstants.NAME, map)).setAgeGroup(ticketItem.getAgeGroup());
        if (ticketItem.getGuestIdType() != null && ticketItem.getGuestId() != null) {
            ageGroup.setIdWithType(new IdWithType(UserDataContainer.IdType.findById(ticketItem.getGuestIdType()), ticketItem.getGuestId()));
        }
        ageGroup.setAssignedEntitlementId(Integer.toString(ApUtils.getRandomNumber()));
        ageGroup.setTicketItemLocalId(ticketItem.getLocalId());
        if (ticketItem.getBirthdate() != null) {
            SimpleDateFormat simpleDateFormatY = new x().y();
            Calendar calendar = Calendar.getInstance();
            try {
                calendar.setTime(simpleDateFormatY.parse(ticketItem.getBirthdate()));
                ageGroup.setBirthDate(calendar);
            } catch (ParseException e) {
                e.toString();
            }
        }
        if (ticketItem.getDemographicData().d()) {
            DemographicData demographicData = (DemographicData) ticketItem.getDemographicData().c();
            demographicData.toString();
            ageGroup.setGender(getTitleGender(j, (String) demographicData.getName().getTitle().c()));
            ageGroup.setDemographicData(demographicData);
        }
        if (ticketItem.getAffiliationType().d()) {
            ageGroup.setAffiliationType((AffiliationType) ticketItem.getAffiliationType().c());
        }
        return ageGroup.build();
    }

    private ArrayList<SerializablePair<UserDataContainer, p<String>>> getApRenewalPassHolderList(BookingApiSession bookingApiSession) {
        ArrayList<SerializablePair<UserDataContainer, p<String>>> arrayListI = q1.i();
        Map guestsInOrder = bookingApiSession.getGuestsInOrder();
        if (guestsInOrder == null) {
            throw new IllegalStateException("Guests not parsed correctly.");
        }
        for (TicketOrderResponse.OrderItem orderItem : bookingApiSession.getOrderItems()) {
            List guestParticipantIdsWithThisOrderItem = orderItem.getGuestParticipantIdsWithThisOrderItem();
            if (guestParticipantIdsWithThisOrderItem != null) {
                Iterator it = guestParticipantIdsWithThisOrderItem.iterator();
                while (it.hasNext()) {
                    GuestInOrder guestInOrder = (GuestInOrder) guestsInOrder.get((String) it.next());
                    if (guestInOrder != null) {
                        HashMap map = new HashMap();
                        map.put(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.toString(), new Media((String) guestInOrder.getAvatarImageUrl().h()));
                        arrayListI.add(new SerializablePair<>(new UserDataContainer.UserDataContainerBuilder().setPersonName(SettablePersonName.fromPersonName((PersonName) guestInOrder.getName().g(new PersonName("Miss", "Emily", "", "Spiva", "")))).setAssignedEntitlementId(guestInOrder.getAssignedEntitlementId()).setAddresses(q1.l(new Address[]{(Address) guestInOrder.getAddress().h()})).setAvatar(new Avatar("id", PassesResourceConstants.AffiliationConstants.NAME, map)).setEmail((String) guestInOrder.getEmailAddress().h()).setIdWithType((IdWithType) guestInOrder.getIdWithType().h()).setPhones(q1.l(new Phone[]{(Phone) guestInOrder.getPhoneNumber().h()})).setBirthDate((Calendar) guestInOrder.getBirthDate().h()).setGuestLocalId(guestInOrder.getParticipantId()).build(), orderItem.getItemName()));
                    }
                }
            }
        }
        return arrayListI;
    }

    private ArrayList<SerializablePair<UserDataContainer, p<String>>> getApUpgradePassHolderList(BookingApiSession bookingApiSession, List<TicketItem> list) {
        ArrayList<SerializablePair<UserDataContainer, p<String>>> arrayListI = q1.i();
        Map guestsInOrder = bookingApiSession.getGuestsInOrder();
        if (guestsInOrder == null) {
            throw new IllegalStateException("Guests not parsed correctly.");
        }
        for (TicketOrderResponse.OrderItem orderItem : bookingApiSession.getOrderItems()) {
            List guestParticipantIdsWithThisOrderItem = orderItem.getGuestParticipantIdsWithThisOrderItem();
            Map ticketUpgradeDataMap = orderItem.getOrderItemComponent().getTicketUpgradeDataMap();
            if (guestParticipantIdsWithThisOrderItem != null) {
                Iterator it = guestParticipantIdsWithThisOrderItem.iterator();
                while (it.hasNext()) {
                    GuestInOrder guestInOrder = (GuestInOrder) guestsInOrder.get((String) it.next());
                    if (guestInOrder != null) {
                        HashMap map = new HashMap();
                        map.put(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.toString(), new Media((String) guestInOrder.getAvatarImageUrl().h()));
                        TicketItem assignedTicketItem = getAssignedTicketItem(guestInOrder.getAssignedEntitlementId(), list);
                        list.remove(assignedTicketItem);
                        UserDataContainer.UserDataContainerBuilder ageGroup = new UserDataContainer.UserDataContainerBuilder().setPersonName(SettablePersonName.fromPersonName((PersonName) guestInOrder.getName().g(new PersonName("", "", "", "", "")))).setAssignedEntitlementId(guestInOrder.getAssignedEntitlementId()).setAddresses(q1.l(new Address[]{(Address) guestInOrder.getAddress().h()})).setAvatar(new Avatar("id", PassesResourceConstants.AffiliationConstants.NAME, map)).setEmail((String) guestInOrder.getEmailAddress().h()).setIdWithType((IdWithType) guestInOrder.getIdWithType().h()).setPhones(q1.l(new Phone[]{(Phone) guestInOrder.getPhoneNumber().h()})).setGuestLocalId(guestInOrder.getParticipantId()).setAgeGroup(assignedTicketItem.getAgeGroup());
                        Calendar calendar = Calendar.getInstance();
                        if ("swid".equals(assignedTicketItem.getGuestIdType())) {
                            try {
                                calendar = ApUtils.getBirthdateCalendar(assignedTicketItem.getBirthdate());
                            } catch (ParseException e) {
                                e.printStackTrace();
                            }
                            ageGroup.setSwid(assignedTicketItem.getGuestId());
                            ageGroup.setBirthDate(calendar);
                        } else if (guestInOrder.getBirthDate().d()) {
                            ageGroup.setBirthDate((Calendar) guestInOrder.getBirthDate().h());
                        } else {
                            try {
                                calendar = ApUtils.getBirthdateCalendar(assignedTicketItem.getBirthdate());
                            } catch (NullPointerException unused) {
                                calendar = (Calendar) guestInOrder.getBirthDate().h();
                            } catch (ParseException e2) {
                                e2.printStackTrace();
                            }
                            ageGroup.setBirthDate(calendar);
                        }
                        if (assignedTicketItem.getAffiliationType().d()) {
                            ageGroup.setAffiliationType((AffiliationType) assignedTicketItem.getAffiliationType().c());
                        }
                        arrayListI.add(new SerializablePair<>(ageGroup.build(), !orderItem.getItemName().d() ? p.a() : p.e(((GeneralTicketSalesCheckoutManagerImpl) this).appContext.getString(R.string.ap_commerce_expires, orderItem.getItemName().c(), ((AnnualPassOrderItemComponent.AnnualPassItem.TicketUpgradeData) ticketUpgradeDataMap.get(guestInOrder.getAssignedEntitlementId())).getExpirationDate()))));
                    }
                }
            }
        }
        s.z(list.isEmpty(), "All ticket items were not assigned.");
        return arrayListI;
    }

    private TicketItem getAssignedTicketItem(String str, List<TicketItem> list) {
        TicketItem next;
        Iterator<TicketItem> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!next.getEntitlementId().equals(str));
        s.z(next != null, "Ticket assignment failed. No ticket Item found corresponding to the Product instance.");
        return next;
    }

    private BookingApiSession getBookingApiSession(long j) throws IllegalArgumentException {
        BookingApiSession apiSession = ((GeneralTicketSalesCheckoutManagerImpl) this).sessionStore.readApiSession(j);
        if (apiSession != null) {
            return apiSession;
        }
        throw new IllegalArgumentException("Session not found.");
    }

    private TicketOrderItem getTicketOrderItem(AnnualPassOrderItemComponent annualPassOrderItemComponent, ProductCategoryType productCategoryType) {
        TicketOrderItem.Builder builderDisplayName = TicketOrderItem.builder().displayName(annualPassOrderItemComponent.getItemName());
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[productCategoryType.ordinal()];
        if (i == 1) {
            builderDisplayName.addPriceDetailLine(annualPassOrderItemComponent.getDeposit(), annualPassOrderItemComponent.getPricePerMonth(), annualPassOrderItemComponent.getUnitPrice(), annualPassOrderItemComponent.getQuantity());
        } else if (i != 2) {
            if (i != 3) {
                throw new UnsupportedOperationException("ProductCategoryType: " + productCategoryType + " is not supported.");
            }
            builderDisplayName.addPriceDetailLine(annualPassOrderItemComponent.getDeposit(), annualPassOrderItemComponent.getPricePerMonth(), annualPassOrderItemComponent.getUnitPrice(), annualPassOrderItemComponent.getQuantity());
        } else {
            Map ticketUpgradeDataMap = annualPassOrderItemComponent.getTicketUpgradeDataMap();
            t1.t().putAll(ticketUpgradeDataMap);
            f1 f1VarV = g0.q(ticketUpgradeDataMap.values()).v();
            i3 i3VarJ = f1VarV.o().j();
            while (i3VarJ.hasNext()) {
                AnnualPassOrderItemComponent.AnnualPassItem.TicketUpgradeData ticketUpgradeData = (AnnualPassOrderItemComponent.AnnualPassItem.TicketUpgradeData) i3VarJ.next();
                builderDisplayName.addPriceDetailLine(ticketUpgradeData.getDeposit(), ticketUpgradeData.getPricePerMonth(), ticketUpgradeData.getUnitPrice(), f1VarV.count(ticketUpgradeData));
            }
        }
        return builderDisplayName.build();
    }

    private List<TicketOrderItem> getTicketOrderItems(TicketOrderResponse ticketOrderResponse, ProductCategoryType productCategoryType) {
        ArrayList arrayList = new ArrayList();
        i3 i3VarJ = ticketOrderResponse.getOrderItems().j();
        while (i3VarJ.hasNext()) {
            arrayList.add(getTicketOrderItem((AnnualPassOrderItemComponent) ((TicketOrderResponse.OrderItem) i3VarJ.next()).getOrderItemComponent(), productCategoryType));
        }
        return arrayList;
    }

    private boolean isFLResidencyEnable() {
        return ((GeneralTicketSalesCheckoutManagerImpl) this).appVersionUtils.b((String) ((GeneralTicketSalesCheckoutManagerImpl) this).remoteConfiguration.getAsType("minAppVersionForResidencyValidationAndroid", String.class), false);
    }

    private boolean isFloridaTicket(ArrayList<TicketItem> arrayList) {
        if (arrayList == null) {
            return false;
        }
        for (TicketItem ticketItem : arrayList) {
            if (ticketItem.getAffiliationType().d() && ((AffiliationType) ticketItem.getAffiliationType().c()).equals(AffiliationType.FL_RESIDENT)) {
                return true;
            }
        }
        return false;
    }

    private boolean userNeedsToValidateResidency(EnumSet<Affiliations.Affiliation.AffiliationType> enumSet) {
        for (Affiliations.Affiliation.AffiliationType affiliationType : enumSet) {
            if (affiliationType.equals(Affiliations.Affiliation.AffiliationType.RESIDENCY) && affiliationType.getSubtypes().contains(Affiliations.Affiliation.AffiliationSubtype.FLORIDA)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    @UIEvent
    public APCommerceCheckoutManager.ContractEvent fetchContract(TicketOrderForm ticketOrderForm, ProductCategoryDetails productCategoryDetails) {
        BookingApiSession apiSession = ((GeneralTicketSalesCheckoutManagerImpl) this).sessionStore.readApiSession(ticketOrderForm.getFormId());
        String zuluDateStringForServiceRequest = new ServiceDateFormatter(new x(TimeZone.getTimeZone(APCommerceConstants.ZULU_TIMEZONE_ID), Locale.US)).getZuluDateStringForServiceRequest((Calendar) ticketOrderForm.getSellableOnDate().h());
        BookingApiClient bookingApiClient = ((GeneralTicketSalesCheckoutManagerImpl) this).creator.getBookingApiClient();
        String iSO3Country = ((GeneralTicketSalesCheckoutManagerImpl) this).appContext.getResources().getConfiguration().locale.getISO3Country();
        APCommerceCheckoutManager.ContractEvent contractEvent = new APCommerceCheckoutManager.ContractEvent();
        try {
            contractEvent.setResult(bookingApiClient.fetchContract(ticketOrderForm, apiSession, iSO3Country, zuluDateStringForServiceRequest, productCategoryDetails));
            return contractEvent;
        } catch (IOException e) {
            contractEvent.setException(e);
            return contractEvent;
        }
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    public String getFlexPassTermsAndCondition(long j) {
        return getBookingApiSession(j).getCreateOrderResponse().getFlexPassTermsAndCondition();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    public p<MonthlyPaymentAmount> getMonthlyPaymentAmount(Long l) throws IllegalArgumentException {
        return getBookingApiSession(l.longValue()).getCreateOrderResponse().getMonthlyPaymentAmount();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    public String[] getNameTitles(long j) throws IllegalArgumentException {
        return getBookingApiSession(j).getNameTitles();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    public ArrayList<SerializablePair<UserDataContainer, p<String>>> getPassHolderItems(TicketOrderForm ticketOrderForm, List<TicketItem> list, ProductCategoryType productCategoryType) {
        s.t(ticketOrderForm, "TicketOrderForm == null");
        BookingApiSession bookingApiSession = getBookingApiSession(ticketOrderForm.getFormId());
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[productCategoryType.ordinal()];
        if (i == 1) {
            return getApRenewalPassHolderList(bookingApiSession);
        }
        if (i == 2) {
            return getApUpgradePassHolderList(bookingApiSession, list);
        }
        if (i == 3) {
            return getAPSalesPassHolderItems(ticketOrderForm, list);
        }
        throw new UnsupportedOperationException("ProductCategoryType: " + productCategoryType + " is not supported.");
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    public Pricing getPricing(Long l) throws IllegalArgumentException {
        return getBookingApiSession(l.longValue()).getCreateOrderResponse().getPricing();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    public TicketOrder getTicketOrder(long j, ProductCategoryType productCategoryType) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[productCategoryType.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            TicketOrderResponse createOrderResponse = getBookingApiSession(j).getCreateOrderResponse();
            return TicketOrder.builder().pricing(createOrderResponse.getPricing()).monthlyPaymentAmount((MonthlyPaymentAmount) createOrderResponse.getMonthlyPaymentAmount().h()).totalDepositDue((TotalDepositDue) createOrderResponse.getTotalDepositDue().h()).guestOnMonthlyPaymentPlan(createOrderResponse.isGuestOnMonthlyPaymentPlan()).ticketOrderItemList(getTicketOrderItems(createOrderResponse, productCategoryType)).build();
        }
        throw new UnsupportedOperationException("ProductCategoryType: " + productCategoryType + " is not supported.");
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    public String getTitleGender(long j, String str) throws IllegalArgumentException {
        return getBookingApiSession(j).getTitleGender(str);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    public Map<String, String> getTitleToGenderMap(long j) {
        return getBookingApiSession(j).getTitleToGenderMap();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    public p<TotalDepositDue> getTotalDepositDueAmount(Long l) throws IllegalArgumentException {
        return getBookingApiSession(l.longValue()).getCreateOrderResponse().getTotalDepositDue();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    public APCommerceCheckoutManager.ResidencyVerificationEvent needsFLValidation(String str, ProfileManager profileManager, ArrayList<TicketItem> arrayList) {
        APCommerceCheckoutManager.ResidencyVerificationEvent residencyVerificationEvent = new APCommerceCheckoutManager.ResidencyVerificationEvent();
        this.userNeedsToValidateResidency = userNeedsToValidateResidency(profileManager.getAffiliations(str));
        residencyVerificationEvent.setResult(isFLResidencyEnable() && isFloridaTicket(arrayList) && this.userNeedsToValidateResidency);
        return residencyVerificationEvent;
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager
    public boolean userNeedsToValidateResidency() {
        return this.userNeedsToValidateResidency;
    }
}
