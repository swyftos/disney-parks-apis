package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManager;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.v6;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.line_entitlement.FDSItem;
import com.disney.wdpro.service.utils.ItineraryItemUtils;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 32\u00020\u0001:\u0001\u0017BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b-\u0010.R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010/R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u00100\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/q0;", "", "Lcom/disney/wdpro/commons/x;", "time", "Landroid/content/Context;", "context", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/facilityui/manager/i;", "facetCategoryConfig", "Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManager;", "diningReservationManager", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "<init>", "(Lcom/disney/wdpro/commons/x;Landroid/content/Context;Lyn/l;Lcom/disney/wdpro/facilityui/manager/i;Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManager;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/park/util/o;Lcom/disney/wdpro/commons/utils/l;)V", "Lcom/disney/wdpro/my_plans_ui/model/UIItineraryItem;", "uiItineraryItem", "Lcom/disney/wdpro/park/dashboard/sources/g0;", "a", "(Lcom/disney/wdpro/my_plans_ui/model/UIItineraryItem;)Lcom/disney/wdpro/park/dashboard/sources/g0;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "itineraryItem", "b", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)Lcom/disney/wdpro/park/dashboard/sources/g0;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lyn/l;", "getFacilityRepository", "()Lyn/l;", "Lcom/disney/wdpro/facilityui/manager/i;", "getFacetCategoryConfig", "()Lcom/disney/wdpro/facilityui/manager/i;", "Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManager;", "getDiningReservationManager", "()Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManager;", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/park/util/o;", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class q0 {

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private final Context context;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final DiningReservationManager diningReservationManager;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.i facetCategoryConfig;

    @NotNull
    private final yn.l facilityRepository;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils;

    @NotNull
    private final com.disney.wdpro.commons.x time;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FastPassSubtype.values().length];
            try {
                iArr[FastPassSubtype.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FastPassSubtype.NON_STANDARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FastPassSubtype.DAS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ItineraryType.values().length];
            try {
                iArr2[ItineraryType.NON_BOOKABLE_ITINERARY_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ItineraryType.FASTPASS_ITINERARY_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ItineraryType.FDS_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ItineraryType.DINING_ITINERARY_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public q0(@NotNull com.disney.wdpro.commons.x xVar, @NotNull Context context, @NotNull yn.l lVar, @NotNull com.disney.wdpro.facilityui.manager.i iVar, @NotNull DiningReservationManager diningReservationManager, @NotNull DestinationCode destinationCode, @NotNull com.disney.wdpro.dash.couchbase.o oVar, @NotNull com.disney.wdpro.commons.utils.l lVar2) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(iVar, "facetCategoryConfig");
        Intrinsics.checkNotNullParameter(diningReservationManager, "diningReservationManager");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(oVar, "parkLibLocalizationUtils");
        Intrinsics.checkNotNullParameter(lVar2, "glueTextUtil");
        this.time = xVar;
        this.context = context;
        this.facilityRepository = lVar;
        this.facetCategoryConfig = iVar;
        this.diningReservationManager = diningReservationManager;
        this.destinationCode = destinationCode;
        this.parkLibLocalizationUtils = oVar;
        this.glueTextUtil = lVar2;
    }

    private static final boolean A(q0 q0Var, Date date) {
        if (date == null) {
            return false;
        }
        Object objClone = q0Var.time.i().clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Date time = ((Calendar) objClone).getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return y(q0Var, time, date);
    }

    private static final boolean B(q0 q0Var, Date date) {
        Object objClone = q0Var.time.i().clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        calendar.add(6, 1);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return y(q0Var, time, date);
    }

    private static final boolean C(Date date, Date date2) {
        if (date != null && date2 != null) {
            if (D(date, date2) < TimeUnit.DAYS.toMillis(1L)) {
                return true;
            }
        }
        return false;
    }

    private static final long D(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(date.getTime());
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(date2.getTime());
        calendar2.set(14, 0);
        return calendar2.getTimeInMillis() - calendar.getTimeInMillis();
    }

    private static final String E(q0 q0Var, Date date) {
        String strA = q0Var.time.A(date);
        Intrinsics.checkNotNullExpressionValue(strA, "getShortDate(...)");
        return strA;
    }

    private static final String F(q0 q0Var, Date date) {
        return E(q0Var, date) + ", " + G(q0Var, date);
    }

    private static final String G(q0 q0Var, Date date) {
        if (date == null) {
            return "";
        }
        String str = q0Var.time.C().format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static final String H(q0 q0Var, Date date, Date date2) {
        return E(q0Var, date) + " - " + E(q0Var, date2);
    }

    private static final String I(q0 q0Var, Date date, Date date2) {
        return G(q0Var, date) + " - " + G(q0Var, date2);
    }

    private static final String c(q0 q0Var, Date date) {
        if (date == null) {
            return "";
        }
        Date time = q0Var.time.i().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        if (y(q0Var, time, date)) {
            return "";
        }
        if (B(q0Var, date)) {
            return q0Var.parkLibLocalizationUtils.b(a7.cb_dashboardConfig_nextPlanDateTomorrow, q0Var.time.n().format(date));
        }
        String str = q0Var.time.o().format(date);
        Intrinsics.checkNotNull(str);
        return str;
    }

    private static final String d(q0 q0Var, Date date, Date date2) {
        Date time = q0Var.time.i().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        if (y(q0Var, time, date)) {
            return e(q0Var, date, date2);
        }
        String strB = B(q0Var, date) ? q0Var.parkLibLocalizationUtils.b(a7.cb_dashboardConfig_nextPlanDateTomorrow, q0Var.time.n().format(date)) : q0Var.time.o().format(date);
        return e(q0Var, date, date2) + "\n" + strB;
    }

    private static final String e(q0 q0Var, Date date, Date date2) {
        return date2 != null ? q0Var.parkLibLocalizationUtils.b(a7.cb_dashboardConfig_nextPlanShowtimeStartAndEndDate, G(q0Var, date), G(q0Var, date2)) : q0Var.parkLibLocalizationUtils.b(a7.cb_dashboardConfig_nextPlanShowtimeStartDate, G(q0Var, date));
    }

    static /* synthetic */ String f(q0 q0Var, Date date, Date date2, int i, Object obj) {
        if ((i & 4) != 0) {
            date2 = null;
        }
        return d(q0Var, date, date2);
    }

    private static final Date g(Date date, String str) {
        Integer numValueOf = Integer.valueOf((String) StringsKt.split$default(str, new String[]{":"}, false, 0, 6, (Object) null).get(0));
        Integer numValueOf2 = Integer.valueOf((String) StringsKt.split$default(str, new String[]{":"}, false, 0, 6, (Object) null).get(1));
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Intrinsics.checkNotNull(numValueOf);
        calendar.set(11, numValueOf.intValue());
        Intrinsics.checkNotNull(numValueOf2);
        calendar.set(12, numValueOf2.intValue());
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    private static final String h(q0 q0Var, String str, String str2) {
        String name;
        Facility facilityFindWithId = q0Var.facilityRepository.findWithId(str);
        return (facilityFindWithId == null || (name = facilityFindWithId.getName()) == null) ? str2 : name;
    }

    private static final String i(q0 q0Var, Date date, Date date2) {
        if (date == null && date2 == null) {
            return "";
        }
        if ((date == null || date2 != null) && !x(date, date2)) {
            return G(q0Var, date) + " - " + G(q0Var, date2);
        }
        return G(q0Var, date);
    }

    private static final String j(q0 q0Var, String str, String str2) {
        if (str.length() == 0 || str2.length() == 0) {
            return "";
        }
        return com.disney.wdpro.commons.x.g(str, q0Var.time.y(), q0Var.time.B()) + " - " + com.disney.wdpro.commons.x.g(str2, q0Var.time.y(), q0Var.time.B());
    }

    private static final boolean k(Date date, Date date2) {
        if (date != null && date2 != null) {
            if (D(date, date2) == TimeUnit.DAYS.toMillis(1L)) {
                return true;
            }
        }
        return false;
    }

    private static final void l(q0 q0Var, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Ref.BooleanRef booleanRef, String str, String str2, Date date, Date date2, String str3) {
        objectRef.element = str3 + "\n" + s(q0Var, str, str2);
        objectRef2.element = date2 != null ? I(q0Var, date, date2) : G(q0Var, date);
        objectRef3.element = c(q0Var, date);
        booleanRef.element = true;
    }

    static /* synthetic */ void m(q0 q0Var, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.BooleanRef booleanRef, String str, String str2, Date date, Date date2, String str3, int i, Object obj) {
        l(q0Var, objectRef, objectRef2, objectRef3, booleanRef, str, str2, date, (i & 256) != 0 ? null : date2, (i & 512) != 0 ? q0Var.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_nextPlanDas) : str3);
    }

    private static final void n(Ref.ObjectRef<String> objectRef, q0 q0Var, Ref.ObjectRef<String> objectRef2, boolean z, boolean z2, String str, String str2) {
        if (!z) {
            objectRef.element = s(q0Var, str, str2);
            return;
        }
        objectRef.element = q0Var.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_nextPlanMultipleExperiences);
        if (z2) {
            objectRef2.element = q0Var.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_nextPlanMultipleThemeParks);
        }
    }

    private static final String o(q0 q0Var, ItineraryItem itineraryItem, boolean z) {
        boolean z2 = itineraryItem instanceof FastPassItem;
        if ((!z2 && !(itineraryItem instanceof FDSItem)) || DestinationCode.DLR != q0Var.destinationCode) {
            if (!(itineraryItem instanceof DiningItem)) {
                return null;
            }
            DiningReservationManager diningReservationManager = q0Var.diningReservationManager;
            String confirmationNumber = ((DiningItem) itineraryItem).getConfirmationNumber();
            Intrinsics.checkNotNullExpressionValue(confirmationNumber, "getConfirmationNumber(...)");
            return diningReservationManager.getCheckInCtaLink(confirmationNumber);
        }
        if (z) {
            return com.disney.wdpro.commons.deeplink.w.REDEMPTION.getLink() + "?id=" + ((ItineraryFacilityItem) itineraryItem).getId();
        }
        if (!z2) {
            return null;
        }
        FastPassItem fastPassItem = (FastPassItem) itineraryItem;
        FastPassSubtype subType = fastPassItem.getSubType();
        int i = subType == null ? -1 : b.$EnumSwitchMapping$0[subType.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                return null;
            }
            String id = fastPassItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            return t(id);
        }
        String link = com.disney.wdpro.commons.deeplink.w.PARK_PASS_DETAIL.getLink();
        String id2 = fastPassItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        return link + "?entitlementIds=" + p(id2);
    }

    private static final String p(String str) {
        return !com.google.common.base.y.b(str) ? (String) new Regex(ExperienceConstants.CONTENT_SEPARATOR).split(str, 0).get(0) : "";
    }

    private static final ImageDefinition q(boolean z, Pair<Integer, ImageDefinition> pair) {
        if (z) {
            return null;
        }
        return (ImageDefinition) pair.getSecond();
    }

    private static final String r(q0 q0Var, Context context, boolean z, boolean z2) {
        if (z2) {
            return z ? q0Var.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_dlrDasRedeem) : q0Var.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_redeemFastpass);
        }
        return null;
    }

    private static final String s(q0 q0Var, String str, String str2) {
        return str == null ? h(q0Var, str2, "") : str;
    }

    private static final String t(String str) {
        return com.disney.wdpro.commons.deeplink.w.NON_STANDARD_DETAIL.getLink() + "?entitlementIds=" + str;
    }

    private static final String u(q0 q0Var, ItineraryItem itineraryItem) {
        ItineraryType itineraryTypeFindType = ItineraryType.findType(itineraryItem.getType());
        int i = itineraryTypeFindType == null ? -1 : b.$EnumSwitchMapping$1[itineraryTypeFindType.ordinal()];
        if (i == 1) {
            return "finder/nbe?id=" + itineraryItem.getId();
        }
        if (i != 2) {
            if (i == 3) {
                String id = itineraryItem.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                return t(id);
            }
            if (i != 4) {
                return i != 5 ? o(q0Var, itineraryItem, false) : com.disney.wdpro.commons.deeplink.q.MY_PLANS.getLink();
            }
            return "dining/itinerary?id=" + itineraryItem.getId();
        }
        FastPassItem fastPassItem = itineraryItem instanceof FastPassItem ? (FastPassItem) itineraryItem : null;
        if (fastPassItem == null) {
            return null;
        }
        if (w(itineraryItem)) {
            String link = com.disney.wdpro.commons.deeplink.w.PARK_PASS_DETAIL.getLink();
            String id2 = ((FastPassItem) itineraryItem).getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            return link + "?entitlementIds=" + p(id2);
        }
        FastPassSubtype subType = fastPassItem.getSubType();
        int i2 = subType != null ? b.$EnumSwitchMapping$0[subType.ordinal()] : -1;
        if (i2 != 2 && i2 != 3) {
            return null;
        }
        return com.disney.wdpro.commons.deeplink.w.NON_STANDARD_DETAIL.getLink() + "?entitlementIds=" + fastPassItem.getId();
    }

    private static final boolean v(ItineraryItem itineraryItem) {
        if (itineraryItem instanceof FDSItem) {
            return true;
        }
        if (!(itineraryItem instanceof FastPassItem)) {
            return false;
        }
        FastPassItem fastPassItem = (FastPassItem) itineraryItem;
        return FastPassSubtype.NON_STANDARD == fastPassItem.getSubType() || FastPassSubtype.DAS == fastPassItem.getSubType();
    }

    private static final boolean w(ItineraryItem itineraryItem) {
        String reservationType;
        return (!(itineraryItem instanceof FastPassItem) || (reservationType = ((FastPassItem) itineraryItem).getReservationType()) == null || reservationType.length() == 0) ? false : true;
    }

    private static final boolean x(Date date, Date date2) {
        if (date != null && date2 != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(date.getTime());
            calendar.set(14, 0);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(date2.getTime());
            calendar2.set(14, 0);
            if (calendar2.getTimeInMillis() == calendar.getTimeInMillis()) {
                return true;
            }
        }
        return false;
    }

    private static final boolean y(q0 q0Var, Date date, Date date2) {
        return q0Var.time.K(date, date2);
    }

    private static final boolean z(Date date, Date date2) {
        if (date != null && date2 != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(date.getTime());
            calendar.set(14, 0);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(date2.getTime());
            calendar2.set(14, 0);
            if (calendar.get(11) == calendar2.get(11) && calendar.get(12) == calendar2.get(12)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final NextPlanSourceModel a(@NotNull UIItineraryItem uiItineraryItem) {
        Intrinsics.checkNotNullParameter(uiItineraryItem, "uiItineraryItem");
        ItineraryItem itineraryItem = uiItineraryItem.getItineraryItem();
        Intrinsics.checkNotNullExpressionValue(itineraryItem, "getItineraryItem(...)");
        return b(itineraryItem);
    }

    /* JADX WARN: Code duplicated, block: B:84:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:86:0x0303  */
    /* JADX WARN: Code duplicated, block: B:88:0x030c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0345  */
    /* JADX WARN: Code duplicated, block: B:92:0x035e  */
    /* JADX WARN: Code duplicated, block: B:96:0x036c  */
    /* JADX WARN: Code duplicated, block: B:97:0x036f  */
    /* JADX WARN: Code duplicated, block: B:9:0x004b  */
    @NotNull
    public final NextPlanSourceModel b(@NotNull ItineraryItem itineraryItem) {
        String str;
        String str2;
        String str3;
        Ref.ObjectRef objectRef;
        Ref.BooleanRef booleanRef;
        String facilityId;
        String strI;
        Facility facilityFindWithId;
        Pair pair;
        String str4;
        Ref.ObjectRef objectRef2;
        Ref.BooleanRef booleanRef2;
        String str5;
        String str6;
        String strE;
        String strJ;
        String strE2;
        q0 q0Var = this;
        Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = "";
        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        objectRef4.element = "";
        Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
        objectRef5.element = "";
        Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        String strO = o(q0Var, itineraryItem, true);
        boolean zIsRedeemable = false;
        if (itineraryItem instanceof FastPassItem) {
            FastPassItem fastPassItem = (FastPassItem) itineraryItem;
            if ((FastPassSubtype.NON_STANDARD == fastPassItem.getSubType() || FastPassSubtype.DAS == fastPassItem.getSubType()) && !w(itineraryItem)) {
                if (DestinationCode.WDW != q0Var.destinationCode) {
                    objectRef2 = objectRef4;
                    str = "getFacilityId(...)";
                    str2 = "";
                    str3 = strO;
                    booleanRef2 = booleanRef3;
                    str5 = "getStartDateTime(...)";
                    str6 = "getEndDateTime(...)";
                } else if (FastPassSubtype.DAS == fastPassItem.getSubType()) {
                    String facilityName = fastPassItem.getFacilityName();
                    String facilityId2 = fastPassItem.getFacilityId();
                    Intrinsics.checkNotNullExpressionValue(facilityId2, "getFacilityId(...)");
                    Date startDateTime = fastPassItem.getStartDateTime();
                    Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
                    str2 = "";
                    str6 = "getEndDateTime(...)";
                    str = "getFacilityId(...)";
                    str3 = strO;
                    str5 = "getStartDateTime(...)";
                    m(q0Var, objectRef3, objectRef4, objectRef5, booleanRef3, facilityName, facilityId2, startDateTime, null, null, 768, null);
                    objectRef2 = objectRef4;
                    booleanRef2 = booleanRef3;
                    q0Var = this;
                } else {
                    objectRef2 = objectRef4;
                    str = "getFacilityId(...)";
                    str2 = "";
                    str3 = strO;
                    booleanRef2 = booleanRef3;
                    str5 = "getStartDateTime(...)";
                    str6 = "getEndDateTime(...)";
                    boolean zHasMultipleExperiences = fastPassItem.hasMultipleExperiences();
                    boolean zHasMultipleParks = fastPassItem.hasMultipleParks();
                    String facilityName2 = fastPassItem.getFacilityName();
                    String facilityId3 = fastPassItem.getFacilityId();
                    Intrinsics.checkNotNullExpressionValue(facilityId3, str);
                    n(objectRef3, this, objectRef5, zHasMultipleExperiences, zHasMultipleParks, facilityName2, facilityId3);
                    q0Var = this;
                    if (fastPassItem.getStartDateTime() == null || fastPassItem.getEndDateTime() != null) {
                        objectRef3 = objectRef3;
                        objectRef5 = objectRef5;
                        objectRef3 = objectRef3;
                        objectRef5 = objectRef5;
                        if (fastPassItem.getStartDateTime() != null && fastPassItem.getEndDateTime() != null) {
                            if (k(fastPassItem.getStartDateTime(), fastPassItem.getEndDateTime())) {
                                Date startDateTime2 = fastPassItem.getStartDateTime();
                                Intrinsics.checkNotNullExpressionValue(startDateTime2, str5);
                                strJ = E(q0Var, startDateTime2);
                            } else if (C(fastPassItem.getStartDateTime(), fastPassItem.getEndDateTime())) {
                                Date startDateTime3 = fastPassItem.getStartDateTime();
                                Intrinsics.checkNotNullExpressionValue(startDateTime3, str5);
                                Date endDateTime = fastPassItem.getEndDateTime();
                                Intrinsics.checkNotNullExpressionValue(endDateTime, str6);
                                strJ = I(q0Var, startDateTime3, endDateTime);
                            } else if (x(fastPassItem.getStartDateTime(), fastPassItem.getEndDateTime())) {
                                Date startDateTime4 = fastPassItem.getStartDateTime();
                                Intrinsics.checkNotNullExpressionValue(startDateTime4, str5);
                                Date endDateTime2 = fastPassItem.getEndDateTime();
                                Intrinsics.checkNotNullExpressionValue(endDateTime2, str6);
                                strJ = H(q0Var, startDateTime4, endDateTime2);
                            } else {
                                String displayStartDate = fastPassItem.getDisplayStartDate();
                                Intrinsics.checkNotNullExpressionValue(displayStartDate, "getDisplayStartDate(...)");
                                String displayEndDate = fastPassItem.getDisplayEndDate();
                                Intrinsics.checkNotNullExpressionValue(displayEndDate, "getDisplayEndDate(...)");
                                strJ = j(q0Var, displayStartDate, displayEndDate);
                            }
                            objectRef2.element = strJ;
                            if (!fastPassItem.hasMultipleExperiences() && C(fastPassItem.getStartDateTime(), fastPassItem.getEndDateTime())) {
                                objectRef5.element = c(q0Var, fastPassItem.getStartDateTime());
                            }
                        }
                    } else {
                        if (A(q0Var, fastPassItem.getStartDateTime())) {
                            objectRef3 = objectRef3;
                            objectRef5 = objectRef5;
                            strE2 = G(q0Var, fastPassItem.getStartDateTime());
                        } else {
                            objectRef3 = objectRef3;
                            objectRef5 = objectRef5;
                            Date startDateTime5 = fastPassItem.getStartDateTime();
                            Intrinsics.checkNotNullExpressionValue(startDateTime5, str5);
                            strE2 = E(q0Var, startDateTime5);
                        }
                        objectRef2.element = strE2;
                    }
                }
                if (DestinationCode.DLR == q0Var.destinationCode) {
                    zIsRedeemable = fastPassItem.isRedeemable();
                    if (!zIsRedeemable) {
                        str3 = null;
                    }
                    if (FastPassSubtype.DAS == fastPassItem.getSubType()) {
                        String facilityName3 = fastPassItem.getFacilityName();
                        String facilityId4 = fastPassItem.getFacilityId();
                        Intrinsics.checkNotNullExpressionValue(facilityId4, str);
                        Ref.ObjectRef objectRef6 = objectRef2;
                        Date startDateTime6 = fastPassItem.getStartDateTime();
                        Intrinsics.checkNotNullExpressionValue(startDateTime6, str5);
                        Ref.BooleanRef booleanRef4 = booleanRef2;
                        m(q0Var, objectRef3, objectRef6, objectRef5, booleanRef4, facilityName3, facilityId4, startDateTime6, null, null, 768, null);
                        objectRef2 = objectRef6;
                        booleanRef2 = booleanRef4;
                        q0Var = this;
                    } else {
                        Ref.ObjectRef objectRef7 = objectRef5;
                        boolean zHasMultipleExperiences2 = fastPassItem.hasMultipleExperiences();
                        boolean zHasMultipleParks2 = fastPassItem.hasMultipleParks();
                        String facilityName4 = fastPassItem.getFacilityName();
                        String facilityId5 = fastPassItem.getFacilityId();
                        Intrinsics.checkNotNullExpressionValue(facilityId5, str);
                        Ref.ObjectRef objectRef8 = objectRef3;
                        n(objectRef8, this, objectRef7, zHasMultipleExperiences2, zHasMultipleParks2, facilityName4, facilityId5);
                        objectRef3 = objectRef8;
                        q0Var = this;
                        objectRef5 = objectRef7;
                        if (fastPassItem.getShowStartTime() != null) {
                            objectRef2.element = q0Var.parkLibLocalizationUtils.b(a7.cb_dashboardConfig_nextPlanArriveBetweenShowtime, G(q0Var, fastPassItem.getStartDateTime()), G(q0Var, fastPassItem.getEndDateTime()));
                            Date startDateTime7 = fastPassItem.getStartDateTime();
                            Intrinsics.checkNotNullExpressionValue(startDateTime7, str5);
                            String showStartTime = fastPassItem.getShowStartTime();
                            Intrinsics.checkNotNullExpressionValue(showStartTime, "getShowStartTime(...)");
                            objectRef5.element = f(q0Var, g(startDateTime7, showStartTime), null, 4, null);
                        } else if (A(q0Var, fastPassItem.getStartDateTime()) && fastPassItem.getEndDateTime() == null) {
                            objectRef2.element = G(q0Var, fastPassItem.getStartDateTime());
                        } else if (fastPassItem.getStartDateTime() != null && fastPassItem.getEndDateTime() == null) {
                            Date startDateTime8 = fastPassItem.getStartDateTime();
                            Intrinsics.checkNotNullExpressionValue(startDateTime8, str5);
                            objectRef2.element = F(q0Var, startDateTime8);
                        } else if (fastPassItem.getStartDateTime() == null || fastPassItem.getEndDateTime() == null) {
                            objectRef2.element = i(q0Var, fastPassItem.getStartDateTime(), fastPassItem.getEndDateTime());
                            objectRef5.element = c(q0Var, fastPassItem.getStartDateTime());
                        } else {
                            Date startDateTime9 = fastPassItem.getStartDateTime();
                            Intrinsics.checkNotNullExpressionValue(startDateTime9, str5);
                            Date endDateTime3 = fastPassItem.getEndDateTime();
                            Intrinsics.checkNotNullExpressionValue(endDateTime3, str6);
                            if (y(q0Var, startDateTime9, endDateTime3)) {
                                objectRef5.element = c(q0Var, fastPassItem.getStartDateTime());
                                Date startDateTime10 = fastPassItem.getStartDateTime();
                                Intrinsics.checkNotNullExpressionValue(startDateTime10, str5);
                                Date endDateTime4 = fastPassItem.getEndDateTime();
                                Intrinsics.checkNotNullExpressionValue(endDateTime4, str6);
                                strE = I(q0Var, startDateTime10, endDateTime4);
                            } else if (z(fastPassItem.getStartDateTime(), fastPassItem.getEndDateTime())) {
                                Date startDateTime11 = fastPassItem.getStartDateTime();
                                Intrinsics.checkNotNullExpressionValue(startDateTime11, str5);
                                Date endDateTime5 = fastPassItem.getEndDateTime();
                                Intrinsics.checkNotNullExpressionValue(endDateTime5, str6);
                                strE = H(q0Var, startDateTime11, endDateTime5);
                            } else {
                                Date startDateTime12 = fastPassItem.getStartDateTime();
                                Intrinsics.checkNotNullExpressionValue(startDateTime12, str5);
                                strE = E(q0Var, startDateTime12);
                            }
                            objectRef2.element = strE;
                        }
                    }
                }
                objectRef = objectRef2;
                booleanRef = booleanRef2;
            } else {
                str = "getFacilityId(...)";
                str2 = "";
                str3 = strO;
                if (itineraryItem instanceof FDSItem) {
                    zIsRedeemable = DestinationCode.DLR == q0Var.destinationCode ? ((FDSItem) itineraryItem).isRedeemable() : false;
                    if (!zIsRedeemable) {
                        str3 = null;
                    }
                    FDSItem fDSItem = (FDSItem) itineraryItem;
                    String facilityName5 = fDSItem.getFacilityName();
                    String facilityId6 = fDSItem.getFacilityId();
                    Intrinsics.checkNotNullExpressionValue(facilityId6, str);
                    objectRef = objectRef4;
                    Date startDateTime13 = fDSItem.getStartDateTime();
                    Intrinsics.checkNotNullExpressionValue(startDateTime13, "getStartDateTime(...)");
                    Date endDateTime6 = fDSItem.getEndDateTime();
                    com.disney.wdpro.commons.utils.l lVar = q0Var.glueTextUtil;
                    String string = q0Var.context.getString(a7.cb_fds_plan_title);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    booleanRef = booleanRef3;
                    l(q0Var, objectRef3, objectRef, objectRef5, booleanRef, facilityName5, facilityId6, startDateTime13, endDateTime6, lVar.c(string));
                } else {
                    String planName = ItineraryItemUtils.getPlanName(itineraryItem);
                    facilityId = ItineraryItemUtils.getFacilityId(itineraryItem);
                    Intrinsics.checkNotNull(facilityId);
                    objectRef3.element = s(q0Var, planName, facilityId);
                    if (w(itineraryItem)) {
                        facilityFindWithId = q0Var.facilityRepository.findWithId(facilityId);
                        if (facilityFindWithId != null || (strI = facilityFindWithId.getAncestorThemePark()) == null) {
                            objectRef = objectRef4;
                            booleanRef = booleanRef3;
                            objectRef = objectRef4;
                            booleanRef = booleanRef3;
                            strI = str2;
                        }
                    } else {
                        objectRef = objectRef4;
                        booleanRef = booleanRef3;
                        strI = i(q0Var, itineraryItem.getStartDateTime(), itineraryItem.getEndDateTime());
                    }
                    objectRef = objectRef4;
                    booleanRef = booleanRef3;
                    objectRef.element = strI;
                    objectRef5.element = c(q0Var, itineraryItem.getStartDateTime());
                }
            }
        } else {
            str = "getFacilityId(...)";
            str2 = "";
            str3 = strO;
            if (itineraryItem instanceof FDSItem) {
                if (DestinationCode.DLR == q0Var.destinationCode) {
                }
                if (!zIsRedeemable) {
                    str3 = null;
                }
                FDSItem fDSItem2 = (FDSItem) itineraryItem;
                String facilityName6 = fDSItem2.getFacilityName();
                String facilityId7 = fDSItem2.getFacilityId();
                Intrinsics.checkNotNullExpressionValue(facilityId7, str);
                objectRef = objectRef4;
                Date startDateTime14 = fDSItem2.getStartDateTime();
                Intrinsics.checkNotNullExpressionValue(startDateTime14, "getStartDateTime(...)");
                Date endDateTime7 = fDSItem2.getEndDateTime();
                com.disney.wdpro.commons.utils.l lVar2 = q0Var.glueTextUtil;
                String string2 = q0Var.context.getString(a7.cb_fds_plan_title);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                booleanRef = booleanRef3;
                l(q0Var, objectRef3, objectRef, objectRef5, booleanRef, facilityName6, facilityId7, startDateTime14, endDateTime7, lVar2.c(string2));
            } else {
                String planName2 = ItineraryItemUtils.getPlanName(itineraryItem);
                facilityId = ItineraryItemUtils.getFacilityId(itineraryItem);
                Intrinsics.checkNotNull(facilityId);
                objectRef3.element = s(q0Var, planName2, facilityId);
                if (w(itineraryItem)) {
                    facilityFindWithId = q0Var.facilityRepository.findWithId(facilityId);
                    if (facilityFindWithId != null) {
                        objectRef = objectRef4;
                        booleanRef = booleanRef3;
                        objectRef = objectRef4;
                        booleanRef = booleanRef3;
                        strI = str2;
                    } else {
                        objectRef = objectRef4;
                        booleanRef = booleanRef3;
                        objectRef = objectRef4;
                        booleanRef = booleanRef3;
                        strI = str2;
                    }
                } else {
                    objectRef = objectRef4;
                    booleanRef = booleanRef3;
                    strI = i(q0Var, itineraryItem.getStartDateTime(), itineraryItem.getEndDateTime());
                }
                objectRef = objectRef4;
                booleanRef = booleanRef3;
                objectRef.element = strI;
                objectRef5.element = c(q0Var, itineraryItem.getStartDateTime());
            }
        }
        boolean z = zIsRedeemable;
        String str7 = str3;
        ItineraryType itineraryTypeFindType = ItineraryType.findType(itineraryItem.getType());
        int i = itineraryTypeFindType == null ? -1 : b.$EnumSwitchMapping$1[itineraryTypeFindType.ordinal()];
        if (i == 1) {
            List listFilterByCategory = FacilityFacet.filterByCategory(q0Var.facilityRepository.j(ItineraryItemUtils.getFacilityId(itineraryItem)), q0Var.facetCategoryConfig.j(ro.j.a.QUICK));
            Intrinsics.checkNotNull(listFilterByCategory);
            pair = !listFilterByCategory.isEmpty() ? new Pair(Integer.valueOf(a7.cb_dashboardConfig_accessibilityNonBookableModuleName), new ImageDefinition((String) null, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, Integer.valueOf(v6.qsr_icon), (String) null, (String) null, 0, (Bitmap) null, (String) null, 4031, (DefaultConstructorMarker) null)) : new Pair(Integer.valueOf(a7.cb_dashboardConfig_accessibilityNonBookableModuleName), new ImageDefinition("dashboard/eventReminder.json", ImageType.ANIMATION, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null));
        } else if (i != 2) {
            pair = i != 4 ? new Pair(Integer.valueOf(a7.cb_dashboardConfig_accessibilityNdreModuleName), new ImageDefinition("dashboard/enchanting_extras.json", ImageType.ANIMATION, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null)) : new Pair(Integer.valueOf(a7.cb_dashboardConfig_accessibilityModuleName), new ImageDefinition("dashboard/diningReservation.json", ImageType.ANIMATION, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null));
        } else {
            DestinationCode destinationCode = DestinationCode.WDW;
            int i2 = destinationCode == q0Var.destinationCode ? a7.cb_dashboardConfig_accessibilityFastpassModuleName : a7.cb_dashboardConfig_accessibilityDlrFastpassModuleName;
            if (v(itineraryItem) || w(itineraryItem)) {
                str4 = str2;
            } else {
                str4 = destinationCode == q0Var.destinationCode ? "dashboard/fastpass+.json" : "dashboard/fastpass.json";
            }
            pair = new Pair(Integer.valueOf(i2), new ImageDefinition(str4, ImageType.ANIMATION, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null));
        }
        String strReplace$default = StringsKt.replace$default((String) objectRef.element, "-", q0Var.parkLibLocalizationUtils.a(a7.cb_dashboardConfig_accessibilityTo), false, 4, (Object) null);
        String facilityId8 = ItineraryItemUtils.getFacilityId(itineraryItem);
        Intrinsics.checkNotNullExpressionValue(facilityId8, str);
        return new NextPlanSourceModel(facilityId8, (String) objectRef3.element, (String) objectRef.element, strReplace$default, (String) objectRef5.element, r(q0Var, q0Var.context, booleanRef.element, z), q0Var.parkLibLocalizationUtils.a(((Number) pair.getFirst()).intValue()), q(booleanRef.element, pair), u(this, itineraryItem), str7, booleanRef.element, itineraryItem.getStartDateTime(), itineraryItem.getEndDateTime());
    }
}
