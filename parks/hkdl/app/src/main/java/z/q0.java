package z;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bR\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bR\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R&\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bR\u00020\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R+\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R+\u0010)\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!¨\u0006*"}, d2 = {"Lz/q0;", "", "", "label", "<init>", "(Ljava/lang/String;)V", "", "playTimeNanos", "", "j", "(J)V", "Lz/q0$a;", "animation", "g", "(Lz/q0$a;)V", "k", "l", "(Landroidx/compose/runtime/Composer;I)V", "a", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Lm1/c;", "b", "Lm1/c;", "_animations", "", "<set-?>", "c", "Lk1/o1;", "h", "()Z", "n", "(Z)V", "refreshChildNeeded", "d", "J", "startTimeNanos", "e", "i", "o", "isRunning", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,345:1\n1107#2:346\n1085#2,2:347\n85#3:349\n117#3,2:350\n85#3:352\n117#3,2:353\n1282#4,6:355\n1282#4,6:361\n424#5,8:367\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition\n*L\n145#1:346\n145#1:347,2\n146#1:349\n146#1:350,2\n148#1:352\n148#1:353,2\n166#1:355,6\n168#1:361,6\n203#1:367,8\n*E\n"})
public final class q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f24344f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String label;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m1.c<a<?, ?>> _animations = new m1.c<>(new a[16], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 refreshChildNeeded = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long startTimeNanos = Long.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 isRunning = androidx.compose.runtime.k0.d(Boolean.TRUE, null, 2, null);

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0004\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004BC\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u0005\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R+\u0010/\u001a\u00028\u00002\u0006\u0010*\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR0\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u00100\u001a\u0004\b1\u00102RB\u0010:\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001032\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001038\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010=R\u0016\u0010F\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lz/q0$a;", "T", "Lz/s;", "V", "Lk1/n3;", "initialValue", "targetValue", "Lz/v2;", "typeConverter", "Lz/k;", "animationSpec", "", "label", "<init>", "(Lz/q0;Ljava/lang/Object;Ljava/lang/Object;Lz/v2;Lz/k;Ljava/lang/String;)V", "", "C", "(Ljava/lang/Object;Ljava/lang/Object;Lz/k;)V", "", "playTimeNanos", "t", "(J)V", "B", "()V", "u", "a", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "setInitialValue$animation_core", "(Ljava/lang/Object;)V", "b", "i", "setTargetValue$animation_core", "c", "Lz/v2;", "getTypeConverter", "()Lz/v2;", "d", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "<set-?>", "e", "Lk1/o1;", "getValue", "A", "value", "Lz/k;", "getAnimationSpec", "()Lz/k;", "Lz/c2;", "g", "Lz/c2;", "getAnimation", "()Lz/c2;", "setAnimation$animation_core", "(Lz/c2;)V", "animation", "", "h", "Z", "q", "()Z", "setFinished$animation_core", "(Z)V", "isFinished", "startOnTheNextFrame", "j", "J", "playTimeNanosOffset", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,345:1\n85#2:346\n117#2,2:347\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState\n*L\n79#1:346\n79#1:347,2\n*E\n"})
    public final class a<T, V extends s> implements p008k1.n3<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private T initialValue;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private T targetValue;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final v2<T, V> typeConverter;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final String label;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final p008k1.o1 value;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private k<T> animationSpec;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private c2<T, V> animation;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean isFinished;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private boolean startOnTheNextFrame;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private long playTimeNanosOffset;

        public a(T t6, T t7, v2<T, V> v2Var, k<T> kVar, String str) {
            this.initialValue = t6;
            this.targetValue = t7;
            this.typeConverter = v2Var;
            this.label = str;
            this.value = androidx.compose.runtime.k0.d(t6, null, 2, null);
            this.animationSpec = kVar;
            this.animation = new c2<>(this.animationSpec, v2Var, this.initialValue, this.targetValue, null, 16, null);
        }

        public void A(T t6) {
            this.value.setValue(t6);
        }

        public final void B() {
            A(this.animation.f());
            this.startOnTheNextFrame = true;
        }

        public final void C(T initialValue, T targetValue, k<T> animationSpec) {
            this.initialValue = initialValue;
            this.targetValue = targetValue;
            this.animationSpec = animationSpec;
            this.animation = new c2<>(animationSpec, this.typeConverter, initialValue, targetValue, null, 16, null);
            q0.this.n(true);
            this.isFinished = false;
            this.startOnTheNextFrame = true;
        }

        public final T f() {
            return this.initialValue;
        }

        @Override // p008k1.n3
        public T getValue() {
            return this.value.getValue();
        }

        public final T i() {
            return this.targetValue;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getIsFinished() {
            return this.isFinished;
        }

        public final void t(long playTimeNanos) {
            q0.this.n(false);
            if (this.startOnTheNextFrame) {
                this.startOnTheNextFrame = false;
                this.playTimeNanosOffset = playTimeNanos;
            }
            long j6 = playTimeNanos - this.playTimeNanosOffset;
            A(this.animation.e(j6));
            this.isFinished = this.animation.b(j6);
        }

        public final void u() {
            this.startOnTheNextFrame = true;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1", f = "InfiniteTransition.kt", i = {0, 0, 1, 1}, l = {172, 193}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "durationScale", "$this$LaunchedEffect", "durationScale"}, s = {"L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$run$1$1\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,345:1\n424#2,8:346\n424#2,8:354\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$run$1$1\n*L\n179#1:346,8\n184#1:354,8\n*E\n"})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f24361j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f24362k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f24363l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ p008k1.o1<p008k1.n3<Long>> f24364m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ q0 f24365n;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1$3", f = "InfiniteTransition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<Float, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f24366j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ float f24367k;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            public final Object a(float f6, Continuation<? super Boolean> continuation) {
                return create(Float.valueOf(f6), continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.f24367k = ((Number) obj).floatValue();
                return aVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Number) obj).floatValue(), (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f24366j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.f24367k > 0.0f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p008k1.o1<p008k1.n3<Long>> o1Var, q0 q0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f24364m = o1Var;
            this.f24365n = q0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(p008k1.o1 o1Var, q0 q0Var, Ref.FloatRef floatRef, kotlinx.coroutines.p0 p0Var, long j6) {
            p008k1.n3 n3Var = (p008k1.n3) o1Var.getValue();
            long jLongValue = n3Var != null ? ((Number) n3Var.getValue()).longValue() : j6;
            if (q0Var.startTimeNanos == Long.MIN_VALUE || floatRef.element != b2.E(p0Var.getCoroutineContext())) {
                q0Var.startTimeNanos = j6;
                m1.c cVar = q0Var._animations;
                Object[] objArr = cVar.content;
                int size = cVar.getSize();
                for (int i6 = 0; i6 < size; i6++) {
                    ((a) objArr[i6]).u();
                }
                floatRef.element = b2.E(p0Var.getCoroutineContext());
            }
            if (floatRef.element == 0.0f) {
                m1.c cVar2 = q0Var._animations;
                Object[] objArr2 = cVar2.content;
                int size2 = cVar2.getSize();
                for (int i7 = 0; i7 < size2; i7++) {
                    ((a) objArr2[i7]).B();
                }
            } else {
                q0Var.j((long) ((jLongValue - q0Var.startTimeNanos) / floatRef.element));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float e(kotlinx.coroutines.p0 p0Var) {
            return b2.E(p0Var.getCoroutineContext());
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f24364m, this.f24365n, continuation);
            bVar.f24363l = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0040 A[PHI: r1 r8
  0x0040: PHI (r1v3 kotlin.jvm.internal.Ref$FloatRef) = 
  (r1v1 kotlin.jvm.internal.Ref$FloatRef)
  (r1v2 kotlin.jvm.internal.Ref$FloatRef)
  (r1v2 kotlin.jvm.internal.Ref$FloatRef)
  (r1v7 kotlin.jvm.internal.Ref$FloatRef)
 binds: [B:10:0x0030, B:15:0x005b, B:17:0x0076, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]
  0x0040: PHI (r8v4 kotlinx.coroutines.p0) = (r8v2 kotlinx.coroutines.p0), (r8v3 kotlinx.coroutines.p0), (r8v3 kotlinx.coroutines.p0), (r8v7 kotlinx.coroutines.p0) binds: [B:10:0x0030, B:15:0x005b, B:17:0x0076, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:14:0x0056 A[PHI: r1 r8
  0x0056: PHI (r1v2 kotlin.jvm.internal.Ref$FloatRef) = (r1v3 kotlin.jvm.internal.Ref$FloatRef), (r1v5 kotlin.jvm.internal.Ref$FloatRef) binds: [B:12:0x0053, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0056: PHI (r8v3 kotlinx.coroutines.p0) = (r8v4 kotlinx.coroutines.p0), (r8v5 kotlinx.coroutines.p0) binds: [B:12:0x0053, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:16:0x005d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005b -> B:11:0x0040). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0076 -> B:11:0x0040). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.f24362k
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L30
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r7.f24361j
                kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref.FloatRef) r1
                java.lang.Object r4 = r7.f24363l
                kotlinx.coroutines.p0 r4 = (kotlinx.coroutines.p0) r4
                kotlin.ResultKt.throwOnFailure(r8)
                r8 = r4
                goto L40
            L1b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L23:
                java.lang.Object r1 = r7.f24361j
                kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref.FloatRef) r1
                java.lang.Object r4 = r7.f24363l
                kotlinx.coroutines.p0 r4 = (kotlinx.coroutines.p0) r4
                kotlin.ResultKt.throwOnFailure(r8)
                r8 = r4
                goto L56
            L30:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.f24363l
                kotlinx.coroutines.p0 r8 = (kotlinx.coroutines.p0) r8
                kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
                r1.<init>()
                r4 = 1065353216(0x3f800000, float:1.0)
                r1.element = r4
            L40:
                k1.o1<k1.n3<java.lang.Long>> r4 = r7.f24364m
                z.q0 r5 = r7.f24365n
                z.r0 r6 = new z.r0
                r6.<init>()
                r7.f24363l = r8
                r7.f24361j = r1
                r7.f24362k = r3
                java.lang.Object r4 = z.n0.a(r6, r7)
                if (r4 != r0) goto L56
                goto L78
            L56:
                float r4 = r1.element
                r5 = 0
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 != 0) goto L40
                z.s0 r4 = new z.s0
                r4.<init>()
                ln0.i r4 = androidx.compose.runtime.d0.p(r4)
                z.q0$b$a r5 = new z.q0$b$a
                r6 = 0
                r5.<init>(r6)
                r7.f24363l = r8
                r7.f24361j = r1
                r7.f24362k = r2
                java.lang.Object r4 = ln0.k.C(r4, r5, r7)
                if (r4 != r0) goto L40
            L78:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: z.q0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public q0(String str) {
        this.label = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean h() {
        return ((Boolean) this.refreshChildNeeded.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean i() {
        return ((Boolean) this.isRunning.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(long playTimeNanos) {
        m1.c<a<?, ?>> cVar = this._animations;
        a<?, ?>[] aVarArr = cVar.content;
        int size = cVar.getSize();
        boolean z6 = true;
        for (int i6 = 0; i6 < size; i6++) {
            a<?, ?> aVar = aVarArr[i6];
            if (!aVar.getIsFinished()) {
                aVar.t(playTimeNanos);
            }
            if (!aVar.getIsFinished()) {
                z6 = false;
            }
        }
        o(!z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(q0 q0Var, int i6, Composer composer, int i7) {
        q0Var.l(composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(boolean z6) {
        this.refreshChildNeeded.setValue(Boolean.valueOf(z6));
    }

    private final void o(boolean z6) {
        this.isRunning.setValue(Boolean.valueOf(z6));
    }

    public final void g(a<?, ?> animation) {
        this._animations.c(animation);
        n(true);
    }

    public final void k(a<?, ?> animation) {
        this._animations.s(animation);
    }

    public final void l(Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-318043801);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(this) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-318043801, i7, -1, "androidx.compose.animation.core.InfiniteTransition.run (InfiniteTransition.kt:164)");
            }
            Object objO = composerD.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = androidx.compose.runtime.k0.d(null, null, 2, null);
                composerD.I(objO);
            }
            p008k1.o1 o1Var = (p008k1.o1) objO;
            if (i() || h()) {
                composerD.v(-144783432);
                boolean zR = composerD.R(this);
                Object objO2 = composerD.O();
                if (zR || objO2 == companion.a()) {
                    objO2 = new b(o1Var, this, null);
                    composerD.I(objO2);
                }
                Function0.g(this, (Function2) objO2, composerD, i7 & 14);
                composerD.t();
            } else {
                composerD.v(-143396709);
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        p008k1.d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: z.p0
                public final Object invoke(Object obj, Object obj2) {
                    return q0.m(this.f24326a, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
