package p024e2;

import android.content.Context;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import p019d2.l;
import p034g2.c;
import p059l2.p;
import p059l2.q;
import p064m2.e;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f17202a = l.f("Schedulers");

    static e a(Context context, i iVar) {
        c cVar = new c(context, iVar);
        e.a(context, SystemJobService.class, true);
        l.c().a(f17202a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        return cVar;
    }

    public static void b(a aVar, WorkDatabase workDatabase, List<e> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        q qVarD = workDatabase.D();
        workDatabase.c();
        try {
            List<p> listK = qVarD.k(aVar.h());
            List<p> listG = qVarD.g(200);
            if (listK != null && listK.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator<p> it = listK.iterator();
                while (it.hasNext()) {
                    qVarD.i(it.next().f18075a, jCurrentTimeMillis);
                }
            }
            workDatabase.t();
            workDatabase.g();
            if (listK != null && listK.size() > 0) {
                p[] pVarArr = (p[]) listK.toArray(new p[listK.size()]);
                for (e eVar : list) {
                    if (eVar.d()) {
                        eVar.c(pVarArr);
                    }
                }
            }
            if (listG == null || listG.size() <= 0) {
                return;
            }
            p[] pVarArr2 = (p[]) listG.toArray(new p[listG.size()]);
            for (e eVar2 : list) {
                if (!eVar2.d()) {
                    eVar2.c(pVarArr2);
                }
            }
        } catch (Throwable th) {
            workDatabase.g();
            throw th;
        }
    }
}
