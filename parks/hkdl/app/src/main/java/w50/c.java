package w50;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import c50.RecommenderGenieDay;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBannerDisplayData;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRecommendedActivities;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.dining.DiningApiClientImpl;
import com.disney.wdpro.service.util.ProfileUtils;
import com.disney.wdpro.support.dashboard.Action;
import d40.RecommenderLLBundleBannerSectionContent;
import dp.g;
import e40.RecommenderPremierBannerSectionContent;
import f40.RecommenderPlanDataContent;
import g40.RecommenderRAActivityContent;
import h40.RecommenderReminderCardContent;
import h50.RecommenderPremierPassBannerDisplayData;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import javax.inject.Provider;
import k40.RecommenderAnalyticsCardClickTypeInfo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import x50.DataLoaded;
import x50.ItineraryError;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\fJ\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\"\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b!\u0010\u001bJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010\u001fJ(\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u00182\u0010\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u0018H\u0082@¢\u0006\u0004\b$\u0010%J\u001c\u0010'\u001a\u0004\u0018\u00010\u00042\b\u0010&\u001a\u0004\u0018\u00010\u0004H\u0082@¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u00020\u00062\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\tH\u0002¢\u0006\u0004\b2\u00103J!\u00108\u001a\u00020\u00062\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J!\u0010;\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010:\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b;\u0010<J&\u0010>\u001a\b\u0012\u0004\u0012\u00020:0\u00182\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010\u0018H\u0082@¢\u0006\u0004\b>\u0010%J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b?\u0010\u001fJ\u000f\u0010@\u001a\u00020\u0002H\u0002¢\u0006\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\t0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR$\u0010[\u001a\u0004\u0018\u00010)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020R0a8F¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020V0U8F¢\u0006\u0006\u001a\u0004\be\u0010f¨\u0006h"}, d2 = {"Lw50/c;", "Landroidx/lifecycle/r1;", "", "useCache", "Ljava/util/Date;", "selectedDate", "", "o0", "(ZLjava/util/Date;)V", "", "displayState", "z0", "(Ljava/lang/String;)V", "F0", "()V", "B0", "recommendedActivityType", "D0", "x0", "Lf40/a;", "s0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lc50/a;", "myDayModel", "", "Le40/a;", "t0", "(Lc50/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "destination", "C0", "(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", "Ld40/a;", "m0", "j0", "bundleBanners", "k0", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", APIConstants.UrlParams.DATE, "I0", "(Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "J0", "(Ljava/util/Date;)J", "Lh40/a;", "v0", "(Lc50/a;)Lh40/a;", "Lc40/d$a;", "reminderType", "deeplink", "A0", "(Lc40/d$a;Ljava/lang/String;)V", "Lw50/d;", "trackingContent", "Lk40/c;", "clickTypeInfo", "H0", "(Lw50/d;Lk40/c;)V", "Lg40/a;", "u0", "(Lc50/a;)Ljava/util/List;", "rACards", "l0", "E0", "w0", "()Z", "Lqm/n;", "crashHelper", "Lqm/n;", "Ly40/a;", "dateTimeUtils", "Ly40/a;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "Ljs/n;", "facilityStatusRepository", "Ljs/n;", "Ljavax/inject/Provider;", "localizedTodayLabelProvider", "Ljavax/inject/Provider;", "Landroidx/lifecycle/r0;", "Ly50/b;", "_myDayStateLiveData", "Landroidx/lifecycle/r0;", "Lkn0/g;", "Ly50/c;", "_events", "Lkn0/g;", "genieDay", "Lc50/a;", "itinerarySelectedDate", "Ljava/lang/Long;", "q0", "()Ljava/lang/Long;", "G0", "(Ljava/lang/Long;)V", "Landroidx/lifecycle/m0;", "r0", "()Landroidx/lifecycle/m0;", "myDayStateLiveData", "n0", "()Lkn0/g;", "events", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderMyDayViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMyDayViewModel.kt\ncom/disney/wdpro/recommender/ui/itinerary/RecommenderMyDayViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,425:1\n1617#2,9:426\n1869#2:435\n1870#2:437\n1626#2:438\n1617#2,9:439\n1869#2:448\n1374#2:449\n1460#2,5:450\n1870#2:456\n1626#2:457\n774#2:458\n865#2,2:459\n1563#2:461\n1634#2,3:462\n1563#2:465\n1634#2,3:466\n774#2:469\n865#2,2:470\n1#3:436\n1#3:455\n*S KotlinDebug\n*F\n+ 1 RecommenderMyDayViewModel.kt\ncom/disney/wdpro/recommender/ui/itinerary/RecommenderMyDayViewModel\n*L\n178#1:426,9\n178#1:435\n178#1:437\n178#1:438\n197#1:439,9\n197#1:448\n198#1:449\n198#1:450,5\n197#1:456\n197#1:457\n222#1:458\n222#1:459,2\n258#1:461\n258#1:462,3\n346#1:465\n346#1:466,3\n366#1:469\n366#1:470,2\n178#1:436\n197#1:455\n*E\n"})
public final class c extends r1 {
    private final kn0.g<y50.c> _events;
    private final r0<y50.b> _myDayStateLiveData;
    private final qm.n crashHelper;
    private final s9.a dateTimeUtils;
    private final js.n facilityStatusRepository;
    private RecommenderGenieDay genieDay;
    private Long itinerarySelectedDate;
    private final Provider<String> localizedTodayLabelProvider;
    private final x time;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$bundleBannerTap$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Action.DeepLink $destination;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Action.DeepLink deepLink, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$destination = deepLink;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new a(this.$destination, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = c.this._events;
                y50.c.NavigateToDeeplink navigateToDeeplink = new y50.c.NavigateToDeeplink(this.$destination.getUrl());
                this.label = 1;
                if (gVar.o(navigateToDeeplink, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {224}, m = "filterLLBundleBanner", n = {"bundleBanners", "genieDayDate", "$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "banner", "it", "$i$a$-let-RecommenderMyDayViewModel$filterLLBundleBanner$2", "$i$f$filter", "$i$f$filterTo", "$i$a$-filter-RecommenderMyDayViewModel$filterLLBundleBanner$2$1", "$i$a$-let-RecommenderMyDayViewModel$filterLLBundleBanner$2$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 1)
    static final class b extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.k0(null, this);
        }
    }

    /* JADX INFO: renamed from: w50.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {367}, m = "filterRecommendedActivities", n = {"rACards", "genieDayDate", "$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "recActivity", "$i$a$-let-RecommenderMyDayViewModel$filterRecommendedActivities$2", "$i$f$filter", "$i$f$filterTo", "$i$a$-filter-RecommenderMyDayViewModel$filterRecommendedActivities$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    static final class C0064c extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C0064c(Continuation<? super C0064c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.l0(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {DiningApiClientImpl.STATUS_CODE_OK}, m = "getBundleBannersContentOrNull", n = {"myDayModel", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "bundleBanner", "productContentId", "facilityIds", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-RecommenderMyDayViewModel$getBundleBannersContentOrNull$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 1)
    static final class d extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.m0(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$getItinerary$1", f = "RecommenderMyDayViewModel.kt", i = {1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {115, 128, 136, 137, 138, 139, 140}, m = "invokeSuspend", n = {"lastSelectedDate", "selectedFormattedDate", "lastSelectedDate", "selectedFormattedDate", "myDayModel", "rACmsContent", "reminderCmsContent", "$i$a$-onSuccess-RecommenderMyDayViewModel$getItinerary$1$1", "lastSelectedDate", "selectedFormattedDate", "myDayModel", "rACmsContent", "reminderCmsContent", "bundleBannersContent", "$i$a$-onSuccess-RecommenderMyDayViewModel$getItinerary$1$1", "lastSelectedDate", "selectedFormattedDate", "myDayModel", "rACmsContent", "reminderCmsContent", "bundleBannersContent", "filteredBundleBanners", "$i$a$-onSuccess-RecommenderMyDayViewModel$getItinerary$1$1", "lastSelectedDate", "selectedFormattedDate", "myDayModel", "rACmsContent", "reminderCmsContent", "bundleBannersContent", "filteredBundleBanners", "filteredRACards", "$i$a$-onSuccess-RecommenderMyDayViewModel$getItinerary$1$1", "lastSelectedDate", "selectedFormattedDate", "myDayModel", "rACmsContent", "reminderCmsContent", "bundleBannersContent", "filteredBundleBanners", "filteredRACards", "premierBannersContent", "$i$a$-onSuccess-RecommenderMyDayViewModel$getItinerary$1$1"}, s = {"L$0", "L$1", "L$0", "L$1", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Date $selectedDate;
        final /* synthetic */ boolean $useCache;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class a extends FunctionReferenceImpl implements Function2<c40.d.a, String, Unit> {
            a(Object obj) {
                super(2, obj, c.class, "onGpReminderCardTapped", "onGpReminderCardTapped(Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;Ljava/lang/String;)V", 0);
            }

            public final void a(c40.d.a aVar, String str) {
                Intrinsics.checkNotNullParameter(aVar, "p0");
                Intrinsics.checkNotNullParameter(str, "p1");
                ((c) ((CallableReference) this).receiver).A0(aVar, str);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((c40.d.a) obj, (String) obj2);
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
            b(Object obj) {
                super(0, obj, c.class, "removeGpReminder", "removeGpReminder()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m300invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m300invoke() {
                ((c) ((CallableReference) this).receiver).F0();
            }
        }

        /* JADX INFO: renamed from: w50.c$e$c, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C0065c extends FunctionReferenceImpl implements Function2<w50.d, RecommenderAnalyticsCardClickTypeInfo, Unit> {
            C0065c(Object obj) {
                super(2, obj, c.class, "trackAnalyticsCardClick", "trackAnalyticsCardClick(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)V", 0);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void a(w50.d dVar, RecommenderAnalyticsCardClickTypeInfo recommenderAnalyticsCardClickTypeInfo) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(recommenderAnalyticsCardClickTypeInfo, "p1");
                ((c) ((CallableReference) this).receiver).H0(dVar, recommenderAnalyticsCardClickTypeInfo);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
                a((w50.d) obj, (RecommenderAnalyticsCardClickTypeInfo) obj2);
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Action.DeepLink, Unit> {
            d(Object obj) {
                super(1, obj, c.class, "rATap", "rATap(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", 0);
            }

            public final void a(Action.DeepLink deepLink) {
                Intrinsics.checkNotNullParameter(deepLink, "p0");
                ((c) ((CallableReference) this).receiver).E0(deepLink);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Action.DeepLink) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: w50.c$e$e, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C0066e extends FunctionReferenceImpl implements Function1<String, Unit> {
            C0066e(Object obj) {
                super(1, obj, c.class, "onRACardRemoveTapped", "onRACardRemoveTapped(Ljava/lang/String;)V", 0);
            }

            public final void a(String str) {
                ((c) ((CallableReference) this).receiver).D0(str);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((String) obj);
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class f extends FunctionReferenceImpl implements Function1<Action.DeepLink, Unit> {
            f(Object obj) {
                super(1, obj, c.class, "bundleBannerTap", "bundleBannerTap(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", 0);
            }

            public final void a(Action.DeepLink deepLink) {
                Intrinsics.checkNotNullParameter(deepLink, "p0");
                ((c) ((CallableReference) this).receiver).j0(deepLink);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Action.DeepLink) obj);
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class g extends FunctionReferenceImpl implements Function1<String, Unit> {
            g(Object obj) {
                super(1, obj, c.class, "onBundleRemoved", "onBundleRemoved(Ljava/lang/String;)V", 0);
            }

            public final void a(String str) {
                ((c) ((CallableReference) this).receiver).z0(str);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((String) obj);
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class h extends FunctionReferenceImpl implements Function1<Action.DeepLink, Unit> {
            h(Object obj) {
                super(1, obj, c.class, "onPremierBannerTap", "onPremierBannerTap(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", 0);
            }

            public final void a(Action.DeepLink deepLink) {
                Intrinsics.checkNotNullParameter(deepLink, "p0");
                ((c) ((CallableReference) this).receiver).C0(deepLink);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Action.DeepLink) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Date date, boolean z, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$selectedDate = date;
            this.$useCache = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new e(this.$selectedDate, this.$useCache, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0194  */
        /* JADX WARN: Code duplicated, block: B:32:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:36:0x0205  */
        /* JADX WARN: Code duplicated, block: B:40:0x0240  */
        /* JADX WARN: Code duplicated, block: B:70:0x034b  */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x02f2, code lost:
        
            if (r2 == r1) goto L57;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objI0;
            Long lBoxLong;
            String strD;
            String str;
            c cVar;
            RecommenderGenieDay recommenderGenieDay;
            Object objM0;
            Date date;
            int i;
            Object obj2;
            RecommenderReminderCardContent recommenderReminderCardContent;
            List list;
            List list2;
            Object objK0;
            RecommenderReminderCardContent recommenderReminderCardContent2;
            List list3;
            Date date2;
            String str2;
            c cVar2;
            Object obj3;
            RecommenderGenieDay recommenderGenieDay2;
            List list4;
            List list5;
            Object objL0;
            List list6;
            List list7;
            Date date3;
            String str3;
            Object obj4;
            List list8;
            RecommenderReminderCardContent recommenderReminderCardContent3;
            List list9;
            Object objT0;
            int i2;
            List list10;
            Date date4;
            Object obj5;
            List list11;
            List list12;
            List list13;
            List list14;
            Object objS0;
            c cVar3;
            String str4;
            List list15;
            List list16;
            RecommenderGenieDay recommenderGenieDay3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    c cVar4 = c.this;
                    Date date5 = this.$selectedDate;
                    this.label = 1;
                    objI0 = cVar4.I0(date5, this);
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objI0 = obj;
                    Date date6 = (Date) objI0;
                    c cVar5 = c.this;
                    if (date6 == null) {
                        Long itinerarySelectedDate = cVar5.getItinerarySelectedDate();
                        lBoxLong = Boxing.boxLong(itinerarySelectedDate != null ? itinerarySelectedDate.longValue() : c.this.dateTimeUtils.f().getTime());
                    } else {
                        lBoxLong = Boxing.boxLong(cVar5.J0(date6));
                    }
                    cVar5.G0(lBoxLong);
                    Long itinerarySelectedDate2 = c.this.getItinerarySelectedDate();
                    if (itinerarySelectedDate2 != null) {
                        c cVar6 = c.this;
                        long jLongValue = itinerarySelectedDate2.longValue();
                        s9.a aVar = cVar6.dateTimeUtils;
                        TimeZone timeZoneT = cVar6.time.t();
                        Intrinsics.checkNotNullExpressionValue(timeZoneT, "getTimeZone(...)");
                        strD = aVar.d(jLongValue, ProfileUtils.BIRTH_DATE_FORMAT, timeZoneT);
                        if (strD == null) {
                            strD = "";
                        }
                    } else {
                        strD = "";
                    }
                    c.O(c.this);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(date6);
                    this.L$1 = strD;
                    this.label = 2;
                    throw null;
                case 2:
                    str = (String) this.L$1;
                    Date date7 = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    Object obj6 = ((Result) obj).unbox-impl();
                    cVar = c.this;
                    if (!Result.isSuccess-impl(obj6)) {
                        c cVar7 = c.this;
                        i0 i0Var = Result.exceptionOrNull-impl(obj6);
                        if (i0Var != null) {
                            cVar7.crashHelper.recordHandledException(o40.a.a(i0Var));
                            if (!(i0Var instanceof i0) || i0Var.c() != 401) {
                                r0 unused = cVar7._myDayStateLiveData;
                                c.Y(cVar7);
                                new ItineraryError(str);
                                throw null;
                            }
                            cVar7._myDayStateLiveData.setValue(y50.b.c.INSTANCE);
                        }
                        return Unit.INSTANCE;
                    }
                    recommenderGenieDay = (RecommenderGenieDay) obj6;
                    cVar.genieDay = recommenderGenieDay;
                    RecommenderGenieDay recommenderGenieDay4 = cVar.genieDay;
                    if (recommenderGenieDay4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                        recommenderGenieDay4 = null;
                    }
                    recommenderGenieDay4.d();
                    RecommenderReminderCardContent recommenderReminderCardContentV0 = cVar.v0(recommenderGenieDay);
                    List listU0 = cVar.u0(recommenderGenieDay);
                    List listFilterNotNull = listU0 != null ? CollectionsKt.filterNotNull(listU0) : null;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(date7);
                    this.L$1 = str;
                    this.L$2 = obj6;
                    this.L$3 = cVar;
                    this.L$4 = recommenderGenieDay;
                    this.L$5 = listFilterNotNull;
                    this.L$6 = recommenderReminderCardContentV0;
                    this.I$0 = 0;
                    this.label = 3;
                    objM0 = cVar.m0(recommenderGenieDay, this);
                    if (objM0 != coroutine_suspended) {
                        date = date7;
                        i = 0;
                        List list17 = listFilterNotNull;
                        obj2 = obj6;
                        recommenderReminderCardContent = recommenderReminderCardContentV0;
                        list = list17;
                        list2 = (List) objM0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(date);
                        this.L$1 = str;
                        this.L$2 = obj2;
                        this.L$3 = cVar;
                        this.L$4 = recommenderGenieDay;
                        this.L$5 = list;
                        this.L$6 = recommenderReminderCardContent;
                        this.L$7 = SpillingKt.nullOutSpilledVariable(list2);
                        this.I$0 = i;
                        this.label = 4;
                        objK0 = cVar.k0(list2, this);
                        if (objK0 != coroutine_suspended) {
                            List list18 = list;
                            recommenderReminderCardContent2 = recommenderReminderCardContent;
                            list3 = list2;
                            date2 = date;
                            str2 = str;
                            cVar2 = cVar;
                            obj3 = obj2;
                            recommenderGenieDay2 = recommenderGenieDay;
                            list4 = list18;
                            list5 = (List) objK0;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(date2);
                            this.L$1 = str2;
                            this.L$2 = obj3;
                            this.L$3 = cVar2;
                            this.L$4 = recommenderGenieDay2;
                            this.L$5 = SpillingKt.nullOutSpilledVariable(list4);
                            this.L$6 = recommenderReminderCardContent2;
                            this.L$7 = SpillingKt.nullOutSpilledVariable(list3);
                            this.L$8 = list5;
                            this.I$0 = i;
                            this.label = 5;
                            objL0 = cVar2.l0(list4, this);
                            if (objL0 != coroutine_suspended) {
                                RecommenderReminderCardContent recommenderReminderCardContent4 = recommenderReminderCardContent2;
                                list6 = list3;
                                list7 = list5;
                                date3 = date2;
                                str3 = str2;
                                obj4 = obj3;
                                list8 = list4;
                                recommenderReminderCardContent3 = recommenderReminderCardContent4;
                                list9 = (List) objL0;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(date3);
                                this.L$1 = str3;
                                this.L$2 = obj4;
                                this.L$3 = cVar2;
                                this.L$4 = recommenderGenieDay2;
                                this.L$5 = SpillingKt.nullOutSpilledVariable(list8);
                                this.L$6 = recommenderReminderCardContent3;
                                this.L$7 = SpillingKt.nullOutSpilledVariable(list6);
                                this.L$8 = list7;
                                this.L$9 = list9;
                                this.I$0 = i;
                                this.label = 6;
                                objT0 = cVar2.t0(recommenderGenieDay2, this);
                                if (objT0 != coroutine_suspended) {
                                    List list19 = list7;
                                    i2 = i;
                                    list10 = list9;
                                    date4 = date3;
                                    obj5 = obj4;
                                    list11 = list8;
                                    list12 = list6;
                                    list13 = list19;
                                    list14 = (List) objT0;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(date4);
                                    this.L$1 = str3;
                                    this.L$2 = obj5;
                                    this.L$3 = cVar2;
                                    this.L$4 = recommenderGenieDay2;
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(list11);
                                    this.L$6 = recommenderReminderCardContent3;
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(list12);
                                    this.L$8 = list13;
                                    this.L$9 = list10;
                                    this.L$10 = list14;
                                    this.I$0 = i2;
                                    this.label = 7;
                                    objS0 = cVar2.s0(this);
                                    if (objS0 != coroutine_suspended) {
                                        cVar3 = cVar2;
                                        str4 = str3;
                                        list15 = list14;
                                        list16 = list13;
                                        recommenderGenieDay3 = recommenderGenieDay2;
                                        List list20 = list10;
                                        RecommenderPlanDataContent recommenderPlanDataContent = (RecommenderPlanDataContent) objS0;
                                        r0 unused2 = cVar3._myDayStateLiveData;
                                        c.Y(cVar3);
                                        a aVar2 = new a(cVar3);
                                        b bVar = new b(cVar3);
                                        C0065c c0065c = new C0065c(cVar3);
                                        d dVar = new d(cVar3);
                                        C0066e c0066e = new C0066e(cVar3);
                                        f fVar = new f(cVar3);
                                        g gVar = new g(cVar3);
                                        h hVar = new h(cVar3);
                                        Object obj7 = cVar3.localizedTodayLabelProvider.get();
                                        Intrinsics.checkNotNullExpressionValue(obj7, "get(...)");
                                        new DataLoaded(recommenderGenieDay3, recommenderReminderCardContent3, aVar2, bVar, c0065c, dVar, c0066e, list20, str4, list16, fVar, gVar, list15, hVar, recommenderPlanDataContent, new TextWithAccessibility((String) obj7, (String) null, 2, (DefaultConstructorMarker) null));
                                        throw null;
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 3:
                    i = this.I$0;
                    recommenderReminderCardContent = (RecommenderReminderCardContent) this.L$6;
                    list = (List) this.L$5;
                    recommenderGenieDay = (RecommenderGenieDay) this.L$4;
                    cVar = (c) this.L$3;
                    obj2 = this.L$2;
                    str = (String) this.L$1;
                    date = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM0 = obj;
                    list2 = (List) objM0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(date);
                    this.L$1 = str;
                    this.L$2 = obj2;
                    this.L$3 = cVar;
                    this.L$4 = recommenderGenieDay;
                    this.L$5 = list;
                    this.L$6 = recommenderReminderCardContent;
                    this.L$7 = SpillingKt.nullOutSpilledVariable(list2);
                    this.I$0 = i;
                    this.label = 4;
                    objK0 = cVar.k0(list2, this);
                    if (objK0 != coroutine_suspended) {
                        List list110 = list;
                        recommenderReminderCardContent2 = recommenderReminderCardContent;
                        list3 = list2;
                        date2 = date;
                        str2 = str;
                        cVar2 = cVar;
                        obj3 = obj2;
                        recommenderGenieDay2 = recommenderGenieDay;
                        list4 = list110;
                        list5 = (List) objK0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(date2);
                        this.L$1 = str2;
                        this.L$2 = obj3;
                        this.L$3 = cVar2;
                        this.L$4 = recommenderGenieDay2;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(list4);
                        this.L$6 = recommenderReminderCardContent2;
                        this.L$7 = SpillingKt.nullOutSpilledVariable(list3);
                        this.L$8 = list5;
                        this.I$0 = i;
                        this.label = 5;
                        objL0 = cVar2.l0(list4, this);
                        if (objL0 != coroutine_suspended) {
                            RecommenderReminderCardContent recommenderReminderCardContent5 = recommenderReminderCardContent2;
                            list6 = list3;
                            list7 = list5;
                            date3 = date2;
                            str3 = str2;
                            obj4 = obj3;
                            list8 = list4;
                            recommenderReminderCardContent3 = recommenderReminderCardContent5;
                            list9 = (List) objL0;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(date3);
                            this.L$1 = str3;
                            this.L$2 = obj4;
                            this.L$3 = cVar2;
                            this.L$4 = recommenderGenieDay2;
                            this.L$5 = SpillingKt.nullOutSpilledVariable(list8);
                            this.L$6 = recommenderReminderCardContent3;
                            this.L$7 = SpillingKt.nullOutSpilledVariable(list6);
                            this.L$8 = list7;
                            this.L$9 = list9;
                            this.I$0 = i;
                            this.label = 6;
                            objT0 = cVar2.t0(recommenderGenieDay2, this);
                            if (objT0 != coroutine_suspended) {
                                List list111 = list7;
                                i2 = i;
                                list10 = list9;
                                date4 = date3;
                                obj5 = obj4;
                                list11 = list8;
                                list12 = list6;
                                list13 = list111;
                                list14 = (List) objT0;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(date4);
                                this.L$1 = str3;
                                this.L$2 = obj5;
                                this.L$3 = cVar2;
                                this.L$4 = recommenderGenieDay2;
                                this.L$5 = SpillingKt.nullOutSpilledVariable(list11);
                                this.L$6 = recommenderReminderCardContent3;
                                this.L$7 = SpillingKt.nullOutSpilledVariable(list12);
                                this.L$8 = list13;
                                this.L$9 = list10;
                                this.L$10 = list14;
                                this.I$0 = i2;
                                this.label = 7;
                                objS0 = cVar2.s0(this);
                                if (objS0 != coroutine_suspended) {
                                    cVar3 = cVar2;
                                    str4 = str3;
                                    list15 = list14;
                                    list16 = list13;
                                    recommenderGenieDay3 = recommenderGenieDay2;
                                    List list21 = list10;
                                    RecommenderPlanDataContent recommenderPlanDataContent2 = (RecommenderPlanDataContent) objS0;
                                    r0 unused3 = cVar3._myDayStateLiveData;
                                    c.Y(cVar3);
                                    a aVar3 = new a(cVar3);
                                    b bVar2 = new b(cVar3);
                                    C0065c c0065c2 = new C0065c(cVar3);
                                    d dVar2 = new d(cVar3);
                                    C0066e c0066e2 = new C0066e(cVar3);
                                    f fVar2 = new f(cVar3);
                                    g gVar2 = new g(cVar3);
                                    h hVar2 = new h(cVar3);
                                    Object obj8 = cVar3.localizedTodayLabelProvider.get();
                                    Intrinsics.checkNotNullExpressionValue(obj8, "get(...)");
                                    new DataLoaded(recommenderGenieDay3, recommenderReminderCardContent3, aVar3, bVar2, c0065c2, dVar2, c0066e2, list21, str4, list16, fVar2, gVar2, list15, hVar2, recommenderPlanDataContent2, new TextWithAccessibility((String) obj8, (String) null, 2, (DefaultConstructorMarker) null));
                                    throw null;
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 4:
                    i = this.I$0;
                    list3 = (List) this.L$7;
                    recommenderReminderCardContent2 = (RecommenderReminderCardContent) this.L$6;
                    list4 = (List) this.L$5;
                    RecommenderGenieDay recommenderGenieDay5 = (RecommenderGenieDay) this.L$4;
                    c cVar8 = (c) this.L$3;
                    Object obj9 = this.L$2;
                    str2 = (String) this.L$1;
                    date2 = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    recommenderGenieDay2 = recommenderGenieDay5;
                    obj3 = obj9;
                    cVar2 = cVar8;
                    objK0 = obj;
                    list5 = (List) objK0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(date2);
                    this.L$1 = str2;
                    this.L$2 = obj3;
                    this.L$3 = cVar2;
                    this.L$4 = recommenderGenieDay2;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(list4);
                    this.L$6 = recommenderReminderCardContent2;
                    this.L$7 = SpillingKt.nullOutSpilledVariable(list3);
                    this.L$8 = list5;
                    this.I$0 = i;
                    this.label = 5;
                    objL0 = cVar2.l0(list4, this);
                    if (objL0 != coroutine_suspended) {
                        RecommenderReminderCardContent recommenderReminderCardContent6 = recommenderReminderCardContent2;
                        list6 = list3;
                        list7 = list5;
                        date3 = date2;
                        str3 = str2;
                        obj4 = obj3;
                        list8 = list4;
                        recommenderReminderCardContent3 = recommenderReminderCardContent6;
                        list9 = (List) objL0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(date3);
                        this.L$1 = str3;
                        this.L$2 = obj4;
                        this.L$3 = cVar2;
                        this.L$4 = recommenderGenieDay2;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(list8);
                        this.L$6 = recommenderReminderCardContent3;
                        this.L$7 = SpillingKt.nullOutSpilledVariable(list6);
                        this.L$8 = list7;
                        this.L$9 = list9;
                        this.I$0 = i;
                        this.label = 6;
                        objT0 = cVar2.t0(recommenderGenieDay2, this);
                        if (objT0 != coroutine_suspended) {
                            List list112 = list7;
                            i2 = i;
                            list10 = list9;
                            date4 = date3;
                            obj5 = obj4;
                            list11 = list8;
                            list12 = list6;
                            list13 = list112;
                            list14 = (List) objT0;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(date4);
                            this.L$1 = str3;
                            this.L$2 = obj5;
                            this.L$3 = cVar2;
                            this.L$4 = recommenderGenieDay2;
                            this.L$5 = SpillingKt.nullOutSpilledVariable(list11);
                            this.L$6 = recommenderReminderCardContent3;
                            this.L$7 = SpillingKt.nullOutSpilledVariable(list12);
                            this.L$8 = list13;
                            this.L$9 = list10;
                            this.L$10 = list14;
                            this.I$0 = i2;
                            this.label = 7;
                            objS0 = cVar2.s0(this);
                            if (objS0 != coroutine_suspended) {
                                cVar3 = cVar2;
                                str4 = str3;
                                list15 = list14;
                                list16 = list13;
                                recommenderGenieDay3 = recommenderGenieDay2;
                                List list22 = list10;
                                RecommenderPlanDataContent recommenderPlanDataContent3 = (RecommenderPlanDataContent) objS0;
                                r0 unused4 = cVar3._myDayStateLiveData;
                                c.Y(cVar3);
                                a aVar4 = new a(cVar3);
                                b bVar3 = new b(cVar3);
                                C0065c c0065c3 = new C0065c(cVar3);
                                d dVar3 = new d(cVar3);
                                C0066e c0066e3 = new C0066e(cVar3);
                                f fVar3 = new f(cVar3);
                                g gVar3 = new g(cVar3);
                                h hVar3 = new h(cVar3);
                                Object obj10 = cVar3.localizedTodayLabelProvider.get();
                                Intrinsics.checkNotNullExpressionValue(obj10, "get(...)");
                                new DataLoaded(recommenderGenieDay3, recommenderReminderCardContent3, aVar4, bVar3, c0065c3, dVar3, c0066e3, list22, str4, list16, fVar3, gVar3, list15, hVar3, recommenderPlanDataContent3, new TextWithAccessibility((String) obj10, (String) null, 2, (DefaultConstructorMarker) null));
                                throw null;
                            }
                        }
                    }
                    return coroutine_suspended;
                case 5:
                    i = this.I$0;
                    list7 = (List) this.L$8;
                    list6 = (List) this.L$7;
                    recommenderReminderCardContent3 = (RecommenderReminderCardContent) this.L$6;
                    list8 = (List) this.L$5;
                    recommenderGenieDay2 = (RecommenderGenieDay) this.L$4;
                    cVar2 = (c) this.L$3;
                    obj4 = this.L$2;
                    str3 = (String) this.L$1;
                    date3 = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objL0 = obj;
                    list9 = (List) objL0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(date3);
                    this.L$1 = str3;
                    this.L$2 = obj4;
                    this.L$3 = cVar2;
                    this.L$4 = recommenderGenieDay2;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(list8);
                    this.L$6 = recommenderReminderCardContent3;
                    this.L$7 = SpillingKt.nullOutSpilledVariable(list6);
                    this.L$8 = list7;
                    this.L$9 = list9;
                    this.I$0 = i;
                    this.label = 6;
                    objT0 = cVar2.t0(recommenderGenieDay2, this);
                    if (objT0 != coroutine_suspended) {
                        List list113 = list7;
                        i2 = i;
                        list10 = list9;
                        date4 = date3;
                        obj5 = obj4;
                        list11 = list8;
                        list12 = list6;
                        list13 = list113;
                        list14 = (List) objT0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(date4);
                        this.L$1 = str3;
                        this.L$2 = obj5;
                        this.L$3 = cVar2;
                        this.L$4 = recommenderGenieDay2;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(list11);
                        this.L$6 = recommenderReminderCardContent3;
                        this.L$7 = SpillingKt.nullOutSpilledVariable(list12);
                        this.L$8 = list13;
                        this.L$9 = list10;
                        this.L$10 = list14;
                        this.I$0 = i2;
                        this.label = 7;
                        objS0 = cVar2.s0(this);
                        if (objS0 != coroutine_suspended) {
                            cVar3 = cVar2;
                            str4 = str3;
                            list15 = list14;
                            list16 = list13;
                            recommenderGenieDay3 = recommenderGenieDay2;
                            List list23 = list10;
                            RecommenderPlanDataContent recommenderPlanDataContent4 = (RecommenderPlanDataContent) objS0;
                            r0 unused5 = cVar3._myDayStateLiveData;
                            c.Y(cVar3);
                            a aVar5 = new a(cVar3);
                            b bVar4 = new b(cVar3);
                            C0065c c0065c4 = new C0065c(cVar3);
                            d dVar4 = new d(cVar3);
                            C0066e c0066e4 = new C0066e(cVar3);
                            f fVar4 = new f(cVar3);
                            g gVar4 = new g(cVar3);
                            h hVar4 = new h(cVar3);
                            Object obj11 = cVar3.localizedTodayLabelProvider.get();
                            Intrinsics.checkNotNullExpressionValue(obj11, "get(...)");
                            new DataLoaded(recommenderGenieDay3, recommenderReminderCardContent3, aVar5, bVar4, c0065c4, dVar4, c0066e4, list23, str4, list16, fVar4, gVar4, list15, hVar4, recommenderPlanDataContent4, new TextWithAccessibility((String) obj11, (String) null, 2, (DefaultConstructorMarker) null));
                            throw null;
                        }
                    }
                    return coroutine_suspended;
                case 6:
                    int i3 = this.I$0;
                    List list24 = (List) this.L$9;
                    list13 = (List) this.L$8;
                    List list25 = (List) this.L$7;
                    RecommenderReminderCardContent recommenderReminderCardContent7 = (RecommenderReminderCardContent) this.L$6;
                    List list26 = (List) this.L$5;
                    RecommenderGenieDay recommenderGenieDay6 = (RecommenderGenieDay) this.L$4;
                    c cVar9 = (c) this.L$3;
                    Object obj12 = this.L$2;
                    String str5 = (String) this.L$1;
                    date4 = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i2 = i3;
                    list10 = list24;
                    list12 = list25;
                    recommenderReminderCardContent3 = recommenderReminderCardContent7;
                    list11 = list26;
                    recommenderGenieDay2 = recommenderGenieDay6;
                    cVar2 = cVar9;
                    obj5 = obj12;
                    str3 = str5;
                    objT0 = obj;
                    list14 = (List) objT0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(date4);
                    this.L$1 = str3;
                    this.L$2 = obj5;
                    this.L$3 = cVar2;
                    this.L$4 = recommenderGenieDay2;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(list11);
                    this.L$6 = recommenderReminderCardContent3;
                    this.L$7 = SpillingKt.nullOutSpilledVariable(list12);
                    this.L$8 = list13;
                    this.L$9 = list10;
                    this.L$10 = list14;
                    this.I$0 = i2;
                    this.label = 7;
                    objS0 = cVar2.s0(this);
                    if (objS0 != coroutine_suspended) {
                        cVar3 = cVar2;
                        str4 = str3;
                        list15 = list14;
                        list16 = list13;
                        recommenderGenieDay3 = recommenderGenieDay2;
                        List list27 = list10;
                        RecommenderPlanDataContent recommenderPlanDataContent5 = (RecommenderPlanDataContent) objS0;
                        r0 unused6 = cVar3._myDayStateLiveData;
                        c.Y(cVar3);
                        a aVar6 = new a(cVar3);
                        b bVar5 = new b(cVar3);
                        C0065c c0065c5 = new C0065c(cVar3);
                        d dVar5 = new d(cVar3);
                        C0066e c0066e5 = new C0066e(cVar3);
                        f fVar5 = new f(cVar3);
                        g gVar5 = new g(cVar3);
                        h hVar5 = new h(cVar3);
                        Object obj13 = cVar3.localizedTodayLabelProvider.get();
                        Intrinsics.checkNotNullExpressionValue(obj13, "get(...)");
                        new DataLoaded(recommenderGenieDay3, recommenderReminderCardContent3, aVar6, bVar5, c0065c5, dVar5, c0066e5, list27, str4, list16, fVar5, gVar5, list15, hVar5, recommenderPlanDataContent5, new TextWithAccessibility((String) obj13, (String) null, 2, (DefaultConstructorMarker) null));
                        throw null;
                    }
                    return coroutine_suspended;
                case 7:
                    List list28 = (List) this.L$10;
                    list10 = (List) this.L$9;
                    List list29 = (List) this.L$8;
                    RecommenderReminderCardContent recommenderReminderCardContent8 = (RecommenderReminderCardContent) this.L$6;
                    RecommenderGenieDay recommenderGenieDay7 = (RecommenderGenieDay) this.L$4;
                    cVar3 = (c) this.L$3;
                    String str6 = (String) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    recommenderReminderCardContent3 = recommenderReminderCardContent8;
                    recommenderGenieDay3 = recommenderGenieDay7;
                    objS0 = obj;
                    list15 = list28;
                    list16 = list29;
                    str4 = str6;
                    List list210 = list10;
                    RecommenderPlanDataContent recommenderPlanDataContent6 = (RecommenderPlanDataContent) objS0;
                    r0 unused7 = cVar3._myDayStateLiveData;
                    c.Y(cVar3);
                    a aVar7 = new a(cVar3);
                    b bVar6 = new b(cVar3);
                    C0065c c0065c6 = new C0065c(cVar3);
                    d dVar6 = new d(cVar3);
                    C0066e c0066e6 = new C0066e(cVar3);
                    f fVar6 = new f(cVar3);
                    g gVar6 = new g(cVar3);
                    h hVar6 = new h(cVar3);
                    Object obj14 = cVar3.localizedTodayLabelProvider.get();
                    Intrinsics.checkNotNullExpressionValue(obj14, "get(...)");
                    new DataLoaded(recommenderGenieDay3, recommenderReminderCardContent3, aVar7, bVar6, c0065c6, dVar6, c0066e6, list210, str4, list16, fVar6, gVar6, list15, hVar6, recommenderPlanDataContent6, new TextWithAccessibility((String) obj14, (String) null, 2, (DefaultConstructorMarker) null));
                    throw null;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {}, l = {173}, m = "getPlanData", n = {}, s = {}, v = 1)
    static final class f extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.s0(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {179}, m = "getPremierBannerContentOrNull", n = {"myDayModel", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "premierPassBanner", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-RecommenderMyDayViewModel$getPremierBannerContentOrNull$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 1)
    static final class g extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.t0(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {406}, m = "invokeSuspend", n = {"$this$forEach$iv", "element$iv", "waitTimeInfo", "$this$forEach$iv", "element$iv", "itineraryItem", "$i$f$forEach", "$i$a$-forEach-RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1", "$i$f$forEach", "$i$a$-forEach-RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    @SourceDebugExtension({"SMAP\nRecommenderMyDayViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMyDayViewModel.kt\ncom/disney/wdpro/recommender/ui/itinerary/RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,425:1\n1869#2:426\n1869#2,2:427\n1870#2:429\n*S KotlinDebug\n*F\n+ 1 RecommenderMyDayViewModel.kt\ncom/disney/wdpro/recommender/ui/itinerary/RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1\n*L\n403#1:426\n404#1:427,2\n403#1:429\n*E\n"})
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ dp.g<WaitTimeInfo> $waitTimes;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ c this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {407}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ c this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = cVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    kn0.g gVar = this.this$0._events;
                    y50.c.b bVar = y50.c.b.INSTANCE;
                    this.label = 1;
                    if (gVar.o(bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(dp.g<WaitTimeInfo> gVar, c cVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.$waitTimes = gVar;
            this.this$0 = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.$waitTimes, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            dp.g<WaitTimeInfo> gVar = this.$waitTimes;
            if (gVar != null) {
                c cVar = this.this$0;
                for (WaitTimeInfo waitTimeInfo : gVar) {
                    RecommenderGenieDay recommenderGenieDay = cVar.genieDay;
                    if (recommenderGenieDay == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                        recommenderGenieDay = null;
                    }
                    recommenderGenieDay.getItinerary();
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onBundleRemoved$1", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0}, l = {235}, m = "invokeSuspend", n = {APIConstants.UrlParams.DATE, "type", "$i$a$-let-RecommenderMyDayViewModel$onBundleRemoved$1$1", "$i$a$-let-RecommenderMyDayViewModel$onBundleRemoved$1$1$1"}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 1)
    static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $displayState;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, Continuation<? super i> continuation) {
            super(2, continuation);
            this.$displayState = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new i(this.$displayState, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderGenieDay recommenderGenieDay = c.this.genieDay;
                if (recommenderGenieDay == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                    recommenderGenieDay = null;
                }
                recommenderGenieDay.getItinerary();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onNewUser$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {375, 376}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new j(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c.K(c.this);
                this.label = 1;
                throw null;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            c.J(c.this);
            this.label = 2;
            throw null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onPremierBannerTap$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Action.DeepLink $destination;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Action.DeepLink deepLink, Continuation<? super k> continuation) {
            super(2, continuation);
            this.$destination = deepLink;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new k(this.$destination, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = c.this._events;
                y50.c.NavigateToDeeplink navigateToDeeplink = new y50.c.NavigateToDeeplink(this.$destination.getUrl());
                this.label = 1;
                if (gVar.o(navigateToDeeplink, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$onRACardRemoveTapped$1", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0}, l = {384}, m = "invokeSuspend", n = {APIConstants.UrlParams.DATE, "type", "$i$a$-let-RecommenderMyDayViewModel$onRACardRemoveTapped$1$1", "$i$a$-let-RecommenderMyDayViewModel$onRACardRemoveTapped$1$1$1"}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 1)
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $recommendedActivityType;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str, Continuation<? super l> continuation) {
            super(2, continuation);
            this.$recommendedActivityType = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new l(this.$recommendedActivityType, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderGenieDay recommenderGenieDay = c.this.genieDay;
                if (recommenderGenieDay == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                    recommenderGenieDay = null;
                }
                recommenderGenieDay.getItinerary();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$rATap$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {392}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Action.DeepLink $destination;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(Action.DeepLink deepLink, Continuation<? super m> continuation) {
            super(2, continuation);
            this.$destination = deepLink;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new m(this.$destination, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = c.this._events;
                y50.c.NavigateToDeeplink navigateToDeeplink = new y50.c.NavigateToDeeplink(this.$destination.getUrl());
                this.label = 1;
                if (gVar.o(navigateToDeeplink, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            c.Q(c.this);
            this.$destination.getUrl();
            throw null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$removeGpReminder$1", f = "RecommenderMyDayViewModel.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class n extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocalDate $genieDate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(LocalDate localDate, Continuation<? super n> continuation) {
            super(2, continuation);
            this.$genieDate = localDate;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new n(this.$genieDate, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c.U(c.this);
                d50.a aVar = d50.a.GENIE_PLUS;
                this.label = 1;
                throw null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = ((Result) obj).unbox-impl();
            c cVar = c.this;
            Throwable th = Result.exceptionOrNull-impl(obj2);
            if (th != null) {
                cVar.crashHelper.recordHandledException(th instanceof Exception ? (Exception) th : new Exception(th));
            }
            c.p0(c.this, false, null, 3, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel", f = "RecommenderMyDayViewModel.kt", i = {0, 0}, l = {244}, m = "useOnBoardedDate", n = {APIConstants.UrlParams.DATE, "onboardedDate"}, s = {"L$0", "L$1"}, v = 1)
    static final class o extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        o(Continuation<? super o> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.I0(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A0(c40.d.a reminderType, String deeplink) {
        try {
            if (this.genieDay == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genieDay");
            }
            throw null;
        } catch (Exception e2) {
            this.crashHelper.recordHandledException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C0(Action.DeepLink destination) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new k(destination, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E0(Action.DeepLink destination) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new m(destination, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void H0(w50.d trackingContent, RecommenderAnalyticsCardClickTypeInfo clickTypeInfo) throws NoWhenBranchMatchedException {
        if (trackingContent != null) {
            RecommenderGenieDay recommenderGenieDay = null;
            if (trackingContent instanceof w50.d.RACardTrackingContent) {
                throw null;
            }
            if (trackingContent instanceof w50.d.C0067d) {
                RecommenderGenieDay recommenderGenieDay2 = this.genieDay;
                if (recommenderGenieDay2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                } else {
                    recommenderGenieDay = recommenderGenieDay2;
                }
                recommenderGenieDay.b();
                return;
            }
            if (trackingContent instanceof w50.d.PremierBannerTrackingContent) {
                throw null;
            }
            if (!(trackingContent instanceof w50.d.BundleBannerTrackingContent)) {
                throw new NoWhenBranchMatchedException();
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I0(Date date, Continuation<? super Date> continuation) {
        o oVar;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i2 = oVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.label = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(continuation);
            }
        } else {
            oVar = new o(continuation);
        }
        Object obj = oVar.result;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = oVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) oVar.L$1;
        ResultKt.throwOnFailure(obj);
        return k50.a.a(this.dateTimeUtils, str, null, 2, null);
    }

    public static final /* synthetic */ com.disney.wdpro.recommender.domain.lightning_lane_banners.a J(c cVar) {
        cVar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long J0(Date date) {
        return this.dateTimeUtils.e(date).before(this.dateTimeUtils.f()) ? this.dateTimeUtils.f().getTime() : date.getTime();
    }

    public static final /* synthetic */ com.disney.wdpro.recommender.domain.recommended_activities.a K(c cVar) {
        cVar.getClass();
        return null;
    }

    public static final /* synthetic */ f50.a O(c cVar) {
        cVar.getClass();
        return null;
    }

    public static final /* synthetic */ z50.a Q(c cVar) {
        cVar.getClass();
        return null;
    }

    public static final /* synthetic */ e50.a U(c cVar) {
        cVar.getClass();
        return null;
    }

    public static final /* synthetic */ com.disney.wdpro.recommender.domain.lightning_lane_banners.b W(c cVar) {
        cVar.getClass();
        return null;
    }

    public static final /* synthetic */ com.disney.wdpro.recommender.domain.recommended_activities.b X(c cVar) {
        cVar.getClass();
        return null;
    }

    public static final /* synthetic */ o50.a Y(c cVar) {
        cVar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0(Action.DeepLink destination) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(destination, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k0(List<RecommenderLLBundleBannerSectionContent> list, Continuation<? super List<RecommenderLLBundleBannerSectionContent>> continuation) {
        b bVar;
        List listEmptyList;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.label = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.result;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.label;
        RecommenderGenieDay recommenderGenieDay = null;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            RecommenderGenieDay recommenderGenieDay2 = this.genieDay;
            if (recommenderGenieDay2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genieDay");
            } else {
                recommenderGenieDay = recommenderGenieDay2;
            }
            recommenderGenieDay.getItinerary();
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = bVar.I$2;
            int i5 = bVar.I$1;
            int i6 = bVar.I$0;
            Object next = bVar.L$6;
            Iterator it = (Iterator) bVar.L$5;
            Collection collection = (Collection) bVar.L$4;
            Iterable iterable = (Iterable) bVar.L$3;
            Iterable iterable2 = (Iterable) bVar.L$2;
            LocalDate localDate = (LocalDate) bVar.L$1;
            List list2 = (List) bVar.L$0;
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            while (true) {
                if (zBooleanValue) {
                    collection.add(next);
                }
                if (it.hasNext()) {
                    next = it.next();
                    RecommenderLLBundleBannerSectionContent recommenderLLBundleBannerSectionContent = (RecommenderLLBundleBannerSectionContent) next;
                    if (recommenderLLBundleBannerSectionContent != null) {
                        recommenderLLBundleBannerSectionContent.getDisplayState().name();
                        bVar.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                        bVar.L$1 = localDate;
                        bVar.L$2 = SpillingKt.nullOutSpilledVariable(iterable2);
                        bVar.L$3 = SpillingKt.nullOutSpilledVariable(iterable);
                        bVar.L$4 = collection;
                        bVar.L$5 = it;
                        bVar.L$6 = next;
                        bVar.L$7 = SpillingKt.nullOutSpilledVariable(recommenderLLBundleBannerSectionContent);
                        bVar.L$8 = SpillingKt.nullOutSpilledVariable(recommenderLLBundleBannerSectionContent);
                        bVar.I$0 = i6;
                        bVar.I$1 = i5;
                        bVar.I$2 = i4;
                        bVar.I$3 = 0;
                        bVar.I$4 = 0;
                        bVar.label = 1;
                        throw null;
                    }
                    zBooleanValue = false;
                } else {
                    List list3 = (List) collection;
                    if (list3 == null || (listEmptyList = CollectionsKt.filterNotNull(list3)) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (listEmptyList != null) {
                        return listEmptyList;
                    }
                }
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object l0(List<RecommenderRAActivityContent> list, Continuation<? super List<RecommenderRAActivityContent>> continuation) {
        C0064c c0064c;
        if (continuation instanceof C0064c) {
            c0064c = (C0064c) continuation;
            int i2 = c0064c.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0064c.label = i2 - Integer.MIN_VALUE;
            } else {
                c0064c = new C0064c(continuation);
            }
        } else {
            c0064c = new C0064c(continuation);
        }
        C0064c c0064c2 = c0064c;
        Object obj = c0064c2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0064c2.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            RecommenderGenieDay recommenderGenieDay = this.genieDay;
            if (recommenderGenieDay == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                recommenderGenieDay = null;
            }
            recommenderGenieDay.getItinerary();
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = c0064c2.I$2;
            int i5 = c0064c2.I$1;
            int i6 = c0064c2.I$0;
            Object obj2 = c0064c2.L$6;
            Iterator it = (Iterator) c0064c2.L$5;
            Collection collection = (Collection) c0064c2.L$4;
            Iterable iterable = (Iterable) c0064c2.L$3;
            Iterable iterable2 = (Iterable) c0064c2.L$2;
            LocalDate localDate = (LocalDate) c0064c2.L$1;
            List list2 = (List) c0064c2.L$0;
            ResultKt.throwOnFailure(obj);
            while (true) {
                if (((Boolean) obj).booleanValue()) {
                    collection.add(obj2);
                }
                if (!it.hasNext()) {
                    List listEmptyList = (List) collection;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (listEmptyList == null) {
                        break;
                    }
                    return listEmptyList;
                }
                Object next = it.next();
                RecommenderRAActivityContent recommenderRAActivityContent = (RecommenderRAActivityContent) next;
                String recommendedActivityType = recommenderRAActivityContent.getRecommendedActivityType();
                c0064c2.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                c0064c2.L$1 = localDate;
                c0064c2.L$2 = SpillingKt.nullOutSpilledVariable(iterable2);
                c0064c2.L$3 = SpillingKt.nullOutSpilledVariable(iterable);
                c0064c2.L$4 = collection;
                c0064c2.L$5 = it;
                c0064c2.L$6 = next;
                c0064c2.L$7 = SpillingKt.nullOutSpilledVariable(recommenderRAActivityContent);
                c0064c2.I$0 = i6;
                c0064c2.I$1 = i5;
                c0064c2.I$2 = i4;
                c0064c2.I$3 = 0;
                c0064c2.label = 1;
                Object objB = com.disney.wdpro.recommender.domain.recommended_activities.c.b(null, localDate, false, recommendedActivityType, c0064c2, 2, null);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj2 = next;
                obj = objB;
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList, java.util.Collection] */
    public final Object m0(RecommenderGenieDay recommenderGenieDay, Continuation<? super List<RecommenderLLBundleBannerSectionContent>> continuation) throws Throwable {
        d dVar;
        Throwable th;
        List<RecommenderLLBannerDisplayData> list;
        Collection arrayList;
        Iterator it;
        RecommenderGenieDay recommenderGenieDay2;
        Iterable iterable;
        Iterable iterable2;
        int i2;
        int i3;
        int i4;
        ?? arrayList2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i5 = dVar.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                dVar.label = i5 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.result;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = dVar.label;
        if (i6 == 0) {
            th = null;
            ResultKt.throwOnFailure(obj);
            List<RecommenderLLBannerDisplayData> listA = recommenderGenieDay.a();
            if (listA == null) {
                return null;
            }
            list = listA;
            arrayList = new ArrayList();
            it = list.iterator();
            recommenderGenieDay2 = recommenderGenieDay;
            iterable = list;
            iterable2 = iterable;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = dVar.I$2;
            i3 = dVar.I$1;
            i4 = dVar.I$0;
            it = (Iterator) dVar.L$5;
            list = (Iterable) dVar.L$4;
            arrayList = (Collection) dVar.L$3;
            iterable = (Iterable) dVar.L$2;
            iterable2 = (Iterable) dVar.L$1;
            recommenderGenieDay2 = (RecommenderGenieDay) dVar.L$0;
            ResultKt.throwOnFailure(obj);
            Object obj2 = ((Result) obj).unbox-impl();
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            th = null;
            if (th2 != null) {
                this.crashHelper.recordHandledException(o40.a.a(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            RecommenderLLBundleBannerSectionContent recommenderLLBundleBannerSectionContent = (RecommenderLLBundleBannerSectionContent) obj2;
            if (recommenderLLBundleBannerSectionContent != null) {
                arrayList.add(recommenderLLBundleBannerSectionContent);
            }
        }
        if (!it.hasNext()) {
            return (List) arrayList;
        }
        Object next = it.next();
        RecommenderLLBannerDisplayData recommenderLLBannerDisplayData = (RecommenderLLBannerDisplayData) next;
        List<RecommenderLLBannerDisplayData.LightningLaneBundleDisplay> listB = recommenderLLBannerDisplayData.b();
        if (listB != null) {
            arrayList2 = new ArrayList();
            Iterator it2 = listB.iterator();
            while (it2.hasNext()) {
                CollectionsKt.addAll((Collection) arrayList2, ((RecommenderLLBannerDisplayData.LightningLaneBundleDisplay) it2.next()).a());
            }
        } else {
            arrayList2 = th;
        }
        String productContentId = recommenderLLBannerDisplayData.getProductContentId();
        recommenderLLBannerDisplayData.getBannerState();
        w0();
        dVar.L$0 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay2);
        dVar.L$1 = SpillingKt.nullOutSpilledVariable(iterable2);
        dVar.L$2 = SpillingKt.nullOutSpilledVariable(iterable);
        dVar.L$3 = arrayList;
        dVar.L$4 = SpillingKt.nullOutSpilledVariable(list);
        dVar.L$5 = it;
        dVar.L$6 = SpillingKt.nullOutSpilledVariable(next);
        dVar.L$7 = SpillingKt.nullOutSpilledVariable(next);
        dVar.L$8 = SpillingKt.nullOutSpilledVariable(recommenderLLBannerDisplayData);
        dVar.L$9 = SpillingKt.nullOutSpilledVariable(productContentId);
        dVar.L$10 = SpillingKt.nullOutSpilledVariable((Object) arrayList2);
        dVar.I$0 = i4;
        dVar.I$1 = i3;
        dVar.I$2 = i2;
        dVar.I$3 = 0;
        dVar.I$4 = 0;
        dVar.label = 1;
        throw th;
    }

    public static /* synthetic */ void p0(c cVar, boolean z, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            date = null;
        }
        cVar.o0(z, date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s0(Continuation<? super RecommenderPlanDataContent> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.label = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.result;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            fVar.label = 1;
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Object obj2 = ((Result) obj).unbox-impl();
        if (Result.isFailure-impl(obj2)) {
            return null;
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t0(RecommenderGenieDay recommenderGenieDay, Continuation<? super List<RecommenderPremierBannerSectionContent>> continuation) {
        g gVar;
        List<RecommenderPremierPassBannerDisplayData> list;
        Collection arrayList;
        Iterator it;
        int i2;
        int i3;
        int i4;
        Iterable iterable;
        Iterable iterable2;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i5 = gVar.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                gVar.label = i5 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object obj = gVar.result;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = gVar.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            List<RecommenderPremierPassBannerDisplayData> listE = recommenderGenieDay.e();
            if (listE == null) {
                return null;
            }
            list = listE;
            arrayList = new ArrayList();
            it = list.iterator();
            i2 = 0;
            i3 = 0;
            i4 = 0;
            iterable = list;
            iterable2 = iterable;
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i7 = gVar.I$2;
            i3 = gVar.I$1;
            i4 = gVar.I$0;
            it = (Iterator) gVar.L$5;
            list = (Iterable) gVar.L$4;
            arrayList = (Collection) gVar.L$3;
            iterable = (Iterable) gVar.L$2;
            iterable2 = (Iterable) gVar.L$1;
            RecommenderGenieDay recommenderGenieDay2 = (RecommenderGenieDay) gVar.L$0;
            ResultKt.throwOnFailure(obj);
            Object obj2 = ((Result) obj).unbox-impl();
            Throwable th = Result.exceptionOrNull-impl(obj2);
            if (th != null) {
                this.crashHelper.recordHandledException(o40.a.a(th));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            RecommenderPremierBannerSectionContent recommenderPremierBannerSectionContent = (RecommenderPremierBannerSectionContent) obj2;
            if (recommenderPremierBannerSectionContent != null) {
                arrayList.add(recommenderPremierBannerSectionContent);
            }
            i2 = i7;
            recommenderGenieDay = recommenderGenieDay2;
        }
        if (!it.hasNext()) {
            return (List) arrayList;
        }
        Object next = it.next();
        RecommenderPremierPassBannerDisplayData recommenderPremierPassBannerDisplayData = (RecommenderPremierPassBannerDisplayData) next;
        recommenderPremierPassBannerDisplayData.getProductContentId();
        recommenderPremierPassBannerDisplayData.getIsDayOf();
        gVar.L$0 = SpillingKt.nullOutSpilledVariable(recommenderGenieDay);
        gVar.L$1 = SpillingKt.nullOutSpilledVariable(iterable2);
        gVar.L$2 = SpillingKt.nullOutSpilledVariable(iterable);
        gVar.L$3 = arrayList;
        gVar.L$4 = SpillingKt.nullOutSpilledVariable(list);
        gVar.L$5 = it;
        gVar.L$6 = SpillingKt.nullOutSpilledVariable(next);
        gVar.L$7 = SpillingKt.nullOutSpilledVariable(next);
        gVar.L$8 = SpillingKt.nullOutSpilledVariable(recommenderPremierPassBannerDisplayData);
        gVar.I$0 = i4;
        gVar.I$1 = i3;
        gVar.I$2 = i2;
        gVar.I$3 = 0;
        gVar.I$4 = 0;
        gVar.label = 1;
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RecommenderRAActivityContent> u0(RecommenderGenieDay myDayModel) {
        List<RecommenderRecommendedActivities> listF = myDayModel.f();
        Object obj = null;
        if (listF == null) {
            return null;
        }
        List<RecommenderRecommendedActivities> list = listF;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        RecommenderRecommendedActivities recommenderRecommendedActivities = (RecommenderRecommendedActivities) it.next();
        if (recommenderRecommendedActivities.getOnboardingActivityType() != null) {
            String type = recommenderRecommendedActivities.getType();
            String onboardingActivityType = recommenderRecommendedActivities.getOnboardingActivityType();
            StringBuilder sb = new StringBuilder();
            sb.append(type);
            sb.append(".");
            sb.append(onboardingActivityType);
        } else {
            recommenderRecommendedActivities.getType();
        }
        recommenderRecommendedActivities.b();
        obj.getClass();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecommenderReminderCardContent v0(RecommenderGenieDay myDayModel) {
        myDayModel.b();
        return null;
    }

    private final boolean w0() {
        x xVar = this.time;
        Long l2 = this.itinerarySelectedDate;
        return xVar.z(l2 != null ? l2.longValue() : this.dateTimeUtils.f().getTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(c cVar, dp.g gVar) {
        if (cVar.genieDay != null) {
            kotlinx.coroutines.i.d(s1.a(cVar), g1.b(), (kotlinx.coroutines.r0) null, new h(gVar, cVar, null), 2, (Object) null);
        }
    }

    public final void B0() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new j(null), 3, (Object) null);
    }

    public final void D0(String recommendedActivityType) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new l(recommendedActivityType, null), 3, (Object) null);
    }

    public final void F0() {
        RecommenderGenieDay recommenderGenieDay = this.genieDay;
        if (recommenderGenieDay == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genieDay");
            recommenderGenieDay = null;
        }
        recommenderGenieDay.getItinerary();
    }

    public final void G0(Long l2) {
        this.itinerarySelectedDate = l2;
    }

    public final kn0.g<y50.c> n0() {
        return this._events;
    }

    public final void o0(boolean useCache, Date selectedDate) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(selectedDate, useCache, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public final Long getItinerarySelectedDate() {
        return this.itinerarySelectedDate;
    }

    public final m0<y50.b> r0() {
        return this._myDayStateLiveData;
    }

    public final void x0() {
        try {
            this.facilityStatusRepository.a().V(new dp.a() { // from class: w50.b
                public final void a(Object obj) {
                    c.y0(this.a, (g) obj);
                }
            });
        } catch (Exception e2) {
            this.crashHelper.recordHandledException(e2);
        }
    }

    public final void z0(String displayState) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new i(displayState, null), 3, (Object) null);
    }
}
