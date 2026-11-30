package ga0;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class p extends j {
    final /* synthetic */ IBinder b;
    final /* synthetic */ s c;

    p(s sVar, IBinder iBinder) {
        this.c = sVar;
        this.b = iBinder;
    }

    @Override // ga0.j
    public final void a() {
        this.c.a.m = e.C(this.b);
        t.n(this.c.a);
        this.c.a.g = false;
        Iterator it = this.c.a.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.c.a.d.clear();
    }
}
