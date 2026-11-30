package androidx.p000work.impl;

import android.content.Context;
import androidx.p000work.a0;
import androidx.p000work.b;
import androidx.p000work.c;
import androidx.p000work.impl.a;
import androidx.p000work.impl.background.systemjob.SystemJobService;
import com.baidu.platform.comapi.license.LicenseCode;
import ia.f;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import ln0.t;
import ln0.v;
import na.WorkGenerationalId;
import t4.u;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    private static final String a = a0.i("Schedulers");

    public static /* synthetic */ void b(List list, WorkGenerationalId workGenerationalId, c cVar, WorkDatabase workDatabase) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((v) it.next()).c(workGenerationalId.getWorkSpecId());
        }
        f(cVar, workDatabase, list);
    }

    static v c(Context context, WorkDatabase workDatabase, c cVar) {
        f fVar = new f(context, workDatabase, cVar);
        u.c(context, SystemJobService.class, true);
        a0.e().a(a, "Created SystemJobScheduler and enabled SystemJobService");
        return fVar;
    }

    private static void d(na.v vVar, b bVar, List<na.u> list) {
        if (list.size() > 0) {
            long jCurrentTimeMillis = bVar.currentTimeMillis();
            Iterator<na.u> it = list.iterator();
            while (it.hasNext()) {
                vVar.w(it.next().id, jCurrentTimeMillis);
            }
        }
    }

    public static void e(final List<v> list, t tVar, final Executor executor, final WorkDatabase workDatabase, final c cVar) {
        tVar.e(new ln0.f() { // from class: ga.w
            @Override // ln0.f
            public final void d(WorkGenerationalId workGenerationalId, boolean z) {
                executor.execute(new Runnable() { // from class: ga.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.b(list, workGenerationalId, cVar, workDatabase);
                    }
                });
            }
        });
    }

    public static void f(c cVar, WorkDatabase workDatabase, List<v> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        na.v vVarJ = workDatabase.j();
        workDatabase.beginTransaction();
        try {
            List<na.u> listJ = vVarJ.j();
            d(vVarJ, cVar.getClock(), listJ);
            List<na.u> listZ = vVarJ.z(cVar.getMaxSchedulerLimit());
            d(vVarJ, cVar.getClock(), listZ);
            if (listJ != null) {
                listZ.addAll(listJ);
            }
            List<na.u> listG = vVarJ.g(LicenseCode.CODE_LICENSE_SERVICE_NO_PERMISSION);
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (listZ.size() > 0) {
                na.u[] uVarArr = (na.u[]) listZ.toArray(new na.u[listZ.size()]);
                for (v vVar : list) {
                    if (vVar.a()) {
                        vVar.b(uVarArr);
                    }
                }
            }
            if (listG.size() > 0) {
                na.u[] uVarArr2 = (na.u[]) listG.toArray(new na.u[listG.size()]);
                for (v vVar2 : list) {
                    if (!vVar2.a()) {
                        vVar2.b(uVarArr2);
                    }
                }
            }
        } catch (Throwable th2) {
            workDatabase.endTransaction();
            throw th2;
        }
    }
}
