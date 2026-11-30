package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesComparator;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.data.CalendarData;
import com.disney.wdpro.ticketsandpasses.data.EntitlementsDataEvent;
import com.disney.wdpro.ticketsandpasses.data.NextPassData;
import com.disney.wdpro.ticketsandpasses.data.NonEligibleReason;
import com.disney.wdpro.ticketsandpasses.data.PolicyItem;
import com.disney.wdpro.ticketsandpasses.data.ReservationData;
import com.disney.wdpro.ticketsandpasses.data.ReservationItem;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.FriendsAndFamilyManager;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.TicketsAndPassesApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.disney.wdpro.ticketsandpasses.service.model.UsageType;
import com.disney.wdpro.ticketsandpasses.service.model.evas.AlternateIdentifiers;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Analytics;
import com.disney.wdpro.ticketsandpasses.service.model.evas.AssignedGuest;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Component;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.evas.MepDetails;
import com.disney.wdpro.ticketsandpasses.service.model.evas.NextAnnualPass;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Option;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Policy;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Reservation;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Supplement;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Category;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.disney.wdpro.ticketsandpasses.utils.DaysRemainingUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.common.base.l;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class EvasEntitlementManagerImpl extends BaseEntitlementsManager implements EntitlementsManager {
    private static final String ADD_ON_OPTION_TYPE = "addOns";
    private static final String AGE_GROUP_OPTION_TYPE = "ageGroup";
    private static final String AGE_GROUP_TEXT = "(%s)";
    private static final String ANNUAL_PASS_EXPIRATION_POLICY = "annual-pass-expiration";
    private static final String CERT_CLASSIFICATION = "CERT";
    private static final String COMPONENT_CATEGORY_ID = "Component";
    private static final String EXPIRED_STATUS = "expired";
    private static final String FEATURE_KEY_STICKY_DESCRIPTION_DESCRIPTION = "stickyDescription.description";
    private static final String FEATURE_KEY_STICKY_DESCRIPTION_HEADER = "stickyDescription.header";
    private static final String FEATURE_KEY_STICKY_DESCRIPTION_LINK = "stickyDescription.link";
    private static final String FEATURE_KEY_STICKY_DESCRIPTION_LINK_TEXT = "stickyDescription.linkText";
    private static final String FEATURE_SUBTYPE_STICKY_DESCRIPTION = "stickyDescription";
    private static final String NAME_KEY_FLEX = "flex";
    private static final String NAME_KEY_GRAY_OUT_BARCODE = "grayOutBarcode";
    private static final String NAME_KEY_HIDE_ADD_TO_DEVICE = "hideAddToDevice";
    private static final String NAME_KEY_HIDE_REASSIGN_TICKET = "hideReassignTicket";
    private static final String NAME_KEY_HIDE_TICKET_USAGE = "hideTicketUsage";
    private static final String NAME_KEY_HIDE_UPGRADE_RENEWAL_CTA = "dlr-caregivers-offlinecodes";
    private static final String NAME_KEY_HIDE_VALID_DATES = "hideValidDates";
    private static final String NAME_KEY_MK_NON_UPGRADEABLE = "mk-non-upgradeable";
    private static final String NAME_KEY_PARK_HOPPER_PLUS = "park-hopper-plus";
    private static final String NAME_KEY_RESERVATION_REQUIRED = "reservationRequired-true";
    private static final String NAME_KEY_STANDARD_NAME = "standardName";
    private static final String NAME_KEY_VARIABLE_PRICE = "variablePrice-wdw";
    private static final String NAME_KEY_WDPRO_MOBILE_NAME = "wdproMobileName";
    private static final String NAME_KEY_WDW_AP_RENEWAL = "wdw-aprenewal";
    private static final String NUM_DAYS_OPTION_TYPE = "numDays";
    private static final String THEME_PARK = "themepark";
    private static final String TICKET_KEY_DLR_MOBILE_DESCRIPTION = "dlr_mobile.description";
    private static final String TICKET_KEY_DLR_MOBILE_HEADER = "dlr_mobile.header";
    private static final String TICKET_KEY_DLR_MOBILE_LINK = "dlr_mobile.link";
    private static final String TICKET_KEY_DLR_MOBILE_LINK_TEXT = "dlr_mobile.linkText";
    private static final String TICKET_KEY_WDPRO_MOBILE_CAPTION = "wdproMobileCaption";
    private static final String TICKET_KEY_WDPRO_MOBILE_DESCRIPTION = "pro_mobile.description";
    private static final String TICKET_KEY_WDPRO_MOBILE_HEADER = "pro_mobile.header";
    private static final String TICKET_KEY_WDPRO_MOBILE_LINK = "pro_mobile.link";
    private static final String TICKET_KEY_WDPRO_MOBILE_LINK_TEXT = "pro_mobile.linkText";
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private CalendarDataManager calendarDataManager;
    private CouchbaseResourceManager couchbaseResourceManager;
    private String currentlyLoggedUserSwid;
    private RemoteConfiguration remoteConfiguration;
    private x time;

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.ui.managers.EvasEntitlementManagerImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$UsageType;

        static {
            int[] iArr = new int[UsageType.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$UsageType = iArr;
            try {
                iArr[UsageType.WDPRO_MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$UsageType[UsageType.WDPRO_MOBILE_MAGIC_MORNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Inject
    public EvasEntitlementManagerImpl(UserApiClient userApiClient, ProfileManager profileManager, TicketsAndPassesApiClient ticketsAndPassesApiClient, TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, CalendarDataManager calendarDataManager, FriendsAndFamilyManager friendsAndFamilyManager, o oVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, x xVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, AvatarApiClient avatarApiClient, CouchbaseResourceManager couchbaseResourceManager, com.disney.wdpro.httpclient.authentication.f fVar) {
        super(userApiClient, profileManager, ticketsAndPassesApiClient, ticketsAndPassesTmsApiClient, friendsAndFamilyManager, oVar, ticketsAndPassesConfiguration, xVar, tnPClientServicesNewRelicCrashHelper, avatarApiClient, fVar, remoteConfiguration, aVar);
        this.calendarDataManager = calendarDataManager;
        this.time = xVar;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    private PolicyItem buildFeatureStickyDescriptionItem(Feature feature) {
        if (feature == null || !feature.getDescriptions().d()) {
            return null;
        }
        Map map = (Map) feature.getDescriptions().c();
        String descriptionText = getDescriptionText(map, FEATURE_KEY_STICKY_DESCRIPTION_HEADER);
        String descriptionText2 = getDescriptionText(map, FEATURE_KEY_STICKY_DESCRIPTION_DESCRIPTION);
        String descriptionText3 = getDescriptionText(map, FEATURE_KEY_STICKY_DESCRIPTION_LINK_TEXT);
        String descriptionText4 = getDescriptionText(map, FEATURE_KEY_STICKY_DESCRIPTION_LINK);
        if (descriptionText == null && descriptionText2 == null) {
            return null;
        }
        return new PolicyItem(descriptionText, descriptionText2, descriptionText3, descriptionText4);
    }

    private List<ReservationItem> buildReservationItems(List<Reservation> list) {
        ArrayList arrayListI = n1.i();
        for (Reservation reservation : list) {
            arrayListI.add(new ReservationItem(reservation.getReservationId(), reservation.getArrivalDate(), reservation.getParkType()));
        }
        return arrayListI;
    }

    private List<PolicyItem> buildTicketPolicyItems(List<Policy> list, DisneyThemePark disneyThemePark, boolean z) {
        if (this.couchbaseResourceManager.isStandardizedPolicyFormatEnabled()) {
            return getStandardizedPolicy(list, disneyThemePark);
        }
        if (!z) {
            return getStandardizedPolicy(list, DisneyThemePark.WDW);
        }
        if (!disneyThemePark.equals(DisneyThemePark.WDW)) {
            return n1.i();
        }
        String policyRen = getPolicyRen(list);
        return y.b(policyRen) ? n1.i() : n1.l(new PolicyItem[]{new PolicyItem((String) null, policyRen, (String) null, (String) null)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    private void constructAnnualPassEntitlement(EntitlementData entitlementData, List<Entitlement> list, Map<String, ProductInstance> map, Map<String, Policy> map2) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ?? r2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        List list2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        String str6;
        String str7;
        String str8;
        String str9;
        String imageAvatar;
        String str10;
        String str11;
        String str12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        String str13;
        ?? BuildTicketPolicyItems;
        Map<String, Policy> map3 = map2;
        ArrayList arrayListI = n1.i();
        ArrayList arrayListI2 = n1.i();
        String config = this.couchbaseResourceManager.getConfig("policiesExcludeList");
        String config2 = this.couchbaseResourceManager.getConfig("subgroupExcludeList");
        String config3 = this.couchbaseResourceManager.getConfig("groupExcludeList");
        List listI = config.isEmpty() ? n1.i() : config.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config);
        List listI2 = config2.isEmpty() ? n1.i() : config2.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config2.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config2);
        List listI3 = config3.isEmpty() ? n1.i() : config3.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config3.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config3);
        List list3 = entitlementData.getComponents().d() ? (List) ((List) entitlementData.getComponents().c()).stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.managers.g
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                Component component = (Component) obj;
                return EvasEntitlementManagerImpl.COMPONENT_CATEGORY_ID.equalsIgnoreCase(component.getCategory().d() ? ((Category) component.getCategory().c()).getId() : "");
            }
        }).collect(Collectors.toCollection(new com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.c())) : null;
        String visualId = entitlementData.getVisualId() != null ? entitlementData.getVisualId() : "";
        int integerDaysRemaining = DaysRemainingUtils.getIntegerDaysRemaining(entitlementData.getDaysRemaining());
        int integerDaysRemaining2 = DaysRemainingUtils.getIntegerDaysRemaining(entitlementData.getWaterParkDaysRemaining());
        int integerDaysRemaining3 = DaysRemainingUtils.getIntegerDaysRemaining(entitlementData.getOgaDaysRemaining());
        int integerDaysRemaining4 = DaysRemainingUtils.getIntegerDaysRemaining(entitlementData.getRemainingUse());
        String sku = entitlementData.getSku();
        String str14 = entitlementData.getPrimaryGuest().d() ? (String) entitlementData.getPrimaryGuest().c() : "";
        String str15 = entitlementData.getOwner().getProfileId().d() ? (String) entitlementData.getOwner().getProfileId().c() : "";
        if (entitlementData.getProductInstanceId() != null) {
            String productInstanceId = entitlementData.getProductInstanceId();
            ProductInstance productInstance = map.get(productInstanceId);
            if (productInstance != null) {
                String entitlementName = getEntitlementName(productInstance.getNames(), entitlementData.getCategory().getId());
                String ageGroup = productInstance.getAgeGroup().d() ? (String) productInstance.getAgeGroup().c() : getAgeGroup((List) productInstance.getOptions().c());
                if (entitlementData.getSupplements().d()) {
                    Iterator it = ((List) entitlementData.getSupplements().c()).iterator();
                    while (it.hasNext()) {
                        arrayListI.add(getEntitlementName(map.get(((Supplement) it.next()).getProductInstanceId()).getNames(), entitlementData.getCategory().getId()));
                        entitlementName = entitlementName;
                        ageGroup = ageGroup;
                    }
                    str11 = entitlementName;
                    str12 = ageGroup;
                    Collections.sort(arrayListI);
                } else {
                    str11 = entitlementName;
                    str12 = ageGroup;
                }
                if (productInstance.getFeatureIds().d()) {
                    Iterator it2 = ((List) productInstance.getFeatureIds().c()).iterator();
                    z10 = false;
                    z6 = false;
                    z11 = false;
                    z12 = false;
                    z13 = false;
                    z14 = false;
                    z15 = false;
                    z16 = false;
                    z17 = false;
                    while (it2.hasNext()) {
                        String str16 = (String) it2.next();
                        Iterator it3 = it2;
                        if (NAME_KEY_HIDE_ADD_TO_DEVICE.equalsIgnoreCase(str16)) {
                            z10 = true;
                        }
                        if (NAME_KEY_GRAY_OUT_BARCODE.equalsIgnoreCase(str16)) {
                            z6 = true;
                        }
                        if (NAME_KEY_HIDE_VALID_DATES.equalsIgnoreCase(str16)) {
                            z11 = true;
                        }
                        if (NAME_KEY_HIDE_REASSIGN_TICKET.equalsIgnoreCase(str16)) {
                            z15 = true;
                        }
                        if (NAME_KEY_RESERVATION_REQUIRED.equalsIgnoreCase(str16)) {
                            z16 = true;
                        }
                        if (NAME_KEY_MK_NON_UPGRADEABLE.equalsIgnoreCase(str16)) {
                            z12 = true;
                        }
                        if (NAME_KEY_WDW_AP_RENEWAL.equalsIgnoreCase(str16)) {
                            z13 = true;
                        }
                        if (NAME_KEY_HIDE_TICKET_USAGE.equalsIgnoreCase(str16)) {
                            z17 = true;
                        }
                        if (NAME_KEY_HIDE_UPGRADE_RENEWAL_CTA.equalsIgnoreCase(str16) && this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.DLR) {
                            z14 = true;
                        }
                        it2 = it3;
                    }
                } else {
                    z10 = false;
                    z6 = false;
                    z11 = false;
                    z12 = false;
                    z13 = false;
                    z14 = false;
                    z15 = false;
                    z16 = false;
                    z17 = false;
                }
                String value = (!productInstance.getAlternateIdentifiers().d() || ((AlternateIdentifiers) productInstance.getAlternateIdentifiers().c()).getAnalytics() == null) ? "" : ((Analytics) ((AlternateIdentifiers) productInstance.getAlternateIdentifiers().c()).getAnalytics().get(0)).getValue();
                List discountGroups = productInstance.getDiscountGroups();
                if (!productInstance.getPolicyIds().d() || map3 == null) {
                    str = str15;
                    str13 = value;
                    BuildTicketPolicyItems = arrayListI2;
                } else {
                    ArrayList arrayListI3 = n1.i();
                    for (String str17 : (List) productInstance.getPolicyIds().c()) {
                        String str18 = value;
                        Policy policy = map3.get(str17);
                        String str19 = str15;
                        if (policy != null && !listI.contains(policy.getId()) && !listI2.contains(policy.getSubgroup()) && !listI3.contains(policy.getGroup()) && (!str17.equals(ANNUAL_PASS_EXPIRATION_POLICY) || (entitlementData.getUseCount() == 0 && !z13))) {
                            arrayListI3.add(policy);
                        }
                        map3 = map2;
                        str15 = str19;
                        value = str18;
                    }
                    str = str15;
                    str13 = value;
                    BuildTicketPolicyItems = buildTicketPolicyItems(arrayListI3, this.ticketsAndPassesConfiguration.getThemePark(), true);
                }
                r2 = BuildTicketPolicyItems;
                list2 = discountGroups;
                str4 = productInstanceId;
                z4 = z10;
                str2 = str11;
                str3 = str12;
                z5 = z11;
                z2 = z12;
                z = z13;
                z3 = z14;
                z7 = z15;
                z8 = z16;
                z9 = z17;
                str5 = str13;
            } else {
                str = str15;
                str2 = "Annual Pass";
                str3 = "";
                r2 = arrayListI2;
                str4 = productInstanceId;
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                list2 = null;
                z5 = false;
                z6 = false;
                z7 = false;
                z8 = false;
                z9 = false;
                str5 = str3;
            }
        } else {
            str = str15;
            str2 = "";
            str3 = str2;
            str4 = str3;
            str5 = str4;
            r2 = arrayListI2;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            list2 = null;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
        }
        if (entitlementData.getAssignedGuest().d()) {
            AssignedGuest assignedGuest = (AssignedGuest) entitlementData.getAssignedGuest().c();
            Profile profile = this.profile;
            String str20 = (profile == null || profile.getName() == null) ? "" : (String) this.profile.getName().getFirstName().g("");
            Profile profile2 = this.profile;
            if (profile2 == null || profile2.getName() == null) {
                str10 = "";
                str6 = str10;
            } else {
                str10 = (String) this.profile.getName().getLastName().g("");
                str6 = "";
            }
            str8 = (String) assignedGuest.getFirstName().g(str20);
            str7 = (String) assignedGuest.getLastName().g(str10);
            str9 = (String) assignedGuest.getNickname().h();
        } else {
            str6 = "";
            str7 = str6;
            str8 = str7;
            str9 = str8;
        }
        String productTypeId = entitlementData.getProductTypeId() != null ? entitlementData.getProductTypeId() : str6;
        boolean zIsRenewable = entitlementData.isRenewable();
        boolean zIsSkipRenewal = entitlementData.isSkipRenewal();
        boolean zIsShared = entitlementData.isShared();
        String formattedDate = entitlementData.getValidEndDate().d() ? TicketsAndPassesDateUtils.getFormattedDate(this.time, (String) entitlementData.getValidEndDate().c()) : str6;
        String formattedDate2 = entitlementData.getValidStartDate().d() ? TicketsAndPassesDateUtils.getFormattedDate(this.time, (String) entitlementData.getValidStartDate().c()) : str6;
        if (this.currentlyLoggedUserSwid.equals(str14)) {
            Profile profile3 = this.profile;
            imageAvatar = (profile3 == null || profile3.getAvatar() == null) ? null : this.profile.getAvatar().getImageAvatar();
        } else {
            imageAvatar = null;
        }
        String renewedDate = entitlementData.getRenewedDate() != null ? entitlementData.getRenewedDate() : str6;
        boolean zEquals = entitlementData.getEntitlementDaysClassification().d() ? CERT_CLASSIFICATION.equals(entitlementData.getEntitlementDaysClassification().c()) : false;
        AnnualPassEntitlement.Builder passType = new AnnualPassEntitlement.Builder().setIsWDWAPRenewal(z).setDaysRemaining(integerDaysRemaining).setWaterParkDaysRemaining(integerDaysRemaining2).setOgaDaysRemaining(integerDaysRemaining3).setPolicyContent((List) r2).setRemainingUse(integerDaysRemaining4).setAssignedGuestXid(entitlementData.getAssignedGuestXid()).setValidStartDate(formattedDate2).setValidEndDate(formattedDate).setAgeGroup(str3).setFirstName(str8).setLastName(str7).setNickName(str9).setPassType(productTypeId);
        String str21 = str14;
        list.add(passType.setIsPrimaryGuest(this.currentlyLoggedUserSwid.equals(str21)).setIsApNonUpgradeable(z2).setIsCaregiverPass(z3).setAvatarImageUrl(imageAvatar).setIsRenewable(zIsRenewable).setReservationData(buildReservationData(entitlementData)).setNextPassData(buildNextPassData(entitlementData, map)).setRenewedDate(renewedDate).setIsSkipRenewal(zIsSkipRenewal).setEntitlementName(str2).setEntitlementAddOns(arrayListI).setGuestId(str21).setOwnerId(str).setEntitlementId(visualId).setSku(sku).setCategory(entitlementData.getCategory()).setIsTransferable(entitlementData.isTransferable()).setIsModifiable(entitlementData.isModifiable()).setIsShared(zIsShared).setStatus(entitlementData.getStatus().name()).setHideAddToDevice(z4).setGrayOutBarcode(z6).setHideValidDates(z5).setUseCount(entitlementData.getUseCount()).setAlternateIdentifierSku(str5).setProductInstanceId(str4).setProductTypeId(productTypeId).setDiscountGroups(list2).setIsCertificate(zEquals).setHideReassignTicket(z7).setReservationRequired(z8).setReservationNotRequired(entitlementData.reservationNotRequired()).setReservationPending(entitlementData.isReservationPending()).setEntitlementDaysClassification((String) entitlementData.getEntitlementDaysClassification().h()).setIsTicketUsageHidden(z9).setIsParkHopper(entitlementData.isParkHopper()).setParkReservations((List) entitlementData.getParkReservations().h()).setIsBundle(entitlementData.isBundle()).setComponents(list3).build());
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0322  */
    /* JADX WARN: Code duplicated, block: B:115:0x034b  */
    /* JADX WARN: Code duplicated, block: B:121:0x036a  */
    /* JADX WARN: Code duplicated, block: B:123:0x038c  */
    /* JADX WARN: Code duplicated, block: B:126:0x039c  */
    /* JADX WARN: Code duplicated, block: B:128:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:131:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:132:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:135:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:136:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:145:0x0415  */
    private void constructMainEntrancePassEntitlement(EntitlementData entitlementData, List<Entitlement> list, Map<String, ProductInstance> map, Map<String, Policy> map2) {
        List listAsList;
        List listAsList2;
        List listAsList3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String value;
        String str;
        String str2;
        String str3;
        List discountGroups;
        String str4;
        String str5;
        String str6;
        String str7;
        String productTypeId;
        String formattedDate;
        String formattedDate2;
        String imageAvatar;
        Profile profile;
        Profile profile2;
        String str8;
        Profile profile3;
        String str9;
        String str10;
        boolean z6;
        List<PolicyItem> listBuildTicketPolicyItems;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Map<String, ProductInstance> map3 = map;
        Map<String, Policy> map4 = map2;
        ArrayList arrayListI = n1.i();
        ArrayList arrayListI2 = n1.i();
        String config = this.couchbaseResourceManager.getConfig("policiesExcludeList");
        String config2 = this.couchbaseResourceManager.getConfig("subgroupExcludeList");
        String config3 = this.couchbaseResourceManager.getConfig("groupExcludeList");
        if (config.isEmpty()) {
            listAsList = n1.i();
        } else {
            listAsList = config.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config);
        }
        if (config2.isEmpty()) {
            listAsList2 = n1.i();
        } else {
            listAsList2 = config2.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config2.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config2);
        }
        if (config3.isEmpty()) {
            listAsList3 = n1.i();
        } else {
            listAsList3 = config3.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config3.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config3);
        }
        List list2 = entitlementData.getComponents().d() ? (List) ((List) entitlementData.getComponents().c()).stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.managers.f
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                Component component = (Component) obj;
                return EvasEntitlementManagerImpl.COMPONENT_CATEGORY_ID.equalsIgnoreCase(component.getCategory().d() ? ((Category) component.getCategory().c()).getId() : "");
            }
        }).collect(Collectors.toCollection(new com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.c())) : null;
        String visualId = entitlementData.getVisualId() != null ? entitlementData.getVisualId() : "";
        int integerDaysRemaining = DaysRemainingUtils.getIntegerDaysRemaining(entitlementData.getDaysRemaining());
        int integerDaysRemaining2 = DaysRemainingUtils.getIntegerDaysRemaining(entitlementData.getRemainingUse());
        String sku = entitlementData.getSku();
        String str11 = entitlementData.getPrimaryGuest().d() ? (String) entitlementData.getPrimaryGuest().c() : "";
        String str12 = entitlementData.getOwner().getProfileId().d() ? (String) entitlementData.getOwner().getProfileId().c() : "";
        List<PolicyItem> list3 = arrayListI2;
        if (entitlementData.getProductInstanceId() != null) {
            String productInstanceId = entitlementData.getProductInstanceId();
            ProductInstance productInstance = map3.get(productInstanceId);
            if (productInstance != null) {
                list2 = list2;
                String entitlementName = getEntitlementName(productInstance.getNames(), entitlementData.getCategory().getId());
                String ageGroup = productInstance.getAgeGroup().d() ? (String) productInstance.getAgeGroup().c() : getAgeGroup((List) productInstance.getOptions().c());
                if (entitlementData.getSupplements().d()) {
                    Iterator it = ((List) entitlementData.getSupplements().c()).iterator();
                    while (it.hasNext()) {
                        arrayListI.add(getEntitlementName(map3.get(((Supplement) it.next()).getProductInstanceId()).getNames(), entitlementData.getCategory().getId()));
                        map3 = map;
                        entitlementName = entitlementName;
                    }
                    str10 = entitlementName;
                    Collections.sort(arrayListI);
                } else {
                    str10 = entitlementName;
                }
                boolean zEquals = entitlementData.getEntitlementDaysClassification().d() ? CERT_CLASSIFICATION.equals(entitlementData.getEntitlementDaysClassification().c()) : false;
                if (!productInstance.getPolicyIds().d() || map4 == null) {
                    z6 = zEquals;
                    listBuildTicketPolicyItems = list3;
                } else {
                    ArrayList arrayListI3 = n1.i();
                    Iterator it2 = ((List) productInstance.getPolicyIds().c()).iterator();
                    while (it2.hasNext()) {
                        boolean z11 = zEquals;
                        Policy policy = map4.get((String) it2.next());
                        if (policy != null && !listAsList.contains(policy.getId()) && !listAsList2.contains(policy.getSubgroup()) && !listAsList3.contains(policy.getGroup())) {
                            arrayListI3.add(policy);
                        }
                        zEquals = z11;
                        map4 = map2;
                    }
                    z6 = zEquals;
                    listBuildTicketPolicyItems = buildTicketPolicyItems(arrayListI3, this.ticketsAndPassesConfiguration.getThemePark(), false);
                }
                if (productInstance.getFeatureIds().d()) {
                    Iterator it3 = ((List) productInstance.getFeatureIds().c()).iterator();
                    z7 = false;
                    z8 = false;
                    z9 = false;
                    z10 = false;
                    while (it3.hasNext()) {
                        Iterator it4 = it3;
                        String str13 = (String) it3.next();
                        boolean z12 = z7;
                        if (NAME_KEY_HIDE_ADD_TO_DEVICE.equalsIgnoreCase(str13)) {
                            z12 = true;
                        }
                        if (NAME_KEY_GRAY_OUT_BARCODE.equalsIgnoreCase(str13)) {
                            z8 = true;
                        }
                        if (NAME_KEY_HIDE_REASSIGN_TICKET.equalsIgnoreCase(str13)) {
                            z9 = true;
                        }
                        if (NAME_KEY_RESERVATION_REQUIRED.equalsIgnoreCase(str13)) {
                            z10 = true;
                        }
                        it3 = it4;
                        z7 = z12;
                    }
                } else {
                    z7 = false;
                    z8 = false;
                    z9 = false;
                    z10 = false;
                }
                value = (!productInstance.getAlternateIdentifiers().d() || ((AlternateIdentifiers) productInstance.getAlternateIdentifiers().c()).getAnalytics() == null) ? "" : ((Analytics) ((AlternateIdentifiers) productInstance.getAlternateIdentifiers().c()).getAnalytics().get(0)).getValue();
                z4 = z6;
                discountGroups = productInstance.getDiscountGroups();
                z3 = z9;
                z5 = z10;
                str = ageGroup;
                z = z7;
                list3 = listBuildTicketPolicyItems;
                z2 = z8;
                str3 = productInstanceId;
                str2 = str10;
            } else {
                str2 = "Main Entrance Pass";
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                value = "";
                str = value;
                str3 = productInstanceId;
            }
            if (entitlementData.getAssignedGuest().d()) {
                AssignedGuest assignedGuest = (AssignedGuest) entitlementData.getAssignedGuest().c();
                profile2 = this.profile;
                if (profile2 != null || profile2.getName() == null) {
                    str8 = "";
                } else {
                    str8 = (String) this.profile.getName().getFirstName().g("");
                }
                profile3 = this.profile;
                if (profile3 != null || profile3.getName() == null) {
                    str9 = "";
                    str4 = str9;
                } else {
                    str9 = (String) this.profile.getName().getLastName().g("");
                    str4 = "";
                }
                str6 = (String) assignedGuest.getFirstName().g(str8);
                str5 = (String) assignedGuest.getLastName().g(str9);
                str7 = (String) assignedGuest.getNickname().h();
            } else {
                str4 = "";
                str5 = str4;
                str6 = str5;
                str7 = str6;
            }
            if (entitlementData.getProductTypeId() != null) {
                productTypeId = entitlementData.getProductTypeId();
            } else {
                productTypeId = str4;
            }
            boolean z13 = z2;
            boolean zIsShared = entitlementData.isShared();
            if (entitlementData.getValidEndDate().d()) {
                formattedDate = TicketsAndPassesDateUtils.getFormattedDate(this.time, (String) entitlementData.getValidEndDate().c());
            } else {
                formattedDate = str4;
            }
            if (entitlementData.getValidStartDate().d()) {
                formattedDate2 = TicketsAndPassesDateUtils.getFormattedDate(this.time, (String) entitlementData.getValidStartDate().c());
            } else {
                formattedDate2 = str4;
            }
            if (this.currentlyLoggedUserSwid.equals(str11) || (profile = this.profile) == null || profile.getAvatar() == null) {
                imageAvatar = null;
            } else {
                imageAvatar = this.profile.getAvatar().getImageAvatar();
            }
            list.add(new MainEntrancePassEntitlement.Builder().setDaysRemaining(integerDaysRemaining).setRemainingUse(integerDaysRemaining2).setAssignedGuestXid(entitlementData.getAssignedGuestXid()).setValidStartDate(formattedDate2).setValidEndDate(formattedDate).setAgeGroup(str).setFirstName(str6).setLastName(str5).setNickName(str7).setIsPrimaryGuest(this.currentlyLoggedUserSwid.equals(str11)).setAvatarImageUrl(imageAvatar).setIsMainEntrancePass(entitlementData.isMainEntrancePass()).setMepDetails((MepDetails) entitlementData.getMepDetails().h()).setTicketPolicyItems(list3).setEntitlementName(str2).setEntitlementAddOns(arrayListI).setGuestId(str11).setOwnerId(str12).setEntitlementId(visualId).setSku(sku).setCategory(entitlementData.getCategory()).setIsTransferable(entitlementData.isTransferable()).setIsModifiable(entitlementData.isModifiable()).setIsShared(zIsShared).setStatus(entitlementData.getStatus().name()).setHideAddToDevice(z).setGrayOutBarcode(z13).setUseCount(entitlementData.getUseCount()).setAlternateIdentifierSku(value).setProductInstanceId(str3).setProductTypeId(productTypeId).setDiscountGroups(discountGroups).setHideReassignTicket(z3).setIsCertificate(z4).setReservationRequired(z5).setReservationNotRequired(entitlementData.reservationNotRequired()).setReservationPending(entitlementData.isReservationPending()).setEntitlementDaysClassification((String) entitlementData.getEntitlementDaysClassification().h()).setIsParkHopper(entitlementData.isParkHopper()).setParkReservations((List) entitlementData.getParkReservations().h()).setIsBundle(entitlementData.isBundle()).setComponents(list2).build());
        }
        z = false;
        z2 = false;
        z3 = false;
        z4 = false;
        z5 = false;
        value = "";
        str = value;
        str2 = str;
        str3 = str2;
        discountGroups = null;
        if (entitlementData.getAssignedGuest().d()) {
            AssignedGuest assignedGuest2 = (AssignedGuest) entitlementData.getAssignedGuest().c();
            profile2 = this.profile;
            if (profile2 != null) {
                str8 = "";
            } else {
                str8 = "";
            }
            profile3 = this.profile;
            if (profile3 != null) {
                str9 = "";
                str4 = str9;
            } else {
                str9 = "";
                str4 = str9;
            }
            str6 = (String) assignedGuest2.getFirstName().g(str8);
            str5 = (String) assignedGuest2.getLastName().g(str9);
            str7 = (String) assignedGuest2.getNickname().h();
        } else {
            str4 = "";
            str5 = str4;
            str6 = str5;
            str7 = str6;
        }
        if (entitlementData.getProductTypeId() != null) {
            productTypeId = entitlementData.getProductTypeId();
        } else {
            productTypeId = str4;
        }
        boolean z14 = z2;
        boolean zIsShared2 = entitlementData.isShared();
        if (entitlementData.getValidEndDate().d()) {
            formattedDate = TicketsAndPassesDateUtils.getFormattedDate(this.time, (String) entitlementData.getValidEndDate().c());
        } else {
            formattedDate = str4;
        }
        if (entitlementData.getValidStartDate().d()) {
            formattedDate2 = TicketsAndPassesDateUtils.getFormattedDate(this.time, (String) entitlementData.getValidStartDate().c());
        } else {
            formattedDate2 = str4;
        }
        if (this.currentlyLoggedUserSwid.equals(str11)) {
            imageAvatar = null;
        } else {
            imageAvatar = null;
        }
        list.add(new MainEntrancePassEntitlement.Builder().setDaysRemaining(integerDaysRemaining).setRemainingUse(integerDaysRemaining2).setAssignedGuestXid(entitlementData.getAssignedGuestXid()).setValidStartDate(formattedDate2).setValidEndDate(formattedDate).setAgeGroup(str).setFirstName(str6).setLastName(str5).setNickName(str7).setIsPrimaryGuest(this.currentlyLoggedUserSwid.equals(str11)).setAvatarImageUrl(imageAvatar).setIsMainEntrancePass(entitlementData.isMainEntrancePass()).setMepDetails((MepDetails) entitlementData.getMepDetails().h()).setTicketPolicyItems(list3).setEntitlementName(str2).setEntitlementAddOns(arrayListI).setGuestId(str11).setOwnerId(str12).setEntitlementId(visualId).setSku(sku).setCategory(entitlementData.getCategory()).setIsTransferable(entitlementData.isTransferable()).setIsModifiable(entitlementData.isModifiable()).setIsShared(zIsShared2).setStatus(entitlementData.getStatus().name()).setHideAddToDevice(z).setGrayOutBarcode(z14).setUseCount(entitlementData.getUseCount()).setAlternateIdentifierSku(value).setProductInstanceId(str3).setProductTypeId(productTypeId).setDiscountGroups(discountGroups).setHideReassignTicket(z3).setIsCertificate(z4).setReservationRequired(z5).setReservationNotRequired(entitlementData.reservationNotRequired()).setReservationPending(entitlementData.isReservationPending()).setEntitlementDaysClassification((String) entitlementData.getEntitlementDaysClassification().h()).setIsParkHopper(entitlementData.isParkHopper()).setParkReservations((List) entitlementData.getParkReservations().h()).setIsBundle(entitlementData.isBundle()).setComponents(list2).build());
    }

    private void constructTicketEntitlement(EntitlementData entitlementData, List<Entitlement> list, Map<String, ProductInstance> map, Map<String, Policy> map2, Map<String, Feature> map3) {
        List listAsList;
        List listAsList2;
        List listAsList3;
        String productTypeId;
        String str;
        String value;
        String str2;
        String formattedDate;
        String str3;
        String productInstanceId;
        List<PolicyItem> list2;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        List discountGroups;
        String str4;
        String str5;
        String str6;
        String str7;
        ArrayList arrayList;
        List<PolicyItem> list3;
        String str8;
        String strTrim;
        AssignedGuest assignedGuest;
        List<PolicyItem> listBuildTicketPolicyItems;
        List<PolicyItem> list4;
        Feature feature;
        PolicyItem policyItemBuildFeatureStickyDescriptionItem;
        Map<String, ProductInstance> map4 = map;
        Map<String, Policy> map5 = map2;
        ArrayList arrayListI = n1.i();
        ArrayList arrayListI2 = n1.i();
        ArrayList arrayListI3 = n1.i();
        String config = this.couchbaseResourceManager.getConfig("policiesExcludeList");
        String config2 = this.couchbaseResourceManager.getConfig("subgroupExcludeList");
        String config3 = this.couchbaseResourceManager.getConfig("groupExcludeList");
        if (config.isEmpty()) {
            listAsList = n1.i();
        } else {
            listAsList = config.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config);
        }
        if (config2.isEmpty()) {
            listAsList2 = n1.i();
        } else {
            listAsList2 = config2.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config2.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config2);
        }
        if (config3.isEmpty()) {
            listAsList3 = n1.i();
        } else {
            listAsList3 = config3.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config3.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config3);
        }
        List list5 = entitlementData.getComponents().d() ? (List) ((List) entitlementData.getComponents().c()).stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketsandpasses.ui.managers.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                Component component = (Component) obj;
                return EvasEntitlementManagerImpl.COMPONENT_CATEGORY_ID.equalsIgnoreCase(component.getCategory().d() ? ((Category) component.getCategory().c()).getId() : "");
            }
        }).collect(Collectors.toCollection(new com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.c())) : null;
        String formattedDate2 = "";
        String visualId = entitlementData.getVisualId() != null ? entitlementData.getVisualId() : "";
        String str9 = entitlementData.getPrimaryGuest().d() ? (String) entitlementData.getPrimaryGuest().c() : "";
        String str10 = entitlementData.getOwner().getProfileId().d() ? (String) entitlementData.getOwner().getProfileId().c() : "";
        String sku = entitlementData.getSku();
        int integerDaysRemaining = DaysRemainingUtils.getIntegerDaysRemaining(entitlementData.getDaysRemaining());
        List list6 = list5;
        int integerDaysRemaining2 = DaysRemainingUtils.getIntegerDaysRemaining(entitlementData.getWaterParkDaysRemaining());
        String str11 = visualId;
        int integerDaysRemaining3 = DaysRemainingUtils.getIntegerDaysRemaining(entitlementData.getOgaDaysRemaining());
        String str12 = str10;
        int integerDaysRemaining4 = DaysRemainingUtils.getIntegerDaysRemaining(entitlementData.getRemainingUse());
        String str13 = str9;
        if (entitlementData.getProductInstanceId() != null) {
            productInstanceId = entitlementData.getProductInstanceId();
            ProductInstance productInstance = map4.get(productInstanceId);
            productTypeId = entitlementData.getProductTypeId() != null ? entitlementData.getProductTypeId() : "";
            if (productInstance != null) {
                String entitlementName = productInstance.getNames() != null ? getEntitlementName(map4.get(productInstanceId).getNames(), entitlementData.getCategory().getId()) : "";
                String str14 = entitlementName;
                if (entitlementData.getSupplements().d()) {
                    Iterator it = ((List) entitlementData.getSupplements().c()).iterator();
                    while (it.hasNext()) {
                        arrayListI.add(getEntitlementName(map4.get(((Supplement) it.next()).getProductInstanceId()).getNames(), entitlementData.getCategory().getId()));
                        map4 = map;
                        entitlementName = entitlementName;
                    }
                    str2 = entitlementName;
                    Collections.sort(arrayListI);
                } else {
                    str2 = entitlementName;
                }
                String ageGroup = productInstance.getAgeGroup().d() ? (String) productInstance.getAgeGroup().c() : getAgeGroup((List) productInstance.getOptions().c());
                if (!productInstance.getPolicyIds().d() || map5 == null) {
                    str3 = ageGroup;
                    listBuildTicketPolicyItems = arrayListI2;
                } else {
                    ArrayList arrayListI4 = n1.i();
                    Iterator it2 = ((List) productInstance.getPolicyIds().c()).iterator();
                    while (it2.hasNext()) {
                        String str15 = ageGroup;
                        Policy policy = map5.get((String) it2.next());
                        if (policy != null && !listAsList.contains(policy.getId()) && !listAsList2.contains(policy.getSubgroup()) && !listAsList3.contains(policy.getGroup())) {
                            arrayListI4.add(policy);
                        }
                        ageGroup = str15;
                        map5 = map2;
                    }
                    str3 = ageGroup;
                    listBuildTicketPolicyItems = buildTicketPolicyItems(arrayListI4, this.ticketsAndPassesConfiguration.getThemePark(), false);
                }
                int numberOfdays = productInstance.getOptions().d() ? getNumberOfdays((List) productInstance.getOptions().c()) : 0;
                boolean zIsSpecialOffer = productInstance.isSpecialOffer();
                if (!productInstance.getOptions().d()) {
                    list4 = listBuildTicketPolicyItems;
                    z2 = false;
                    z3 = false;
                    break;
                }
                Iterator it3 = ((List) productInstance.getOptions().c()).iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        list4 = listBuildTicketPolicyItems;
                        z2 = false;
                        z3 = false;
                        break;
                    }
                    Option option = (Option) it3.next();
                    list4 = listBuildTicketPolicyItems;
                    if (ADD_ON_OPTION_TYPE.equals(option.getOptionType()) && option.getOptionValue() != null) {
                        Iterator it4 = option.getOptionValue().iterator();
                        z2 = false;
                        z3 = false;
                        while (it4.hasNext()) {
                            String str16 = (String) it4.next();
                            Iterator it5 = it4;
                            if (NAME_KEY_FLEX.equals(str16)) {
                                z2 = true;
                            } else if (str16.contains(NAME_KEY_PARK_HOPPER_PLUS)) {
                                z3 = true;
                            }
                            it4 = it5;
                        }
                        break;
                    }
                    listBuildTicketPolicyItems = list4;
                }
                if (productInstance.getFeatureIds().d()) {
                    Iterator it6 = ((List) productInstance.getFeatureIds().c()).iterator();
                    boolean z11 = false;
                    z6 = false;
                    z5 = false;
                    z7 = false;
                    z8 = false;
                    z9 = false;
                    z10 = false;
                    while (it6.hasNext()) {
                        Iterator it7 = it6;
                        String str17 = (String) it6.next();
                        int i2 = numberOfdays;
                        if (zIsSpecialOffer && NAME_KEY_VARIABLE_PRICE.equalsIgnoreCase(str17)) {
                            z11 = true;
                        }
                        if (NAME_KEY_HIDE_ADD_TO_DEVICE.equalsIgnoreCase(str17)) {
                            z6 = true;
                        }
                        if (NAME_KEY_GRAY_OUT_BARCODE.equalsIgnoreCase(str17)) {
                            z5 = true;
                        }
                        if (NAME_KEY_HIDE_VALID_DATES.equalsIgnoreCase(str17)) {
                            z8 = true;
                        }
                        if (NAME_KEY_HIDE_REASSIGN_TICKET.equalsIgnoreCase(str17)) {
                            z9 = true;
                        }
                        if (NAME_KEY_RESERVATION_REQUIRED.equalsIgnoreCase(str17)) {
                            z10 = true;
                        }
                        if (NAME_KEY_HIDE_TICKET_USAGE.equalsIgnoreCase(str17)) {
                            z7 = true;
                        }
                        boolean z12 = zIsSpecialOffer;
                        if (this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.DLR && map3 != null && (feature = map3.get(str17)) != null && FEATURE_SUBTYPE_STICKY_DESCRIPTION.equalsIgnoreCase(feature.getSubType()) && (policyItemBuildFeatureStickyDescriptionItem = buildFeatureStickyDescriptionItem(feature)) != null) {
                            arrayListI3.add(policyItemBuildFeatureStickyDescriptionItem);
                        }
                        numberOfdays = i2;
                        it6 = it7;
                        zIsSpecialOffer = z12;
                    }
                    i = numberOfdays;
                    z4 = z11;
                } else {
                    i = numberOfdays;
                    z4 = false;
                    z6 = false;
                    z5 = false;
                    z7 = false;
                    z8 = false;
                    z9 = false;
                    z10 = false;
                }
                z = zIsSpecialOffer;
                value = (!productInstance.getAlternateIdentifiers().d() || ((AlternateIdentifiers) productInstance.getAlternateIdentifiers().c()).getAnalytics() == null) ? "" : ((Analytics) ((AlternateIdentifiers) productInstance.getAlternateIdentifiers().c()).getAnalytics().get(0)).getValue();
                discountGroups = productInstance.getDiscountGroups();
                formattedDate = productInstance.getValidityEndDateTime().d() ? TicketsAndPassesDateUtils.getFormattedDate(this.time, (String) productInstance.getValidityEndDateTime().c()) : "";
                str = str14;
                list2 = list4;
            } else {
                sku = sku;
                value = "";
                formattedDate = value;
                str3 = formattedDate;
                list2 = arrayListI2;
                productTypeId = productTypeId;
                productInstanceId = productInstanceId;
                i = 0;
                z = false;
                z2 = false;
                z3 = false;
                z5 = false;
                z6 = false;
                z7 = false;
                z8 = false;
                z9 = false;
                z10 = false;
                discountGroups = null;
                str = "Park Ticket";
                str2 = str;
                z4 = false;
            }
        } else {
            sku = sku;
            productTypeId = "";
            str = productTypeId;
            value = str;
            str2 = value;
            formattedDate = str2;
            str3 = formattedDate;
            productInstanceId = str3;
            list2 = arrayListI2;
            i = 0;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
            discountGroups = null;
        }
        Profile profile = this.profile;
        boolean z13 = (profile == null || profile.getName() == null) ? false : true;
        String str18 = z13 ? (String) this.profile.getName().getFirstName().g("") : "";
        String str19 = z13 ? (String) this.profile.getName().getLastName().g("") : "";
        if (!entitlementData.getAssignedGuest().d() || (assignedGuest = (AssignedGuest) entitlementData.getAssignedGuest().h()) == null) {
            String str20 = str19;
            str4 = str18;
            str5 = str20;
            str6 = "";
        } else {
            str4 = (String) assignedGuest.getFirstName().g("");
            str5 = (String) assignedGuest.getLastName().g("");
            str6 = (String) assignedGuest.getNickname().h();
        }
        if (y.b(str4) || y.b(str5)) {
            str7 = str;
            arrayList = arrayListI3;
            list3 = list2;
            str8 = str5;
            strTrim = !y.b(str6) ? str6 : "";
        } else {
            str7 = str;
            arrayList = arrayListI3;
            list3 = list2;
            str8 = str5;
            strTrim = l.k(" ").g(str4, str8, new Object[0]).trim();
        }
        if (entitlementData.getValidEndDate().d()) {
            formattedDate2 = TicketsAndPassesDateUtils.getFormattedDate(this.time, (String) entitlementData.getValidEndDate().c());
        }
        list.add(new TicketEntitlement.Builder().setCalendarId(productTypeId).setDaysRemaining(integerDaysRemaining).setWaterParkDaysRemaining(integerDaysRemaining2).setOgaDaysRemaining(integerDaysRemaining3).setRemainingUse(integerDaysRemaining4).setNumberOfdays(i).setAssignedGuestXid(entitlementData.getAssignedGuestXid()).setOwnerName(strTrim).setFirstName(str4).setLastName(str8).setNickName(str6).setIsUpgradable(entitlementData.isUpgradable()).setIsFlex(z2).setIsParkHopperPlus(z3).setIsSpecialOffer(z).setIsTicketUpgradeable(entitlementData.isTicketUpgradeable()).setIsVariablePrice(z4).setIsMainEntrancePass(entitlementData.isMainEntrancePass()).setParkAccessInformation((List) entitlementData.getParkAccessInformation().h()).setUpgradeStatus((EntitlementData.UpgradeStatus) entitlementData.getUpgradeStatus().g(EntitlementData.UpgradeStatus.INELIGIBLE)).setPolicyContent("").setTicketPolicyItems(list3).setFeatureStickyDescriptions(arrayList).setPolicyTitle(str7).setAgeGroup(str3).setValidStartDate(entitlementData.getValidStartDate().d() ? TicketsAndPassesDateUtils.getFormattedDate(this.time, (String) entitlementData.getValidStartDate().c()) : formattedDate2).setProductValidityEndDateTime(formattedDate).setFuseWindowEndDate(entitlementData.getFuseWindowEndDate().d() ? TicketsAndPassesDateUtils.getFormattedDate(this.time, (String) entitlementData.getFuseWindowEndDate().c()) : formattedDate2).setValidEndDate(formattedDate2).setParkId((String) entitlementData.getParkId().h()).setSku(sku).setGuestId(str13).setOwnerId(str12).setCategory(entitlementData.getCategory()).setEntitlementName(str2).setEntitlementAddOns(arrayListI).setEntitlementId(str11).setIsTransferable(entitlementData.isTransferable()).setIsModifiable(entitlementData.isModifiable()).setIsShared(entitlementData.isShared()).setStatus(entitlementData.getStatus().name()).setHideAddToDevice(z6).setGrayOutBarcode(z5).setHideValidDates(z8).setUseCount(entitlementData.getUseCount()).setAlternateIdentifierSku(value).setProductInstanceId(productInstanceId).setProductTypeId(productTypeId).setDiscountGroups(discountGroups).setIsCertificate(entitlementData.getEntitlementDaysClassification().d() ? CERT_CLASSIFICATION.equals(entitlementData.getEntitlementDaysClassification().c()) : false).setHideReassignTicket(z9).setReservationRequired(z10).setReservationNotRequired(entitlementData.reservationNotRequired()).setReservationPending(entitlementData.isReservationPending()).setEntitlementDaysClassification((String) entitlementData.getEntitlementDaysClassification().h()).setIsTicketUsageHidden(z7).setIsParkHopper(entitlementData.isParkHopper()).setParkReservations((List) entitlementData.getParkReservations().h()).setIsBundle(entitlementData.isBundle()).setComponents(list6).build());
    }

    private String getAgeGroup(List<Option> list) {
        String str;
        Iterator<Option> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = "";
                break;
            }
            Option next = it.next();
            if (next.getOptionType() != null && next.getOptionType().equalsIgnoreCase(AGE_GROUP_OPTION_TYPE)) {
                str = (String) next.getOptionValue().get(0);
                break;
            }
        }
        str.getClass();
        switch (str) {
            case "allAges":
                return this.couchbaseResourceManager.getEntitlementCarouselString("ageGroupAllAges");
            case "adult":
                return this.couchbaseResourceManager.getEntitlementCarouselString("ageGroupAdult");
            case "child":
                return this.couchbaseResourceManager.getEntitlementCarouselString("ageGroupChild");
            default:
                return "";
        }
    }

    private static String getDescriptionText(Map<String, Description> map, String str) {
        if (map.containsKey(str)) {
            return map.get(str).getText();
        }
        return null;
    }

    private String getEntitlementCategoryId(EntitlementData entitlementData) {
        return (entitlementData.getCategory() == null || entitlementData.getCategory().getId() == null) ? "" : entitlementData.getCategory().getId();
    }

    private String getEntitlementName(Map<String, Name> map, String str) {
        str.getClass();
        if (str.equals("CastAdmissions") || str.equals("AnnualPass")) {
            return TicketsAndPassesStringUtils.getTicketName(map.containsKey("wdproMobileName") ? map.get("wdproMobileName") : map.get(NAME_KEY_STANDARD_NAME));
        }
        if (!map.containsKey("wdproMobileName")) {
            return TicketsAndPassesStringUtils.getTicketName(map.get(NAME_KEY_STANDARD_NAME));
        }
        return l.k(" ").l().g(TicketsAndPassesStringUtils.getTicketName(map.get(TICKET_KEY_WDPRO_MOBILE_CAPTION)), TicketsAndPassesStringUtils.getTicketName(map.get("wdproMobileName")), new Object[0]).trim();
    }

    private int getNumberOfdays(List<Option> list) {
        for (Option option : list) {
            if (option.getOptionType() != null && option.getOptionType().equalsIgnoreCase(NUM_DAYS_OPTION_TYPE)) {
                return Integer.parseInt((String) option.getOptionValue().get(0));
            }
        }
        return 0;
    }

    private String getPolicyRen(List<Policy> list) {
        String str;
        StringBuilder sb = new StringBuilder();
        for (Policy policy : list) {
            if (policy.getDescriptions() != null) {
                for (Map.Entry entry : policy.getDescriptions().entrySet()) {
                    if (entry.getValue() != null && ((Description) entry.getValue()).getUsageType().d()) {
                        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$model$UsageType[((UsageType) ((Description) entry.getValue()).getUsageType().c()).ordinal()];
                        String text = "";
                        if (i == 1) {
                            text = ((Description) entry.getValue()).getText();
                            str = "";
                        } else if (i != 2) {
                            str = "";
                        } else {
                            str = "<br><br>" + ((Description) entry.getValue()).getText();
                        }
                        sb.append(text);
                        sb.append(str);
                    }
                }
            }
        }
        return sb.toString();
    }

    private List<PolicyItem> getStandardizedPolicy(List<Policy> list, DisneyThemePark disneyThemePark) {
        ArrayList arrayListI = n1.i();
        DisneyThemePark disneyThemePark2 = DisneyThemePark.WDW;
        String str = disneyThemePark == disneyThemePark2 ? TICKET_KEY_WDPRO_MOBILE_HEADER : TICKET_KEY_DLR_MOBILE_HEADER;
        String str2 = disneyThemePark == disneyThemePark2 ? TICKET_KEY_WDPRO_MOBILE_DESCRIPTION : TICKET_KEY_DLR_MOBILE_DESCRIPTION;
        String str3 = disneyThemePark == disneyThemePark2 ? TICKET_KEY_WDPRO_MOBILE_LINK_TEXT : TICKET_KEY_DLR_MOBILE_LINK_TEXT;
        String str4 = disneyThemePark == disneyThemePark2 ? TICKET_KEY_WDPRO_MOBILE_LINK : TICKET_KEY_DLR_MOBILE_LINK;
        Iterator<Policy> it = list.iterator();
        while (it.hasNext()) {
            Map descriptions = it.next().getDescriptions();
            if (descriptions != null) {
                String descriptionText = getDescriptionText(descriptions, str);
                String descriptionText2 = getDescriptionText(descriptions, str2);
                String descriptionText3 = getDescriptionText(descriptions, str3);
                String descriptionText4 = getDescriptionText(descriptions, str4);
                if (descriptionText != null || descriptionText2 != null) {
                    arrayListI.add(new PolicyItem(descriptionText, descriptionText2, descriptionText3, descriptionText4));
                }
            }
        }
        return arrayListI;
    }

    private boolean getWhollyExpiredTicket(EntitlementData entitlementData) {
        return (this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.DLR) && this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTEP3", String.class), false) && (entitlementData.getUseCount() == 0) && THEME_PARK.equalsIgnoreCase(entitlementData.getCategory().getId()) && "expired".equalsIgnoreCase(entitlementData.getStatus().name());
    }

    public NextPassData buildNextPassData(EntitlementData entitlementData, Map<String, ProductInstance> map) {
        if (!entitlementData.getNextPass().d()) {
            return null;
        }
        NextAnnualPass nextAnnualPass = (NextAnnualPass) entitlementData.getNextPass().c();
        NextPassData nextPassData = new NextPassData();
        ProductInstance productInstance = map.get(nextAnnualPass.getProductInstanceId());
        if (productInstance != null) {
            nextPassData.setEntitlementName(getEntitlementName(productInstance.getNames(), entitlementData.getCategory().getId()));
        } else {
            nextPassData.setEntitlementName("Annual Pass");
        }
        nextPassData.setProductInstanceId(nextAnnualPass.getProductInstanceId());
        nextPassData.setProductTypeId(nextAnnualPass.getProductTypeId());
        if (nextAnnualPass.getValidEndDate().d()) {
            nextPassData.setValidEndDate((String) nextAnnualPass.getValidEndDate().c(), TicketsAndPassesDateUtils.getFormattedDisplayRenewedDate((String) nextAnnualPass.getValidEndDate().c(), this.time));
        }
        if (nextAnnualPass.getValidStartDate().d()) {
            nextPassData.setValidStartDate((String) nextAnnualPass.getValidStartDate().c(), TicketsAndPassesDateUtils.getFormattedDisplayRenewedDate((String) nextAnnualPass.getValidStartDate().c(), this.time));
        }
        return nextPassData;
    }

    public ReservationData buildReservationData(EntitlementData entitlementData) {
        ArrayList arrayListI = n1.i();
        ReservationData reservationData = new ReservationData();
        reservationData.setReservationAllowed(entitlementData.getReservationAllowed());
        reservationData.setReservationDataPresent(entitlementData.getReservationData().d());
        if (entitlementData.getReservationData().d()) {
            reservationData.setEligible(((com.disney.wdpro.ticketsandpasses.service.model.evas.ReservationData) entitlementData.getReservationData().c()).isEligible());
            reservationData.setMaxAllowed(((com.disney.wdpro.ticketsandpasses.service.model.evas.ReservationData) entitlementData.getReservationData().c()).getMaxAllowed());
            reservationData.setNonEligibleReason(NonEligibleReason.fromString(((com.disney.wdpro.ticketsandpasses.service.model.evas.ReservationData) entitlementData.getReservationData().c()).getNonEligibleReason()));
            if (((com.disney.wdpro.ticketsandpasses.service.model.evas.ReservationData) entitlementData.getReservationData().c()).getReservations().d()) {
                arrayListI.addAll((Collection) ((com.disney.wdpro.ticketsandpasses.service.model.evas.ReservationData) entitlementData.getReservationData().c()).getReservations().c());
            }
            reservationData.setReservationItems(buildReservationItems(arrayListI));
            return reservationData;
        }
        if (entitlementData.getNextPass().d() && ((NextAnnualPass) entitlementData.getNextPass().c()).getReservationAllowed()) {
            NextAnnualPass nextAnnualPass = (NextAnnualPass) entitlementData.getNextPass().c();
            reservationData.setReservationAllowed(nextAnnualPass.getReservationAllowed());
            reservationData.setReservationDataPresent(nextAnnualPass.getReservationData().d());
            if (nextAnnualPass.getReservationData().d()) {
                reservationData.setEligible(((com.disney.wdpro.ticketsandpasses.service.model.evas.ReservationData) nextAnnualPass.getReservationData().c()).isEligible());
                reservationData.setMaxAllowed(((com.disney.wdpro.ticketsandpasses.service.model.evas.ReservationData) nextAnnualPass.getReservationData().c()).getMaxAllowed());
                reservationData.setNonEligibleReason(NonEligibleReason.fromString(((com.disney.wdpro.ticketsandpasses.service.model.evas.ReservationData) nextAnnualPass.getReservationData().c()).getNonEligibleReason()));
                if (((com.disney.wdpro.ticketsandpasses.service.model.evas.ReservationData) nextAnnualPass.getReservationData().c()).getReservations().d()) {
                    arrayListI.addAll((Collection) ((com.disney.wdpro.ticketsandpasses.service.model.evas.ReservationData) nextAnnualPass.getReservationData().c()).getReservations().c());
                }
                reservationData.setReservationItems(buildReservationItems(arrayListI));
            }
        }
        return reservationData;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.BaseEntitlementsManager
    public EntitlementsDataEvent getDataEvent(BaseEntitlementsManager.FetchResults fetchResults) {
        EntitlementsDataEvent.Builder builder;
        boolean z;
        List listAsList;
        List listAsList2;
        List listAsList3;
        List listAsList4;
        String str;
        if (fetchResults.isEmptyAccount) {
            return new EntitlementsDataEvent.Builder().setIsEmptyAccount(true).setEntitlements(n1.i()).build();
        }
        if (fetchResults.isContentComplete && fetchResults.listOfEntitlementsResponse == null) {
            return new EntitlementsDataEvent.Builder().setError(new Throwable("No fetches successful")).build();
        }
        try {
            this.profile = this.profileManager.getProfile();
        } catch (Exception e) {
            e.getMessage();
        }
        ArrayList arrayListI = n1.i();
        ListOfEntitlementsResponse listOfEntitlementsResponse = fetchResults.listOfEntitlementsResponse;
        EntitlementsDataEvent.Builder builder2 = new EntitlementsDataEvent.Builder();
        if (listOfEntitlementsResponse != null) {
            List entitlements = listOfEntitlementsResponse.getEntitlements();
            Map<String, ProductInstance> productInstances = listOfEntitlementsResponse.getProductInstances();
            Map<String, Policy> policies = listOfEntitlementsResponse.getPolicies();
            Map<String, List<String>> blockoutDates = listOfEntitlementsResponse.getBlockoutDates();
            Map<String, String> blockoutEndDates = listOfEntitlementsResponse.getBlockoutEndDates();
            Map<String, Feature> features = listOfEntitlementsResponse.getFeatures();
            String config = this.couchbaseResourceManager.getConfig("filterStatus");
            String config2 = this.couchbaseResourceManager.getConfig("filterCategories");
            String config3 = this.couchbaseResourceManager.getConfig("filterProductTypes");
            String config4 = this.couchbaseResourceManager.getConfig("filterSKU");
            if (config.isEmpty()) {
                listAsList = n1.i();
            } else {
                listAsList = config.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config);
            }
            if (config2.isEmpty()) {
                listAsList2 = n1.i();
            } else {
                listAsList2 = config2.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config2.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config2);
            }
            if (config3.isEmpty()) {
                listAsList3 = n1.i();
            } else {
                listAsList3 = config3.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config3.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config3);
            }
            if (config4.isEmpty()) {
                listAsList4 = n1.i();
            } else {
                listAsList4 = config4.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config4.split(VirtualQueueConstants.COMMA)) : Arrays.asList(config4);
            }
            if (entitlements != null) {
                Iterator it = entitlements.iterator();
                while (it.hasNext()) {
                    EntitlementData entitlementData = (EntitlementData) it.next();
                    String entitlementCategoryId = getEntitlementCategoryId(entitlementData);
                    EntitlementsDataEvent.Builder builder3 = builder2;
                    String productTypeId = entitlementData.getProductTypeId();
                    Iterator it2 = it;
                    String sku = entitlementData.getSku();
                    if (getWhollyExpiredTicket(entitlementData)) {
                        constructTicketEntitlement(entitlementData, arrayListI, productInstances, policies, features);
                    } else {
                        Map<String, Feature> map = features;
                        if (listAsList.contains(entitlementData.getStatus().name()) || listAsList2.contains(entitlementCategoryId) || listAsList3.contains(productTypeId) || listAsList4.contains(sku) || (entitlementData.isRenewable() && !y.b(entitlementData.getRenewedDate()) && TicketsAndPassesDateUtils.isEntitlementExpired(TicketsAndPassesDateUtils.getFormattedDate(this.time, (String) entitlementData.getValidEndDate().h()), this.time))) {
                            features = map;
                        } else {
                            entitlementCategoryId.getClass();
                            if (entitlementCategoryId.equals("CastAdmissions")) {
                                features = map;
                                constructMainEntrancePassEntitlement(entitlementData, arrayListI, productInstances, policies);
                            } else if (entitlementCategoryId.equals("AnnualPass")) {
                                features = map;
                                constructAnnualPassEntitlement(entitlementData, arrayListI, productInstances, policies);
                            } else if (entitlementData.isMainEntrancePass()) {
                                constructMainEntrancePassEntitlement(entitlementData, arrayListI, productInstances, policies);
                                features = map;
                            } else {
                                features = map;
                                constructTicketEntitlement(entitlementData, arrayListI, productInstances, policies, features);
                            }
                        }
                    }
                    builder2 = builder3;
                    it = it2;
                }
            }
            EntitlementsDataEvent.Builder builder4 = builder2;
            this.calendarDataManager.calculateBlockoutDateRanges(blockoutDates, blockoutEndDates);
            this.calendarDataManager.setStaticCalendarLinks(features);
            Profile profile = this.profile;
            String str2 = "";
            if (profile == null || profile.getName() == null) {
                str = "";
            } else {
                str2 = (String) this.profile.getName().getFirstName().g("");
                str = (String) this.profile.getName().getLastName().g("");
            }
            String strTrim = l.k(" ").g(str2, str, new Object[0]).trim();
            z = false;
            builder = builder4;
            Collections.sort(arrayListI, new TicketsAndPassesComparator(this.time, this.authenticationManager.getUserSwid(), strTrim, this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.WDW, isTep3Enabled(), arrayListI));
        } else {
            builder = builder2;
            z = false;
        }
        CalendarData calendarDataInstance = this.calendarDataManager.getCalendarDataInstance();
        builder.setEntitlements(arrayListI).setListOfEntitlementsResponse(fetchResults.listOfEntitlementsResponse).setIsContentComplete(fetchResults.isContentComplete).setCalendarData(calendarDataInstance).setContainsCalendars(calendarDataInstance != null ? true : z);
        return builder.build();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.BaseEntitlementsManager
    public List<Runnable> getRunnables(String str, p pVar, BaseEntitlementsManager.FetchResults fetchResults, DisneyThemePark disneyThemePark) {
        ArrayList arrayListI = n1.i();
        BaseEntitlementsManager.EntitlementListFetchTask entitlementListFetchTask = new BaseEntitlementsManager.EntitlementListFetchTask(fetchResults, str, disneyThemePark, pVar, this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForMEPTnP", String.class), false));
        fetchResults.downloadRequestsCount++;
        arrayListI.add(entitlementListFetchTask);
        if (this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.WDW) {
            BaseEntitlementsManager.AllAvatarsFetchTask allAvatarsFetchTask = new BaseEntitlementsManager.AllAvatarsFetchTask(fetchResults);
            fetchResults.downloadRequestsCount++;
            arrayListI.add(allAvatarsFetchTask);
        }
        this.currentlyLoggedUserSwid = str;
        return arrayListI;
    }
}
