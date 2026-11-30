package p000;

import android.os.AsyncTask;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήήςής, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J'\u0010\t\u001a\u0004\u0018\u00010\u00022\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u000b\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\fR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/assaabloy/mobilekeys/common/internal/util/DoAsyncBase;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "action", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "getAction", "()Lkotlin/jvm/functions/Function0;", "doInBackground", "params", "", "([Ljava/lang/Void;)Ljava/lang/Void;", "android-common_release"}, k = 1, mv = {1, 1, 16})
public final class AsyncTaskC0088 extends AsyncTask<Void, Void, Void> implements TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: renamed from: ч0447ч044704470447ч, reason: contains not printable characters */
    private final Function0<Unit> f4200447044704470447;

    public AsyncTaskC0088(Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F("03E;BB", (char) (C0421.m1523046D046D046D046D() ^ (-2116079809)), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        this.f4200447044704470447 = function0;
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Void doInBackground(Void[] voidArr) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ήςήήςής#doInBackground", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ήςήήςής#doInBackground", (ArrayList) null);
        }
        Void voidM639042A042A042A = m639042A042A042A(voidArr);
        TraceMachine.exitMethod();
        return voidM639042A042A042A;
    }

    /* JADX INFO: renamed from: Ъ042AЪ042AЪ042A042A, reason: contains not printable characters */
    public final Function0<Unit> m638042A042A042A042A() {
        return this.f4200447044704470447;
    }

    /* JADX INFO: renamed from: ЪЪЪ042AЪ042A042A, reason: contains not printable characters */
    public Void m639042A042A042A(Void... voidArr) {
        Intrinsics.checkParameterIsNotNull(voidArr, C0441.m1557040F040F040F040F("\u001aqN`,u", (char) (C0418.m1516046D046D046D() ^ 1672317665), (char) (C0421.m1523046D046D046D046D() ^ (-2116079713)), (char) (C0420.m1522046D046D() ^ 831682822)));
        this.f4200447044704470447.invoke();
        return null;
    }
}
