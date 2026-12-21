package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p030c2.l;
import p043d2.b;
import p043d2.i;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class SystemJobService extends JobService implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f22365c = l.f("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f22366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, JobParameters> f22367b = new HashMap();

    private static String a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p043d2.b
    public void e(String str, boolean z10) {
        JobParameters jobParametersRemove;
        l.c().a(f22365c, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f22367b) {
            jobParametersRemove = this.f22367b.remove(str);
        }
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, z10);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            i iVarP = i.p(getApplicationContext());
            this.f22366a = iVarP;
            iVarP.r().c(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            l.c().h(f22365c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        i iVar = this.f22366a;
        if (iVar != null) {
            iVar.r().i(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.f22366a == null) {
            l.c().a(f22365c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String strA = a(jobParameters);
        if (TextUtils.isEmpty(strA)) {
            l.c().b(f22365c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f22367b) {
            try {
                if (this.f22367b.containsKey(strA)) {
                    l.c().a(f22365c, String.format("Job is already being executed by SystemJobService: %s", strA), new Throwable[0]);
                    return false;
                }
                l.c().a(f22365c, String.format("onStartJob for %s", strA), new Throwable[0]);
                this.f22367b.put(strA, jobParameters);
                WorkerParameters.a aVar = new WorkerParameters.a();
                if (jobParameters.getTriggeredContentUris() != null) {
                    aVar.f22270b = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    aVar.f22269a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                aVar.f22271c = jobParameters.getNetwork();
                this.f22366a.A(strA, aVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f22366a == null) {
            l.c().a(f22365c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String strA = a(jobParameters);
        if (TextUtils.isEmpty(strA)) {
            l.c().b(f22365c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        l.c().a(f22365c, String.format("onStopJob for %s", strA), new Throwable[0]);
        synchronized (this.f22367b) {
            this.f22367b.remove(strA);
        }
        this.f22366a.C(strA);
        return !this.f22366a.r().f(strA);
    }
}
