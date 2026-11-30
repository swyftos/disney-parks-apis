package p000;

import android.os.AsyncTask;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήςήής, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aV\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\t0\u0007\u001aV\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\t0\u0007\u001a^\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\u0001\"\u0004\b\u0000\u0010\u00032\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\t0\u0007¨\u0006\u000e"}, d2 = {"asyncTask", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "T", "task", "Lkotlin/Function0;", "onError", "Lkotlin/Function1;", "", "", "onResult", "doAsyncTask", "executor", "Ljava/util/concurrent/Executor;", "android-common_release"}, k = 2, mv = {1, 1, 16})
public final class C0092 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήςήής$ήήςςήής, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J'\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u0007\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\bJ\u0017\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0002\u0010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"com/assaabloy/mobilekeys/common/internal/concurrency/AsyncTaskExtKt$asyncTask$1", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "caughtException", "", "doInBackground", "params", "", "([Ljava/lang/Void;)Ljava/lang/Object;", "onPostExecute", "", "result", "(Ljava/lang/Object;)V", "android-common_release"}, k = 1, mv = {1, 1, 16})
    public static final class AsyncTaskC0093<T> extends AsyncTask<Void, Void, T> implements TraceFieldInterface {
        public Trace _nr_trace;

        /* JADX INFO: renamed from: ч04470447ч04470447ч, reason: contains not printable characters */
        public final /* synthetic */ Function1 f4270447044704470447;

        /* JADX INFO: renamed from: ч0447чч04470447ч, reason: contains not printable characters */
        private Throwable f428044704470447;

        /* JADX INFO: renamed from: чч0447ч04470447ч, reason: contains not printable characters */
        public final /* synthetic */ Function0 f429044704470447;

        /* JADX INFO: renamed from: ччч044704470447ч, reason: contains not printable characters */
        public final /* synthetic */ Function1 f430044704470447;

        public AsyncTaskC0093(Function0 function0, Function1 function1, Function1 function2) {
            this.f429044704470447 = function0;
            this.f4270447044704470447 = function1;
            this.f430044704470447 = function2;
        }

        public void _nr_setTrace(Trace trace) {
            try {
                this._nr_trace = trace;
            } catch (Exception unused) {
            }
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Object doInBackground(Void[] voidArr) {
            try {
                TraceMachine.enterMethod(this._nr_trace, "ήςήςήής$ήήςςήής#doInBackground", (ArrayList) null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod((Trace) null, "ήςήςήής$ήήςςήής#doInBackground", (ArrayList) null);
            }
            T tM650042A042A042A042A = m650042A042A042A042A(voidArr);
            TraceMachine.exitMethod();
            return tM650042A042A042A042A;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(T result) {
            try {
                TraceMachine.enterMethod(this._nr_trace, "ήςήςήής$ήήςςήής#onPostExecute", (ArrayList) null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod((Trace) null, "ήςήςήής$ήήςςήής#onPostExecute", (ArrayList) null);
            }
            if (result == null || ((Unit) this.f4270447044704470447.invoke(result)) == null) {
                Function1 function1 = this.f430044704470447;
                Throwable th = this.f428044704470447;
                if (th == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("\u0013*V\u007f\u0019>\u0007Rt\u000f3/<Y\u0011", (char) (C0418.m1516046D046D046D() ^ 1672317540), (char) (C0421.m1523046D046D046D046D() ^ (-2116079677)), (char) (C0420.m1522046D046D() ^ 831682822)));
                }
            }
            TraceMachine.exitMethod();
        }

        /* JADX INFO: renamed from: Ъ042AЪ042A042AЪ042A, reason: contains not printable characters */
        public T m650042A042A042A042A(Void... voidArr) {
            Intrinsics.checkParameterIsNotNull(voidArr, C0441.m1559040F040F040F("C3C1<A", (char) (C0420.m1522046D046D() ^ 831682861), (char) (C0420.m1522046D046D() ^ 831682823)));
            try {
                return (T) this.f429044704470447.invoke();
            } catch (Throwable th) {
                this.f428044704470447 = th;
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: Ъ042A042A042A042AЪ042A, reason: contains not printable characters */
    public static final <T> AsyncTask<Void, Void, T> m647042A042A042A042A042A(Executor executor, Function0<? extends T> function0, Function1<? super Throwable, Unit> function1, Function1<? super T, Unit> function2) {
        Intrinsics.checkParameterIsNotNull(executor, C0441.m1557040F040F040F040F("BT@=NLFH", (char) (C0419.m1520046D046D046D() ^ 402053563), (char) (C0418.m1516046D046D046D() ^ 1672317449), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F("SATM", (char) (C0419.m1520046D046D046D() ^ 402053382), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1557040F040F040F040F("ZX.ZYUW", (char) (C0421.m1523046D046D046D046D() ^ (-2116079839)), (char) (C0419.m1520046D046D046D() ^ 402053557), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        Intrinsics.checkParameterIsNotNull(function2, C0441.m1557040F040F040F040F("'\t\u00059M\u0001\u001e%", (char) (C0419.m1520046D046D046D() ^ 402053485), (char) (C0421.m1523046D046D046D046D() ^ (-2116079826)), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        AsyncTask asyncTaskM648042A042A042A042A = m648042A042A042A042A(function0, function1, function2);
        Void[] voidArr = new Void[0];
        AsyncTask<Void, Void, T> asyncTaskExecuteOnExecutor = !(asyncTaskM648042A042A042A042A instanceof AsyncTask) ? asyncTaskM648042A042A042A042A.executeOnExecutor(executor, voidArr) : AsyncTaskInstrumentation.executeOnExecutor(asyncTaskM648042A042A042A042A, executor, voidArr);
        Intrinsics.checkExpressionValueIsNotNull(asyncTaskExecuteOnExecutor, C0441.m1559040F040F040F("\\\u0016\u000ej'u\u001f8\f\u001cf1\u0013\u0015]/$=K\u0011L\u0005e#캝4\u0014SL\u000f\u0005C2\u000fM\u0019>a\u0002n(|_F.,A\u0004\u0015r", (char) (C0419.m1520046D046D046D() ^ 402053402), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
        return asyncTaskExecuteOnExecutor;
    }

    /* JADX INFO: renamed from: ЪЪ042A042A042AЪ042A, reason: contains not printable characters */
    public static final <T> AsyncTask<Void, Void, T> m648042A042A042A042A(Function0<? extends T> function0, Function1<? super Throwable, Unit> function1, Function1<? super T, Unit> function2) {
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F("K7H?", (char) (C0420.m1522046D046D() ^ 831682984), (char) (C0420.m1522046D046D() ^ 831682816)));
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1559040F040F040F("''~-.,0", (char) (C0418.m1516046D046D046D() ^ 1672317443), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        Intrinsics.checkParameterIsNotNull(function2, C0441.m1559040F040F040F("zx[mz{qx", (char) (C0420.m1522046D046D() ^ 831683001), (char) (C0420.m1522046D046D() ^ 831682819)));
        return new AsyncTaskC0093(function0, function2, function1);
    }

    /* JADX INFO: renamed from: ЪЪЪЪЪ042A042A, reason: contains not printable characters */
    public static final <T> AsyncTask<Void, Void, T> m649042A042A(Function0<? extends T> function0, Function1<? super Throwable, Unit> function1, Function1<? super T, Unit> function2) {
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F("jVg^", (char) (C0421.m1523046D046D046D046D() ^ (-2116079711)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1559040F040F040F("\u000b\t^\u000b\u0012\u000e\u0010", (char) (C0420.m1522046D046D() ^ 831682843), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        Intrinsics.checkParameterIsNotNull(function2, C0441.m1559040F040F040F("[[@Tcf^g", (char) (C0421.m1523046D046D046D046D() ^ (-2116079665)), (char) (C0420.m1522046D046D() ^ 831682818)));
        Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
        Intrinsics.checkExpressionValueIsNotNull(executor, C0441.m1559040F040F040F("4'0\"\u001d\u001f9)'&\"4\u0019+\u0017\u0014%#\u001d\u001f", (char) (C0419.m1520046D046D046D() ^ 402053487), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        return m647042A042A042A042A042A(executor, function0, function1, function2);
    }
}
