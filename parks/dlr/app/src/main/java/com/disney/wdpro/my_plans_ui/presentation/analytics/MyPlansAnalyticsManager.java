package com.disney.wdpro.my_plans_ui.presentation.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.my_plans_ui.NewRelicUtils;
import com.disney.wdpro.my_plans_ui.model.MyPlansFilterCategory;
import com.disney.wdpro.my_plans_ui.model.TimeTracker;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansAnalyticsManager;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.disney.wdpro.my_plans_ui.util.UIItineraryItemUtils;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.support.filter.a;
import com.disney.wdpro.support.filter.u;
import com.google.common.base.l;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.d3;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.r1;
import com.google.common.collect.v0;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u001bJ\u000f\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010\u001bJ\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010\u001bJ!\u0010*\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b1\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansAnalyticsManager;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/my_plans_ui/util/MyPlansAnalytics;", "myPlansAnalytics", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/my_plans_ui/util/MyPlansAnalytics;)V", "Lcom/disney/wdpro/my_plans_ui/model/TimeTracker;", "timeTracker", "", "elapsedTime", "", "environment", "", "recordNewRelicItineraryItemsFetchTime", "(Lcom/disney/wdpro/my_plans_ui/model/TimeTracker;Ljava/lang/Double;Ljava/lang/String;)V", "Lcom/google/common/collect/v0;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "plansReceived", "trackPlansReceived", "(Lcom/google/common/collect/v0;)V", "", "stackLevel", "trackBackAction", "(I)V", "trackOpenCTAAction", "()V", "trackCloseCTAAction", "Lcom/disney/wdpro/my_plans_ui/model/UIItineraryItem;", "item", "trackPlanTappedAction", "(Lcom/disney/wdpro/my_plans_ui/model/UIItineraryItem;)V", "trackFiltersButtonClicked", "trackFilterOpened", "trackFilterDismissed", "Lcom/disney/wdpro/support/filter/a;", "filter", "trackFiltersApplied", "(Lcom/disney/wdpro/support/filter/a;)V", "trackClearFilters", "environmentId", "trackLoadTime", "(Lcom/disney/wdpro/my_plans_ui/model/TimeTracker;Ljava/lang/String;)V", "Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", "uieecItem", "trackStateEECReservation", "(Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;)V", "trackActionCancelCTAButton", "trackActionConfirmButton", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/my_plans_ui/util/MyPlansAnalytics;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public class MyPlansAnalyticsManager {

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final MyPlansAnalytics myPlansAnalytics;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ItineraryType.values().length];
            try {
                iArr[ItineraryType.RESORT_ITINERARY_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItineraryType.DINING_ITINERARY_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ItineraryType.FASTPASS_ITINERARY_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ItineraryType.PERSONAL_SCHEDULE_ITINERARY_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ItineraryType.NON_BOOKABLE_ITINERARY_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TimeTracker.Type.values().length];
            try {
                iArr2[TimeTracker.Type.DATABASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TimeTracker.Type.SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public MyPlansAnalyticsManager(@NotNull k kVar, @NotNull MyPlansAnalytics myPlansAnalytics) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(myPlansAnalytics, "myPlansAnalytics");
        this.analyticsHelper = kVar;
        this.myPlansAnalytics = myPlansAnalytics;
    }

    private final void recordNewRelicItineraryItemsFetchTime(TimeTracker timeTracker, Double elapsedTime, String environment) {
        HashMap<String, Object> baseAttributes = NewRelicUtils.getBaseAttributes(NewRelicUtils.AttributeValue.ACTION_TYPE_SYSTEM_ERROR, environment);
        Intrinsics.checkNotNull(elapsedTime);
        baseAttributes.put(NewRelicUtils.AttributeName.ATTRIBUTE_PROCESS_DURATION, elapsedTime);
        TimeTracker.Type type = timeTracker != null ? timeTracker.getType() : null;
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i == 1) {
            NewRelic.recordCustomEvent(NewRelicUtils.EventType.EVENT_TYPE_MY_PLANS, NewRelicUtils.EventName.EVENT_NAME_ITINERARY_CACHE_FETCH, baseAttributes);
        } else if (i != 2) {
            LogInstrumentation.e("Error", "Cannot record NewRelic Event, unknown TimeTracker type");
        } else {
            NewRelic.recordCustomEvent(NewRelicUtils.EventType.EVENT_TYPE_MY_PLANS, NewRelicUtils.EventName.EVENT_NAME_ITINERARY_SERVICE_CALL, baseAttributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean trackFiltersApplied$lambda$0(u uVar) {
        MyPlansFilterCategory myPlansFilterCategory = MyPlansFilterCategory.DATE;
        Intrinsics.checkNotNull(uVar);
        return myPlansFilterCategory == uVar.getCategory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean trackFiltersApplied$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean trackFiltersApplied$lambda$2(u uVar) {
        MyPlansFilterCategory myPlansFilterCategory = MyPlansFilterCategory.TYPE;
        Intrinsics.checkNotNull(uVar);
        return myPlansFilterCategory == uVar.getCategory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean trackFiltersApplied$lambda$3(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public void trackActionCancelCTAButton(@NotNull UIEECItem uieecItem) {
        Intrinsics.checkNotNullParameter(uieecItem, "uieecItem");
        this.analyticsHelper.b(MyPlansAnalytics.ACTION_CANCEL_EEC_RESERVATION, this.myPlansAnalytics.getContextInfoForCard(uieecItem));
    }

    public void trackActionConfirmButton(@NotNull UIEECItem uieecItem) {
        Intrinsics.checkNotNullParameter(uieecItem, "uieecItem");
        this.analyticsHelper.b(MyPlansAnalytics.ACTION_CANCEL_EEC_RESERVATION_CONFIRM, this.myPlansAnalytics.getContextInfoForCard(uieecItem));
    }

    public void trackBackAction(int stackLevel) {
        this.analyticsHelper.b(MyPlansAnalytics.ACTION_BACK, this.myPlansAnalytics.getContextForLandingBackAction(stackLevel));
    }

    public void trackClearFilters() {
        this.analyticsHelper.e(MyPlansAnalytics.ACTION_CLEAR_FILTER, new Map.Entry[]{MyPlansAnalytics.LINK_CATEGORY_MY_PLANS});
    }

    public void trackCloseCTAAction() {
        this.analyticsHelper.e(MyPlansAnalytics.ACTION_ADD_PLANS_CLOSE, new Map.Entry[]{MyPlansAnalytics.LINK_CATEGORY_MY_PLANS});
    }

    public void trackFilterDismissed() {
        this.analyticsHelper.e(MyPlansAnalytics.ACTION_DISMISS_FILTER, new Map.Entry[]{MyPlansAnalytics.LINK_CATEGORY_MY_PLANS});
    }

    public void trackFilterOpened() {
        this.analyticsHelper.i(MyPlansAnalytics.STATE_FILTER_OPENED, MyPlansAnalytics.PAGE_NAME, new Map.Entry[0]);
    }

    public void trackFiltersApplied(@NotNull a filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        r1 r1VarA = filter.a();
        e0 e0VarP = e0.p(r1VarA.b());
        final Function1 function1 = new Function1() { // from class: q20.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MyPlansAnalyticsManager.trackFiltersApplied$lambda$0((u) obj));
            }
        };
        p pVarO = e0VarP.o(new t() { // from class: q20.b
            public final boolean apply(Object obj) {
                return MyPlansAnalyticsManager.trackFiltersApplied$lambda$1(function1, obj);
            }
        });
        e0 e0VarP2 = e0.p(r1VarA.b());
        final Function1 function2 = new Function1() { // from class: q20.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MyPlansAnalyticsManager.trackFiltersApplied$lambda$2((u) obj));
            }
        };
        p pVarO2 = e0VarP2.o(new t() { // from class: q20.d
            public final boolean apply(Object obj) {
                return MyPlansAnalyticsManager.trackFiltersApplied$lambda$3(function2, obj);
            }
        });
        this.analyticsHelper.b(MyPlansAnalytics.ACTION_APPLY_FILTER, this.myPlansAnalytics.getFiltersInfo(pVarO.d() ? r1VarA.get(pVarO.c()) : n1.i(), pVarO2.d() ? r1VarA.get(pVarO2.c()) : n1.i()));
    }

    public void trackFiltersButtonClicked() {
        this.analyticsHelper.e(MyPlansAnalytics.ACTION_OPEN_FILTER, new Map.Entry[]{MyPlansAnalytics.LINK_CATEGORY_MY_PLANS});
    }

    public void trackLoadTime(@Nullable TimeTracker timeTracker, @NotNull String environmentId) {
        Intrinsics.checkNotNullParameter(environmentId, "environmentId");
        try {
            long jNanoTime = System.nanoTime();
            Long startTime = timeTracker != null ? timeTracker.getStartTime() : null;
            Intrinsics.checkNotNull(startTime);
            double dLongValue = (jNanoTime - startTime.longValue()) / 1.0E9d;
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put("link.category", MyPlansAnalytics.MY_PLANS);
            mapR.put(timeTracker.getType().toString(), String.valueOf(dLongValue));
            recordNewRelicItineraryItemsFetchTime(timeTracker, Double.valueOf(dLongValue), environmentId);
            this.analyticsHelper.b(MyPlansAnalytics.LOAD_TIMES, mapR);
        } catch (Exception e) {
            LogInstrumentation.e("Error", "Cannot track times with analytics");
            NewRelic.recordHandledException(e);
        }
    }

    public void trackOpenCTAAction() {
        this.analyticsHelper.e(MyPlansAnalytics.ACTION_ADD_PLANS_OPEN, new Map.Entry[]{MyPlansAnalytics.LINK_CATEGORY_MY_PLANS});
    }

    public void trackPlanTappedAction(@NotNull UIItineraryItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.analyticsHelper.b(MyPlansAnalytics.ACTION_PLAN_CARD_TAP, this.myPlansAnalytics.getContextInfoForCard(item));
    }

    public void trackPlansReceived(@NotNull v0<ItineraryItem> plansReceived) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(plansReceived, "plansReceived");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", MyPlansAnalytics.MY_PLANS);
        if (plansReceived.isEmpty()) {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        } else {
            d3 d3VarJ = plansReceived.j();
            Intrinsics.checkNotNullExpressionValue(d3VarJ, "iterator(...)");
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            int i6 = 0;
            while (d3VarJ.hasNext()) {
                ItineraryType itineraryTypeFindType = ItineraryType.findType(((ItineraryItem) d3VarJ.next()).getType());
                switch (itineraryTypeFindType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itineraryTypeFindType.ordinal()]) {
                    case 1:
                        i++;
                        break;
                    case 2:
                        i2++;
                        break;
                    case 3:
                        i3++;
                        break;
                    case 4:
                        i4++;
                        break;
                    case 5:
                        i5++;
                        break;
                    case 6:
                        i6++;
                        break;
                }
            }
            ArrayList arrayListI = n1.i();
            if (i > 0) {
                arrayListI.add("resortres:" + i);
            }
            if (i2 > 0) {
                arrayListI.add("dining:" + i2);
            }
            if (i3 > 0) {
                arrayListI.add("fastPass:" + i3);
            }
            if (i4 > 0) {
                arrayListI.add("note:" + i4);
            }
            if (i5 > 0) {
                arrayListI.add("reminder:" + i5);
            }
            if (i6 > 0) {
                arrayListI.add("Bookable Experience:" + i6);
            }
            mapR.put(MyPlansAnalytics.PLAN_TYPE_KEY, l.k(MyPlansAnalytics.COMMA_SEPARATOR).f(arrayListI));
        }
        mapR.put(MyPlansAnalytics.PLAN_TOTAL_KEY, String.valueOf(i + i2 + i3 + i4 + i5));
        this.analyticsHelper.b(MyPlansAnalytics.ACTION_LOAD_MY_PLANS, mapR);
        this.analyticsHelper.i(MyPlansAnalytics.STATE_MY_PLANS, MyPlansAnalytics.PAGE_NAME, new Map.Entry[0]);
    }

    public void trackStateEECReservation(@NotNull UIEECItem uieecItem) {
        Intrinsics.checkNotNullParameter(uieecItem, "uieecItem");
        this.analyticsHelper.d(MyPlansAnalytics.STATE_EEC_DETAIL, MyPlansAnalytics.PAGE_NAME_EEC, UIItineraryItemUtils.INSTANCE.isDetailScreenDisplayable(uieecItem) ? this.myPlansAnalytics.getContextInfoForCard(uieecItem) : this.analyticsHelper.r());
    }
}
