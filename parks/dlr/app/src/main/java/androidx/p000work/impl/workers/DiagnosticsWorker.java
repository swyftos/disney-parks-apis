package androidx.p000work.impl.workers;

import android.content.Context;
import androidx.p000work.Worker;
import androidx.p000work.WorkerParameters;
import androidx.p000work.a0;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.z;
import androidx.recyclerview.widget.l;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ua.b0;
import ua.j;
import ua.o;
import ua.u;
import ua.v;
import xa.a;
import zm0.o0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/z$a;", "doWork", "()Landroidx/work/z$a;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "parameters");
    }

    @Override // androidx.p000work.Worker
    @NotNull
    public z.a doWork() {
        o0 o0VarU = o0.u(getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(o0VarU, "getInstance(applicationContext)");
        WorkDatabase workDatabaseZ = o0VarU.z();
        Intrinsics.checkNotNullExpressionValue(workDatabaseZ, "workManager.workDatabase");
        v vVarJ = workDatabaseZ.j();
        o oVarH = workDatabaseZ.h();
        b0 b0VarK = workDatabaseZ.k();
        j jVarG = workDatabaseZ.g();
        List<u> listR = vVarJ.r(o0VarU.s().getClock().currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<u> listB = vVarJ.B();
        List<u> listH = vVarJ.h(l.e.DEFAULT_DRAG_ANIMATION_DURATION);
        if (!listR.isEmpty()) {
            a0.e().f(a.a, "Recently completed work:\n\n");
            a0.e().f(a.a, a.d(oVarH, b0VarK, jVarG, listR));
        }
        if (!listB.isEmpty()) {
            a0.e().f(a.a, "Running work:\n\n");
            a0.e().f(a.a, a.d(oVarH, b0VarK, jVarG, listB));
        }
        if (!listH.isEmpty()) {
            a0.e().f(a.a, "Enqueued work:\n\n");
            a0.e().f(a.a, a.d(oVarH, b0VarK, jVarG, listH));
        }
        z.a aVarD = z.a.d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "success()");
        return aVarD;
    }
}
