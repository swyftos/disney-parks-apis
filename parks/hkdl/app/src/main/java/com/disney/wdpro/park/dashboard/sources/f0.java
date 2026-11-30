package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.dashboard.TodaysInfoCardItem;
import com.disney.wdpro.support.dashboard.TodaysInfoItem;
import com.disney.wdpro.support.flex.ColorUI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import qt.i0;
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010 \u001a\u0004\u0018\u00010\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b$\u0010%JC\u0010(\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010'\u001a\u0004\u0018\u00010\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b(\u0010)JC\u0010+\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010\b2\b\u0010*\u001a\u0004\u0018\u00010\b2\b\u0010'\u001a\u0004\u0018\u00010\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b+\u0010)J\u001f\u0010.\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u001cH\u0016¢\u0006\u0004\b0\u00101J\u001d\u00106\u001a\u0002052\u0006\u00102\u001a\u00020\u001a2\u0006\u00104\u001a\u000203¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010:R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010<R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010=R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010>R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010?R\u001c\u0010B\u001a\n A*\u0004\u0018\u00010@0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001e\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/f0;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lqt/i0;", "parkHoursManager", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", "time", "", "todaysShowTimesDeepLink", "allHoursDeepLink", "Ljs/m;", "facilityRepository", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitorManager", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "Lb30/q;", "parkLibLocalizationUtils", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "<init>", "(Lqt/i0;Landroid/content/Context;Lcom/disney/wdpro/commons/x;Ljava/lang/String;Ljava/lang/String;Ljs/m;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/facilityui/fragments/y0;Lb30/q;Lcom/disney/wdpro/park/analytics/f;)V", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "", "Lcu/b;", "parkHours", "", "f", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Ljava/util/List;)V", "title", "dashboardTitle", "imageRef", "buttonType", "Lcom/disney/wdpro/support/dashboard/CTA;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "ctaText", "deepLink", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "stringText", "d", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "onStopRefresh", "()V", "parkHourItem", "", "withIconAction", "Lcom/disney/wdpro/support/dashboard/TodaysInfoItem;", "e", "(Lcu/b;Z)Lcom/disney/wdpro/support/dashboard/TodaysInfoItem;", "Lqt/i0;", "Landroid/content/Context;", "Ljava/lang/String;", "Ljs/m;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/facilityui/fragments/y0;", "Lb30/q;", "Lcom/disney/wdpro/park/analytics/f;", "Ljava/text/SimpleDateFormat;", "kotlin.jvm.PlatformType", "formatter", "Ljava/text/SimpleDateFormat;", "Ldp/g;", "Lcom/disney/wdpro/facility/model/Schedule;", "parkHoursResult", "Ldp/g;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTodaysInfoSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TodaysInfoSource.kt\ncom/disney/wdpro/park/dashboard/sources/TodaysInfoSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n1878#2,3:163\n774#2:166\n865#2,2:167\n*S KotlinDebug\n*F\n+ 1 TodaysInfoSource.kt\ncom/disney/wdpro/park/dashboard/sources/TodaysInfoSource\n*L\n68#1:163,3\n99#1:166\n99#1:167,2\n*E\n"})
public final class f0 implements CardSource {
    private final String allHoursDeepLink;
    private final com.disney.wdpro.park.analytics.f analyticsUtil;
    private final Context context;
    private final y0 facilityConfig;
    private final js.m facilityRepository;
    private final SimpleDateFormat formatter;
    private final com.disney.wdpro.commons.monitor.l locationMonitorManager;
    private final i0 parkHoursManager;
    private dp.g<Schedule> parkHoursResult;
    private final ep.q parkLibLocalizationUtils;
    private final String todaysShowTimesDeepLink;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Schedule.ScheduleType.values().length];
            try {
                iArr[Schedule.ScheduleType.EXTRA_MAGIC_HOURS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Schedule.ScheduleType.GENIE_PLUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public f0(i0 i0Var, Context context, com.disney.wdpro.commons.x xVar, String str, String str2, js.m mVar, com.disney.wdpro.commons.monitor.l lVar, y0 y0Var, ep.q qVar, com.disney.wdpro.park.analytics.f fVar) {
        Intrinsics.checkNotNullParameter(i0Var, "parkHoursManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(str, "todaysShowTimesDeepLink");
        Intrinsics.checkNotNullParameter(str2, "allHoursDeepLink");
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitorManager");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        Intrinsics.checkNotNullParameter(qVar, "parkLibLocalizationUtils");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        this.parkHoursManager = i0Var;
        this.context = context;
        this.todaysShowTimesDeepLink = str;
        this.allHoursDeepLink = str2;
        this.facilityRepository = mVar;
        this.locationMonitorManager = lVar;
        this.facilityConfig = y0Var;
        this.parkLibLocalizationUtils = qVar;
        this.analyticsUtil = fVar;
        this.formatter = xVar.b(context.getString(o6.dashboard_todays_info_header_date_format));
    }

    private final CTA b(String ctaText, String title, String deepLink, String imageRef, String buttonType) {
        if (ctaText == null || StringsKt.isBlank(ctaText)) {
            return null;
        }
        return d(ctaText, title, deepLink, imageRef, buttonType);
    }

    private final CTA c(String title, String dashboardTitle, String imageRef, String buttonType) {
        if (title == null) {
            return null;
        }
        com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
        CardItem.Module module = CardItem.Module.TODAYS_INFO;
        Map mapK = com.disney.wdpro.park.analytics.f.k(fVar, title, dashboardTitle, imageRef, module, buttonType, null, module.getAnalyticsName(), null, 128, null);
        mapK.put("link.type", buttonType + ":" + title);
        mapK.put("action", "ParkHours");
        return new CTA(new Text(title, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.AnalyticsAction(false, 1, (DefaultConstructorMarker) null), mapK, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final CTA d(String ctaText, String stringText, String deepLink, String imageRef, String buttonType) {
        if (deepLink == null || StringsKt.isBlank(deepLink)) {
            return null;
        }
        com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
        CardItem.Module module = CardItem.Module.TODAYS_INFO;
        return new CTA(new Text(ctaText == null ? "" : ctaText, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(deepLink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), com.disney.wdpro.park.analytics.f.k(fVar, ctaText, stringText, imageRef, module, buttonType, null, module.getAnalyticsName(), null, 128, null), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final void f(CardsWriter writer, List<cu.b> parkHours) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (Object obj : parkHours) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            cu.b bVar = (cu.b) obj;
            arrayList.add(e(bVar, parkHours.size() > 1));
            Facility facilityFindWithId = this.facilityRepository.findWithId(bVar.c());
            if (facilityFindWithId != null && this.locationMonitorManager.d(facilityFindWithId.getBounds().getLocationBounds())) {
                i2 = i;
            }
            i = i3;
        }
        CardItem.Module module = CardItem.Module.TODAYS_INFO;
        String str = this.formatter.format(com.disney.wdpro.commons.x.n());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        writer.upsert(new TodaysInfoCardItem(module, (String) null, (String) null, (Text) null, 0L, (String) null, new Text(str, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), arrayList, i2, (CardItem.Feature) null, 574, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(f0 f0Var, CardsWriter cardsWriter, Date date, dp.g gVar) {
        List<cu.b> listA = f0Var.parkHoursManager.a(gVar, date);
        Intrinsics.checkNotNullExpressionValue(listA, "mapToDashboardParkHours(...)");
        f0Var.f(cardsWriter, listA);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x016c  */
    /* JADX WARN: Code duplicated, block: B:36:0x016f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x009e A[SYNTHETIC] */
    public final TodaysInfoItem e(cu.b parkHourItem, boolean withIconAction) {
        Integer numValueOf;
        Integer num;
        CTA ctaB;
        CTA ctaB2;
        CTA ctaD;
        CTA ctaC;
        ArrayList arrayList;
        au.z zVar;
        CTA cta;
        Intrinsics.checkNotNullParameter(parkHourItem, "parkHourItem");
        String strA = parkHourItem.a();
        Schedule.ScheduleType scheduleTypeB = parkHourItem.b();
        int i = scheduleTypeB == null ? -1 : a.$EnumSwitchMapping$0[scheduleTypeB.ordinal()];
        if (i == 1) {
            numValueOf = Integer.valueOf(o6.extra_magic_hours);
        } else {
            if (i != 2) {
                if (i != 3) {
                    num = null;
                } else {
                    numValueOf = Integer.valueOf(o6.genie_plus_hours);
                }
                ctaB = b(this.parkLibLocalizationUtils.c(o6.cb_finderParkHours_todaysShowTimesInline), parkHourItem.f(), this.todaysShowTimesDeepLink, null, "PrimaryButton");
                ctaB2 = b(this.parkLibLocalizationUtils.c(o6.cb_finderParkHours_allHours), parkHourItem.f(), this.allHoursDeepLink, null, "SecondaryButton");
                ctaD = d("", parkHourItem.f(), this.allHoursDeepLink, null, "Content");
                ctaC = c(parkHourItem.f(), parkHourItem.f(), null, "Icon");
                List listB = this.facilityConfig.g().b();
                Intrinsics.checkNotNullExpressionValue(listB, "getDashboardParks(...)");
                arrayList = new ArrayList();
                for (Object obj : listB) {
                    if (Intrinsics.areEqual(((au.z) obj).getFacilityId(), parkHourItem.c())) {
                        arrayList.add(obj);
                    }
                }
                zVar = (au.z) CollectionsKt.first(arrayList);
                if (strA == null && num != null) {
                    return new TodaysInfoItem(zVar.getSelectedTodaysInfoIcon(), zVar.getUnselectedTodaysInfoIcon(), parkHourItem.d(), zVar.getTodaysInfoTabIndicatorColor(), new Text(parkHourItem.f(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Text(parkHourItem.e(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Text(bp.m.a(this.context.getString(num.intValue())), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Text(strA, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), ctaD, ctaB, ctaB2, withIconAction ? ctaC : null);
                }
                int selectedTodaysInfoIcon = zVar.getSelectedTodaysInfoIcon();
                int unselectedTodaysInfoIcon = zVar.getUnselectedTodaysInfoIcon();
                int iD = parkHourItem.d();
                int todaysInfoTabIndicatorColor = zVar.getTodaysInfoTabIndicatorColor();
                Text text = new Text(parkHourItem.f(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
                Text text2 = new Text(parkHourItem.e(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
                if (withIconAction) {
                    cta = ctaC;
                } else {
                    cta = null;
                }
                return new TodaysInfoItem(selectedTodaysInfoIcon, unselectedTodaysInfoIcon, iD, todaysInfoTabIndicatorColor, text, text2, (Text) null, (Text) null, ctaD, ctaB, ctaB2, cta, 192, (DefaultConstructorMarker) null);
            }
            numValueOf = Integer.valueOf(o6.extra_magic_morning_hours);
        }
        num = numValueOf;
        ctaB = b(this.parkLibLocalizationUtils.c(o6.cb_finderParkHours_todaysShowTimesInline), parkHourItem.f(), this.todaysShowTimesDeepLink, null, "PrimaryButton");
        ctaB2 = b(this.parkLibLocalizationUtils.c(o6.cb_finderParkHours_allHours), parkHourItem.f(), this.allHoursDeepLink, null, "SecondaryButton");
        ctaD = d("", parkHourItem.f(), this.allHoursDeepLink, null, "Content");
        ctaC = c(parkHourItem.f(), parkHourItem.f(), null, "Icon");
        List listB2 = this.facilityConfig.g().b();
        Intrinsics.checkNotNullExpressionValue(listB2, "getDashboardParks(...)");
        arrayList = new ArrayList();
        while (r2.hasNext()) {
            if (Intrinsics.areEqual(((au.z) obj).getFacilityId(), parkHourItem.c())) {
                arrayList.add(obj);
            }
        }
        zVar = (au.z) CollectionsKt.first(arrayList);
        if (strA == null) {
        }
        int selectedTodaysInfoIcon2 = zVar.getSelectedTodaysInfoIcon();
        int unselectedTodaysInfoIcon2 = zVar.getUnselectedTodaysInfoIcon();
        int iD2 = parkHourItem.d();
        int todaysInfoTabIndicatorColor2 = zVar.getTodaysInfoTabIndicatorColor();
        Text text3 = new Text(parkHourItem.f(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        Text text4 = new Text(parkHourItem.e(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        if (withIconAction) {
            cta = ctaC;
        } else {
            cta = null;
        }
        return new TodaysInfoItem(selectedTodaysInfoIcon2, unselectedTodaysInfoIcon2, iD2, todaysInfoTabIndicatorColor2, text3, text4, (Text) null, (Text) null, ctaD, ctaB, ctaB2, cta, 192, (DefaultConstructorMarker) null);
    }

    public /* bridge */ String getMinAppVersion(Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(final CardsWriter writer, Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        final Date dateN = com.disney.wdpro.commons.x.n();
        dp.g<Schedule> gVarC = this.parkHoursManager.c(dateN);
        gVarC.V(new dp.a() { // from class: com.disney.wdpro.park.dashboard.sources.e0
            public final void a(Object obj) {
                f0.g(this.a, writer, dateN, (dp.g) obj);
            }
        });
        this.parkHoursResult = gVarC;
    }

    public void onStopRefresh() {
        dp.g<Schedule> gVar = this.parkHoursResult;
        if (gVar != null) {
            gVar.S1();
        }
        this.parkHoursResult = null;
    }
}
