package ak;

import android.os.Debug;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class y5 implements wj<Float> {

    @NotNull
    public final Debug.MemoryInfo a = new Debug.MemoryInfo();

    @NotNull
    public final zm0.i<Float> b = zm0.k.K(new a(null));

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.performance.RamCollector$dataFlow$1", f = "RamCollector.kt", i = {0, 1}, l = {30, 31}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nRamCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RamCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/RamCollector$dataFlow$1\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,59:1\n329#2:60\n*S KotlinDebug\n*F\n+ 1 RamCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/RamCollector$dataFlow$1\n*L\n29#1:60\n*E\n"})
    public static final class a extends SuspendLambda implements Function2<zm0.j<? super Float>, Continuation<? super Unit>, Object> {
        public int o;
        public /* synthetic */ Object p;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = y5.this.new a(continuation);
            aVar.p = obj;
            return aVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            a aVar = y5.this.new a((Continuation) obj2);
            aVar.p = (zm0.j) obj;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002e A[PHI: r1
  0x002e: PHI (r1v4 zm0.j) = (r1v2 zm0.j), (r1v3 zm0.j), (r1v8 zm0.j) binds: [B:10:0x0026, B:17:0x0057, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:13:0x0038  */
        /* JADX WARN: Code duplicated, block: B:16:0x0045 A[PHI: r1
  0x0045: PHI (r1v3 zm0.j) = (r1v4 zm0.j), (r1v6 zm0.j) binds: [B:14:0x0042, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0057 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r1 = r6.p
                zm0.j r1 = (zm0.j) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L2e
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1e:
                java.lang.Object r1 = r6.p
                zm0.j r1 = (zm0.j) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L45
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.p
                r1 = r7
                zm0.j r1 = (zm0.j) r1
            L2e:
                kotlin.coroutines.CoroutineContext r7 = r6.getContext()
                boolean r7 = kotlinx.coroutines.i2.p(r7)
                if (r7 == 0) goto L5a
                r6.p = r1
                r6.o = r3
                r4 = 300(0x12c, double:1.48E-321)
                java.lang.Object r7 = kotlinx.coroutines.z0.b(r4, r6)
                if (r7 != r0) goto L45
                goto L59
            L45:
                ak.y5 r7 = ak.y5.this
                float r7 = ak.y5.a(r7)
                java.lang.Float r7 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r7)
                r6.p = r1
                r6.o = r2
                java.lang.Object r7 = r1.emit(r7, r6)
                if (r7 != r0) goto L2e
            L59:
                return r0
            L5a:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ak.y5.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // ak.wj
    @NotNull
    public final zm0.i<Float> a() {
        return this.b;
    }

    @Override // ak.wj
    @NotNull
    public final String getName() {
        return "total_memory";
    }

    public static final float a(y5 y5Var) {
        Debug.getMemoryInfo(y5Var.a);
        return y5Var.a.getTotalPss() / ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT;
    }
}
