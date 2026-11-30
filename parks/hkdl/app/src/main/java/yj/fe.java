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
public final class fe implements ln0.i<ri.a.AbstractC0243a<?>> {
    public final /* synthetic */ ln0.i a;
    public final /* synthetic */ rc b;

    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n*L\n1#1,222:1\n22#2:223\n23#2:225\n73#3:224\n*E\n"})
    public static final class a<T> implements ln0.j {
        public final /* synthetic */ ln0.j a;
        public final /* synthetic */ rc b;

        /* JADX INFO: renamed from: yj.fe$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$special$$inlined$filter$1$2", f = "AnalyticsPipeline.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
        public static final class C0317a extends ContinuationImpl {
            public /* synthetic */ Object j;
            public int k;

            public C0317a(Continuation continuation) {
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
            C0317a c0317a;
            boolean z;
            if (continuation instanceof C0317a) {
                c0317a = (C0317a) continuation;
                int i = c0317a.k;
                if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                    c0317a.k = i - LinearLayoutManager.INVALID_OFFSET;
                } else {
                    c0317a = new C0317a(continuation);
                }
            } else {
                c0317a = new C0317a(continuation);
            }
            Object obj2 = c0317a.j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0317a.k;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                ln0.j jVar = this.a;
                ri.a.AbstractC0243a abstractC0243a = (ri.a.AbstractC0243a) obj;
                rc rcVar = this.b;
                oe oeVar = rcVar.a;
                boolean z2 = false;
                if (oeVar.f && !oeVar.g) {
                    if (abstractC0243a.getEventAction() != 0) {
                        z = true;
                    } else {
                        z = rcVar.i;
                        rcVar.i = false;
                    }
                    if (z) {
                        z2 = true;
                    }
                }
                if (z2) {
                    c0317a.k = 1;
                    if (jVar.emit(obj, c0317a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public fe(ln0.i iVar, rc rcVar) {
        this.a = iVar;
        this.b = rcVar;
    }

    public final Object collect(ln0.j jVar, Continuation continuation) {
        Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
