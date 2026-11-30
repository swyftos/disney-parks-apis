package ak;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nNetworkCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/NetworkCollector\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,32:1\n53#2:33\n55#2:37\n50#3:34\n55#3:36\n107#4:35\n*S KotlinDebug\n*F\n+ 1 NetworkCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/NetworkCollector\n*L\n19#1:33\n19#1:37\n19#1:34\n19#1:36\n19#1:35\n*E\n"})
public final class e2 implements wj<z2> {

    @NotNull
    public final a a;

    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
    public static final class a implements po0.i<z2> {
        public final /* synthetic */ po0.i a;
        public final /* synthetic */ e2 b;

        /* JADX INFO: renamed from: ak.e2$a$a, reason: collision with other inner class name */
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 NetworkCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/NetworkCollector\n*L\n1#1,222:1\n54#2:223\n19#3:224\n*E\n"})
        public static final class C0006a<T> implements po0.j {
            public final /* synthetic */ po0.j a;
            public final /* synthetic */ e2 b;

            /* JADX INFO: renamed from: ak.e2$a$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.performance.NetworkCollector$special$$inlined$map$1$2", f = "NetworkCollector.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
            public static final class C0007a extends ContinuationImpl {
                public /* synthetic */ Object o;
                public int p;

                public C0007a(Continuation continuation) {
                    super(continuation);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return C0006a.this.emit(null, this);
                }
            }

            public C0006a(po0.j jVar, e2 e2Var) {
                this.a = jVar;
                this.b = e2Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Nullable
            public final Object emit(Object obj, @NotNull Continuation continuation) {
                C0007a c0007a;
                if (continuation instanceof C0007a) {
                    c0007a = (C0007a) continuation;
                    int i = c0007a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0007a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0007a = new C0007a(continuation);
                    }
                } else {
                    c0007a = new C0007a(continuation);
                }
                Object obj2 = c0007a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0007a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    bj.d dVar = (bj.d) obj;
                    this.b.getClass();
                    z2 z2Var = new z2(dVar.getEndpoint(), dVar.getDataSentBytes(), dVar.a(), dVar.getException() != null);
                    c0007a.p = 1;
                    if (jVar.emit(z2Var, c0007a) == coroutine_suspended) {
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

        public a(po0.i iVar, e2 e2Var) {
            this.a = iVar;
            this.b = e2Var;
        }

        @Nullable
        public final Object collect(@NotNull po0.j jVar, @NotNull Continuation continuation) {
            Object objCollect = this.a.collect(new C0006a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public e2(@NotNull po0.i<bj.d> iVar) {
        Intrinsics.checkNotNullParameter(iVar, "networkFlow");
        this.a = new a(iVar, this);
    }

    @Override // ak.wj
    @NotNull
    public final po0.i<z2> a() {
        return this.a;
    }

    @Override // ak.wj
    @NotNull
    public final String getName() {
        return "network";
    }
}
