package androidx.p000work.impl.workers;

import android.content.Context;
import androidx.p000work.Worker;
import androidx.p000work.WorkerParameters;
import androidx.p000work.a0;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.z;
import com.baidu.platform.comapi.license.LicenseCode;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ln0.o0;
import na.b0;
import na.j;
import na.o;
import na.u;
import na.v;
import qa.a;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/z$a;", "b", "()Landroidx/work/z$a;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "parameters");
    }

    @Override // androidx.p000work.Worker
    public z.a b() {
        o0 o0VarR = o0.r(getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(o0VarR, "getInstance(applicationContext)");
        WorkDatabase workDatabaseW = o0VarR.w();
        Intrinsics.checkNotNullExpressionValue(workDatabaseW, "workManager.workDatabase");
        v vVarJ = workDatabaseW.j();
        o oVarH = workDatabaseW.h();
        b0 b0VarK = workDatabaseW.k();
        j jVarG = workDatabaseW.g();
        List<u> listQ = vVarJ.q(o0VarR.p().getClock().currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<u> listB = vVarJ.B();
        List<u> listG = vVarJ.g(LicenseCode.CODE_LICENSE_SERVICE_NO_PERMISSION);
        if (!listQ.isEmpty()) {
            a0.e().f(a.a, "Recently completed work:\n\n");
            a0.e().f(a.a, a.d(oVarH, b0VarK, jVarG, listQ));
        }
        if (!listB.isEmpty()) {
            a0.e().f(a.a, "Running work:\n\n");
            a0.e().f(a.a, a.d(oVarH, b0VarK, jVarG, listB));
        }
        if (!listG.isEmpty()) {
            a0.e().f(a.a, "Enqueued work:\n\n");
            a0.e().f(a.a, a.d(oVarH, b0VarK, jVarG, listG));
        }
        z.a aVarC = z.a.c();
        Intrinsics.checkNotNullExpressionValue(aVarC, "success()");
        return aVarC;
    }
}
