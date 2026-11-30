package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.park.a7;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010 \u001a\u0004\u0018\u00010\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b$\u0010%JC\u0010(\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010'\u001a\u0004\u0018\u00010\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b(\u0010)JC\u0010+\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010\b2\b\u0010*\u001a\u0004\u0018\u00010\b2\b\u0010'\u001a\u0004\u0018\u00010\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b+\u0010)J\u001f\u0010.\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u001cH\u0016¢\u0006\u0004\b0\u00101J\u001d\u00106\u001a\u0002052\u0006\u00102\u001a\u00020\u001a2\u0006\u00104\u001a\u000203¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010:R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010<R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010=R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010>R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010?R\u001c\u0010B\u001a\n A*\u0004\u0018\u00010@0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001e\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/p0;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lcom/disney/wdpro/facilityui/manager/j0;", "parkHoursManager", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", "time", "", "todaysShowTimesDeepLink", "allHoursDeepLink", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitorManager", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "<init>", "(Lcom/disney/wdpro/facilityui/manager/j0;Landroid/content/Context;Lcom/disney/wdpro/commons/x;Ljava/lang/String;Ljava/lang/String;Lyn/l;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/facilityui/fragments/y0;Lcom/disney/wdpro/park/util/o;Lcom/disney/wdpro/park/analytics/f;)V", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "", "Lcom/disney/wdpro/facilityui/model/parkhours/b;", "parkHours", "", "f", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Ljava/util/List;)V", "title", "dashboardTitle", "imageRef", "buttonType", "Lcom/disney/wdpro/support/dashboard/CTA;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "ctaText", "deepLink", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "stringText", "d", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "onStopRefresh", "()V", "parkHourItem", "", "withIconAction", "Lcom/disney/wdpro/support/dashboard/TodaysInfoItem;", "e", "(Lcom/disney/wdpro/facilityui/model/parkhours/b;Z)Lcom/disney/wdpro/support/dashboard/TodaysInfoItem;", "Lcom/disney/wdpro/facilityui/manager/j0;", "Landroid/content/Context;", "Ljava/lang/String;", "Lyn/l;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/facilityui/fragments/y0;", "Lcom/disney/wdpro/park/util/o;", "Lcom/disney/wdpro/park/analytics/f;", "Ljava/text/SimpleDateFormat;", "kotlin.jvm.PlatformType", "formatter", "Ljava/text/SimpleDateFormat;", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/Schedule;", "parkHoursResult", "Lcom/disney/wdpro/dash/g;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTodaysInfoSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TodaysInfoSource.kt\ncom/disney/wdpro/park/dashboard/sources/TodaysInfoSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n1878#2,3:163\n774#2:166\n865#2,2:167\n*S KotlinDebug\n*F\n+ 1 TodaysInfoSource.kt\ncom/disney/wdpro/park/dashboard/sources/TodaysInfoSource\n*L\n68#1:163,3\n99#1:166\n99#1:167,2\n*E\n"})
public final class p0 implements CardSource {
    public static final int $stable = 8;

    @NotNull
    private final String allHoursDeepLink;

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final Context context;

    @NotNull
    private final y0 facilityConfig;

    @NotNull
    private final yn.l facilityRepository;
    private final SimpleDateFormat formatter;

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitorManager;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.j0 parkHoursManager;

    @Nullable
    private com.disney.wdpro.dash.g<Schedule> parkHoursResult;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils;

    @NotNull
    private final String todaysShowTimesDeepLink;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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
    public p0(@NotNull com.disney.wdpro.facilityui.manager.j0 j0Var, @NotNull Context context, @NotNull com.disney.wdpro.commons.x xVar, @NotNull String str, @NotNull String str2, @NotNull yn.l lVar, @NotNull com.disney.wdpro.commons.monitor.l lVar2, @NotNull y0 y0Var, @NotNull com.disney.wdpro.dash.couchbase.o oVar, @NotNull com.disney.wdpro.park.analytics.f fVar) {
        Intrinsics.checkNotNullParameter(j0Var, "parkHoursManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(str, "todaysShowTimesDeepLink");
        Intrinsics.checkNotNullParameter(str2, "allHoursDeepLink");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(lVar2, "locationMonitorManager");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        Intrinsics.checkNotNullParameter(oVar, "parkLibLocalizationUtils");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        this.parkHoursManager = j0Var;
        this.context = context;
        this.todaysShowTimesDeepLink = str;
        this.allHoursDeepLink = str2;
        this.facilityRepository = lVar;
        this.locationMonitorManager = lVar2;
        this.facilityConfig = y0Var;
        this.parkLibLocalizationUtils = oVar;
        this.analyticsUtil = fVar;
        this.formatter = xVar.b(context.getString(a7.dashboard_todays_info_header_date_format));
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
        Map mapI = com.disney.wdpro.park.analytics.f.i(fVar, title, dashboardTitle, imageRef, module, buttonType, null, module.getAnalyticsName(), null, 128, null);
        mapI.put(com.disney.wdpro.park.analytics.a.LINK_TYPE, buttonType + ":" + title);
        mapI.put("action", com.disney.wdpro.park.analytics.a.PARK_HOURS);
        return new CTA(new Text(title, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.AnalyticsAction(false, 1, (DefaultConstructorMarker) null), mapI, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final CTA d(String ctaText, String stringText, String deepLink, String imageRef, String buttonType) {
        if (deepLink == null || StringsKt.isBlank(deepLink)) {
            return null;
        }
        com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
        CardItem.Module module = CardItem.Module.TODAYS_INFO;
        return new CTA(new Text(ctaText == null ? "" : ctaText, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(deepLink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), com.disney.wdpro.park.analytics.f.i(fVar, ctaText, stringText, imageRef, module, buttonType, null, module.getAnalyticsName(), null, 128, null), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final void f(CardsWriter writer, List<com.disney.wdpro.facilityui.model.parkhours.b> parkHours) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (Object obj : parkHours) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            com.disney.wdpro.facilityui.model.parkhours.b bVar = (com.disney.wdpro.facilityui.model.parkhours.b) obj;
            arrayList.add(e(bVar, parkHours.size() > 1));
            Facility facilityFindWithId = this.facilityRepository.findWithId(bVar.c());
            if (facilityFindWithId != null && this.locationMonitorManager.a(facilityFindWithId.getBounds().getLocationBounds())) {
                i2 = i;
            }
            i = i3;
        }
        CardItem.Module module = CardItem.Module.TODAYS_INFO;
        String str = this.formatter.format(com.disney.wdpro.commons.x.v());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        writer.upsert(new TodaysInfoCardItem(module, (String) null, (String) null, (Text) null, 0L, (String) null, new Text(str, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), arrayList, i2, (CardItem.Feature) null, 574, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(p0 p0Var, CardsWriter cardsWriter, Date date, com.disney.wdpro.dash.g gVar) {
        List<com.disney.wdpro.facilityui.model.parkhours.b> listB = p0Var.parkHoursManager.b(gVar, date);
        Intrinsics.checkNotNullExpressionValue(listB, "mapToDashboardParkHours(...)");
        p0Var.f(cardsWriter, listB);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x016c  */
    /* JADX WARN: Code duplicated, block: B:36:0x016f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x009e A[SYNTHETIC] */
    @NotNull
    public final TodaysInfoItem e(@NotNull com.disney.wdpro.facilityui.model.parkhours.b parkHourItem, boolean withIconAction) {
        Integer numValueOf;
        Integer num;
        CTA ctaB;
        CTA ctaB2;
        CTA ctaD;
        CTA ctaC;
        ArrayList arrayList;
        ro.z zVar;
        CTA cta;
        Intrinsics.checkNotNullParameter(parkHourItem, "parkHourItem");
        String strA = parkHourItem.a();
        Schedule.ScheduleType scheduleTypeB = parkHourItem.b();
        int i = scheduleTypeB == null ? -1 : a.$EnumSwitchMapping$0[scheduleTypeB.ordinal()];
        if (i == 1) {
            numValueOf = Integer.valueOf(a7.extra_magic_hours);
        } else {
            if (i != 2) {
                if (i != 3) {
                    num = null;
                } else {
                    numValueOf = Integer.valueOf(a7.genie_plus_hours);
                }
                ctaB = b(this.parkLibLocalizationUtils.c(a7.cb_finderParkHours_todaysShowTimesInline), parkHourItem.f(), this.todaysShowTimesDeepLink, null, com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID);
                ctaB2 = b(this.parkLibLocalizationUtils.c(a7.cb_finderParkHours_allHours), parkHourItem.f(), this.allHoursDeepLink, null, com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID);
                ctaD = d("", parkHourItem.f(), this.allHoursDeepLink, null, com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT);
                ctaC = c(parkHourItem.f(), parkHourItem.f(), null, com.disney.wdpro.park.analytics.a.ICON);
                List listB = this.facilityConfig.getParkHoursConfig().b();
                Intrinsics.checkNotNullExpressionValue(listB, "getDashboardParks(...)");
                arrayList = new ArrayList();
                for (Object obj : listB) {
                    if (Intrinsics.areEqual(((ro.z) obj).getFacilityId(), parkHourItem.c())) {
                        arrayList.add(obj);
                    }
                }
                zVar = (ro.z) CollectionsKt.first(arrayList);
                if (strA == null && num != null) {
                    return new TodaysInfoItem(zVar.getSelectedTodaysInfoIcon(), zVar.getUnselectedTodaysInfoIcon(), parkHourItem.d(), zVar.getTodaysInfoTabIndicatorColor(), new Text(parkHourItem.f(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Text(parkHourItem.e(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Text(com.disney.wdpro.commons.utils.m.a(this.context.getString(num.intValue())), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Text(strA, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), ctaD, ctaB, ctaB2, withIconAction ? ctaC : null);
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
            numValueOf = Integer.valueOf(a7.extra_magic_morning_hours);
        }
        num = numValueOf;
        ctaB = b(this.parkLibLocalizationUtils.c(a7.cb_finderParkHours_todaysShowTimesInline), parkHourItem.f(), this.todaysShowTimesDeepLink, null, com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID);
        ctaB2 = b(this.parkLibLocalizationUtils.c(a7.cb_finderParkHours_allHours), parkHourItem.f(), this.allHoursDeepLink, null, com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID);
        ctaD = d("", parkHourItem.f(), this.allHoursDeepLink, null, com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT);
        ctaC = c(parkHourItem.f(), parkHourItem.f(), null, com.disney.wdpro.park.analytics.a.ICON);
        List listB2 = this.facilityConfig.getParkHoursConfig().b();
        Intrinsics.checkNotNullExpressionValue(listB2, "getDashboardParks(...)");
        arrayList = new ArrayList();
        while (r2.hasNext()) {
            if (Intrinsics.areEqual(((ro.z) obj).getFacilityId(), parkHourItem.c())) {
                arrayList.add(obj);
            }
        }
        zVar = (ro.z) CollectionsKt.first(arrayList);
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

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull final CardsWriter writer, @NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        final Date dateV = com.disney.wdpro.commons.x.v();
        com.disney.wdpro.dash.g<Schedule> gVarC = this.parkHoursManager.c(dateV);
        gVarC.q1(new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.park.dashboard.sources.o0
            public final void a(Object obj) {
                p0.g(this.a, writer, dateV, (com.disney.wdpro.dash.g) obj);
            }
        });
        this.parkHoursResult = gVarC;
    }

    public void onStopRefresh() {
        com.disney.wdpro.dash.g<Schedule> gVar = this.parkHoursResult;
        if (gVar != null) {
            gVar.O1();
        }
        this.parkHoursResult = null;
    }
}
