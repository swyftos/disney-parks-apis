package ak;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
public final class uf implements zm0.i<ti.a> {
    public final /* synthetic */ zm0.i a;
    public final /* synthetic */ rc b;

    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n*L\n1#1,222:1\n54#2:223\n78#3:224\n*E\n"})
    public static final class a<T> implements zm0.j {
        public final /* synthetic */ zm0.j a;
        public final /* synthetic */ rc b;

        /* JADX INFO: renamed from: ak.uf$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$special$$inlined$map$3$2", f = "AnalyticsPipeline.kt", i = {}, l = {224, 223}, m = "emit", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
        public static final class C0016a extends ContinuationImpl {
            public /* synthetic */ Object o;
            public int p;
            public zm0.j q;

            public C0016a(Continuation continuation) {
                super(continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.o = obj;
                this.p |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(zm0.j jVar, rc rcVar) {
            this.a = jVar;
            this.b = rcVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
        
            if (r6.emit(r8, r0) == r1) goto L22;
         */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, @NotNull Continuation continuation) {
            C0016a c0016a;
            zm0.j jVar;
            if (continuation instanceof C0016a) {
                c0016a = (C0016a) continuation;
                int i = c0016a.p;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0016a.p = i - Integer.MIN_VALUE;
                } else {
                    c0016a = new C0016a(continuation);
                }
            } else {
                c0016a = new C0016a(continuation);
            }
            Object obj2 = c0016a.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0016a.p;
            if (i2 != 0) {
                if (i2 == 1) {
                    jVar = c0016a.q;
                    ResultKt.throwOnFailure(obj2);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj2);
            zm0.j jVar2 = this.a;
            rc rcVar = this.b;
            c0016a.q = jVar2;
            c0016a.p = 1;
            Object objC = rc.c(rcVar, (ti.a) obj, c0016a);
            if (objC != coroutine_suspended) {
                obj2 = objC;
                jVar = jVar2;
            }
            return coroutine_suspended;
            c0016a.q = null;
            c0016a.p = 2;
        }
    }

    public uf(zm0.i iVar, rc rcVar) {
        this.a = iVar;
        this.b = rcVar;
    }

    @Nullable
    public final Object collect(@NotNull zm0.j jVar, @NotNull Continuation continuation) {
        Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
