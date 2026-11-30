package xa0;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class o0 extends i0 {
    final /* synthetic */ IBinder b;
    final /* synthetic */ r0 c;

    o0(r0 r0Var, IBinder iBinder) {
        this.c = r0Var;
        this.b = iBinder;
    }

    @Override // xa0.i0
    public final void a() {
        this.c.a.m = x.Z(this.b);
        s0.q(this.c.a);
        this.c.a.g = false;
        Iterator it = this.c.a.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.c.a.d.clear();
    }
}
