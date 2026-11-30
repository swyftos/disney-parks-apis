package androidx.p000work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.p000work.WorkerParameters;
import androidx.p000work.a0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import ln0.f;
import ln0.k0;
import ln0.m0;
import ln0.o0;
import ln0.t;
import ln0.y;
import ln0.z;
import na.WorkGenerationalId;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class SystemJobService extends JobService implements f {
    private static final String e = a0.i("SystemJobService");
    private o0 a;
    private final Map<WorkGenerationalId, JobParameters> b = new HashMap();
    private final z c = z.b(false);
    private k0 d;

    static class a {
        static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    static class b {
        static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    static class c {
        static int a(JobParameters jobParameters) {
            return SystemJobService.b(jobParameters.getStopReason());
        }
    }

    private static void a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    static int b(int i) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return i;
            default:
                return -512;
        }
    }

    private static WorkGenerationalId c(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // ln0.f
    public void d(WorkGenerationalId workGenerationalId, boolean z) {
        a("onExecuted");
        a0.e().a(e, workGenerationalId.getWorkSpecId() + " executed on JobScheduler");
        JobParameters jobParametersRemove = this.b.remove(workGenerationalId);
        this.c.d(workGenerationalId);
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, z);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            o0 o0VarR = o0.r(getApplicationContext());
            this.a = o0VarR;
            t tVarT = o0VarR.t();
            this.d = new m0(tVarT, this.a.x());
            tVarT.e(this);
        } catch (IllegalStateException e2) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e2);
            }
            a0.e().k(e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        o0 o0Var = this.a;
        if (o0Var != null) {
            o0Var.t().m(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        if (this.a == null) {
            a0.e().a(e, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        WorkGenerationalId workGenerationalIdC = c(jobParameters);
        if (workGenerationalIdC == null) {
            a0.e().c(e, "WorkSpec id not found!");
            return false;
        }
        if (this.b.containsKey(workGenerationalIdC)) {
            a0.e().a(e, "Job is already being executed by SystemJobService: " + workGenerationalIdC);
            return false;
        }
        a0.e().a(e, "onStartJob for " + workGenerationalIdC);
        this.b.put(workGenerationalIdC, jobParameters);
        WorkerParameters.a aVar = new WorkerParameters.a();
        if (a.b(jobParameters) != null) {
            aVar.b = Arrays.asList(a.b(jobParameters));
        }
        if (a.a(jobParameters) != null) {
            aVar.a = Arrays.asList(a.a(jobParameters));
        }
        aVar.c = b.a(jobParameters);
        this.d.b(this.c.e(workGenerationalIdC), aVar);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        a("onStopJob");
        if (this.a == null) {
            a0.e().a(e, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        WorkGenerationalId workGenerationalIdC = c(jobParameters);
        if (workGenerationalIdC == null) {
            a0.e().c(e, "WorkSpec id not found!");
            return false;
        }
        a0.e().a(e, "onStopJob for " + workGenerationalIdC);
        this.b.remove(workGenerationalIdC);
        y yVarD = this.c.d(workGenerationalIdC);
        if (yVarD != null) {
            this.d.c(yVarD, Build.VERSION.SDK_INT >= 31 ? c.a(jobParameters) : -512);
        }
        return !this.a.t().j(workGenerationalIdC.getWorkSpecId());
    }
}
