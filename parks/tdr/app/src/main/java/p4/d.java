package p4;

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
import q4.InterfaceC1360d;

/* JADX INFO: compiled from: JobInfoScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1360d f19327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f19328c;

    public d(Context context, InterfaceC1360d interfaceC1360d, f fVar) {
        this.f19326a = context;
        this.f19327b = interfaceC1360d;
        this.f19328c = fVar;
    }

    private boolean d(JobScheduler jobScheduler, int i5, int i6) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i7 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i5) {
                if (i7 >= i6) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p4.x
    public void a(i4.o oVar, int i5, boolean z4) {
        ComponentName componentName = new ComponentName(this.f19326a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f19326a.getSystemService("jobscheduler");
        int iC = c(oVar);
        if (!z4 && d(jobScheduler, iC, i5)) {
            m4.a.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", oVar);
            return;
        }
        long J4 = this.f19327b.J(oVar);
        JobInfo.Builder builderC = this.f19328c.c(new JobInfo.Builder(iC, componentName), oVar.d(), J4, i5);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i5);
        persistableBundle.putString("backendName", oVar.b());
        persistableBundle.putInt("priority", t4.a.a(oVar.d()));
        if (oVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(oVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        m4.a.b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", oVar, Integer.valueOf(iC), Long.valueOf(this.f19328c.g(oVar.d(), J4, i5)), Long.valueOf(J4), Integer.valueOf(i5));
        jobScheduler.schedule(builderC.build());
    }

    @Override // p4.x
    public void b(i4.o oVar, int i5) {
        a(oVar, i5, false);
    }

    int c(i4.o oVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f19326a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(oVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(t4.a.a(oVar.d())).array());
        if (oVar.c() != null) {
            adler32.update(oVar.c());
        }
        return (int) adler32.getValue();
    }
}
