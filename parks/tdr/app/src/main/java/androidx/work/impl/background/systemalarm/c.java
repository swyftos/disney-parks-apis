package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p019d2.l;
import p059l2.p;

/* JADX INFO: compiled from: ConstraintsCommandHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f12982e = l.f("ConstraintsCmdHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f12985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p039h2.d f12986d;

    c(Context context, int i5, e eVar) {
        this.f12983a = context;
        this.f12984b = i5;
        this.f12985c = eVar;
        this.f12986d = new p039h2.d(context, eVar.f(), null);
    }

    void a() {
        List<p> listB = this.f12985c.g().t().D().b();
        ConstraintProxy.a(this.f12983a, listB);
        this.f12986d.d(listB);
        ArrayList arrayList = new ArrayList(listB.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (p pVar : listB) {
            String str = pVar.f18075a;
            if (jCurrentTimeMillis >= pVar.a() && (!pVar.b() || this.f12986d.c(str))) {
                arrayList.add(pVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = ((p) it.next()).f18075a;
            Intent intentB = b.b(this.f12983a, str2);
            l.c().a(f12982e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            e eVar = this.f12985c;
            eVar.k(new e.b(eVar, intentB, this.f12984b));
        }
        this.f12986d.e();
    }
}
