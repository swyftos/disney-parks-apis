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
public final class ue implements po0.i<ti.a.AbstractC0313a<?>> {
    public final /* synthetic */ fe a;
    public final /* synthetic */ rc b;

    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n*L\n1#1,222:1\n54#2:223\n74#3:224\n*E\n"})
    public static final class a<T> implements po0.j {
        public final /* synthetic */ po0.j a;
        public final /* synthetic */ rc b;

        /* JADX INFO: renamed from: ak.ue$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$special$$inlined$map$1$2", f = "AnalyticsPipeline.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
        public static final class C0015a extends ContinuationImpl {
            public /* synthetic */ Object o;
            public int p;

            public C0015a(Continuation continuation) {
                super(continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.o = obj;
                this.p |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(po0.j jVar, rc rcVar) {
            this.a = jVar;
            this.b = rcVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public final Object emit(Object obj, @NotNull Continuation continuation) {
            C0015a c0015a;
            ti.a.AbstractC0313a<?> abstractC0313aA;
            if (continuation instanceof C0015a) {
                c0015a = (C0015a) continuation;
                int i = c0015a.p;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0015a.p = i - Integer.MIN_VALUE;
                } else {
                    c0015a = new C0015a(continuation);
                }
            } else {
                c0015a = new C0015a(continuation);
            }
            Object obj2 = c0015a.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0015a.p;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                po0.j jVar = this.a;
                ti.a.AbstractC0313a<?> abstractC0313a = (ti.a.AbstractC0313a) obj;
                rc rcVar = this.b;
                rcVar.getClass();
                try {
                    ri.d dVar = rcVar.h;
                    abstractC0313aA = dVar != null ? dVar.a(abstractC0313a) : null;
                } catch (Throwable th2) {
                    rcVar.b.i(th2, "Pipeline processing of an action event builder failed!");
                }
                c0015a.p = 1;
                if (jVar.emit(abstractC0313aA, c0015a) == coroutine_suspended) {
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

    @Nullable
    public final Object collect(@NotNull po0.j jVar, @NotNull Continuation continuation) {
        Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
