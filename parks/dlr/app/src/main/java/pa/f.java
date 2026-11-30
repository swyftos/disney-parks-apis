package pa;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.p000work.a0;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.impl.background.systemjob.SystemJobService;
import androidx.p000work.j0;
import androidx.p000work.s0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import ua.SystemIdInfo;
import ua.WorkGenerationalId;
import ua.l;
import ua.u;
import ua.z;
import x4.k;
import zm0.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class f implements v {
    private static final String f = a0.i("SystemJobScheduler");
    private final Context a;
    private final JobScheduler b;
    private final d c;
    private final WorkDatabase d;
    private final androidx.p000work.c e;

    public f(Context context, WorkDatabase workDatabase, androidx.p000work.c cVar) {
        this(context, workDatabase, cVar, c.c(context), new d(context, cVar.getClock(), cVar.getIsMarkingJobsAsImportantWhileForeground()));
    }

    public static void b(Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            c.c(context).cancelAll();
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null || listG.isEmpty()) {
            return;
        }
        Iterator<JobInfo> it = listG.iterator();
        while (it.hasNext()) {
            c(jobScheduler, it.next().getId());
        }
    }

    private static void c(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th2) {
            a0.e().d(f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th2);
        }
    }

    private static List<Integer> f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listG) {
            WorkGenerationalId workGenerationalIdH = h(jobInfo);
            if (workGenerationalIdH != null && str.equals(workGenerationalIdH.getWorkSpecId())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    static List<JobInfo> g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> listB = c.b(jobScheduler);
        if (listB == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listB.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : listB) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static WorkGenerationalId h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, WorkDatabase workDatabase) {
        JobScheduler jobSchedulerC = c.c(context);
        List<JobInfo> listG = g(context, jobSchedulerC);
        List<String> listD = workDatabase.g().d();
        boolean z = false;
        HashSet hashSet = new HashSet(listG != null ? listG.size() : 0);
        if (listG != null && !listG.isEmpty()) {
            for (JobInfo jobInfo : listG) {
                WorkGenerationalId workGenerationalIdH = h(jobInfo);
                if (workGenerationalIdH != null) {
                    hashSet.add(workGenerationalIdH.getWorkSpecId());
                } else {
                    c(jobSchedulerC, jobInfo.getId());
                }
            }
        }
        Iterator<String> it = listD.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(it.next())) {
                a0.e().a(f, "Reconciling jobs");
                z = true;
                break;
            }
        }
        if (!z) {
            return z;
        }
        workDatabase.beginTransaction();
        try {
            ua.v vVarJ = workDatabase.j();
            Iterator<String> it2 = listD.iterator();
            while (it2.hasNext()) {
                vVarJ.w(it2.next(), -1L);
            }
            workDatabase.setTransactionSuccessful();
            return z;
        } finally {
            workDatabase.endTransaction();
        }
    }

    @Override // zm0.v
    public boolean a() {
        return true;
    }

    @Override // zm0.v
    public void d(String str) {
        List<Integer> listF = f(this.a, this.b, str);
        if (listF == null || listF.isEmpty()) {
            return;
        }
        Iterator<Integer> it = listF.iterator();
        while (it.hasNext()) {
            c(this.b, it.next().intValue());
        }
        this.d.g().g(str);
    }

    @Override // zm0.v
    public void e(u... uVarArr) {
        k kVar = new k(this.d);
        for (u uVar : uVarArr) {
            this.d.beginTransaction();
            try {
                u uVarU = this.d.j().u(uVar.id);
                if (uVarU == null) {
                    a0.e().k(f, "Skipping scheduling " + uVar.id + " because it's no longer in the DB");
                    this.d.setTransactionSuccessful();
                } else if (uVarU.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String != s0.c.ENQUEUED) {
                    a0.e().k(f, "Skipping scheduling " + uVar.id + " because it is no longer enqueued");
                    this.d.setTransactionSuccessful();
                } else {
                    WorkGenerationalId workGenerationalIdA = z.a(uVar);
                    SystemIdInfo systemIdInfoB = this.d.g().b(workGenerationalIdA);
                    int iE = systemIdInfoB != null ? systemIdInfoB.systemId : kVar.e(this.e.getMinJobSchedulerId(), this.e.getMaxJobSchedulerId());
                    if (systemIdInfoB == null) {
                        this.d.g().e(l.a(workGenerationalIdA, iE));
                    }
                    j(uVar, iE);
                    this.d.setTransactionSuccessful();
                }
                this.d.endTransaction();
            } catch (Throwable th2) {
                this.d.endTransaction();
                throw th2;
            }
        }
    }

    public void j(u uVar, int i) {
        JobInfo jobInfoA = this.c.a(uVar, i);
        a0 a0VarE = a0.e();
        String str = f;
        a0VarE.a(str, "Scheduling work ID " + uVar.id + "Job ID " + i);
        try {
            if (this.b.schedule(jobInfoA) == 0) {
                a0.e().k(str, "Unable to schedule work ID " + uVar.id);
                if (uVar.expedited && uVar.outOfQuotaPolicy == j0.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    uVar.expedited = false;
                    a0.e().a(str, String.format("Scheduling a non-expedited job (work ID %s)", uVar.id));
                    j(uVar, i);
                }
            }
        } catch (IllegalStateException e) {
            String strA = c.a(this.a, this.d, this.e);
            a0.e().c(f, strA);
            IllegalStateException illegalStateException = new IllegalStateException(strA, e);
            x4.b<Throwable> bVarL = this.e.l();
            if (bVarL == null) {
                throw illegalStateException;
            }
            bVarL.accept(illegalStateException);
        } catch (Throwable th2) {
            a0.e().d(f, "Unable to schedule " + uVar, th2);
        }
    }

    public f(Context context, WorkDatabase workDatabase, androidx.p000work.c cVar, JobScheduler jobScheduler, d dVar) {
        this.a = context;
        this.b = jobScheduler;
        this.c = dVar;
        this.d = workDatabase;
        this.e = cVar;
    }
}
