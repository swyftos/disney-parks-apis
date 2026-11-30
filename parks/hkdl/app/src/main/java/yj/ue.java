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
public final class ue implements ln0.i<ri.a.AbstractC0243a<?>> {
    public final /* synthetic */ fe a;
    public final /* synthetic */ rc b;

    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n*L\n1#1,222:1\n54#2:223\n74#3:224\n*E\n"})
    public static final class a<T> implements ln0.j {
        public final /* synthetic */ ln0.j a;
        public final /* synthetic */ rc b;

        /* JADX INFO: renamed from: yj.ue$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$special$$inlined$map$1$2", f = "AnalyticsPipeline.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
        public static final class C0324a extends ContinuationImpl {
            public /* synthetic */ Object j;
            public int k;

            public C0324a(Continuation continuation) {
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
        public final Object emit(Object obj, Continuation continuation) {
            C0324a c0324a;
            ri.a.AbstractC0243a<?> abstractC0243aB;
            if (continuation instanceof C0324a) {
                c0324a = (C0324a) continuation;
                int i = c0324a.k;
                if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                    c0324a.k = i - LinearLayoutManager.INVALID_OFFSET;
                } else {
                    c0324a = new C0324a(continuation);
                }
            } else {
                c0324a = new C0324a(continuation);
            }
            Object obj2 = c0324a.j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0324a.k;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                ln0.j jVar = this.a;
                ri.a.AbstractC0243a<?> abstractC0243a = (ri.a.AbstractC0243a) obj;
                rc rcVar = this.b;
                rcVar.getClass();
                try {
                    pi.d dVar = rcVar.h;
                    abstractC0243aB = dVar != null ? dVar.b(abstractC0243a) : null;
                } catch (Throwable th2) {
                    rcVar.b.i(th2, "Pipeline processing of an action event builder failed!");
                }
                c0324a.k = 1;
                if (jVar.emit(abstractC0243aB, c0324a) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
            }
            return Unit.INSTANCE;
        }
    }

    public ue(fe feVar, rc rcVar) {
        this.a = feVar;
        this.b = rcVar;
    }

    public final Object collect(ln0.j jVar, Continuation continuation) {
        Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
