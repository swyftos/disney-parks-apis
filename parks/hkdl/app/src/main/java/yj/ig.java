package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
public final class ig implements ln0.i<JSONObject> {
    public final /* synthetic */ ln0.i a;
    public final /* synthetic */ rc b;

    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n*L\n1#1,222:1\n54#2:223\n81#3:224\n*E\n"})
    public static final class a<T> implements ln0.j {
        public final /* synthetic */ ln0.j a;
        public final /* synthetic */ rc b;

        /* JADX INFO: renamed from: yj.ig$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$special$$inlined$map$4$2", f = "AnalyticsPipeline.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
        public static final class C0320a extends ContinuationImpl {
            public /* synthetic */ Object j;
            public int k;

            public C0320a(Continuation continuation) {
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
            C0320a c0320a;
            JSONObject jSONObjectA;
            if (continuation instanceof C0320a) {
                c0320a = (C0320a) continuation;
                int i = c0320a.k;
                if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                    c0320a.k = i - LinearLayoutManager.INVALID_OFFSET;
                } else {
                    c0320a = new C0320a(continuation);
                }
            } else {
                c0320a = new C0320a(continuation);
            }
            Object obj2 = c0320a.j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0320a.k;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                ln0.j jVar = this.a;
                ri.a aVar = (ri.a) obj;
                rc rcVar = this.b;
                rcVar.getClass();
                try {
                    jSONObjectA = r7.a(aVar);
                    if (jSONObjectA != null) {
                        aVar.m();
                        rcVar.b.f("Pushing event: [ " + jSONObjectA + " ] through the stream");
                    } else {
                        jSONObjectA = null;
                    }
                } catch (Throwable th2) {
                    rcVar.b.i(th2, "Pipeline processing of an action event builder failed!");
                }
                c0320a.k = 1;
                if (jVar.emit(jSONObjectA, c0320a) == coroutine_suspended) {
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

    public ig(ln0.i iVar, rc rcVar) {
        this.a = iVar;
        this.b = rcVar;
    }

    public final Object collect(ln0.j jVar, Continuation continuation) {
        Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
