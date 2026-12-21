package p188o4;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
import p097h4.o;
import p150l4.a;
import p201p4.InterfaceC4787d;

/* JADX INFO: compiled from: JobInfoScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f49265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC4787d f49266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f49267c;

    public d(Context context, InterfaceC4787d interfaceC4787d, f fVar) {
        this.f49265a = context;
        this.f49266b = interfaceC4787d;
        this.f49267c = fVar;
    }

    private boolean d(JobScheduler jobScheduler, int i10, int i11) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i12 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i10) {
                if (i12 >= i11) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p188o4.x
    public void a(o oVar, int i10, boolean z10) {
        ComponentName componentName = new ComponentName(this.f49265a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f49265a.getSystemService("jobscheduler");
        int iC = c(oVar);
        if (!z10 && d(jobScheduler, iC, i10)) {
            a.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", oVar);
            return;
        }
        long jD0 = this.f49266b.d0(oVar);
        JobInfo.Builder builderC = this.f49267c.c(new JobInfo.Builder(iC, componentName), oVar.d(), jD0, i10);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", oVar.b());
        persistableBundle.putInt("priority", p240s4.a.a(oVar.d()));
        if (oVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(oVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        a.b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", oVar, Integer.valueOf(iC), Long.valueOf(this.f49267c.g(oVar.d(), jD0, i10)), Long.valueOf(jD0), Integer.valueOf(i10));
        jobScheduler.schedule(builderC.build());
    }

    @Override // p188o4.x
    public void b(o oVar, int i10) {
        a(oVar, i10, false);
    }

    int c(o oVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f49265a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(oVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(p240s4.a.a(oVar.d())).array());
        if (oVar.c() != null) {
            adler32.update(oVar.c());
        }
        return (int) adler32.getValue();
    }
}
