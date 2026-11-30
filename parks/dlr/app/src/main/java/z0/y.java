package z0;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.r2;
import p008n1.y1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR*\u0010\u0012\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R+\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lz0/y;", "", "", "animate", "<init>", "(Z)V", "", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Z", "c", "()Z", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/f2;", "Landroidx/compose/foundation/AtomicReference;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "animationJob", "", "<set-?>", "Ln1/y1;", "d", "()F", "e", "(F)V", "cursorAlpha", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCursorAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CursorAnimationState.kt\nandroidx/compose/foundation/text/input/internal/CursorAnimationState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,99:1\n81#2:100\n114#2,2:101\n*S KotlinDebug\n*F\n+ 1 CursorAnimationState.kt\nandroidx/compose/foundation/text/input/internal/CursorAnimationState\n*L\n44#1:100\n44#1:101,2\n*E\n"})
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean animate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private AtomicReference<f2> animationJob = new AtomicReference<>(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 cursorAlpha = r2.a(0.0f);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2", f = "CursorAnimationState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f23219o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f23220p;

        /* JADX INFO: renamed from: z0.y$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1", f = "CursorAnimationState.kt", i = {}, l = {72, 77, 79, 81}, m = "invokeSuspend", n = {}, s = {})
        static final class C0290a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f23222o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ f2 f23223p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ y f23224q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0290a(f2 f2Var, y yVar, Continuation<? super C0290a> continuation) {
                super(2, continuation);
                this.f23223p = f2Var;
                this.f23224q = yVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0290a(this.f23223p, this.f23224q, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0067  */
            /* JADX WARN: Code duplicated, block: B:33:0x0068 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:8:0x0019, B:36:0x0076, B:30:0x005f, B:33:0x0068, B:14:0x0027, B:15:0x002b, B:28:0x0059, B:29:0x005e, B:23:0x0043, B:25:0x0050), top: B:40:0x000f }] */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
            
                if (kotlinx.coroutines.z0.b(500, r10) == r0) goto L35;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0073 -> B:36:0x0076). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f23222o;
                try {
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        f2 f2Var = this.f23223p;
                        if (f2Var != null) {
                            this.f23222o = 1;
                            if (i2.g(f2Var, this) != coroutine_suspended) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i6 != 1) {
                        if (i6 == 2) {
                            ResultKt.throwOnFailure(obj);
                            throw new KotlinNothingValueException();
                        }
                        if (i6 == 3) {
                            ResultKt.throwOnFailure(obj);
                            this.f23224q.e(0.0f);
                            this.f23222o = 4;
                        } else {
                            if (i6 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        this.f23224q.e(1.0f);
                        this.f23222o = 3;
                        if (kotlinx.coroutines.z0.b(500L, this) == coroutine_suspended) {
                            this.f23224q.e(0.0f);
                            this.f23222o = 4;
                        }
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f23224q.e(1.0f);
                    if (!this.f23224q.getAnimate()) {
                        this.f23222o = 2;
                        if (kotlinx.coroutines.z0.a(this) == coroutine_suspended) {
                        }
                        throw new KotlinNothingValueException();
                    }
                    this.f23222o = 3;
                    if (kotlinx.coroutines.z0.b(500L, this) == coroutine_suspended) {
                        this.f23224q.e(0.0f);
                        this.f23222o = 4;
                    }
                    return coroutine_suspended;
                } catch (Throwable th) {
                    this.f23224q.e(0.0f);
                    throw th;
                }
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = y.this.new a(continuation);
            aVar.f23220p = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f23219o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(a0.d1.a(y.this.animationJob, null, kotlinx.coroutines.i.d((kotlinx.coroutines.p0) this.f23220p, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0290a((f2) y.this.animationJob.getAndSet(null), y.this, null), 3, (Object) null)));
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public y(boolean z5) {
        this.animate = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(float f6) {
        this.cursorAlpha.n(f6);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getAnimate() {
        return this.animate;
    }

    public final float d() {
        return this.cursorAlpha.a();
    }

    @Nullable
    public final Object f(@NotNull Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.q0.g(new a(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }
}
