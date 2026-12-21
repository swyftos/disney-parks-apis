package p043d2;

import android.content.Context;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import p030c2.l;
import p069f2.c;
import p134k2.p;
import p134k2.q;
import p148l2.e;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f32709a = l.f("Schedulers");

    static e a(Context context, i iVar) {
        c cVar = new c(context, iVar);
        e.a(context, SystemJobService.class, true);
        l.c().a(f32709a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        return cVar;
    }

    public static void b(a aVar, WorkDatabase workDatabase, List<e> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        q qVarD = workDatabase.D();
        workDatabase.c();
        try {
            List<p> listL = qVarD.l(aVar.h());
            List<p> listH = qVarD.h(200);
            if (listL != null && listL.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator<p> it = listL.iterator();
                while (it.hasNext()) {
                    qVarD.j(it.next().f47037a, jCurrentTimeMillis);
                }
            }
            workDatabase.t();
            workDatabase.g();
            if (listL != null && listL.size() > 0) {
                p[] pVarArr = (p[]) listL.toArray(new p[listL.size()]);
                for (e eVar : list) {
                    if (eVar.d()) {
                        eVar.a(pVarArr);
                    }
                }
            }
            if (listH == null || listH.size() <= 0) {
                return;
            }
            p[] pVarArr2 = (p[]) listH.toArray(new p[listH.size()]);
            for (e eVar2 : list) {
                if (!eVar2.d()) {
                    eVar2.a(pVarArr2);
                }
            }
        } catch (Throwable th) {
            workDatabase.g();
            throw th;
        }
    }
}
