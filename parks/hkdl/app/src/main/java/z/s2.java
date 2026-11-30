package z;

import androidx.compose.runtime.Composer;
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
import z.h2.a;
import z.h2.d;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001ac\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0013R\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aC\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0001\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001ao\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u001b\u001a\u00028\u00012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001c2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001f\u0010 \u001ak\u0010$\u001a\u00020#\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u001c\u0010\"\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020!R\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u001b\u001a\u00028\u00012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001cH\u0003¢\u0006\u0004\b$\u0010%\"$\u0010*\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030'\u0012\u0004\u0012\u00020#0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\"\u001b\u00100\u001a\u00020+8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"T", "targetState", "", "label", "Lz/h2;", "y", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Lz/h2;", "Lz/t2;", "transitionState", "w", "(Lz/t2;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Lz/h2;", "Lz/a1;", "z", "(Lz/a1;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Lz/h2;", "S", "Lz/s;", "V", "Lz/v2;", "typeConverter", "Lz/h2$a;", "r", "(Lz/h2;Lz/v2;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Lz/h2$a;", "initialState", "childLabel", "p", "(Lz/h2;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Lz/h2;", "initialValue", "targetValue", "Lz/h0;", "animationSpec", "Lk1/n3;", "t", "(Lz/h2;Ljava/lang/Object;Ljava/lang/Object;Lz/h0;Lz/v2;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Lk1/n3;", "Lz/h2$d;", "transitionAnimation", "", "m", "(Lz/h2;Lz/h2$d;Ljava/lang/Object;Ljava/lang/Object;Lz/h0;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function1;", "Lz/j1;", "a", "Lkotlin/jvm/functions/Function1;", "SeekableTransitionStateTotalDurationChanged", "Landroidx/compose/runtime/snapshots/k;", "b", "Lkotlin/Lazy;", "v", "()Landroidx/compose/runtime/snapshots/k;", "SeekableStateObserver", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2168:1\n1839#1,7:2280\n1846#1,2:2300\n1841#1,19:2302\n1839#1,7:2321\n1846#1,2:2341\n1841#1,19:2343\n1839#1,7:2362\n1846#1,2:2382\n1841#1,19:2384\n1839#1,7:2403\n1846#1,2:2423\n1841#1,19:2425\n1839#1,7:2444\n1846#1,2:2464\n1841#1,19:2466\n1839#1,7:2485\n1846#1,2:2505\n1841#1,19:2507\n1839#1,7:2526\n1846#1,2:2546\n1841#1,19:2548\n1839#1,7:2567\n1846#1,2:2587\n1841#1,19:2589\n1282#2,6:2169\n1282#2,6:2175\n1282#2,3:2181\n1285#2,3:2191\n1282#2,6:2194\n1282#2,6:2200\n1282#2,6:2206\n1282#2,6:2212\n1282#2,6:2218\n1282#2,6:2224\n1282#2,6:2230\n1282#2,3:2236\n1285#2,3:2246\n1282#2,6:2249\n1282#2,6:2255\n1282#2,3:2261\n1285#2,3:2271\n1282#2,6:2274\n1282#2,3:2287\n1285#2,3:2297\n1282#2,3:2328\n1285#2,3:2338\n1282#2,3:2369\n1285#2,3:2379\n1282#2,3:2410\n1285#2,3:2420\n1282#2,3:2451\n1285#2,3:2461\n1282#2,3:2492\n1285#2,3:2502\n1282#2,3:2533\n1285#2,3:2543\n1282#2,3:2574\n1285#2,3:2584\n604#3,7:2184\n604#3,7:2239\n604#3,7:2264\n604#3,7:2290\n604#3,7:2331\n604#3,7:2372\n604#3,7:2413\n604#3,7:2454\n604#3,7:2495\n604#3,7:2536\n604#3,7:2577\n66#4,5:2608\n66#4,5:2614\n66#4,5:2619\n66#4,5:2624\n66#4,5:2629\n1#5:2613\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1952#1:2280,7\n1952#1:2300,2\n1952#1:2302,19\n1982#1:2321,7\n1982#1:2341,2\n1982#1:2343,19\n2012#1:2362,7\n2012#1:2382,2\n2012#1:2384,19\n2042#1:2403,7\n2042#1:2423,2\n2042#1:2425,19\n2076#1:2444,7\n2076#1:2464,2\n2076#1:2466,19\n2106#1:2485,7\n2106#1:2505,2\n2106#1:2507,19\n2137#1:2526,7\n2137#1:2546,2\n2137#1:2548,19\n2167#1:2567,7\n2167#1:2587,2\n2167#1:2589,19\n89#1:2169,6\n91#1:2175,6\n807#1:2181,3\n807#1:2191,3\n815#1:2194,6\n826#1:2200,6\n1740#1:2206,6\n1741#1:2212,6\n1769#1:2218,6\n1783#1:2224,6\n1787#1:2230,6\n1845#1:2236,3\n1845#1:2246,3\n1856#1:2249,6\n1857#1:2255,6\n1872#1:2261,3\n1872#1:2271,3\n1892#1:2274,6\n1952#1:2287,3\n1952#1:2297,3\n1982#1:2328,3\n1982#1:2338,3\n2012#1:2369,3\n2012#1:2379,3\n2042#1:2410,3\n2042#1:2420,3\n2076#1:2451,3\n2076#1:2461,3\n2106#1:2492,3\n2106#1:2502,3\n2137#1:2533,3\n2137#1:2543,3\n2167#1:2574,3\n2167#1:2584,3\n812#1:2184,7\n1845#1:2239,7\n1877#1:2264,7\n1952#1:2290,7\n1982#1:2331,7\n2012#1:2372,7\n2042#1:2413,7\n2076#1:2454,7\n2106#1:2495,7\n2137#1:2536,7\n2167#1:2577,7\n92#1:2608,5\n827#1:2614,5\n1741#1:2619,5\n1789#1:2624,5\n1894#1:2629,5\n*E\n"})
public final class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function1<j1<?>, Unit> f24396a = new Function1() { // from class: z.m2
        public final Object invoke(Object obj) {
            return s2.l((j1) obj);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Lazy f24397b = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: z.n2
        public final Object invoke() {
            return s2.j();
        }
    });

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z/s2$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,69:1\n1789#2:70\n*E\n"})
    public static final class a implements p008k1.m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2 f24398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h2 f24399b;

        public a(h2 h2Var, h2 h2Var2) {
            this.f24398a = h2Var;
            this.f24399b = h2Var2;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f24398a.K(this.f24399b);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z/s2$b", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,69:1\n1741#2:70\n*E\n"})
    public static final class b implements p008k1.m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2 f24400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h2.a f24401b;

        public b(h2 h2Var, h2.a aVar) {
            this.f24400a = h2Var;
            this.f24401b = aVar;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f24400a.I(this.f24401b);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z/s2$c", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,69:1\n1894#2:70\n*E\n"})
    public static final class c implements p008k1.m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2 f24402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h2.d f24403b;

        public c(h2 h2Var, h2.d dVar) {
            this.f24402a = h2Var;
            this.f24403b = dVar;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f24402a.J(this.f24403b);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.TransitionKt$rememberTransition$1$1", f = "Transition.kt", i = {0}, l = {2173}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$rememberTransition$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,2168:1\n116#2,10:2169\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$rememberTransition$1$1\n*L\n817#1:2169,10\n*E\n"})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f24404j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f24405k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f24406l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ t2<T> f24407m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(t2<T> t2Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f24407m = t2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f24407m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rn0.a aVar;
            t2 t2Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f24406l;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                ((j1) this.f24407m).M();
                rn0.a compositionContinuationMutex = ((j1) this.f24407m).getCompositionContinuationMutex();
                t2 t2Var2 = this.f24407m;
                this.f24404j = compositionContinuationMutex;
                this.f24405k = t2Var2;
                this.f24406l = 1;
                if (compositionContinuationMutex.i((Object) null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = compositionContinuationMutex;
                t2Var = t2Var2;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t2Var = (t2) this.f24405k;
                aVar = (rn0.a) this.f24404j;
                ResultKt.throwOnFailure(obj);
            }
            try {
                ((j1) t2Var).U(((j1) t2Var).b());
                kotlinx.coroutines.n nVarH = ((j1) t2Var).H();
                if (nVarH != null) {
                    Result.Companion companion = Result.Companion;
                    nVarH.resumeWith(Result.constructor-impl(((j1) t2Var).b()));
                }
                ((j1) t2Var).V(null);
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                aVar.k((Object) null);
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z/s2$e", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,69:1\n830#2,2:70\n*E\n"})
    public static final class e implements p008k1.m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2 f24408a;

        public e(h2 h2Var) {
            this.f24408a = h2Var;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f24408a.D();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z/s2$f", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,69:1\n95#2,2:70\n*E\n"})
    public static final class f implements p008k1.m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h2 f24409a;

        public f(h2 h2Var) {
            this.f24409a = h2Var;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f24409a.D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008k1.m0 A(h2 h2Var, p008k1.n0 n0Var) {
        return new f(h2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.snapshots.k j() {
        androidx.compose.runtime.snapshots.k kVar = new androidx.compose.runtime.snapshots.k(new Function1() { // from class: z.o2
            public final Object invoke(Object obj) {
                return s2.k((Function0) obj);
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
    public static final Unit l(j1 j1Var) {
        j1Var.N();
        return Unit.INSTANCE;
    }

    private static final <S, T, V extends s> void m(final h2<S> h2Var, final h2<S>.d<T, V> dVar, final T t6, final T t7, final h0<T> h0Var, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(867041821);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(h2Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(dVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= (i6 & 512) == 0 ? composerD.changed(t6) : composerD.R(t6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= (i6 & 4096) == 0 ? composerD.changed(t7) : composerD.R(t7) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= (32768 & i6) == 0 ? composerD.changed(h0Var) : composerD.R(h0Var) ? 16384 : 8192;
        }
        if (composerD.g((i7 & 9363) != 9362, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(867041821, i7, -1, "androidx.compose.animation.core.UpdateInitialAndTargetValues (Transition.kt:1907)");
            }
            if (h2Var.B()) {
                dVar.R(t6, t7, h0Var);
            } else {
                dVar.T(t7, h0Var);
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        p008k1.d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: z.r2
                public final Object invoke(Object obj, Object obj2) {
                    return s2.n(h2Var, dVar, t6, t7, h0Var, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(h2 h2Var, h2.d dVar, Object obj, Object obj2, h0 h0Var, int i6, Composer composer, int i7) {
        m(h2Var, dVar, obj, obj2, h0Var, composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    @PublishedApi
    public static final <S, T> h2<T> p(final h2<S> h2Var, T t6, T t7, String str, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-198307638, i6, -1, "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1780)");
        }
        int i7 = (i6 & 14) ^ 6;
        boolean z6 = true;
        boolean z7 = (i7 > 4 && composer.changed(h2Var)) || (i6 & 6) == 4;
        Object objO = composer.O();
        if (z7 || objO == Composer.INSTANCE.a()) {
            objO = new h2(new a1(t6), h2Var, h2Var.getLabel() + " > " + str);
            composer.I(objO);
        }
        final h2<T> h2Var2 = (h2) objO;
        if ((i7 <= 4 || !composer.changed(h2Var)) && (i6 & 6) != 4) {
            z6 = false;
        }
        boolean zChanged = composer.changed(h2Var2) | z6;
        Object objO2 = composer.O();
        if (zChanged || objO2 == Composer.INSTANCE.a()) {
            objO2 = new Function1() { // from class: z.k2
                public final Object invoke(Object obj) {
                    return s2.q(h2Var, h2Var2, (p008k1.n0) obj);
                }
            };
            composer.I(objO2);
        }
        p008k1.Function0.c(h2Var2, (Function1) objO2, composer, 0);
        if (h2Var.B()) {
            h2Var2.M(t6, t7, h2Var.getLastSeekedTimeNanos());
        } else {
            h2Var2.Y(t7);
            h2Var2.Q(false);
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return h2Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008k1.m0 q(h2 h2Var, h2 h2Var2, p008k1.n0 n0Var) {
        h2Var.g(h2Var2);
        return new a(h2Var, h2Var2);
    }

    public static final <S, T, V extends s> h2<S>.a<T, V> r(final h2<S> h2Var, v2<T, V> v2Var, String str, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            str = "DeferredAnimation";
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1714122528, i6, -1, "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1738)");
        }
        int i8 = (i6 & 14) ^ 6;
        boolean z6 = true;
        boolean z7 = (i8 > 4 && composer.changed(h2Var)) || (i6 & 6) == 4;
        Object objO = composer.O();
        if (z7 || objO == Composer.INSTANCE.a()) {
            objO = h2Var.new a(v2Var, str);
            composer.I(objO);
        }
        final h2<S>.a<T, V> aVar = (h2.a) objO;
        if ((i8 <= 4 || !composer.changed(h2Var)) && (i6 & 6) != 4) {
            z6 = false;
        }
        boolean zR = composer.R(aVar) | z6;
        Object objO2 = composer.O();
        if (zR || objO2 == Composer.INSTANCE.a()) {
            objO2 = new Function1() { // from class: z.l2
                public final Object invoke(Object obj) {
                    return s2.s(h2Var, aVar, (p008k1.n0) obj);
                }
            };
            composer.I(objO2);
        }
        p008k1.Function0.c(aVar, (Function1) objO2, composer, 0);
        if (h2Var.B()) {
            aVar.d();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008k1.m0 s(h2 h2Var, h2.a aVar, p008k1.n0 n0Var) {
        return new b(h2Var, aVar);
    }

    @PublishedApi
    public static final <S, T, V extends s> p008k1.n3<T> t(final h2<S> h2Var, T t6, T t7, h0<T> h0Var, v2<T, V> v2Var, String str, Composer composer, int i6) {
        androidx.compose.runtime.snapshots.g gVar;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-304821198, i6, -1, "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1869)");
        }
        int i7 = i6 & 14;
        int i8 = i7 ^ 6;
        boolean z6 = (i8 > 4 && composer.changed(h2Var)) || (i6 & 6) == 4;
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                gVar = gVarE;
                try {
                    Object dVar = h2Var.new d(t6, n.i(v2Var, t7), v2Var, str);
                    companion.l(gVarD, gVar, function1G);
                    composer.I(dVar);
                    objO = dVar;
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
        final h2.d dVar2 = (h2.d) objO;
        int i9 = (i6 >> 3) & 8;
        int i10 = i6 << 3;
        m(h2Var, dVar2, t6, t7, h0Var, composer, (i9 << 9) | (i9 << 6) | i7 | (i10 & 896) | (i10 & 7168) | (57344 & i10));
        boolean zChanged = composer.changed(dVar2) | ((i8 > 4 && composer.changed(h2Var)) || (i6 & 6) == 4);
        Object objO2 = composer.O();
        if (zChanged || objO2 == Composer.INSTANCE.a()) {
            objO2 = new Function1() { // from class: z.q2
                public final Object invoke(Object obj) {
                    return s2.u(h2Var, dVar2, (p008k1.n0) obj);
                }
            };
            composer.I(objO2);
        }
        p008k1.Function0.c(dVar2, (Function1) objO2, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return dVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008k1.m0 u(h2 h2Var, h2.d dVar, p008k1.n0 n0Var) {
        h2Var.f(dVar);
        return new c(h2Var, dVar);
    }

    public static final androidx.compose.runtime.snapshots.k v() {
        return (androidx.compose.runtime.snapshots.k) f24397b.getValue();
    }

    public static final <T> h2<T> w(t2<T> t2Var, String str, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1643203617, i6, -1, "androidx.compose.animation.core.rememberTransition (Transition.kt:804)");
        }
        int i8 = (i6 & 14) ^ 6;
        boolean z6 = true;
        boolean z7 = (i8 > 4 && composer.changed(t2Var)) || (i6 & 6) == 4;
        Object objO = composer.O();
        if (z7 || objO == Composer.INSTANCE.a()) {
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                Object h2Var = new h2((t2) t2Var, str);
                companion.l(gVarD, gVarE, function1G);
                composer.I(h2Var);
                objO = h2Var;
            } catch (Throwable th) {
                companion.l(gVarD, gVarE, function1G);
                throw th;
            }
        }
        final h2<T> h2Var2 = (h2) objO;
        if (t2Var instanceof j1) {
            composer.v(-1357588631);
            j1 j1Var = (j1) t2Var;
            Object objA = j1Var.a();
            Object objB = j1Var.b();
            if ((i8 <= 4 || !composer.changed(t2Var)) && (i6 & 6) != 4) {
                z6 = false;
            }
            Object objO2 = composer.O();
            if (z6 || objO2 == Composer.INSTANCE.a()) {
                objO2 = new d(t2Var, null);
                composer.I(objO2);
            }
            p008k1.Function0.f(objA, objB, (Function2) objO2, composer, 0);
            composer.t();
        } else {
            composer.v(-1357127072);
            h2Var2.h(t2Var.b(), composer, 0);
            composer.t();
        }
        boolean zChanged = composer.changed(h2Var2);
        Object objO3 = composer.O();
        if (zChanged || objO3 == Composer.INSTANCE.a()) {
            objO3 = new Function1() { // from class: z.j2
                public final Object invoke(Object obj) {
                    return s2.x(h2Var2, (p008k1.n0) obj);
                }
            };
            composer.I(objO3);
        }
        p008k1.Function0.c(h2Var2, (Function1) objO3, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return h2Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008k1.m0 x(h2 h2Var, p008k1.n0 n0Var) {
        return new e(h2Var);
    }

    public static final <T> h2<T> y(T t6, String str, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(2029166765, i6, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:87)");
        }
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            objO = new h2(t6, str);
            composer.I(objO);
        }
        final h2<T> h2Var = (h2) objO;
        h2Var.h(t6, composer, (i6 & 8) | 48 | (i6 & 14));
        Object objO2 = composer.O();
        if (objO2 == companion.a()) {
            objO2 = new Function1() { // from class: z.p2
                public final Object invoke(Object obj) {
                    return s2.A(h2Var, (p008k1.n0) obj);
                }
            };
            composer.I(objO2);
        }
        p008k1.Function0.c(h2Var, (Function1) objO2, composer, 54);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return h2Var;
    }

    @Deprecated(message = "Use rememberTransition() instead", replaceWith = @ReplaceWith(expression = "rememberTransition(transitionState, label)", imports = {}))
    public static final <T> h2<T> z(a1<T> a1Var, String str, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(882913843, i6, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:863)");
        }
        h2<T> h2VarW = w(a1Var, str, composer, i6 & 126, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return h2VarW;
    }
}
