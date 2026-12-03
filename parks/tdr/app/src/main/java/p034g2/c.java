package p034g2;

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
import p019d2.l;
import p019d2.u;
import p024e2.e;
import p024e2.i;
import p059l2.g;
import p059l2.p;
import p059l2.q;

/* JADX INFO: compiled from: SystemJobScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f17393e = l.f("SystemJobScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f17394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JobScheduler f17395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f17396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f17397d;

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

    private static void e(JobScheduler jobScheduler, int i5) {
        try {
            jobScheduler.cancel(i5);
        } catch (Throwable th) {
            l.c().b(f17393e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i5)), th);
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
            l.c().b(f17393e, "getAllPendingJobs() is not reliable on this device.", th);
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
        List<String> listB = iVar.t().A().b();
        boolean z4 = false;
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
        Iterator<String> it = listB.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(it.next())) {
                l.c().a(f17393e, "Reconciling jobs", new Throwable[0]);
                z4 = true;
                break;
            }
        }
        if (!z4) {
            return z4;
        }
        WorkDatabase workDatabaseT = iVar.t();
        workDatabaseT.c();
        try {
            q qVarD = workDatabaseT.D();
            Iterator<String> it2 = listB.iterator();
            while (it2.hasNext()) {
                qVarD.i(it2.next(), -1L);
            }
            workDatabaseT.t();
            return z4;
        } finally {
            workDatabaseT.g();
        }
    }

    @Override // p024e2.e
    public void a(String str) {
        List<Integer> listF = f(this.f17394a, this.f17395b, str);
        if (listF == null || listF.isEmpty()) {
            return;
        }
        Iterator<Integer> it = listF.iterator();
        while (it.hasNext()) {
            e(this.f17395b, it.next().intValue());
        }
        this.f17396c.t().A().d(str);
    }

    @Override // p024e2.e
    public void c(p... pVarArr) {
        WorkDatabase workDatabaseT = this.f17396c.t();
        p064m2.c cVar = new p064m2.c(workDatabaseT);
        for (p pVar : pVarArr) {
            workDatabaseT.c();
            try {
                p pVarE = workDatabaseT.D().e(pVar.f18075a);
                if (pVarE == null) {
                    l.c().h(f17393e, "Skipping scheduling " + pVar.f18075a + " because it's no longer in the DB", new Throwable[0]);
                    workDatabaseT.t();
                } else if (pVarE.f18076b != u.a.ENQUEUED) {
                    l.c().h(f17393e, "Skipping scheduling " + pVar.f18075a + " because it is no longer enqueued", new Throwable[0]);
                    workDatabaseT.t();
                } else {
                    g gVarA = workDatabaseT.A().a(pVar.f18075a);
                    int iD = gVarA != null ? gVarA.f18053b : cVar.d(this.f17396c.n().i(), this.f17396c.n().g());
                    if (gVarA == null) {
                        this.f17396c.t().A().c(new g(pVar.f18075a, iD));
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

    @Override // p024e2.e
    public boolean d() {
        return true;
    }

    public void j(p pVar, int i5) {
        JobInfo jobInfoA = this.f17397d.a(pVar, i5);
        l lVarC = l.c();
        String str = f17393e;
        lVarC.a(str, String.format("Scheduling work ID %s Job ID %s", pVar.f18075a, Integer.valueOf(i5)), new Throwable[0]);
        try {
            if (this.f17395b.schedule(jobInfoA) == 0) {
                l.c().h(str, String.format("Unable to schedule work ID %s", pVar.f18075a), new Throwable[0]);
                if (pVar.f18091q && pVar.f18092r == p019d2.p.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    pVar.f18091q = false;
                    l.c().a(str, String.format("Scheduling a non-expedited job (work ID %s)", pVar.f18075a), new Throwable[0]);
                    j(pVar, i5);
                }
            }
        } catch (IllegalStateException e5) {
            List<JobInfo> listG = g(this.f17394a, this.f17395b);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listG != null ? listG.size() : 0), Integer.valueOf(this.f17396c.t().D().b().size()), Integer.valueOf(this.f17396c.n().h()));
            l.c().b(f17393e, str2, new Throwable[0]);
            throw new IllegalStateException(str2, e5);
        } catch (Throwable th) {
            l.c().b(f17393e, String.format("Unable to schedule %s", pVar), th);
        }
    }

    public c(Context context, i iVar, JobScheduler jobScheduler, b bVar) {
        this.f17394a = context;
        this.f17396c = iVar;
        this.f17395b = jobScheduler;
        this.f17397d = bVar;
    }
}
