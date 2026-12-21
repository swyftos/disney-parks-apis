package p069f2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p030c2.l;
import p030c2.u;
import p043d2.e;
import p043d2.i;
import p134k2.g;
import p134k2.p;
import p134k2.q;

/* JADX INFO: compiled from: SystemJobScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f33275e = l.f("SystemJobScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f33276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JobScheduler f33277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f33278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f33279d;

    public c(Context context, i iVar) {
        this(context, iVar, (JobScheduler) context.getSystemService("jobscheduler"), new b(context));
    }

    public static void b(Context context) {
        List<JobInfo> listG;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listG = g(context, jobScheduler)) == null || listG.isEmpty()) {
            return;
        }
        Iterator<JobInfo> it = listG.iterator();
        while (it.hasNext()) {
            e(jobScheduler, it.next().getId());
        }
    }

    private static void e(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th) {
            l.c().b(f33275e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th);
        }
    }

    private static List<Integer> f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listG) {
            if (str.equals(h(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    private static List<JobInfo> g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            l.c().b(f33275e, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static String h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, i iVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listG = g(context, jobScheduler);
        List<String> listC = iVar.t().A().c();
        boolean z10 = false;
        HashSet hashSet = new HashSet(listG != null ? listG.size() : 0);
        if (listG != null && !listG.isEmpty()) {
            for (JobInfo jobInfo : listG) {
                String strH = h(jobInfo);
                if (TextUtils.isEmpty(strH)) {
                    e(jobScheduler, jobInfo.getId());
                } else {
                    hashSet.add(strH);
                }
            }
        }
        Iterator<String> it = listC.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(it.next())) {
                l.c().a(f33275e, "Reconciling jobs", new Throwable[0]);
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return z10;
        }
        WorkDatabase workDatabaseT = iVar.t();
        workDatabaseT.c();
        try {
            q qVarD = workDatabaseT.D();
            Iterator<String> it2 = listC.iterator();
            while (it2.hasNext()) {
                qVarD.j(it2.next(), -1L);
            }
            workDatabaseT.t();
            return z10;
        } finally {
            workDatabaseT.g();
        }
    }

    @Override // p043d2.e
    public void a(p... pVarArr) {
        WorkDatabase workDatabaseT = this.f33278c.t();
        p148l2.c cVar = new p148l2.c(workDatabaseT);
        for (p pVar : pVarArr) {
            workDatabaseT.c();
            try {
                p pVarF = workDatabaseT.D().f(pVar.f47037a);
                if (pVarF == null) {
                    l.c().h(f33275e, "Skipping scheduling " + pVar.f47037a + " because it's no longer in the DB", new Throwable[0]);
                    workDatabaseT.t();
                } else if (pVarF.f47038b != u.a.ENQUEUED) {
                    l.c().h(f33275e, "Skipping scheduling " + pVar.f47037a + " because it is no longer enqueued", new Throwable[0]);
                    workDatabaseT.t();
                } else {
                    g gVarA = workDatabaseT.A().a(pVar.f47037a);
                    int iD = gVarA != null ? gVarA.f47015b : cVar.d(this.f33278c.n().i(), this.f33278c.n().g());
                    if (gVarA == null) {
                        this.f33278c.t().A().b(new g(pVar.f47037a, iD));
                    }
                    j(pVar, iD);
                    workDatabaseT.t();
                }
                workDatabaseT.g();
            } catch (Throwable th) {
                workDatabaseT.g();
                throw th;
            }
        }
    }

    @Override // p043d2.e
    public void c(String str) {
        List<Integer> listF = f(this.f33276a, this.f33277b, str);
        if (listF == null || listF.isEmpty()) {
            return;
        }
        Iterator<Integer> it = listF.iterator();
        while (it.hasNext()) {
            e(this.f33277b, it.next().intValue());
        }
        this.f33278c.t().A().d(str);
    }

    @Override // p043d2.e
    public boolean d() {
        return true;
    }

    public void j(p pVar, int i10) {
        JobInfo jobInfoA = this.f33279d.a(pVar, i10);
        l lVarC = l.c();
        String str = f33275e;
        lVarC.a(str, String.format("Scheduling work ID %s Job ID %s", pVar.f47037a, Integer.valueOf(i10)), new Throwable[0]);
        try {
            if (this.f33277b.schedule(jobInfoA) == 0) {
                l.c().h(str, String.format("Unable to schedule work ID %s", pVar.f47037a), new Throwable[0]);
                if (pVar.f47053q && pVar.f47054r == p030c2.p.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    pVar.f47053q = false;
                    l.c().a(str, String.format("Scheduling a non-expedited job (work ID %s)", pVar.f47037a), new Throwable[0]);
                    j(pVar, i10);
                }
            }
        } catch (IllegalStateException e10) {
            List<JobInfo> listG = g(this.f33276a, this.f33277b);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listG != null ? listG.size() : 0), Integer.valueOf(this.f33278c.t().D().b().size()), Integer.valueOf(this.f33278c.n().h()));
            l.c().b(f33275e, str2, new Throwable[0]);
            throw new IllegalStateException(str2, e10);
        } catch (Throwable th) {
            l.c().b(f33275e, String.format("Unable to schedule %s", pVar), th);
        }
    }

    public c(Context context, i iVar, JobScheduler jobScheduler, b bVar) {
        this.f33276a = context;
        this.f33278c = iVar;
        this.f33277b = jobScheduler;
        this.f33279d = bVar;
    }
}
