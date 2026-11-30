package jq0;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommandForHead$$inlined$runCommandWithTimeout$default$1", f = "RootDetection.kt", i = {0}, l = {366}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1\n+ 2 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection\n*L\n1#1,402:1\n393#2,6:403\n*E\n"})
public final class g1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int o;
    private /* synthetic */ Object p;
    public final /* synthetic */ String[] q;
    public final /* synthetic */ long r;
    public final /* synthetic */ int s;
    public final /* synthetic */ Ref.ObjectRef t;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/lang/Process;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Process;", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$process$1"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommandWithTimeout$2$1$process$1", f = "RootDetection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$process$1\n*L\n1#1,402:1\n*E\n"})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Process>, Object> {
        public int o;
        public final /* synthetic */ String[] p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String[] strArr, Continuation continuation) {
            super(2, continuation);
            this.p = strArr;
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

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.p, continuation);
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Runtime.getRuntime().exec(this.p);
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Process> continuation) {
            Object objInvokeSuspend = create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            int iM = ((m() + n()) * m()) % l();
            k();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V", "com/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$timeoutJob$1"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$runCommandWithTimeout$2$1$timeoutJob$1", f = "RootDetection.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection$runCommandWithTimeout$2$1$timeoutJob$1\n*L\n1#1,402:1\n*E\n"})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ long p;
        public final /* synthetic */ Process q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, Process process, Continuation continuation) {
            super(2, continuation);
            this.p = j;
            this.q = process;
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

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.p, this.q, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.p;
                this.o = 1;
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
            this.q.destroy();
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(String[] strArr, long j, Continuation continuation, int i, Ref.ObjectRef objectRef) {
        super(2, continuation);
        this.q = strArr;
        this.r = j;
        this.s = i;
        this.t = objectRef;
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

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        g1 g1Var = new g1(this.q, this.r, continuation, this.s, this.t);
        if (((n() + l()) * n()) % m() != k()) {
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
        }
        g1Var.p = obj;
        return g1Var;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Object objO = o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        int iN = n();
        int iL = l();
        int iN2 = ((n() + l()) * n()) % m();
        k();
        int iM = (iN * (iL + iN)) % m();
        return objO;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlinx.coroutines.p0 p0Var;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.o;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) this.p;
            kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
            a aVar = new a(this.q, null);
            this.p = p0Var2;
            this.o = 1;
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
            kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) this.p;
            ResultKt.throwOnFailure(obj);
            p0Var = p0Var3;
        }
        Process process = (Process) obj;
        int iN = n();
        int iL = (iN * (l() + iN)) % m();
        b bVar = new b(this.r, process, null);
        int iN2 = n();
        int iL2 = (iN2 * (l() + iN2)) % m();
        f2 f2VarD = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, bVar, 3, (Object) null);
        InputStream inputStream = process.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "process.inputStream");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
        try {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < this.s; i2++) {
                sb.append(bufferedReader.readLine());
                Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
            }
            Ref.ObjectRef objectRef = this.t;
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            objectRef.element = string;
            f2.a.b(f2VarD, (CancellationException) null, 1, (Object) null);
            process.destroy();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedReader, (Throwable) null);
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

    @Nullable
    public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
        g1 g1VarCreate = create(p0Var, continuation);
        int iN = ((n() + l()) * n()) % m();
        k();
        Object objInvokeSuspend = g1VarCreate.invokeSuspend(Unit.INSTANCE);
        int iN2 = n();
        int iL = (iN2 * (l() + iN2)) % m();
        return objInvokeSuspend;
    }
}
