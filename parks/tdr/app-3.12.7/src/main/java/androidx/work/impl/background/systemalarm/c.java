package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p030c2.l;
import p134k2.p;

/* JADX INFO: compiled from: ConstraintsCommandHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f22334e = l.f("ConstraintsCmdHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f22337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p082g2.d f22338d;

    c(Context context, int i10, e eVar) {
        this.f22335a = context;
        this.f22336b = i10;
        this.f22337c = eVar;
        this.f22338d = new p082g2.d(context, eVar.f(), null);
    }

    void a() {
        List<p> listB = this.f22337c.g().t().D().b();
        ConstraintProxy.a(this.f22335a, listB);
        this.f22338d.d(listB);
        ArrayList arrayList = new ArrayList(listB.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (p pVar : listB) {
            String str = pVar.f47037a;
            if (jCurrentTimeMillis >= pVar.a() && (!pVar.b() || this.f22338d.c(str))) {
                arrayList.add(pVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = ((p) it.next()).f47037a;
            Intent intentB = b.b(this.f22335a, str2);
            l.c().a(f22334e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            e eVar = this.f22337c;
            eVar.k(new e.b(eVar, intentB, this.f22336b));
        }
        this.f22338d.e();
    }
}
