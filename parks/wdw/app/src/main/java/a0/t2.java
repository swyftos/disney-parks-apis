package a0;

import a0.i2.a;
import a0.i2.d;
import androidx.core.app.NotificationCompat;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.v4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001ac\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0013R\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aC\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0001\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001ao\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u001b\u001a\u00028\u00012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001c2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001f\u0010 \u001ak\u0010$\u001a\u00020#\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u001c\u0010\"\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020!R\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u001b\u001a\u00028\u00012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001cH\u0003¢\u0006\u0004\b$\u0010%\"$\u0010*\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030'\u0012\u0004\u0012\u00020#0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\"\u001b\u00100\u001a\u00020+8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"T", "targetState", "", "label", "La0/i2;", "z", "(Ljava/lang/Object;Ljava/lang/String;Ln1/m;II)La0/i2;", "La0/u2;", "transitionState", "w", "(La0/u2;Ljava/lang/String;Ln1/m;II)La0/i2;", "La0/a1;", "y", "(La0/a1;Ljava/lang/String;Ln1/m;II)La0/i2;", "S", "La0/s;", "V", "La0/w2;", "typeConverter", "La0/i2$a;", "r", "(La0/i2;La0/w2;Ljava/lang/String;Ln1/m;II)La0/i2$a;", "initialState", "childLabel", "p", "(La0/i2;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ln1/m;I)La0/i2;", "initialValue", "targetValue", "La0/h0;", "animationSpec", "Ln1/v4;", "t", "(La0/i2;Ljava/lang/Object;Ljava/lang/Object;La0/h0;La0/w2;Ljava/lang/String;Ln1/m;I)Ln1/v4;", "La0/i2$d;", "transitionAnimation", "", "m", "(La0/i2;La0/i2$d;Ljava/lang/Object;Ljava/lang/Object;La0/h0;Ln1/m;I)V", "Lkotlin/Function1;", "La0/k1;", "a", "Lkotlin/jvm/functions/Function1;", "SeekableTransitionStateTotalDurationChanged", "Landroidx/compose/runtime/snapshots/k;", "b", "Lkotlin/Lazy;", "v", "()Landroidx/compose/runtime/snapshots/k;", "SeekableStateObserver", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2168:1\n1839#1,7:2280\n1846#1,2:2300\n1841#1,19:2302\n1839#1,7:2321\n1846#1,2:2341\n1841#1,19:2343\n1839#1,7:2362\n1846#1,2:2382\n1841#1,19:2384\n1839#1,7:2403\n1846#1,2:2423\n1841#1,19:2425\n1839#1,7:2444\n1846#1,2:2464\n1841#1,19:2466\n1839#1,7:2485\n1846#1,2:2505\n1841#1,19:2507\n1839#1,7:2526\n1846#1,2:2546\n1841#1,19:2548\n1839#1,7:2567\n1846#1,2:2587\n1841#1,19:2589\n1282#2,6:2169\n1282#2,6:2175\n1282#2,3:2181\n1285#2,3:2191\n1282#2,6:2194\n1282#2,6:2200\n1282#2,6:2206\n1282#2,6:2212\n1282#2,6:2218\n1282#2,6:2224\n1282#2,6:2230\n1282#2,3:2236\n1285#2,3:2246\n1282#2,6:2249\n1282#2,6:2255\n1282#2,3:2261\n1285#2,3:2271\n1282#2,6:2274\n1282#2,3:2287\n1285#2,3:2297\n1282#2,3:2328\n1285#2,3:2338\n1282#2,3:2369\n1285#2,3:2379\n1282#2,3:2410\n1285#2,3:2420\n1282#2,3:2451\n1285#2,3:2461\n1282#2,3:2492\n1285#2,3:2502\n1282#2,3:2533\n1285#2,3:2543\n1282#2,3:2574\n1285#2,3:2584\n604#3,7:2184\n604#3,7:2239\n604#3,7:2264\n604#3,7:2290\n604#3,7:2331\n604#3,7:2372\n604#3,7:2413\n604#3,7:2454\n604#3,7:2495\n604#3,7:2536\n604#3,7:2577\n66#4,5:2608\n66#4,5:2614\n66#4,5:2619\n66#4,5:2624\n66#4,5:2629\n1#5:2613\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1952#1:2280,7\n1952#1:2300,2\n1952#1:2302,19\n1982#1:2321,7\n1982#1:2341,2\n1982#1:2343,19\n2012#1:2362,7\n2012#1:2382,2\n2012#1:2384,19\n2042#1:2403,7\n2042#1:2423,2\n2042#1:2425,19\n2076#1:2444,7\n2076#1:2464,2\n2076#1:2466,19\n2106#1:2485,7\n2106#1:2505,2\n2106#1:2507,19\n2137#1:2526,7\n2137#1:2546,2\n2137#1:2548,19\n2167#1:2567,7\n2167#1:2587,2\n2167#1:2589,19\n89#1:2169,6\n91#1:2175,6\n807#1:2181,3\n807#1:2191,3\n815#1:2194,6\n826#1:2200,6\n1740#1:2206,6\n1741#1:2212,6\n1769#1:2218,6\n1783#1:2224,6\n1787#1:2230,6\n1845#1:2236,3\n1845#1:2246,3\n1856#1:2249,6\n1857#1:2255,6\n1872#1:2261,3\n1872#1:2271,3\n1892#1:2274,6\n1952#1:2287,3\n1952#1:2297,3\n1982#1:2328,3\n1982#1:2338,3\n2012#1:2369,3\n2012#1:2379,3\n2042#1:2410,3\n2042#1:2420,3\n2076#1:2451,3\n2076#1:2461,3\n2106#1:2492,3\n2106#1:2502,3\n2137#1:2533,3\n2137#1:2543,3\n2167#1:2574,3\n2167#1:2584,3\n812#1:2184,7\n1845#1:2239,7\n1877#1:2264,7\n1952#1:2290,7\n1982#1:2331,7\n2012#1:2372,7\n2042#1:2413,7\n2076#1:2454,7\n2106#1:2495,7\n2137#1:2536,7\n2167#1:2577,7\n92#1:2608,5\n827#1:2614,5\n1741#1:2619,5\n1789#1:2624,5\n1894#1:2629,5\n*E\n"})
public final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Function1<k1<?>, Unit> f383a = new Function1() { // from class: a0.n2
        public final Object invoke(Object obj) {
            return t2.l((k1) obj);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final Lazy f384b = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: a0.o2
        public final Object invoke() {
            return t2.j();
        }
    });

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"a0/t2$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,69:1\n1789#2:70\n*E\n"})
    public static final class a implements p008n1.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i2 f385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2 f386b;

        public a(i2 i2Var, i2 i2Var2) {
            this.f385a = i2Var;
            this.f386b = i2Var2;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f385a.K(this.f386b);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"a0/t2$b", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,69:1\n1741#2:70\n*E\n"})
    public static final class b implements p008n1.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i2 f387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.a f388b;

        public b(i2 i2Var, i2.a aVar) {
            this.f387a = i2Var;
            this.f388b = aVar;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f387a.I(this.f388b);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"a0/t2$c", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,69:1\n1894#2:70\n*E\n"})
    public static final class c implements p008n1.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i2 f389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.d f390b;

        public c(i2 i2Var, i2.d dVar) {
            this.f389a = i2Var;
            this.f390b = dVar;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f389a.J(this.f390b);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.TransitionKt$rememberTransition$1$1", f = "Transition.kt", i = {0}, l = {2173}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$rememberTransition$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,2168:1\n116#2,10:2169\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$rememberTransition$1$1\n*L\n817#1:2169,10\n*E\n"})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f391o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f392p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f393q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ u2<T> f394r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(u2<T> u2Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f394r = u2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f394r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            wo0.a aVar;
            u2 u2Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f393q;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                ((k1) this.f394r).M();
                wo0.a compositionContinuationMutex = ((k1) this.f394r).getCompositionContinuationMutex();
                u2 u2Var2 = this.f394r;
                this.f391o = compositionContinuationMutex;
                this.f392p = u2Var2;
                this.f393q = 1;
                if (compositionContinuationMutex.q((Object) null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = compositionContinuationMutex;
                u2Var = u2Var2;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                u2Var = (u2) this.f392p;
                aVar = (wo0.a) this.f391o;
                ResultKt.throwOnFailure(obj);
            }
            try {
                ((k1) u2Var).U(((k1) u2Var).b());
                kotlinx.coroutines.n nVarH = ((k1) u2Var).H();
                if (nVarH != null) {
                    Result.Companion companion = Result.Companion;
                    nVarH.resumeWith(Result.constructor-impl(((k1) u2Var).b()));
                }
                ((k1) u2Var).V(null);
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                aVar.E((Object) null);
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"a0/t2$e", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,69:1\n830#2,2:70\n*E\n"})
    public static final class e implements p008n1.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i2 f395a;

        public e(i2 i2Var) {
            this.f395a = i2Var;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f395a.D();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"a0/t2$f", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,69:1\n95#2,2:70\n*E\n"})
    public static final class f implements p008n1.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i2 f396a;

        public f(i2 i2Var) {
            this.f396a = i2Var;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f396a.D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008n1.v0 A(i2 i2Var, p008n1.w0 w0Var) {
        return new f(i2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.snapshots.k j() {
        androidx.compose.runtime.snapshots.k kVar = new androidx.compose.runtime.snapshots.k(new Function1() { // from class: a0.p2
            public final Object invoke(Object obj) {
                return t2.k((Function0) obj);
            }
        });
        kVar.q();
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(k1 k1Var) {
        k1Var.N();
        return Unit.INSTANCE;
    }

    private static final <S, T, V extends s> void m(final i2<S> i2Var, final i2<S>.d<T, V> dVar, final T t5, final T t6, final h0<T> h0Var, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(867041821);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(i2Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(dVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= (i6 & 512) == 0 ? mVarA.changed(t5) : mVarA.P(t5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= (i6 & NotificationCompat.FLAG_BUBBLE) == 0 ? mVarA.changed(t6) : mVarA.P(t6) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= (32768 & i6) == 0 ? mVarA.changed(h0Var) : mVarA.P(h0Var) ? 16384 : 8192;
        }
        if (mVarA.e((i7 & 9363) != 9362, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(867041821, i7, -1, "androidx.compose.animation.core.UpdateInitialAndTargetValues (Transition.kt:1907)");
            }
            if (i2Var.B()) {
                dVar.R(t5, t6, h0Var);
            } else {
                dVar.T(t6, h0Var);
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        p008n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: a0.s2
                public final Object invoke(Object obj, Object obj2) {
                    return t2.n(i2Var, dVar, t5, t6, h0Var, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(i2 i2Var, i2.d dVar, Object obj, Object obj2, h0 h0Var, int i6, p008n1.m mVar, int i7) {
        m(i2Var, dVar, obj, obj2, h0Var, mVar, p008n1.b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    @PublishedApi
    @NotNull
    public static final <S, T> i2<T> p(@NotNull final i2<S> i2Var, T t5, T t6, @NotNull String str, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-198307638, i6, -1, "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1780)");
        }
        int i7 = (i6 & 14) ^ 6;
        boolean z5 = true;
        boolean z6 = (i7 > 4 && mVar.changed(i2Var)) || (i6 & 6) == 4;
        Object objN = mVar.N();
        if (z6 || objN == p008n1.m.INSTANCE.a()) {
            objN = new i2(new a1(t5), i2Var, i2Var.getLabel() + " > " + str);
            mVar.G(objN);
        }
        final i2<T> i2Var2 = (i2) objN;
        if ((i7 <= 4 || !mVar.changed(i2Var)) && (i6 & 6) != 4) {
            z5 = false;
        }
        boolean zChanged = mVar.changed(i2Var2) | z5;
        Object objN2 = mVar.N();
        if (zChanged || objN2 == p008n1.m.INSTANCE.a()) {
            objN2 = new Function1() { // from class: a0.l2
                public final Object invoke(Object obj) {
                    return t2.q(i2Var, i2Var2, (p008n1.w0) obj);
                }
            };
            mVar.G(objN2);
        }
        p008n1.Function0.c(i2Var2, (Function1) objN2, mVar, 0);
        if (i2Var.B()) {
            i2Var2.M(t5, t6, i2Var.getLastSeekedTimeNanos());
        } else {
            i2Var2.Y(t6);
            i2Var2.Q(false);
        }
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return i2Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008n1.v0 q(i2 i2Var, i2 i2Var2, p008n1.w0 w0Var) {
        i2Var.g(i2Var2);
        return new a(i2Var, i2Var2);
    }

    @NotNull
    public static final <S, T, V extends s> i2<S>.a<T, V> r(@NotNull final i2<S> i2Var, @NotNull w2<T, V> w2Var, @Nullable String str, @Nullable p008n1.m mVar, int i6, int i7) {
        if ((i7 & 2) != 0) {
            str = "DeferredAnimation";
        }
        if (p008n1.w.P()) {
            p008n1.w.Y(-1714122528, i6, -1, "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1738)");
        }
        int i8 = (i6 & 14) ^ 6;
        boolean z5 = true;
        boolean z6 = (i8 > 4 && mVar.changed(i2Var)) || (i6 & 6) == 4;
        Object objN = mVar.N();
        if (z6 || objN == p008n1.m.INSTANCE.a()) {
            objN = i2Var.new a(w2Var, str);
            mVar.G(objN);
        }
        final i2<S>.a<T, V> aVar = (i2.a) objN;
        if ((i8 <= 4 || !mVar.changed(i2Var)) && (i6 & 6) != 4) {
            z5 = false;
        }
        boolean zP = mVar.P(aVar) | z5;
        Object objN2 = mVar.N();
        if (zP || objN2 == p008n1.m.INSTANCE.a()) {
            objN2 = new Function1() { // from class: a0.m2
                public final Object invoke(Object obj) {
                    return t2.s(i2Var, aVar, (p008n1.w0) obj);
                }
            };
            mVar.G(objN2);
        }
        p008n1.Function0.c(aVar, (Function1) objN2, mVar, 0);
        if (i2Var.B()) {
            aVar.d();
        }
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008n1.v0 s(i2 i2Var, i2.a aVar, p008n1.w0 w0Var) {
        return new b(i2Var, aVar);
    }

    @PublishedApi
    @NotNull
    public static final <S, T, V extends s> v4<T> t(@NotNull final i2<S> i2Var, T t5, T t6, @NotNull h0<T> h0Var, @NotNull w2<T, V> w2Var, @NotNull String str, @Nullable p008n1.m mVar, int i6) {
        androidx.compose.runtime.snapshots.g gVar;
        if (p008n1.w.P()) {
            p008n1.w.Y(-304821198, i6, -1, "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1869)");
        }
        int i7 = i6 & 14;
        int i8 = i7 ^ 6;
        boolean z5 = (i8 > 4 && mVar.changed(i2Var)) || (i6 & 6) == 4;
        Object objN = mVar.N();
        if (z5 || objN == p008n1.m.INSTANCE.a()) {
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                gVar = gVarE;
                try {
                    Object dVar = i2Var.new d(t5, n.i(w2Var, t6), w2Var, str);
                    companion.l(gVarD, gVar, function1G);
                    mVar.G(dVar);
                    objN = dVar;
                } catch (Throwable th) {
                    th = th;
                    companion.l(gVarD, gVar, function1G);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                gVar = gVarE;
            }
        }
        final i2.d dVar2 = (i2.d) objN;
        int i9 = (i6 >> 3) & 8;
        int i10 = i6 << 3;
        m(i2Var, dVar2, t5, t6, h0Var, mVar, (i9 << 9) | (i9 << 6) | i7 | (i10 & 896) | (i10 & 7168) | (57344 & i10));
        boolean zChanged = mVar.changed(dVar2) | ((i8 > 4 && mVar.changed(i2Var)) || (i6 & 6) == 4);
        Object objN2 = mVar.N();
        if (zChanged || objN2 == p008n1.m.INSTANCE.a()) {
            objN2 = new Function1() { // from class: a0.r2
                public final Object invoke(Object obj) {
                    return t2.u(i2Var, dVar2, (p008n1.w0) obj);
                }
            };
            mVar.G(objN2);
        }
        p008n1.Function0.c(dVar2, (Function1) objN2, mVar, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return dVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008n1.v0 u(i2 i2Var, i2.d dVar, p008n1.w0 w0Var) {
        i2Var.f(dVar);
        return new c(i2Var, dVar);
    }

    @NotNull
    public static final androidx.compose.runtime.snapshots.k v() {
        return (androidx.compose.runtime.snapshots.k) f384b.getValue();
    }

    @NotNull
    public static final <T> i2<T> w(@NotNull u2<T> u2Var, @Nullable String str, @Nullable p008n1.m mVar, int i6, int i7) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        if (p008n1.w.P()) {
            p008n1.w.Y(1643203617, i6, -1, "androidx.compose.animation.core.rememberTransition (Transition.kt:804)");
        }
        int i8 = (i6 & 14) ^ 6;
        boolean z5 = true;
        boolean z6 = (i8 > 4 && mVar.changed(u2Var)) || (i6 & 6) == 4;
        Object objN = mVar.N();
        if (z6 || objN == p008n1.m.INSTANCE.a()) {
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                Object i2Var = new i2((u2) u2Var, str);
                companion.l(gVarD, gVarE, function1G);
                mVar.G(i2Var);
                objN = i2Var;
            } catch (Throwable th) {
                companion.l(gVarD, gVarE, function1G);
                throw th;
            }
        }
        final i2<T> i2Var2 = (i2) objN;
        if (u2Var instanceof k1) {
            mVar.s(-1357588631);
            k1 k1Var = (k1) u2Var;
            Object objA = k1Var.a();
            Object objB = k1Var.b();
            if ((i8 <= 4 || !mVar.changed(u2Var)) && (i6 & 6) != 4) {
                z5 = false;
            }
            Object objN2 = mVar.N();
            if (z5 || objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = new d(u2Var, null);
                mVar.G(objN2);
            }
            p008n1.Function0.f(objA, objB, (Function2) objN2, mVar, 0);
            mVar.q();
        } else {
            mVar.s(-1357127072);
            i2Var2.h(u2Var.b(), mVar, 0);
            mVar.q();
        }
        boolean zChanged = mVar.changed(i2Var2);
        Object objN3 = mVar.N();
        if (zChanged || objN3 == p008n1.m.INSTANCE.a()) {
            objN3 = new Function1() { // from class: a0.k2
                public final Object invoke(Object obj) {
                    return t2.x(i2Var2, (p008n1.w0) obj);
                }
            };
            mVar.G(objN3);
        }
        p008n1.Function0.c(i2Var2, (Function1) objN3, mVar, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return i2Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008n1.v0 x(i2 i2Var, p008n1.w0 w0Var) {
        return new e(i2Var);
    }

    @Deprecated(message = "Use rememberTransition() instead", replaceWith = @ReplaceWith(expression = "rememberTransition(transitionState, label)", imports = {}))
    @NotNull
    public static final <T> i2<T> y(@NotNull a1<T> a1Var, @Nullable String str, @Nullable p008n1.m mVar, int i6, int i7) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        if (p008n1.w.P()) {
            p008n1.w.Y(882913843, i6, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:863)");
        }
        i2<T> i2VarW = w(a1Var, str, mVar, i6 & 126, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return i2VarW;
    }

    @NotNull
    public static final <T> i2<T> z(T t5, @Nullable String str, @Nullable p008n1.m mVar, int i6, int i7) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        if (p008n1.w.P()) {
            p008n1.w.Y(2029166765, i6, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:87)");
        }
        Object objN = mVar.N();
        p008n1.m.Companion companion = p008n1.m.INSTANCE;
        if (objN == companion.a()) {
            objN = new i2(t5, str);
            mVar.G(objN);
        }
        final i2<T> i2Var = (i2) objN;
        i2Var.h(t5, mVar, (i6 & 8) | 48 | (i6 & 14));
        Object objN2 = mVar.N();
        if (objN2 == companion.a()) {
            objN2 = new Function1() { // from class: a0.q2
                public final Object invoke(Object obj) {
                    return t2.A(i2Var, (p008n1.w0) obj);
                }
            };
            mVar.G(objN2);
        }
        p008n1.Function0.c(i2Var, (Function1) objN2, mVar, 54);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return i2Var;
    }
}
