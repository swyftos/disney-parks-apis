package z;

import com.baidu.location.LocationConst;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ar\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u000426\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a\u0098\u0001\u0010\u0014\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000426\u0010\f\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015\u001ay\u0010\u001c\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00172%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001bH\u0086@¢\u0006\u0004\b\u001c\u0010\u001d\u001ao\u0010\u001f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\b\b\u0002\u0010\u0018\u001a\u00020\u00172%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 \u001au\u0010%\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010!2\b\b\u0002\u0010$\u001a\u00020#2%\b\u0002\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001bH\u0080@¢\u0006\u0004\b%\u0010&\u001aY\u0010*\u001a\u00028\u0000\"\u0004\b\u0000\u0010'\"\u0004\b\u0001\u0010\u000f\"\b\b\u0002\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020!2!\u0010)\u001a\u001d\u0012\u0013\u0012\u00110#¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b((\u0012\u0004\u0012\u00028\u00000\u0019H\u0082@¢\u0006\u0004\b*\u0010+\u001aC\u0010-\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016H\u0000¢\u0006\u0004\b-\u0010.\u001a\u008c\u0001\u00101\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a2\u0006\u0010(\u001a\u00020#2\u0006\u0010/\u001a\u00020\u00002\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010!2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162#\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001bH\u0002¢\u0006\u0004\b1\u00102\u001a\u008c\u0001\u00104\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0011*\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a2\u0006\u0010(\u001a\u00020#2\u0006\u00103\u001a\u00020#2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010!2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162#\u0010\f\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0002\b\u001bH\u0002¢\u0006\u0004\b4\u00105\"\u0018\u0010/\u001a\u00020\u0000*\u0002068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"", "initialValue", "targetValue", "initialVelocity", "Lz/k;", "animationSpec", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "velocity", "", "block", "j", "(FFFLz/k;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lz/s;", "V", "Lz/v2;", "typeConverter", "l", "(Lz/v2;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lz/k;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz/m;", "", "sequentialAnimation", "Lkotlin/Function1;", "Lz/j;", "Lkotlin/ExtensionFunctionType;", "x", "(Lz/m;Ljava/lang/Object;Lz/k;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz/a0;", "u", "(Lz/m;Lz/a0;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz/f;", "animation", "", "startTimeNanos", "k", "(Lz/m;Lz/f;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "frameTimeNanos", "onFrame", "A", "(Lz/f;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "F", "(Lz/j;Lz/m;)V", "durationScale", "anim", "D", "(Lz/j;JFLz/f;Lz/m;Lkotlin/jvm/functions/Function1;)V", "playTimeNanos", "C", "(Lz/j;JJLz/f;Lz/m;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/coroutines/CoroutineContext;", "E", "(Lkotlin/coroutines/CoroutineContext;)F", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSuspendAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendAnimation.kt\nandroidx/compose/animation/core/SuspendAnimationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n*L\n1#1,363:1\n1#2:364\n53#3,4:365\n*S KotlinDebug\n*F\n+ 1 SuspendAnimation.kt\nandroidx/compose/animation/core/SuspendAnimationKt\n*L\n312#1:365,4\n*E\n"})
public final class b2 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SuspendAnimationKt", f = "SuspendAnimation.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {231, 280}, m = "animate", n = {"$this$animate", "animation", "block", "lateInitScope", "$this$animate", "animation", "block", "lateInitScope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class a<T, V extends s> extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f24077j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f24078k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f24079l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f24080m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f24081n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f24082o;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f24081n = obj;
            this.f24082o |= Integer.MIN_VALUE;
            return b2.k(null, null, 0L, null, this);
        }
    }

    private static final <R, T, V extends s> Object A(f<T, V> fVar, final Function1<? super Long, ? extends R> function1, Continuation<? super R> continuation) {
        return fVar.getIsInfinite() ? n0.a(function1, continuation) : p008k1.g1.c(new Function1() { // from class: z.z1
            public final Object invoke(Object obj) {
                return b2.B(function1, ((Long) obj).longValue());
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object B(Function1 function1, long j6) {
        return function1.invoke(Long.valueOf(j6));
    }

    private static final <T, V extends s> void C(j<T, V> jVar, long j6, long j7, f<T, V> fVar, AnimationState<T, V> animationState, Function1<? super j<T, V>, Unit> function1) {
        jVar.j(j6);
        jVar.l(fVar.e(j7));
        jVar.m(fVar.g(j7));
        if (fVar.b(j7)) {
            jVar.i(jVar.getLastFrameTimeNanos());
            jVar.k(false);
        }
        F(jVar, animationState);
        function1.invoke(jVar);
    }

    private static final <T, V extends s> void D(j<T, V> jVar, long j6, float f6, f<T, V> fVar, AnimationState<T, V> animationState, Function1<? super j<T, V>, Unit> function1) {
        C(jVar, j6, f6 == 0.0f ? fVar.getDurationNanos() : (long) ((j6 - jVar.getStartTimeNanos()) / f6), fVar, animationState, function1);
    }

    public static final float E(CoroutineContext coroutineContext) {
        y1.k kVar = (y1.k) coroutineContext.get(y1.k.INSTANCE);
        float fT = kVar != null ? kVar.T() : 1.0f;
        if (!(fT >= 0.0f)) {
            e1.b("negative scale factor");
        }
        return fT;
    }

    public static final <T, V extends s> void F(j<T, V> jVar, AnimationState<T, V> animationState) {
        animationState.E(jVar.e());
        t.f(animationState.u(), jVar.g());
        animationState.B(jVar.getFinishedTimeNanos());
        animationState.C(jVar.getLastFrameTimeNanos());
        animationState.D(jVar.h());
    }

    public static final Object j(float f6, float f7, float f8, k<Float> kVar, Function2<? super Float, ? super Float, Unit> function2, Continuation<? super Unit> continuation) {
        Object objL = l(p3.O(FloatCompanionObject.INSTANCE), Boxing.boxFloat(f6), Boxing.boxFloat(f7), Boxing.boxFloat(f8), kVar, function2, continuation);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x012e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0137  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final <T, V extends s> Object k(final AnimationState<T, V> animationState, f<T, V> fVar, long j6, final Function1<? super j<T, V>, Unit> function1, Continuation<? super Unit> continuation) {
        a aVar;
        final Ref.ObjectRef objectRef;
        final AnimationState<T, V> animationState2;
        AnimationState<T, V> animationState3;
        Ref.ObjectRef objectRef2;
        Function1<? super j<T, V>, Unit> function2;
        j jVar;
        j jVar2;
        Function1 function3;
        final f<T, V> fVar2 = fVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f24082o;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f24082o = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar2 = aVar;
        Object obj = aVar2.f24081n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar2.f24082o;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            final T tE = fVar2.e(0L);
            final s sVarG = fVar2.g(0L);
            objectRef = new Ref.ObjectRef();
            if (j6 == Long.MIN_VALUE) {
                try {
                    final float fE = E(aVar2.getContext());
                    animationState2 = animationState;
                    try {
                        Function1 function4 = new Function1() { // from class: z.u1
                            public final Object invoke(Object obj2) {
                                return b2.r(objectRef, tE, fVar2, sVarG, animationState2, fE, function1, ((Long) obj2).longValue());
                            }
                        };
                        objectRef2 = objectRef;
                        try {
                            aVar2.f24077j = animationState2;
                            aVar2.f24078k = fVar2;
                            aVar2.f24079l = function1;
                            aVar2.f24080m = objectRef2;
                            aVar2.f24082o = 1;
                            if (A(fVar2, function4, aVar2) != coroutine_suspended) {
                                animationState3 = animationState2;
                                function2 = function1;
                                objectRef = objectRef2;
                            }
                            return coroutine_suspended;
                        } catch (CancellationException e7) {
                            e = e7;
                            animationState3 = animationState2;
                            objectRef = objectRef2;
                            jVar = (j) objectRef.element;
                            if (jVar != null) {
                                jVar.k(false);
                            }
                            jVar2 = (j) objectRef.element;
                            if (jVar2 != null && jVar2.getLastFrameTimeNanos() == animationState3.getLastFrameTimeNanos()) {
                                animationState3.D(false);
                            }
                            throw e;
                        }
                    } catch (CancellationException e8) {
                        e = e8;
                        animationState3 = animationState2;
                        jVar = (j) objectRef.element;
                        if (jVar != null) {
                            jVar.k(false);
                        }
                        jVar2 = (j) objectRef.element;
                        if (jVar2 != null) {
                            animationState3.D(false);
                        }
                        throw e;
                    }
                } catch (CancellationException e9) {
                    e = e9;
                    animationState2 = animationState;
                }
            } else {
                objectRef2 = objectRef;
                try {
                    j jVar3 = new j(tE, fVar2.d(), sVarG, j6, fVar2.f(), j6, true, new Function0() { // from class: z.v1
                        public final Object invoke() {
                            return b2.t(animationState);
                        }
                    });
                    D(jVar3, j6, E(aVar2.getContext()), fVar2, animationState, function1);
                    objectRef2.element = jVar3;
                    animationState3 = animationState;
                    fVar2 = fVar;
                    function2 = function1;
                    objectRef = objectRef2;
                } catch (CancellationException e10) {
                    e = e10;
                    animationState3 = animationState;
                    objectRef = objectRef2;
                    jVar = (j) objectRef.element;
                    if (jVar != null) {
                        jVar.k(false);
                    }
                    jVar2 = (j) objectRef.element;
                    if (jVar2 != null) {
                        animationState3.D(false);
                    }
                    throw e;
                }
            }
        } else {
            if (i7 != 1 && i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) aVar2.f24080m;
            function2 = (Function1) aVar2.f24079l;
            fVar2 = (f) aVar2.f24078k;
            animationState3 = (AnimationState) aVar2.f24077j;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (CancellationException e11) {
                e = e11;
                jVar = (j) objectRef.element;
                if (jVar != null) {
                    jVar.k(false);
                }
                jVar2 = (j) objectRef.element;
                if (jVar2 != null) {
                    animationState3.D(false);
                }
                throw e;
            }
        }
        do {
            Object obj2 = objectRef.element;
            Intrinsics.checkNotNull(obj2);
            if (!((j) obj2).h()) {
                return Unit.INSTANCE;
            }
            final float fE2 = E(aVar2.getContext());
            final Ref.ObjectRef objectRef3 = objectRef;
            final Function1<? super j<T, V>, Unit> function5 = function2;
            final f<T, V> fVar3 = fVar2;
            final AnimationState<T, V> animationState4 = animationState3;
            try {
                function3 = new Function1() { // from class: z.w1
                    public final Object invoke(Object obj3) {
                        return b2.o(objectRef3, fE2, fVar3, animationState4, function5, ((Long) obj3).longValue());
                    }
                };
                objectRef = objectRef3;
                fVar2 = fVar3;
                animationState3 = animationState4;
                function2 = function5;
                aVar2.f24077j = animationState3;
                aVar2.f24078k = fVar2;
                aVar2.f24079l = function2;
                aVar2.f24080m = objectRef;
                aVar2.f24082o = 2;
            } catch (CancellationException e12) {
                e = e12;
                objectRef = objectRef3;
                animationState3 = animationState4;
                jVar = (j) objectRef.element;
                if (jVar != null) {
                    jVar.k(false);
                }
                jVar2 = (j) objectRef.element;
                if (jVar2 != null) {
                    animationState3.D(false);
                }
                throw e;
            }
        } while (A(fVar2, function3, aVar2) != coroutine_suspended);
        return coroutine_suspended;
    }

    public static final <T, V extends s> Object l(final v2<T, V> v2Var, T t6, T t7, T t8, k<T> kVar, final Function2<? super T, ? super T, Unit> function2, Continuation<? super Unit> continuation) {
        s sVarG;
        if (t8 == null || (sVarG = (s) v2Var.a().invoke(t8)) == null) {
            sVarG = t.g((s) v2Var.a().invoke(t6));
        }
        s sVar = sVarG;
        Object objN = n(new AnimationState(v2Var, t6, sVar, 0L, 0L, false, 56, null), new c2(kVar, v2Var, t6, t7, sVar), 0L, new Function1() { // from class: z.s1
            public final Object invoke(Object obj) {
                return b2.p(function2, v2Var, (j) obj);
            }
        }, continuation, 2, null);
        return objN == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objN : Unit.INSTANCE;
    }

    public static /* synthetic */ Object m(float f6, float f7, float f8, k kVar, Function2 function2, Continuation continuation, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            f8 = 0.0f;
        }
        if ((i6 & 8) != 0) {
            kVar = l.j(0.0f, 0.0f, null, 7, null);
        }
        return j(f6, f7, f8, kVar, function2, continuation);
    }

    public static /* synthetic */ Object n(AnimationState animationState, f fVar, long j6, Function1 function1, Continuation continuation, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            j6 = Long.MIN_VALUE;
        }
        long j7 = j6;
        if ((i6 & 4) != 0) {
            function1 = new Function1() { // from class: z.y1
                public final Object invoke(Object obj2) {
                    return b2.q((j) obj2);
                }
            };
        }
        return k(animationState, fVar, j7, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Ref.ObjectRef objectRef, float f6, f fVar, AnimationState animationState, Function1 function1, long j6) {
        Object obj = objectRef.element;
        Intrinsics.checkNotNull(obj);
        D((j) obj, j6, f6, fVar, animationState, function1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function2 function2, v2 v2Var, j jVar) {
        function2.invoke(jVar.e(), v2Var.b().invoke(jVar.g()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(j jVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Ref.ObjectRef objectRef, Object obj, f fVar, s sVar, final AnimationState animationState, float f6, Function1 function1, long j6) {
        j jVar = new j(obj, fVar.d(), sVar, j6, fVar.f(), j6, true, new Function0() { // from class: z.a2
            public final Object invoke() {
                return b2.s(animationState);
            }
        });
        D(jVar, j6, f6, fVar, animationState, function1);
        objectRef.element = jVar;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(AnimationState animationState) {
        animationState.D(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(AnimationState animationState) {
        animationState.D(false);
        return Unit.INSTANCE;
    }

    public static final <T, V extends s> Object u(AnimationState<T, V> animationState, a0<T> a0Var, boolean z6, Function1<? super j<T, V>, Unit> function1, Continuation<? super Unit> continuation) {
        Object objK = k(animationState, new z(a0Var, animationState.q(), animationState.getValue(), animationState.u()), z6 ? animationState.getLastFrameTimeNanos() : Long.MIN_VALUE, function1, continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    public static /* synthetic */ Object v(AnimationState animationState, a0 a0Var, boolean z6, Function1 function1, Continuation continuation, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        if ((i6 & 4) != 0) {
            function1 = new Function1() { // from class: z.x1
                public final Object invoke(Object obj2) {
                    return b2.w((j) obj2);
                }
            };
        }
        return u(animationState, a0Var, z6, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(j jVar) {
        return Unit.INSTANCE;
    }

    public static final <T, V extends s> Object x(AnimationState<T, V> animationState, T t6, k<T> kVar, boolean z6, Function1<? super j<T, V>, Unit> function1, Continuation<? super Unit> continuation) {
        Object objK = k(animationState, new c2(kVar, animationState.q(), animationState.getValue(), t6, animationState.u()), z6 ? animationState.getLastFrameTimeNanos() : Long.MIN_VALUE, function1, continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    public static /* synthetic */ Object y(AnimationState animationState, Object obj, k kVar, boolean z6, Function1 function1, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 2) != 0) {
            kVar = l.j(0.0f, 0.0f, null, 7, null);
        }
        k kVar2 = kVar;
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        boolean z7 = z6;
        if ((i6 & 8) != 0) {
            function1 = new Function1() { // from class: z.t1
                public final Object invoke(Object obj3) {
                    return b2.z((j) obj3);
                }
            };
        }
        return x(animationState, obj, kVar2, z7, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(j jVar) {
        return Unit.INSTANCE;
    }
}
