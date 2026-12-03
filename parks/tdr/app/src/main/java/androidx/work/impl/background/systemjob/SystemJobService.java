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
import p019d2.l;
import p024e2.b;
import p024e2.i;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class SystemJobService extends JobService implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f13013c = l.f("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f13014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, JobParameters> f13015b = new HashMap();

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

    @Override // p024e2.b
    public void e(String str, boolean z4) {
        JobParameters jobParametersRemove;
        l.c().a(f13013c, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f13015b) {
            jobParametersRemove = this.f13015b.remove(str);
        }
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, z4);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            i iVarP = i.p(getApplicationContext());
            this.f13014a = iVarP;
            iVarP.r().c(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            l.c().h(f13013c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        i iVar = this.f13014a;
        if (iVar != null) {
            iVar.r().i(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.f13014a == null) {
            l.c().a(f13013c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String strA = a(jobParameters);
        if (TextUtils.isEmpty(strA)) {
            l.c().b(f13013c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f13015b) {
            try {
                if (this.f13015b.containsKey(strA)) {
                    l.c().a(f13013c, String.format("Job is already being executed by SystemJobService: %s", strA), new Throwable[0]);
                    return false;
                }
                l.c().a(f13013c, String.format("onStartJob for %s", strA), new Throwable[0]);
                this.f13015b.put(strA, jobParameters);
                WorkerParameters.a aVar = new WorkerParameters.a();
                if (jobParameters.getTriggeredContentUris() != null) {
                    aVar.f12918b = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    aVar.f12917a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                aVar.f12919c = jobParameters.getNetwork();
                this.f13014a.A(strA, aVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f13014a == null) {
            l.c().a(f13013c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String strA = a(jobParameters);
        if (TextUtils.isEmpty(strA)) {
            l.c().b(f13013c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        l.c().a(f13013c, String.format("onStopJob for %s", strA), new Throwable[0]);
        synchronized (this.f13015b) {
            this.f13015b.remove(strA);
        }
        this.f13014a.C(strA);
        return !this.f13014a.r().f(strA);
    }
}
