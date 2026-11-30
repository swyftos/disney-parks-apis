package com.disney.wdpro.support.bottombar;

import android.os.Bundle;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.google.common.collect.v0;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 G2\u00020\u0001:\u0002HIBC\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\"0!¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\"0%¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030(0!¢\u0006\u0004\b)\u0010$J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130*¢\u0006\u0004\b+\u0010,J\u001b\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110/2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0015¢\u0006\u0004\b2\u00103R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00104R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00105R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00106R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00107R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00108R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00109R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030(0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R&\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00130*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R&\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\"0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/disney/wdpro/support/bottombar/a;", "Landroidx/lifecycle/r1;", "Lcom/google/common/collect/v0;", "Lcom/disney/wdpro/support/bottombar/k;", "itms", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/support/bottombar/i0$a;", "strategyType", "Lcom/disney/wdpro/support/bottombar/x;", "configSource", "<init>", "(Lcom/google/common/collect/v0;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/support/badging/u;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/support/bottombar/i0$a;Lcom/disney/wdpro/support/bottombar/x;)V", "", a.STATE_POSITION, "", "navigate", "", "x", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "(IZ)V", "B", "Landroid/os/Bundle;", "saveState", "()Landroid/os/Bundle;", "state", "A", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/r0;", "Lkotlin/Pair;", "C", "()Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "z", "()Lcom/disney/wdpro/commons/livedata/b;", "", "y", "Landroidx/lifecycle/m0;", "u", "()Landroidx/lifecycle/m0;", "", "subscriber", "Lzm0/i;", "v", "(Ljava/lang/String;)Lzm0/i;", "D", "()V", "Lcom/google/common/collect/v0;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/support/badging/u;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/support/bottombar/i0$a;", "Lcom/disney/wdpro/support/bottombar/x;", "items", "Landroidx/lifecycle/r0;", "selectedTabBarItem", "badgeInBottomBar", "Landroidx/lifecycle/m0;", "navigateTo", "Lcom/disney/wdpro/commons/livedata/b;", "updatingTabsLegacy", "Z", "Lzm0/c0;", "Lcom/disney/wdpro/support/bottombar/a$c;", "tripExploreSelectionEvents", "Lzm0/c0;", "Companion", "b", "c", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomBarViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomBarViewModel.kt\ncom/disney/wdpro/support/bottombar/BottomBarViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,220:1\n1#2:221\n*E\n"})
public final class a extends r1 {

    @NotNull
    private static final String NOTIFICATION_BADGE_IMPRESSION_SUFFIX = "_notifications_badge_impression";

    @NotNull
    private static final String STATE_POSITION = "position";
    public static final int TAB_ACTION_SHEET = 2;
    public static final int TAB_FINDER = 1;
    public static final int TAB_HOME = 0;
    public static final int TAB_MORE = 4;
    public static final int TAB_SEARCH = 3;
    private static boolean hasTrackedNotificationBadgeImpression;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final com.disney.wdpro.support.badging.u badgeCounterViewModel;

    @NotNull
    private final androidx.lifecycle.m0<Boolean> badgeInBottomBar;

    @NotNull
    private final x configSource;

    @NotNull
    private final r0<List<k>> items;

    @NotNull
    private final v0<k> itms;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Pair<Integer, k>> navigateTo;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @NotNull
    private final r0<Pair<Integer, k>> selectedTabBarItem;

    @NotNull
    private final i0.a strategyType;

    @NotNull
    private final zm0.c0<TabSelectionEvent> tripExploreSelectionEvents;
    private boolean updatingTabsLegacy;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomBarViewModel$1", f = "BottomBarViewModel.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0003a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class C0004a<T> implements zm0.j {
            final /* synthetic */ a this$0;

            C0004a(a aVar) {
                this.this$0 = aVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(TabSelectionEvent tabSelectionEvent, Continuation<? super Unit> continuation) {
                Object objX = this.this$0.x(tabSelectionEvent.getPosition(), tabSelectionEvent.getNavigate(), continuation);
                return objX == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objX : Unit.INSTANCE;
            }
        }

        C0003a(Continuation<? super C0003a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0003a(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.c0 c0Var = a.this.tripExploreSelectionEvents;
                C0004a c0004a = new C0004a(a.this);
                this.label = 1;
                if (c0Var.collect(c0004a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/bottombar/a$c;", "", "", a.STATE_POSITION, "", "navigate", "<init>", "(IZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "b", "Z", "a", "()Z", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class TabSelectionEvent {
        private final boolean navigate;
        private final int position;

        public TabSelectionEvent(int i, boolean z) {
            this.position = i;
            this.navigate = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getNavigate() {
            return this.navigate;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TabSelectionEvent)) {
                return false;
            }
            TabSelectionEvent tabSelectionEvent = (TabSelectionEvent) other;
            return this.position == tabSelectionEvent.position && this.navigate == tabSelectionEvent.navigate;
        }

        public int hashCode() {
            return (Integer.hashCode(this.position) * 31) + Boolean.hashCode(this.navigate);
        }

        @NotNull
        public String toString() {
            return "TabSelectionEvent(position=" + this.position + ", navigate=" + this.navigate + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[i0.a.values().length];
            try {
                iArr[i0.a.TRIP_EXPLORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i0.a.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lzm0/j;", "", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomBarViewModel$getMessages$1", f = "BottomBarViewModel.kt", i = {0, 1}, l = {191, 191}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<zm0.j<? super Integer>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $subscriber;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$subscriber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = a.this.new e(this.$subscriber, continuation);
            eVar.L$0 = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
        
            if (r2.emit(r7, r6) == r1) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            zm0.j jVar;
            zm0.j jVar2 = (zm0.j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    jVar = (zm0.j) this.L$1;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.support.badging.u uVar = a.this.badgeCounterViewModel;
            String str = this.$subscriber;
            this.L$0 = SpillingKt.nullOutSpilledVariable(jVar2);
            this.L$1 = jVar2;
            this.label = 1;
            obj = uVar.M(str, this);
            if (obj != coroutine_suspended) {
                jVar = jVar2;
            }
            return coroutine_suspended;
            this.L$0 = SpillingKt.nullOutSpilledVariable(jVar2);
            this.L$1 = null;
            this.label = 2;
        }

        public final Object invoke(zm0.j<? super Integer> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomBarViewModel", f = "BottomBarViewModel.kt", i = {0, 0}, l = {125}, m = "handleTripExploreTabSelection", n = {a.STATE_POSITION, "navigate"}, s = {"I$0", "Z$0"}, v = 1)
    static final class f extends ContinuationImpl {
        int I$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.x(0, false, this);
        }
    }

    @Inject
    public a(@NotNull v0<k> v0Var, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.support.badging.u uVar, @NotNull com.disney.wdpro.commons.n nVar, @NotNull i0.a aVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(v0Var, "itms");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(uVar, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "strategyType");
        Intrinsics.checkNotNullParameter(xVar, "configSource");
        this.itms = v0Var;
        this.analyticsHelper = kVar;
        this.badgeCounterViewModel = uVar;
        this.parkAppConfiguration = nVar;
        this.strategyType = aVar;
        this.configSource = xVar;
        r0<List<k>> r0Var = new r0<>();
        this.items = r0Var;
        this.selectedTabBarItem = new r0<>();
        this.navigateTo = new com.disney.wdpro.commons.livedata.b<>();
        this.tripExploreSelectionEvents = zm0.j0.b(0, 1, ym0.a.DROP_OLDEST, 1, (Object) null);
        r0Var.setValue(v0Var);
        this.badgeInBottomBar = uVar.K();
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0003a(null), 3, (Object) null);
    }

    private final void w(int position, boolean navigate) {
        Pair pair;
        if (this.itms.isEmpty()) {
            return;
        }
        if (!((k) this.itms.get(position)).getIsSelectable() || ((pair = (Pair) this.selectedTabBarItem.getValue()) != null && position == ((Number) pair.getFirst()).intValue())) {
            r0<Pair<Integer, k>> r0Var = this.selectedTabBarItem;
            r0Var.setValue(r0Var.getValue());
        } else {
            this.selectedTabBarItem.setValue(new Pair(Integer.valueOf(position), this.itms.get(position)));
        }
        if (navigate) {
            this.navigateTo.setValue(new Pair(Integer.valueOf(position), this.itms.get(position)));
            String analyticsText = ((k) this.itms.get(position)).getAnalyticsText();
            if (analyticsText.length() <= 0) {
                analyticsText = null;
            }
            if (analyticsText != null) {
                this.analyticsHelper.b(analyticsText, MapsKt.mapOf(TuplesKt.to("link.category", "GlobalNav")));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(int i, boolean z, Continuation<? super Unit> continuation) {
        f fVar;
        Pair pair;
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
        Object objB = fVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objB);
            zm0.i<NavigationBarConfiguration> configuration = this.configSource.getConfiguration();
            fVar.I$0 = i;
            fVar.Z$0 = z;
            fVar.label = 1;
            objB = zm0.k.B(configuration, fVar);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = fVar.Z$0;
            i = fVar.I$0;
            ResultKt.throwOnFailure(objB);
        }
        List<TabConfiguration> listB = ((NavigationBarConfiguration) objB).b();
        int size = listB.size();
        if (size == 0) {
            return Unit.INSTANCE;
        }
        if (i >= 0 && i < size && ((pair = (Pair) this.selectedTabBarItem.getValue()) == null || i != ((Number) pair.getFirst()).intValue())) {
            this.selectedTabBarItem.setValue(new Pair(Boxing.boxInt(i), this.itms.get(0)));
        }
        if (z && i >= 0 && i < size) {
            this.navigateTo.setValue(new Pair(Boxing.boxInt(i), this.itms.get(0)));
            Pair<String, Map<String, String>> pairC = listB.get(i).c();
            if (pairC != null) {
                this.analyticsHelper.b((String) pairC.component1(), (Map) pairC.component2());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void A(@NotNull Bundle state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(state, "state");
        B(state.getInt(STATE_POSITION), false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void B(int position, boolean navigate) throws NoWhenBranchMatchedException {
        int i = d.$EnumSwitchMapping$0[this.strategyType.ordinal()];
        if (i == 1) {
            this.tripExploreSelectionEvents.h(new TabSelectionEvent(position, navigate));
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (this.updatingTabsLegacy) {
            return;
        }
        this.updatingTabsLegacy = true;
        try {
            w(position, navigate);
        } finally {
            this.updatingTabsLegacy = false;
        }
    }

    @NotNull
    public final r0<Pair<Integer, k>> C() {
        return this.selectedTabBarItem;
    }

    public final void D() {
        if (hasTrackedNotificationBadgeImpression) {
            return;
        }
        com.disney.wdpro.commons.p pVarC = this.parkAppConfiguration.c();
        Intrinsics.checkNotNullExpressionValue(pVarC, "getAppIdentifier(...)");
        String strName = pVarC.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.analyticsHelper.b(lowerCase + NOTIFICATION_BADGE_IMPRESSION_SUFFIX, MapsKt.mapOf(TuplesKt.to("link.category", "GlobalNav")));
        hasTrackedNotificationBadgeImpression = true;
    }

    @NotNull
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        Pair pair = (Pair) this.selectedTabBarItem.getValue();
        bundle.putInt(STATE_POSITION, pair != null ? ((Number) pair.getFirst()).intValue() : 0);
        return bundle;
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> u() {
        return this.badgeInBottomBar;
    }

    @NotNull
    public final zm0.i<Integer> v(@NotNull String subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return zm0.k.K(new e(subscriber, null));
    }

    @NotNull
    public final r0<List<k>> y() {
        return this.items;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<Pair<Integer, k>> z() {
        return this.navigateTo;
    }
}
