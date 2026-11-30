package com.disney.cruise.disneycruise.myplans.domain;

import com.disney.cruise.disneycruise.model.Guest;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.utils.MenuIndexUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.flutter.data.model.CtaFlutterData;
import com.go.disney.flutter.data.model.FacetsFlutterData;
import com.go.disney.flutter.data.model.FavoriteFlutterData;
import com.go.disney.flutter.data.model.MyPlansAnalyticsRecordPayload;
import com.go.disney.flutter.data.model.MyPlansFlutterData;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MyPlansFlutterBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 N2\u00020\u0001:\u0001NBU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n\u0012\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\bj\b\u0012\u0004\u0012\u00020\f`\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0012J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0012J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0012J\r\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u0012J\r\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u0012J\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0012J\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u0012J\r\u0010\u001f\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010\u0012J\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0010¢\u0006\u0004\b#\u0010\u0012J\r\u0010$\u001a\u00020 ¢\u0006\u0004\b$\u0010\"J\r\u0010%\u001a\u00020\u0010¢\u0006\u0004\b%\u0010\u0012J\r\u0010&\u001a\u00020 ¢\u0006\u0004\b&\u0010\"J\r\u0010'\u001a\u00020\u0010¢\u0006\u0004\b'\u0010\u0012J\r\u0010(\u001a\u00020 ¢\u0006\u0004\b(\u0010\"J\r\u0010)\u001a\u00020\u0010¢\u0006\u0004\b)\u0010\u0012J\r\u0010*\u001a\u00020 ¢\u0006\u0004\b*\u0010\"J\r\u0010+\u001a\u00020\u0010¢\u0006\u0004\b+\u0010\u0012J\r\u0010,\u001a\u00020 ¢\u0006\u0004\b,\u0010\"J\r\u0010-\u001a\u00020\u0010¢\u0006\u0004\b-\u0010\u0012J\r\u0010.\u001a\u00020 ¢\u0006\u0004\b.\u0010\"J\r\u0010/\u001a\u00020\u0010¢\u0006\u0004\b/\u0010\u0012J\r\u00100\u001a\u00020 ¢\u0006\u0004\b0\u0010\"J\r\u00101\u001a\u00020\u0010¢\u0006\u0004\b1\u0010\u0012J\r\u00102\u001a\u00020 ¢\u0006\u0004\b2\u0010\"J\r\u00103\u001a\u00020\u0010¢\u0006\u0004\b3\u0010\u0012J\r\u00104\u001a\u00020 ¢\u0006\u0004\b4\u0010\"J\r\u00105\u001a\u00020\u0010¢\u0006\u0004\b5\u0010\u0012J\r\u00107\u001a\u000206¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0006¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u000206HÖ\u0001¢\u0006\u0004\b=\u00108J\u0010\u0010?\u001a\u00020>HÖ\u0001¢\u0006\u0004\b?\u0010@J\u001a\u0010B\u001a\u00020 2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010ER\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010F\u001a\u0004\bG\u0010<R2\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR'\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\bj\b\u0012\u0004\u0012\u00020\f`\n8\u0006¢\u0006\f\n\u0004\b\r\u0010H\u001a\u0004\bM\u0010J¨\u0006O"}, d2 = {"Lcom/disney/cruise/disneycruise/myplans/domain/MyPlansFlutterBuilder;", "", "Lcom/disney/cruise/disneycruise/model/Plan;", "plan", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Lcom/go/disney/flutter/data/model/MyPlansFlutterData;", "flutterPlanData", "Ljava/util/ArrayList;", "Lcom/go/disney/flutter/data/model/FacetsFlutterData;", "Lkotlin/collections/ArrayList;", "facets", "Lcom/go/disney/flutter/data/model/CtaFlutterData;", "ctas", "<init>", "(Lcom/disney/cruise/disneycruise/model/Plan;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/flutter/data/model/MyPlansFlutterData;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "", "buildCtas", "()V", "buildCtasViewDetails", "buildCtasViewMenu", "", "Lcom/go/disney/flutter/data/model/MyPlansAnalyticsRecordPayload;", "buildAnalytics", "()Ljava/util/List;", "buildHeaderText", "buildHeaderTextStyle", "buildTimeMarker", "buildFavorite", "buildTitleText", "buildTimeText", "buildFacets", "", "dateCondition", "()Z", "dateAction", "seatingCondition", "seatingAction", "durationCondition", "durationAction", "arriveByCondition", "arriveByAction", "attireCondition", "attireAction", "guestsConditions", "guestAction", "locationCondition", "locationAction", "meetCondition", "meetAction", "venueCondition", "venueAction", "disclaimerCondition", "disclaimerAction", "", "ctaTheme", "()Ljava/lang/String;", "isSpecialDiningAvailable", "(Lcom/disney/cruise/disneycruise/model/Plan;)Z", "build", "()Lcom/go/disney/flutter/data/model/MyPlansFlutterData;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/cruise/disneycruise/model/Plan;", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "Lcom/go/disney/flutter/data/model/MyPlansFlutterData;", "getFlutterPlanData", "Ljava/util/ArrayList;", "getFacets", "()Ljava/util/ArrayList;", "setFacets", "(Ljava/util/ArrayList;)V", "getCtas", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyPlansFlutterBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyPlansFlutterBuilder.kt\ncom/disney/cruise/disneycruise/myplans/domain/MyPlansFlutterBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,339:1\n1#2:340\n1863#3,2:341\n*S KotlinDebug\n*F\n+ 1 MyPlansFlutterBuilder.kt\ncom/disney/cruise/disneycruise/myplans/domain/MyPlansFlutterBuilder\n*L\n174#1:341,2\n*E\n"})
public final /* data */ class MyPlansFlutterBuilder {
    private final ArrayList<CtaFlutterData> ctas;
    private ArrayList<FacetsFlutterData> facets;
    private final MyPlansFlutterData flutterPlanData;
    private final Plan plan;
    private final RemoteConfig remoteConfig;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlansFlutterBuilder)) {
            return false;
        }
        MyPlansFlutterBuilder myPlansFlutterBuilder = (MyPlansFlutterBuilder) other;
        return Intrinsics.areEqual(this.plan, myPlansFlutterBuilder.plan) && Intrinsics.areEqual(this.remoteConfig, myPlansFlutterBuilder.remoteConfig) && Intrinsics.areEqual(this.flutterPlanData, myPlansFlutterBuilder.flutterPlanData) && Intrinsics.areEqual(this.facets, myPlansFlutterBuilder.facets) && Intrinsics.areEqual(this.ctas, myPlansFlutterBuilder.ctas);
    }

    public int hashCode() {
        return (((((((this.plan.hashCode() * 31) + this.remoteConfig.hashCode()) * 31) + this.flutterPlanData.hashCode()) * 31) + this.facets.hashCode()) * 31) + this.ctas.hashCode();
    }

    public String toString() {
        return "MyPlansFlutterBuilder(plan=" + this.plan + ", remoteConfig=" + this.remoteConfig + ", flutterPlanData=" + this.flutterPlanData + ", facets=" + this.facets + ", ctas=" + this.ctas + ")";
    }

    public MyPlansFlutterBuilder(Plan plan, RemoteConfig remoteConfig, MyPlansFlutterData flutterPlanData, ArrayList<FacetsFlutterData> facets, ArrayList<CtaFlutterData> ctas) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(flutterPlanData, "flutterPlanData");
        Intrinsics.checkNotNullParameter(facets, "facets");
        Intrinsics.checkNotNullParameter(ctas, "ctas");
        this.plan = plan;
        this.remoteConfig = remoteConfig;
        this.flutterPlanData = flutterPlanData;
        this.facets = facets;
        this.ctas = ctas;
    }

    public /* synthetic */ MyPlansFlutterBuilder(Plan plan, RemoteConfig remoteConfig, MyPlansFlutterData myPlansFlutterData, ArrayList arrayList, ArrayList arrayList2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(plan, remoteConfig, (i & 4) != 0 ? new MyPlansFlutterData(null, null, null, null, null, null, null, null, null, null, 1023, null) : myPlansFlutterData, (i & 8) != 0 ? new ArrayList() : arrayList, (i & 16) != 0 ? new ArrayList() : arrayList2);
    }

    public final void buildCtas() {
        if (this.plan.hasMenu()) {
            buildCtasViewMenu();
        } else if (this.plan.hasCta() || this.plan.showViewDetailsCta()) {
            buildCtasViewDetails();
        }
        this.flutterPlanData.setCtas(this.ctas);
    }

    public final void buildCtasViewDetails() {
        String str;
        if (this.plan.hasCta()) {
            str = this.plan.getCtas().get(0).getAction() + "?bookablesTitles=" + this.plan.getName() + "&requestCode=2&presentation=stepToRight";
        } else if (!this.plan.showViewDetailsCta()) {
            str = "";
        } else {
            Plan plan = this.plan;
            str = "dcl://finder-details?id=" + plan.id + "&venueId=" + plan.venueId + "&date=" + OnBoardDateUtils.formatCurrentLocalDate() + "&presentation=stepToRight";
        }
        this.ctas.add(new CtaFlutterData("getStartedButton", ctaTheme(), Constants.VIEW_DETAILS, Constants.VIEW_DETAILS, OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, "ViewDetails", buildAnalytics(), OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, str));
    }

    public final void buildCtasViewMenu() {
        String str;
        if (isSpecialDiningAvailable(this.plan)) {
            return;
        }
        if (this.plan.hasMenu() || (this.plan.isOnBoardBookableToggleEnabled().booleanValue() && this.plan.hasCta())) {
            if (MenuIndexUtils.INSTANCE.shouldLoadMenuIndex(this.plan.getScheduleTime().getMenus(), this.plan.mealPeriodType)) {
                Plan plan = this.plan;
                str = "dcl://menu?venueTimeInformation=" + plan.venueId + "&eventName=" + plan.getName() + "&eventCategory=" + this.plan.getMealPeriod() + "&presentation=stepToRight";
            } else {
                Plan plan2 = this.plan;
                str = "dcl://menu/details?venueTimeInformation=" + plan2.venueId + "&eventName=" + plan2.getName() + "&eventCategory=" + this.plan.getMealPeriod() + "&presentation=stepToRight";
            }
            this.ctas.add(new CtaFlutterData("getStartedButton", ctaTheme(), "View Menu", "View Menu", OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, "ViewDinnerMenu", buildAnalytics(), OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, str));
        }
    }

    public final List<MyPlansAnalyticsRecordPayload> buildAnalytics() {
        MyPlansAnalyticsRecordPayload myPlansAnalyticsRecordPayload = new MyPlansAnalyticsRecordPayload("entity.type", this.plan.getDisplayCategory());
        MyPlansAnalyticsRecordPayload myPlansAnalyticsRecordPayload2 = new MyPlansAnalyticsRecordPayload(AnalyticsConstants.LINK_CATEGORY_KEY, "Dashboard");
        MyPlansAnalyticsRecordPayload myPlansAnalyticsRecordPayload3 = new MyPlansAnalyticsRecordPayload("onesourceid", this.plan.getActivityId());
        String locationArea = this.plan.getLocationArea();
        if (locationArea == null) {
            locationArea = this.plan.locationName;
        }
        MyPlansAnalyticsRecordPayload myPlansAnalyticsRecordPayload4 = new MyPlansAnalyticsRecordPayload("location", locationArea);
        MyPlansAnalyticsRecordPayload myPlansAnalyticsRecordPayload5 = new MyPlansAnalyticsRecordPayload("itinerary.day", this.plan.getVoyageDay().getDay());
        String str = DateUtils.format12HourTime(this.plan.getStartDate());
        Intrinsics.checkNotNullExpressionValue(str, "format12HourTime(...)");
        return CollectionsKt.listOf((Object[]) new MyPlansAnalyticsRecordPayload[]{myPlansAnalyticsRecordPayload, myPlansAnalyticsRecordPayload2, myPlansAnalyticsRecordPayload3, myPlansAnalyticsRecordPayload4, myPlansAnalyticsRecordPayload5, new MyPlansAnalyticsRecordPayload("itinerary.time", StringUtils.removeSpaces(str))});
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    public final void buildHeaderText() {
        if ((this.plan.getVoyageDay() != null && !StringsKt.equals(this.plan.mealPeriodType, "breakfast", true) && !StringsKt.equals(this.plan.mealPeriodType, "lunch", true) && !StringsKt.equals(this.plan.mealPeriodType, "dinner", true) && !StringsKt.equals(this.plan.mealPeriodType, "brunch", true)) || this.plan.isDiningReservation()) {
            this.flutterPlanData.setHeaderText(this.plan.getDisplayCategory());
            return;
        }
        MyPlansFlutterData myPlansFlutterData = this.flutterPlanData;
        String string = this.plan.mealPeriodType;
        if (string == null) {
            string = "";
        } else {
            if (string.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(string.charAt(0));
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                sb.append((Object) upperCase);
                String strSubstring = string.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                string = sb.toString();
            }
            if (string == null) {
                string = "";
            }
        }
        myPlansFlutterData.setHeaderText(string);
    }

    public final void buildHeaderTextStyle() {
        if (this.plan.isDrill().booleanValue()) {
            this.flutterPlanData.setHeaderTextStyle("red");
        }
    }

    public final void buildTimeMarker() {
        this.flutterPlanData.setTimeMarkerText(DateUtils.format12HourTimePeriod(this.plan.getStartDate()));
    }

    public final void buildFavorite() {
        if (this.plan.isFavorite()) {
            this.flutterPlanData.setFavorite(new FavoriteFlutterData(Boolean.valueOf(this.plan.isFavorite()), "Unfavorite", buildAnalytics()));
        } else {
            this.flutterPlanData.setFavorite(null);
        }
    }

    public final void buildTitleText() {
        if (StringsKt.equals(this.plan.mealPeriodType, "breakfast", true) || StringsKt.equals(this.plan.mealPeriodType, "lunch", true) || StringsKt.equals(this.plan.mealPeriodType, "dinner", true) || StringsKt.equals(this.plan.mealPeriodType, "brunch", true)) {
            this.flutterPlanData.setTitleText(this.plan.getName());
        } else {
            this.flutterPlanData.setTitleText(this.plan.getTitle());
        }
    }

    public final void buildTimeText() {
        this.flutterPlanData.setTimeText(DateUtils.format12HourTimeNoPeriod(this.plan.getStartDate()));
    }

    public final void buildFacets() {
        for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(new MyPlansFlutterBuilder$buildFacets$conditionsActions$1(this), new MyPlansFlutterBuilder$buildFacets$conditionsActions$2(this)), TuplesKt.to(new MyPlansFlutterBuilder$buildFacets$conditionsActions$3(this), new MyPlansFlutterBuilder$buildFacets$conditionsActions$4(this)), TuplesKt.to(new MyPlansFlutterBuilder$buildFacets$conditionsActions$5(this), new MyPlansFlutterBuilder$buildFacets$conditionsActions$6(this)), TuplesKt.to(new MyPlansFlutterBuilder$buildFacets$conditionsActions$7(this), new MyPlansFlutterBuilder$buildFacets$conditionsActions$8(this)), TuplesKt.to(new MyPlansFlutterBuilder$buildFacets$conditionsActions$9(this), new MyPlansFlutterBuilder$buildFacets$conditionsActions$10(this)), TuplesKt.to(new MyPlansFlutterBuilder$buildFacets$conditionsActions$11(this), new MyPlansFlutterBuilder$buildFacets$conditionsActions$12(this)), TuplesKt.to(new MyPlansFlutterBuilder$buildFacets$conditionsActions$13(this), new MyPlansFlutterBuilder$buildFacets$conditionsActions$14(this)), TuplesKt.to(new MyPlansFlutterBuilder$buildFacets$conditionsActions$15(this), new MyPlansFlutterBuilder$buildFacets$conditionsActions$16(this)), TuplesKt.to(new MyPlansFlutterBuilder$buildFacets$conditionsActions$17(this), new MyPlansFlutterBuilder$buildFacets$conditionsActions$18(this)), TuplesKt.to(new MyPlansFlutterBuilder$buildFacets$conditionsActions$19(this), new MyPlansFlutterBuilder$buildFacets$conditionsActions$20(this))})) {
            KFunction kFunction = (KFunction) pair.component1();
            KFunction kFunction2 = (KFunction) pair.component2();
            if (((Boolean) ((Function0) kFunction).invoke()).booleanValue()) {
                ((Function0) kFunction2).invoke();
            }
        }
        this.flutterPlanData.setFacets(this.facets);
    }

    public final boolean dateCondition() {
        return !(this.plan.getVoyageDay() == null || StringsKt.equals(this.plan.mealPeriodType, "breakfast", true) || StringsKt.equals(this.plan.mealPeriodType, "lunch", true) || StringsKt.equals(this.plan.mealPeriodType, "dinner", true) || this.plan.isDisneyPortDay() || (this.plan.isOpenSeatingLunch() && this.plan.isOpenSeatingBreakfast())) || this.plan.isDiningReservation();
    }

    public final void dateAction() {
        this.facets.add(new FacetsFlutterData("Date:", OnBoardDateUtils.buildDisplayDateLong(this.plan.getDate(), this.plan.getVoyageDay().getDay())));
    }

    public final boolean seatingCondition() {
        Plan plan = this.plan;
        if (plan.tableNumber == null || plan.isDisneyPortDay()) {
            return false;
        }
        return (this.plan.isOpenSeatingLunch() && this.plan.isOpenSeatingBreakfast()) ? false : true;
    }

    public final void seatingAction() {
        this.facets.add(new FacetsFlutterData("Seating:", "Table " + this.plan.tableNumber));
    }

    public final boolean durationCondition() {
        List<String> list = this.plan.categories;
        return !(list != null ? list.contains("dining-reservation") : false);
    }

    public final void durationAction() {
        if (this.plan.isPortAdventure().booleanValue()) {
            this.facets.add(new FacetsFlutterData("Duration:", "Approximately " + this.plan.displayDuration));
            return;
        }
        this.facets.add(new FacetsFlutterData("Duration:", this.plan.displayDuration));
    }

    public final boolean arriveByCondition() {
        return this.plan.arriveByTime != null;
    }

    public final void arriveByAction() {
        ArrayList<FacetsFlutterData> arrayList = this.facets;
        String str = DateUtils.format12HourTime(this.plan.getArriveByTimeAsDate());
        Intrinsics.checkNotNullExpressionValue(str, "format12HourTime(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        arrayList.add(new FacetsFlutterData("Arrive By:", lowerCase));
    }

    public final boolean attireCondition() {
        if (!this.plan.isHasAttire() || this.plan.isDisneyPortDay()) {
            return false;
        }
        return ((this.plan.isOpenSeatingLunch() && this.plan.isOpenSeatingBreakfast()) || this.plan.getVoyageDay().getEveningAttire() == null) ? false : true;
    }

    public final void attireAction() {
        this.facets.add(new FacetsFlutterData("Attire:", this.plan.getAttire()));
    }

    public final boolean guestsConditions() {
        List<Guest> list = this.plan.guests;
        return !(list == null || list.isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence guestAction$lambda$2(Guest guest) {
        String name = guest.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final void guestAction() {
        String strJoinToString$default;
        List<Guest> list = this.plan.guests;
        if (list == null || (strJoinToString$default = CollectionsKt.joinToString$default(list, ", ", null, null, 0, null, new Function1() { // from class: com.disney.cruise.disneycruise.myplans.domain.MyPlansFlutterBuilder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlansFlutterBuilder.guestAction$lambda$2((Guest) obj);
            }
        }, 30, null)) == null) {
            strJoinToString$default = "";
        }
        this.facets.add(new FacetsFlutterData("Guests:", strJoinToString$default));
    }

    public final boolean locationCondition() {
        return (this.plan.getLocationArea() == null || this.plan.isDrill().booleanValue()) ? false : true;
    }

    public final void locationAction() {
        String locationArea = this.plan.getLocationArea();
        if (locationArea == null || locationArea.length() <= 0) {
            return;
        }
        if (StringsKt.equals(this.plan.getMealPeriodType(), "lunch", true)) {
            this.facets.add(new FacetsFlutterData("Location:", this.plan.locationName));
        } else {
            this.facets.add(new FacetsFlutterData("Location:", this.plan.getLocationArea()));
        }
    }

    public final boolean meetCondition() {
        if (this.plan.isBookable()) {
            List<String> list = this.plan.categories;
            if (!(list != null ? list.contains("dining-reservation") : false)) {
                return true;
            }
        }
        return false;
    }

    public final void meetAction() {
        ArrayList<FacetsFlutterData> arrayList = this.facets;
        Plan plan = this.plan;
        String strReplace$default = plan.meetingLocation;
        if (strReplace$default == null) {
            String location = plan.getLocation();
            Intrinsics.checkNotNullExpressionValue(location, "getLocation(...)");
            strReplace$default = StringsKt.replace$default(location, "\n", " ", false, 4, (Object) null);
        }
        arrayList.add(new FacetsFlutterData("Meet:", strReplace$default));
    }

    public final boolean venueCondition() {
        Plan plan = this.plan;
        return ((plan.locationName == null && plan.getVenue().getName() == null) || this.plan.isDrill().booleanValue() || StringsKt.equals(this.plan.mealPeriodType, "lunch", true)) ? false : true;
    }

    public final void venueAction() {
        String str = this.plan.locationName;
        if (str == null || str.length() == 0) {
            this.facets.add(new FacetsFlutterData("Venue:", this.plan.getVenue().getName()));
        } else {
            this.facets.add(new FacetsFlutterData("Venue:", this.plan.locationName));
        }
    }

    public final boolean disclaimerCondition() {
        return this.plan.isDisneyPortDay();
    }

    public final void disclaimerAction() {
        this.facets.add(new FacetsFlutterData("Disclaimer:", "For onboard dining, check the dining schedule."));
    }

    public final String ctaTheme() {
        return "white";
    }

    public final boolean isSpecialDiningAvailable(Plan plan) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        return plan.isOpenSeatingLunch() || plan.isOpenSeatingBreakfast() || plan.isDisneyPortDay();
    }

    public final MyPlansFlutterData build() {
        this.flutterPlanData.setId(this.plan.getActivityId());
        this.flutterPlanData.setScheduleId(this.plan.scheduleId);
        buildHeaderText();
        buildHeaderTextStyle();
        buildFavorite();
        buildTitleText();
        buildTimeMarker();
        buildTimeText();
        buildFacets();
        buildCtas();
        return this.flutterPlanData;
    }
}
