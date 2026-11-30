package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nNetworkCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/NetworkCollector\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,32:1\n53#2:33\n55#2:37\n50#3:34\n55#3:36\n107#4:35\n*S KotlinDebug\n*F\n+ 1 NetworkCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/NetworkCollector\n*L\n19#1:33\n19#1:37\n19#1:34\n19#1:36\n19#1:35\n*E\n"})
public final class e2 implements wj<z2> {
    public final a a;

    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
    public static final class a implements ln0.i<z2> {
        public final /* synthetic */ ln0.i a;
        public final /* synthetic */ e2 b;

        /* JADX INFO: renamed from: yj.e2$a$a, reason: collision with other inner class name */
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 NetworkCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/NetworkCollector\n*L\n1#1,222:1\n54#2:223\n19#3:224\n*E\n"})
        public static final class C0315a<T> implements ln0.j {
            public final /* synthetic */ ln0.j a;
            public final /* synthetic */ e2 b;

            /* JADX INFO: renamed from: yj.e2$a$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.performance.NetworkCollector$special$$inlined$map$1$2", f = "NetworkCollector.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
            public static final class C0316a extends ContinuationImpl {
                public /* synthetic */ Object j;
                public int k;

                public C0316a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.j = obj;
                    this.k |= LinearLayoutManager.INVALID_OFFSET;
                    return C0315a.this.emit(null, this);
                }
            }

            public C0315a(ln0.j jVar, e2 e2Var) {
                this.a = jVar;
                this.b = e2Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0316a c0316a;
                if (continuation instanceof C0316a) {
                    c0316a = (C0316a) continuation;
                    int i = c0316a.k;
                    if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                        c0316a.k = i - LinearLayoutManager.INVALID_OFFSET;
                    } else {
                        c0316a = new C0316a(continuation);
                    }
                } else {
                    c0316a = new C0316a(continuation);
                }
                Object obj2 = c0316a.j;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0316a.k;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    ln0.j jVar = this.a;
                    zi.d dVar = (zi.d) obj;
                    this.b.getClass();
                    z2 z2Var = new z2(dVar.getEndpoint(), dVar.getDataSentBytes(), dVar.a(), dVar.getException() != null);
                    c0316a.k = 1;
                    if (jVar.emit(z2Var, c0316a) == coroutine_suspended) {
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

        public a(ln0.i iVar, e2 e2Var) {
            this.a = iVar;
            this.b = e2Var;
        }

        public final Object collect(ln0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new C0315a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public e2(ln0.i<zi.d> iVar) {
        Intrinsics.checkNotNullParameter(iVar, "networkFlow");
        this.a = new a(iVar, this);
    }

    @Override // yj.wj
    public final ln0.i<z2> a() {
        return this.a;
    }

    @Override // yj.wj
    public final String getName() {
        return "network";
    }
}
