package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
public final class uf implements ln0.i<ri.a> {
    public final /* synthetic */ ln0.i a;
    public final /* synthetic */ rc b;

    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n*L\n1#1,222:1\n54#2:223\n78#3:224\n*E\n"})
    public static final class a<T> implements ln0.j {
        public final /* synthetic */ ln0.j a;
        public final /* synthetic */ rc b;

        /* JADX INFO: renamed from: yj.uf$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$special$$inlined$map$3$2", f = "AnalyticsPipeline.kt", i = {}, l = {224, 223}, m = "emit", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
        public static final class C0325a extends ContinuationImpl {
            public /* synthetic */ Object j;
            public int k;
            public ln0.j l;

            public C0325a(Continuation continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.j = obj;
                this.k |= LinearLayoutManager.INVALID_OFFSET;
                return a.this.emit(null, this);
            }
        }

        public a(ln0.j jVar, rc rcVar) {
            this.a = jVar;
            this.b = rcVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
        
            if (r6.emit(r8, r0) == r1) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, Continuation continuation) {
            C0325a c0325a;
            ln0.j jVar;
            if (continuation instanceof C0325a) {
                c0325a = (C0325a) continuation;
                int i = c0325a.k;
                if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                    c0325a.k = i - LinearLayoutManager.INVALID_OFFSET;
                } else {
                    c0325a = new C0325a(continuation);
                }
            } else {
                c0325a = new C0325a(continuation);
            }
            Object obj2 = c0325a.j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0325a.k;
            if (i2 != 0) {
                if (i2 == 1) {
                    jVar = c0325a.l;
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
            ln0.j jVar2 = this.a;
            rc rcVar = this.b;
            c0325a.l = jVar2;
            c0325a.k = 1;
            Object objC = rc.c(rcVar, (ri.a) obj, c0325a);
            if (objC != coroutine_suspended) {
                obj2 = objC;
                jVar = jVar2;
            }
            return coroutine_suspended;
            c0325a.l = null;
            c0325a.k = 2;
        }
    }

    public uf(ln0.i iVar, rc rcVar) {
        this.a = iVar;
        this.b = rcVar;
    }

    public final Object collect(ln0.j jVar, Continuation continuation) {
        Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
