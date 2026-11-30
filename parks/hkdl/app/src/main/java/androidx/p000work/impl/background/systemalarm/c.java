package androidx.p000work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.p000work.a0;
import androidx.p000work.b;
import java.util.ArrayList;
import java.util.List;
import na.u;
import na.z;
import p002ja.h;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class c {
    private static final String f = a0.i("ConstraintsCmdHandler");
    private final Context a;
    private final b b;
    private final int c;
    private final g d;
    private final h e;

    c(Context context, b bVar, int i, g gVar) {
        this.a = context;
        this.b = bVar;
        this.c = i;
        this.d = gVar;
        this.e = new h(gVar.g().v());
    }

    void a() {
        List<u> listR = this.d.g().w().j().r();
        ConstraintProxy.a(this.a, listR);
        ArrayList<u> arrayList = new ArrayList(listR.size());
        long jCurrentTimeMillis = this.b.currentTimeMillis();
        for (u uVar : listR) {
            if (jCurrentTimeMillis >= uVar.c() && (!uVar.l() || this.e.a(uVar))) {
                arrayList.add(uVar);
            }
        }
        for (u uVar2 : arrayList) {
            String str = uVar2.id;
            Intent intentB = b.b(this.a, z.a(uVar2));
            a0.e().a(f, "Creating a delay_met command for workSpec with id (" + str + ")");
            this.d.f().c().execute(new g.b(this.d, intentB, this.c));
        }
    }
}
