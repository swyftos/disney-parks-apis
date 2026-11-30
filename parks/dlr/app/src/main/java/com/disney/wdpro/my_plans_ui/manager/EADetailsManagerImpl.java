package com.disney.wdpro.my_plans_ui.manager;

import android.content.Context;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facilityui.fragments.detail.b;
import com.disney.wdpro.facilityui.fragments.detail.s;
import com.disney.wdpro.friendsservices.business.AvatarApiClientImpl;
import com.disney.wdpro.itinerary_cache.couchbase.ExpeditedAccessDescription;
import com.disney.wdpro.itinerary_cache.couchbase.ExpeditedAccessDetails;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCachePlanParams;
import com.disney.wdpro.itinerary_cache.model.contract.LineEntitlementDetailContract;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.my_plans_ui.util.MyPlansDateUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 72\u00020\u0001:\u00017BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJU\u0010$\u001a\u0004\u0018\u00010\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010%J)\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/manager/EADetailsManagerImpl;", "Lcom/disney/wdpro/my_plans_ui/manager/EADetailsManager;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "cacheApiClient", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClientImpl;", "avatarApiClientImpl", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;Lcom/disney/wdpro/friendsservices/business/AvatarApiClientImpl;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/commons/utils/a;)V", "", "avatarId", "getAvatarImage", "(Ljava/lang/String;)Ljava/lang/String;", "string", "", "", "replacements", "getThemedString", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "deeplink", EADetailsManagerImpl.PLAN_ID, "facilityId", "planGuests", "planDate", EADetailsManagerImpl.TYPE, EADetailsManagerImpl.ORDER_ID, EADetailsManagerImpl.ORDER_ITEM_ID, "getModifyDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "useMock", "includeTicketNumberInPartyName", "Lcom/disney/wdpro/facilityui/fragments/detail/b;", "retrieveExpeditedAccessDetails", "(Ljava/lang/String;ZZ)Lcom/disney/wdpro/facilityui/fragments/detail/b;", "Landroid/content/Context;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClientImpl;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEADetailsManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EADetailsManagerImpl.kt\ncom/disney/wdpro/my_plans_ui/manager/EADetailsManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,273:1\n1869#2,2:274\n1563#2:277\n1634#2,3:278\n1#3:276\n216#4,2:281\n*S KotlinDebug\n*F\n+ 1 EADetailsManagerImpl.kt\ncom/disney/wdpro/my_plans_ui/manager/EADetailsManagerImpl\n*L\n78#1:274,2\n159#1:277\n159#1:278,3\n240#1:281,2\n*E\n"})
public final class EADetailsManagerImpl implements EADetailsManager {

    @NotNull
    public static final String CLOSING_TOKEN = "]";

    @NotNull
    public static final String DISPLAY_DATE = "displayDate";

    @NotNull
    public static final String EMPTY_NAME_PLACEHOLDER = "";

    @NotNull
    public static final String ENTITLEMENT_ID = "entitlementId";

    @NotNull
    public static final String FACILITY_ID = "facilityId";

    @NotNull
    public static final String FLEX_POLICY_TYPE = "FLEX";

    @NotNull
    public static final String GLL_TYPE = "flex";

    @NotNull
    public static final String GUEST_IDS = "guestIds";

    @NotNull
    public static final String ILL_TYPE = "individual";

    @NotNull
    public static final String INDIVIDUAL_POLICY_TYPE = "INDIVIDUAL";

    @NotNull
    public static final String NAME_SPACER = " ";

    @NotNull
    public static final String ONBOARDED_GUEST_IDS = "onboardedGuestIds";

    @NotNull
    public static final String OPENING_TOKEN = "[";

    @NotNull
    public static final String ORDER_ID = "orderId";

    @NotNull
    public static final String ORDER_ITEM_ID = "orderItemId";

    @NotNull
    public static final String PASS_TYPE = "annual-pass";

    @NotNull
    public static final String PLAN_ID = "planId";

    @NotNull
    public static final String SPECIAL_EVENT_TYPE = "special";

    @NotNull
    public static final String TICKET_TYPE = "ticket";

    @NotNull
    public static final String TIME_APPENDER = " - ";

    @NotNull
    public static final String TYPE = "type";

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final AvatarApiClientImpl avatarApiClientImpl;

    @NotNull
    private final ItineraryCacheApiClient cacheApiClient;

    @NotNull
    private final Context context;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final x time;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineEntitlementKind.values().length];
            try {
                iArr[LineEntitlementKind.FLEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public EADetailsManagerImpl(@NotNull Context context, @NotNull ItineraryCacheApiClient itineraryCacheApiClient, @NotNull AvatarApiClientImpl avatarApiClientImpl, @NotNull DestinationCode destinationCode, @NotNull MyPlansRepository myPlansRepository, @NotNull x xVar, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "cacheApiClient");
        Intrinsics.checkNotNullParameter(avatarApiClientImpl, "avatarApiClientImpl");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.context = context;
        this.cacheApiClient = itineraryCacheApiClient;
        this.avatarApiClientImpl = avatarApiClientImpl;
        this.destinationCode = destinationCode;
        this.myPlansRepository = myPlansRepository;
        this.time = xVar;
        this.appVersionUtils = aVar;
    }

    private final String getAvatarImage(String avatarId) {
        Avatar avatarRetrieveAvatarByIdSync = this.avatarApiClientImpl.retrieveAvatarByIdSync(avatarId);
        String imageAvatar = avatarRetrieveAvatarByIdSync != null ? avatarRetrieveAvatarByIdSync.getImageAvatar() : null;
        if (imageAvatar != null) {
            return imageAvatar;
        }
        this.avatarApiClientImpl.loadAvatars();
        Avatar avatarRetrieveAvatarByIdSync2 = this.avatarApiClientImpl.retrieveAvatarByIdSync(avatarId);
        if (avatarRetrieveAvatarByIdSync2 != null) {
            return avatarRetrieveAvatarByIdSync2.getImageAvatar();
        }
        return null;
    }

    private final String getModifyDeeplink(String deeplink, String planId, String facilityId, String planGuests, String planDate, String type, String orderId, String orderItemId) {
        if ((deeplink != null && StringsKt.contains$default(deeplink, ENTITLEMENT_ID, false, 2, (Object) null)) || (deeplink != null && StringsKt.contains$default(deeplink, PLAN_ID, false, 2, (Object) null))) {
            return getThemedString(deeplink, MapsKt.mapOf(new Pair[]{TuplesKt.to(PLAN_ID, planId), TuplesKt.to(ENTITLEMENT_ID, planId), TuplesKt.to("facilityId", facilityId == null ? "" : facilityId), TuplesKt.to(ORDER_ID, orderId), TuplesKt.to(ORDER_ITEM_ID, orderItemId), TuplesKt.to(GUEST_IDS, planGuests), TuplesKt.to(DISPLAY_DATE, planDate), TuplesKt.to(TYPE, type), TuplesKt.to(ONBOARDED_GUEST_IDS, "")}));
        }
        if (deeplink == null) {
            return null;
        }
        return deeplink + planId;
    }

    private final String getThemedString(String string, Map<String, ? extends Object> replacements) {
        Iterator<Map.Entry<String, ? extends Object>> it = replacements.entrySet().iterator();
        while (true) {
            String str = string;
            if (!it.hasNext()) {
                return str;
            }
            Map.Entry<String, ? extends Object> next = it.next();
            if (str != null) {
                string = StringsKt.replace$default(str, OPENING_TOKEN + ((Object) next.getKey()) + CLOSING_TOKEN, next.getValue().toString(), false, 4, (Object) null);
            } else {
                string = null;
            }
        }
    }

    @NotNull
    public final a getAppVersionUtils() {
        return this.appVersionUtils;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:75:0x016f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0185  */
    /* JADX WARN: Code duplicated, block: B:89:0x019b  */
    @Override // com.disney.wdpro.my_plans_ui.manager.EADetailsManager
    @Nullable
    public b retrieveExpeditedAccessDetails(@NotNull String planId, boolean useMock, boolean includeTicketNumberInPartyName) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Map lightningLaneBottomCTADeeplink;
        String str12;
        Map lightningLaneBottomCTADeeplink2;
        String modifyDeeplink;
        String modifyCTAAnalytics;
        String modifyCTAAccessibility;
        String modifyCTATitle;
        String modifyCTAIcon;
        ArrayList arrayList;
        String orderId;
        String itemId;
        Guest guest;
        Guest guest2;
        String cancelCTATitle;
        String cancelCTAIcon;
        String str13;
        String cancelCTAAnalytics;
        String cancelCTAAccessibility;
        com.disney.wdpro.facilityui.fragments.detail.a aVar;
        String str14;
        String ticketIcon;
        String firstName;
        String str15;
        String firstName2;
        String firstName3;
        String lastName;
        String lastName2;
        String lastName3;
        String strGuestXidLast4;
        Intrinsics.checkNotNullParameter(planId, PLAN_ID);
        i.c(planId, "Plan id cannot be null");
        LineEntitlementDetailContract lineEntitlementDetailContractRetrieveLineEntitlementDetailContract = this.cacheApiClient.retrieveLineEntitlementDetailContract(new ItineraryCachePlanParams.Builder(planId).withServiceCallSource(ItineraryServiceCallSource.FINDER).withMockEnabled(useMock).build());
        ExpeditedAccessDetails eADetailsConfig = this.myPlansRepository.getEADetailsConfig();
        if (eADetailsConfig == null || lineEntitlementDetailContractRetrieveLineEntitlementDetailContract == null) {
            return null;
        }
        List guests = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getGuests();
        Integer numValueOf = guests != null ? Integer.valueOf(guests.size()) : null;
        if (numValueOf == null || numValueOf.intValue() > 0) {
            ExpeditedAccessDescription partyTitle = eADetailsConfig.getPartyTitle();
            str = (partyTitle != null ? partyTitle.getTitle() : null) + " (" + numValueOf + ")";
        } else {
            str = "";
        }
        ArrayList arrayList2 = new ArrayList();
        List<Guest> guests2 = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getGuests();
        if (guests2 != null) {
            for (Guest guest3 : guests2) {
                String avatarId = guest3.getAvatarId();
                if (avatarId == null || avatarId.length() == 0) {
                    if (this.destinationCode == DestinationCode.DLR) {
                        String guestType = guest3.getGuestType();
                        if (guestType == null) {
                            ticketIcon = eADetailsConfig.getTicketIcon();
                        } else {
                            int iHashCode = guestType.hashCode();
                            if (iHashCode != -2008465223) {
                                if (iHashCode != -873960692) {
                                    if (iHashCode == 1472063295 && guestType.equals(PASS_TYPE)) {
                                        ticketIcon = eADetailsConfig.getPassIcon();
                                    } else {
                                        ticketIcon = eADetailsConfig.getTicketIcon();
                                    }
                                } else if (guestType.equals(TICKET_TYPE)) {
                                    ticketIcon = eADetailsConfig.getTicketIcon();
                                } else {
                                    ticketIcon = eADetailsConfig.getTicketIcon();
                                }
                            } else if (guestType.equals(SPECIAL_EVENT_TYPE)) {
                                ticketIcon = eADetailsConfig.getSpecialEventIcon();
                            } else {
                                ticketIcon = eADetailsConfig.getTicketIcon();
                            }
                        }
                    } else {
                        str14 = null;
                    }
                    firstName = guest3.getFirstName();
                    if (firstName != null || firstName.length() == 0 || (lastName3 = guest3.getLastName()) == null || lastName3.length() == 0) {
                        str15 = "";
                    } else {
                        str15 = (!includeTicketNumberInPartyName || (strGuestXidLast4 = guest3.guestXidLast4()) == null || strGuestXidLast4.length() == 0) ? guest3.getFirstName() + NAME_SPACER + guest3.getLastName() : guest3.getFirstName() + NAME_SPACER + guest3.getLastName() + NAME_SPACER + guest3.guestXidLast4();
                    }
                    firstName2 = guest3.getFirstName();
                    if (firstName2 != null || firstName2.length() == 0) {
                        firstName3 = "";
                    } else {
                        firstName3 = guest3.getFirstName();
                    }
                    lastName = guest3.getLastName();
                    if (lastName != null || lastName.length() == 0) {
                        lastName2 = "";
                    } else {
                        lastName2 = guest3.getLastName();
                    }
                    Intrinsics.checkNotNull(firstName3);
                    Intrinsics.checkNotNull(lastName2);
                    arrayList2.add(new s(firstName3, lastName2, str15, str14, (String) null, 16, (DefaultConstructorMarker) null));
                } else {
                    String avatarId2 = guest3.getAvatarId();
                    Intrinsics.checkNotNullExpressionValue(avatarId2, "getAvatarId(...)");
                    ticketIcon = getAvatarImage(avatarId2);
                }
                str14 = ticketIcon;
                firstName = guest3.getFirstName();
                if (firstName != null) {
                    str15 = "";
                } else {
                    str15 = "";
                }
                firstName2 = guest3.getFirstName();
                if (firstName2 != null) {
                    firstName3 = "";
                } else {
                    firstName3 = "";
                }
                lastName = guest3.getLastName();
                if (lastName != null) {
                    lastName2 = "";
                } else {
                    lastName2 = "";
                }
                Intrinsics.checkNotNull(firstName3);
                Intrinsics.checkNotNull(lastName2);
                arrayList2.add(new s(firstName3, lastName2, str15, str14, (String) null, 16, (DefaultConstructorMarker) null));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Date startDateTime = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getStartDateTime();
        if (startDateTime != null) {
            String eECDetailScreenDateHeader = MyPlansDateUtils.getEECDetailScreenDateHeader(this.context, this.myPlansRepository, startDateTime, this.time);
            if (eECDetailScreenDateHeader == null) {
                aVar = null;
            } else {
                ExpeditedAccessDescription firstDescription = eADetailsConfig.getFirstDescription();
                aVar = new com.disney.wdpro.facilityui.fragments.detail.a(firstDescription != null ? firstDescription.getTitle() : null, eECDetailScreenDateHeader, (String) null, 4, (DefaultConstructorMarker) null);
            }
            if (aVar != null) {
                arrayList3.add(aVar);
            }
        }
        StringBuilder sb = new StringBuilder();
        Date startDateTime2 = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getStartDateTime();
        if (startDateTime2 != null) {
            sb.append(this.time.C().format(startDateTime2));
        }
        Date endDateTime = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getEndDateTime();
        if (endDateTime != null) {
            sb.append(TIME_APPENDER);
            sb.append(this.time.C().format(endDateTime));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() > 0) {
            ExpeditedAccessDescription secondDescription = eADetailsConfig.getSecondDescription();
            arrayList3.add(new com.disney.wdpro.facilityui.fragments.detail.a(secondDescription != null ? secondDescription.getTitle() : null, sb.toString(), (String) null, 4, (DefaultConstructorMarker) null));
        }
        Boolean cancellable = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getCancellable();
        if (cancellable != null) {
            if (cancellable.booleanValue()) {
                cancelCTATitle = eADetailsConfig.getCancelCTATitle();
                cancelCTAIcon = eADetailsConfig.getCancelCTAIcon();
                String cancelCTADeeplink = eADetailsConfig.getCancelCTADeeplink();
                str13 = cancelCTADeeplink != null ? cancelCTADeeplink + planId : null;
                cancelCTAAnalytics = eADetailsConfig.getCancelCTAAnalytics();
                cancelCTAAccessibility = eADetailsConfig.getCancelCTAAccessibility();
            } else {
                cancelCTATitle = null;
                cancelCTAIcon = null;
                str13 = null;
                cancelCTAAnalytics = null;
                cancelCTAAccessibility = null;
            }
            str2 = cancelCTATitle;
            str3 = cancelCTAIcon;
            str4 = str13;
            str5 = cancelCTAAnalytics;
            str6 = cancelCTAAccessibility;
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
        }
        Boolean modifiable = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getModifiable();
        if (modifiable != null) {
            boolean zBooleanValue = modifiable.booleanValue();
            boolean zB = this.appVersionUtils.b(eADetailsConfig.getModifyPlanMinAppVersion(), false);
            if (zBooleanValue && zB) {
                String facilityId = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getFacilityId();
                List guests3 = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getGuests();
                if (guests3 != null) {
                    List list = guests3;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Guest) it.next()).getGuestId());
                    }
                } else {
                    arrayList = null;
                }
                String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(ListExtensionsKt.joinWithCommas(arrayList), "{", "", false, 4, (Object) null), "}", "", false, 4, (Object) null);
                String displayStartDate = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getDisplayStartDate();
                if (displayStartDate == null) {
                    displayStartDate = "";
                }
                LineEntitlementKind kind = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getKind();
                String str16 = (kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) == 1 ? GLL_TYPE : ILL_TYPE;
                List guests4 = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getGuests();
                if (guests4 == null || (guest2 = (Guest) CollectionsKt.firstOrNull(guests4)) == null || (orderId = guest2.getOrderId()) == null) {
                    orderId = "";
                }
                List guests5 = lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getGuests();
                if (guests5 == null || (guest = (Guest) CollectionsKt.firstOrNull(guests5)) == null || (itemId = guest.getItemId()) == null) {
                    itemId = "";
                }
                String modifyCTAGatewayDeeplink = eADetailsConfig.getModifyCTAGatewayDeeplink();
                String modifyCTADeeplink = modifyCTAGatewayDeeplink == null || modifyCTAGatewayDeeplink.length() == 0 ? eADetailsConfig.getModifyCTADeeplink() : eADetailsConfig.getModifyCTAGatewayDeeplink();
                modifyCTATitle = eADetailsConfig.getModifyCTATitle();
                modifyCTAIcon = eADetailsConfig.getModifyCTAIcon();
                modifyDeeplink = getModifyDeeplink(modifyCTADeeplink, planId, facilityId, strReplace$default, displayStartDate, str16, orderId, itemId);
                modifyCTAAnalytics = eADetailsConfig.getModifyCTAAnalytics();
                modifyCTAAccessibility = eADetailsConfig.getModifyCTAAccessibility();
            } else {
                modifyDeeplink = null;
                modifyCTAAnalytics = null;
                modifyCTAAccessibility = null;
                modifyCTATitle = null;
                modifyCTAIcon = null;
            }
            str9 = modifyDeeplink;
            str10 = modifyCTAAnalytics;
            str11 = modifyCTAAccessibility;
            str7 = modifyCTATitle;
            str8 = modifyCTAIcon;
        } else {
            str7 = null;
            str8 = null;
            str9 = null;
            str10 = null;
            str11 = null;
        }
        String redeemCTADeeplink = eADetailsConfig.getRedeemCTADeeplink();
        return new b(eADetailsConfig.getHeader(), eADetailsConfig.getHeaderIcon(), arrayList3, str, arrayList2, eADetailsConfig.getBottomCTAIcon(), eADetailsConfig.getBottomCTATitle(), (ItineraryType.findType(lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.getType()) != ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE ? (lightningLaneBottomCTADeeplink = eADetailsConfig.getLightningLaneBottomCTADeeplink()) == null || (str12 = (String) lightningLaneBottomCTADeeplink.get(FLEX_POLICY_TYPE)) == null : (lightningLaneBottomCTADeeplink2 = eADetailsConfig.getLightningLaneBottomCTADeeplink()) == null || (str12 = (String) lightningLaneBottomCTADeeplink2.get(INDIVIDUAL_POLICY_TYPE)) == null) ? "" : str12, eADetailsConfig.getBottomCTAAccessibility(), eADetailsConfig.getBottomCTAAnalytics(), str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, Boolean.valueOf(lineEntitlementDetailContractRetrieveLineEntitlementDetailContract.isRedeemable()), eADetailsConfig.getRedeemCTATitle(), redeemCTADeeplink != null ? redeemCTADeeplink + planId : null, eADetailsConfig.getRedeemCTAAccessibility(), eADetailsConfig.getRedeemCTAAnalytics());
    }
}
