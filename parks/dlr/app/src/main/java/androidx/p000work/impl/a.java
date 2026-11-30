package androidx.p000work.impl;

import android.content.Context;
import androidx.p000work.a0;
import androidx.p000work.b;
import androidx.p000work.c;
import androidx.p000work.impl.a;
import androidx.p000work.impl.background.systemjob.SystemJobService;
import androidx.recyclerview.widget.l;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import pa.f;
import ua.WorkGenerationalId;
import x4.u;
import zm0.t;
import zm0.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class a {
    private static final String a = a0.i("Schedulers");

    public static /* synthetic */ void b(List list, WorkGenerationalId workGenerationalId, c cVar, WorkDatabase workDatabase) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((v) it.next()).d(workGenerationalId.getWorkSpecId());
        }
        f(cVar, workDatabase, list);
    }

    static v c(Context context, WorkDatabase workDatabase, c cVar) {
        f fVar = new f(context, workDatabase, cVar);
        u.c(context, SystemJobService.class, true);
        a0.e().a(a, "Created SystemJobScheduler and enabled SystemJobService");
        return fVar;
    }

    private static void d(ua.v vVar, b bVar, List<ua.u> list) {
        if (list.size() > 0) {
            long jCurrentTimeMillis = bVar.currentTimeMillis();
            Iterator<ua.u> it = list.iterator();
            while (it.hasNext()) {
                vVar.w(it.next().id, jCurrentTimeMillis);
            }
        }
    }

    public static void e(final List<v> list, t tVar, final Executor executor, final WorkDatabase workDatabase, final c cVar) {
        tVar.e(new zm0.f() { // from class: na.w
            @Override // zm0.f
            public final void b(WorkGenerationalId workGenerationalId, boolean z) {
                executor.execute(new Runnable() { // from class: na.x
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
        ua.v vVarJ = workDatabase.j();
        workDatabase.beginTransaction();
        try {
            List<ua.u> listL = vVarJ.l();
            d(vVarJ, cVar.getClock(), listL);
            List<ua.u> listZ = vVarJ.z(cVar.getMaxSchedulerLimit());
            d(vVarJ, cVar.getClock(), listZ);
            if (listL != null) {
                listZ.addAll(listL);
            }
            List<ua.u> listH = vVarJ.h(l.e.DEFAULT_DRAG_ANIMATION_DURATION);
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (listZ.size() > 0) {
                ua.u[] uVarArr = (ua.u[]) listZ.toArray(new ua.u[listZ.size()]);
                for (v vVar : list) {
                    if (vVar.a()) {
                        vVar.e(uVarArr);
                    }
                }
            }
            if (listH.size() > 0) {
                ua.u[] uVarArr2 = (ua.u[]) listH.toArray(new ua.u[listH.size()]);
                for (v vVar2 : list) {
                    if (!vVar2.a()) {
                        vVar2.e(uVarArr2);
                    }
                }
            }
        } catch (Throwable th2) {
            workDatabase.endTransaction();
            throw th2;
        }
    }
}
