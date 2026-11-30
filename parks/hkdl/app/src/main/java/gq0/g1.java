package gq0;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.f2;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommandForHead$$inlined$runCommandWithTimeout$default$1", f = "RootDetection.kt", i = {0}, l = {366}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1\n+ 2 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection\n*L\n1#1,402:1\n393#2,6:403\n*E\n"})
public final class g1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    private /* synthetic */ Object k;
    public final /* synthetic */ String[] l;
    public final /* synthetic */ long m;
    public final /* synthetic */ int n;
    public final /* synthetic */ Ref.ObjectRef o;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/lang/Process;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Process;", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$process$1"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommandWithTimeout$2$1$process$1", f = "RootDetection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$process$1\n*L\n1#1,402:1\n*E\n"})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Process>, Object> {
        public int j;
        public final /* synthetic */ String[] k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String[] strArr, Continuation continuation) {
            super(2, continuation);
            this.k = strArr;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 85;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.k, continuation);
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Process> continuation) {
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            return o(p0Var, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Runtime.getRuntime().exec(this.k);
        }

        public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Process> continuation) {
            Object objInvokeSuspend = ((a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            int iM = ((m() + n()) * m()) % l();
            k();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$timeoutJob$1"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommandWithTimeout$2$1$timeoutJob$1", f = "RootDetection.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$timeoutJob$1\n*L\n1#1,402:1\n*E\n"})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ long k;
        public final /* synthetic */ Process l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, Process process, Continuation continuation) {
            super(2, continuation);
            this.k = j;
            this.l = process;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 3;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            return o(p0Var, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.k;
                this.j = 1;
                Object objB = kotlinx.coroutines.z0.b(j, this);
                if (((m() + n()) * m()) % l() != k()) {
                    int iM = m();
                    int iN = (iM * (n() + iM)) % l();
                }
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.l.destroy();
            return Unit.INSTANCE;
        }

        public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            return ((b) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(String[] strArr, long j, Continuation continuation, int i, Ref.ObjectRef objectRef) {
        super(2, continuation);
        this.l = strArr;
        this.m = j;
        this.n = i;
        this.o = objectRef;
    }

    public static int k() {
        return 0;
    }

    public static int l() {
        return 1;
    }

    public static int m() {
        return 2;
    }

    public static int n() {
        return 36;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        g1 g1Var = new g1(this.l, this.m, continuation, this.n, this.o);
        if (((n() + l()) * n()) % m() != k()) {
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
        }
        g1Var.k = obj;
        return g1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        Object objO = o(p0Var, continuation);
        int iN = n();
        int iL = l();
        int iN2 = ((n() + l()) * n()) % m();
        k();
        int iM = (iN * (iL + iN)) % m();
        return objO;
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [T, java.lang.Object, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.p0 p0Var;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) this.k;
            kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
            a aVar = new a(this.l, null);
            this.k = p0Var2;
            this.j = 1;
            Object objG = kotlinx.coroutines.i.g(l0VarB, aVar, this);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            p0Var = p0Var2;
            obj = objG;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) this.k;
            ResultKt.throwOnFailure(obj);
            p0Var = p0Var3;
        }
        Process process = (Process) obj;
        int iN = n();
        int iL = (iN * (l() + iN)) % m();
        b bVar = new b(this.m, process, null);
        int iN2 = n();
        int iL2 = (iN2 * (l() + iN2)) % m();
        f2 f2VarD = kotlinx.coroutines.k.d(p0Var, null, null, bVar, 3, null);
        InputStream inputStream = process.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "process.inputStream");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), ConstantsKt.DEFAULT_BUFFER_SIZE);
        try {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < this.n; i2++) {
                sb.append(bufferedReader.readLine());
                Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
            }
            Ref.ObjectRef objectRef = this.o;
            ?? string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            objectRef.element = string;
            f2.a.b(f2VarD, null, 1, null);
            process.destroy();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedReader, null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        g1 g1Var = (g1) create(p0Var, continuation);
        int iN = ((n() + l()) * n()) % m();
        k();
        Object objInvokeSuspend = g1Var.invokeSuspend(Unit.INSTANCE);
        int iN2 = n();
        int iL = (iN2 * (l() + iN2)) % m();
        return objInvokeSuspend;
    }
}
