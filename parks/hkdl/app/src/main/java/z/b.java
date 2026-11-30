package z;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import z.s;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B;\b\u0007\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ_\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00142\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u000f\u001a\u00028\u00002%\u0010\u0013\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0002\b\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJg\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00142\u0006\u0010\u001c\u001a\u00028\u00002\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\b\b\u0002\u0010\u000f\u001a\u00028\u00002'\b\u0002\u0010\u0013\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0002\b\u0012H\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%¢\u0006\u0004\b&\u0010'R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R&\u00107\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R+\u0010?\u001a\u0002082\u0006\u00109\u001a\u0002088F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R+\u0010\u001c\u001a\u00028\u00002\u0006\u00109\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010:\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010FR \u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000H8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010O\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001a\u0010M\u0012\u0004\bN\u0010\u001bR\u001a\u0010Q\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\f\n\u0004\b5\u0010M\u0012\u0004\bP\u0010\u001bR\u0016\u0010R\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010MR\u0016\u0010S\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010MR\u0011\u0010\u0017\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\bT\u0010BR\u0011\u0010W\u001a\u00028\u00018F¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0011\u0010Y\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\bX\u0010B¨\u0006Z"}, d2 = {"Lz/b;", "T", "Lz/s;", "V", "", "initialValue", "Lz/v2;", "typeConverter", "visibilityThreshold", "", "label", "<init>", "(Ljava/lang/Object;Lz/v2;Ljava/lang/Object;Ljava/lang/String;)V", "Lz/f;", "animation", "initialVelocity", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lz/i;", "q", "(Lz/f;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "h", "(Ljava/lang/Object;)Ljava/lang/Object;", "i", "()V", "targetValue", "Lz/k;", "animationSpec", "e", "(Ljava/lang/Object;Lz/k;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lk1/n3;", "g", "()Lk1/n3;", "a", "Lz/v2;", "l", "()Lz/v2;", "b", "Ljava/lang/Object;", "c", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Lz/m;", "d", "Lz/m;", "j", "()Lz/m;", "internalState", "", "<set-?>", "Lk1/o1;", "p", "()Z", "r", "(Z)V", "isRunning", "f", "k", "()Ljava/lang/Object;", "s", "(Ljava/lang/Object;)V", "Lz/d1;", "Lz/d1;", "mutatorMutex", "Lz/n1;", "Lz/n1;", "getDefaultSpringSpec$animation_core", "()Lz/n1;", "defaultSpringSpec", "Lz/s;", "getNegativeInfinityBounds$annotations", "negativeInfinityBounds", "getPositiveInfinityBounds$annotations", "positiveInfinityBounds", "lowerBoundVector", "upperBoundVector", "m", "o", "()Lz/s;", "velocityVector", "n", "velocity", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animatable.kt\nandroidx/compose/animation/core/Animatable\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n*L\n1#1,496:1\n85#2:497\n117#2,2:498\n85#2:500\n117#2,2:501\n1#3:503\n53#4,4:504\n*S KotlinDebug\n*F\n+ 1 Animatable.kt\nandroidx/compose/animation/core/Animatable\n*L\n89#1:497\n89#1:498,2\n96#1:500\n96#1:501,2\n174#1:504,4\n*E\n"})
public final class b<T, V extends s> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f24050m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v2<T, V> typeConverter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final T visibilityThreshold;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String label;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AnimationState<T, V> internalState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 isRunning;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 targetValue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final d1 mutatorMutex;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final n1<T> defaultSpringSpec;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final V negativeInfinityBounds;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final V positiveInfinityBounds;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private V lowerBoundVector;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private V upperBoundVector;

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lz/s;", "V", "Lz/i;", "<anonymous>", "()Lz/i;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", i = {0, 0}, l = {308}, m = "invokeSuspend", n = {"endState", "clampingNeeded"}, s = {"L$0", "L$1"})
    static final class a extends SuspendLambda implements Function1<Continuation<? super AnimationResult<T, V>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f24063j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f24064k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f24065l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ b<T, V> f24066m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ T f24067n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ f<T, V> f24068o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f24069p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<b<T, V>, Unit> f24070q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(b<T, V> bVar, T t6, f<T, V> fVar, long j6, Function1<? super b<T, V>, Unit> function1, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f24066m = bVar;
            this.f24067n = t6;
            this.f24068o = fVar;
            this.f24069p = j6;
            this.f24070q = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit c(b bVar, AnimationState animationState, Function1 function1, Ref.BooleanRef booleanRef, j jVar) {
            b2.F(jVar, bVar.j());
            Object objH = bVar.h(jVar.e());
            if (!Intrinsics.areEqual(objH, jVar.e())) {
                bVar.j().E(objH);
                animationState.E(objH);
                if (function1 != null) {
                    function1.invoke(bVar);
                }
                jVar.a();
                booleanRef.element = true;
            } else if (function1 != null) {
                function1.invoke(bVar);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f24066m, this.f24067n, this.f24068o, this.f24069p, this.f24070q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            AnimationState animationState;
            Ref.BooleanRef booleanRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f24065l;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.f24066m.j().F((s) this.f24066m.l().a().invoke(this.f24067n));
                    this.f24066m.s(this.f24068o.f());
                    this.f24066m.r(true);
                    final AnimationState animationStateH = n.h(this.f24066m.j(), null, null, 0L, Long.MIN_VALUE, false, 23, null);
                    final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    f<T, V> fVar = this.f24068o;
                    long j6 = this.f24069p;
                    final b<T, V> bVar = this.f24066m;
                    final Function1<b<T, V>, Unit> function1 = this.f24070q;
                    Function1 function2 = new Function1() { // from class: z.a
                        public final Object invoke(Object obj2) {
                            return b.a.c(bVar, animationStateH, function1, booleanRef2, (j) obj2);
                        }
                    };
                    this.f24063j = animationStateH;
                    this.f24064k = booleanRef2;
                    this.f24065l = 1;
                    if (b2.k(animationStateH, fVar, j6, function2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    animationState = animationStateH;
                    booleanRef = booleanRef2;
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    booleanRef = (Ref.BooleanRef) this.f24064k;
                    animationState = (AnimationState) this.f24063j;
                    ResultKt.throwOnFailure(obj);
                }
                g gVar = booleanRef.element ? g.BoundReached : g.Finished;
                this.f24066m.i();
                return new AnimationResult(animationState, gVar);
            } catch (CancellationException e7) {
                this.f24066m.i();
                throw e7;
            }
        }

        public final Object invoke(Continuation<? super AnimationResult<T, V>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: z.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.Animatable$snapTo$2", f = "Animatable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C0314b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f24071j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ b<T, V> f24072k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ T f24073l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0314b(b<T, V> bVar, T t6, Continuation<? super C0314b> continuation) {
            super(1, continuation);
            this.f24072k = bVar;
            this.f24073l = t6;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C0314b(this.f24072k, this.f24073l, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f24071j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f24072k.i();
            Object objH = this.f24072k.h(this.f24073l);
            this.f24072k.j().E(objH);
            this.f24072k.s(objH);
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.Animatable$stop$2", f = "Animatable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f24074j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ b<T, V> f24075k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b<T, V> bVar, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f24075k = bVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f24075k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f24074j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f24075k.i();
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b(T t6, v2<T, V> v2Var, T t7, String str) {
        this.typeConverter = v2Var;
        this.visibilityThreshold = t7;
        this.label = str;
        this.internalState = new AnimationState<>(v2Var, t6, null, 0L, 0L, false, 60, null);
        this.isRunning = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
        this.targetValue = androidx.compose.runtime.k0.d(t6, null, 2, null);
        this.mutatorMutex = new d1();
        this.defaultSpringSpec = new n1<>(0.0f, 0.0f, t7, 3, null);
        s sVarO = o();
        V v6 = sVarO instanceof o ? z.c.f24090e : sVarO instanceof p ? z.c.f24091f : sVarO instanceof q ? z.c.f24092g : z.c.f24093h;
        Intrinsics.checkNotNull(v6, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.negativeInfinityBounds = v6;
        s sVarO2 = o();
        V v7 = sVarO2 instanceof o ? z.c.f24086a : sVarO2 instanceof p ? z.c.f24087b : sVarO2 instanceof q ? z.c.f24088c : z.c.f24089d;
        Intrinsics.checkNotNull(v7, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.positiveInfinityBounds = v7;
        this.lowerBoundVector = v6;
        this.upperBoundVector = v7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object f(b bVar, Object obj, k kVar, Object obj2, Function1 function1, Continuation continuation, int i6, Object obj3) {
        if ((i6 & 2) != 0) {
            kVar = bVar.defaultSpringSpec;
        }
        k kVar2 = kVar;
        if ((i6 & 4) != 0) {
            obj2 = bVar.n();
        }
        Object obj4 = obj2;
        if ((i6 & 8) != 0) {
            function1 = null;
        }
        return bVar.e(obj, kVar2, obj4, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T h(T value) {
        if (!Intrinsics.areEqual(this.lowerBoundVector, this.negativeInfinityBounds) || !Intrinsics.areEqual(this.upperBoundVector, this.positiveInfinityBounds)) {
            s sVar = (s) this.typeConverter.a().invoke(value);
            int size = sVar.getSize();
            boolean z6 = false;
            for (int i6 = 0; i6 < size; i6++) {
                if (sVar.a(i6) < this.lowerBoundVector.a(i6) || sVar.a(i6) > this.upperBoundVector.a(i6)) {
                    sVar.e(i6, RangesKt.coerceIn(sVar.a(i6), this.lowerBoundVector.a(i6), this.upperBoundVector.a(i6)));
                    z6 = true;
                }
            }
            if (z6) {
                return (T) this.typeConverter.b().invoke(sVar);
            }
        }
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        AnimationState<T, V> animationState = this.internalState;
        animationState.u().d();
        animationState.C(Long.MIN_VALUE);
        r(false);
    }

    private final Object q(f<T, V> fVar, T t6, Function1<? super b<T, V>, Unit> function1, Continuation<? super AnimationResult<T, V>> continuation) {
        return d1.e(this.mutatorMutex, null, new a(this, t6, fVar, this.internalState.getLastFrameTimeNanos(), function1, null), continuation, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(boolean z6) {
        this.isRunning.setValue(Boolean.valueOf(z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(T t6) {
        this.targetValue.setValue(t6);
    }

    public final Object e(T t6, k<T> kVar, T t7, Function1<? super b<T, V>, Unit> function1, Continuation<? super AnimationResult<T, V>> continuation) {
        return q(h.a(kVar, this.typeConverter, m(), t6, t7), t7, function1, continuation);
    }

    public final p008k1.n3<T> g() {
        return this.internalState;
    }

    public final AnimationState<T, V> j() {
        return this.internalState;
    }

    public final T k() {
        return this.targetValue.getValue();
    }

    public final v2<T, V> l() {
        return this.typeConverter;
    }

    public final T m() {
        return this.internalState.getValue();
    }

    public final T n() {
        return (T) this.typeConverter.b().invoke(o());
    }

    public final V o() {
        return (V) this.internalState.u();
    }

    public final boolean p() {
        return ((Boolean) this.isRunning.getValue()).booleanValue();
    }

    public final Object t(T t6, Continuation<? super Unit> continuation) {
        Object objE = d1.e(this.mutatorMutex, null, new C0314b(this, t6, null), continuation, 1, null);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    public final Object u(Continuation<? super Unit> continuation) {
        Object objE = d1.e(this.mutatorMutex, null, new c(this, null), continuation, 1, null);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    public /* synthetic */ b(Object obj, v2 v2Var, Object obj2, String str, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, v2Var, (i6 & 4) != 0 ? null : obj2, (i6 & 8) != 0 ? "Animatable" : str);
    }
}
