package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class b extends w0 {
    final /* synthetic */ IBinder g;
    final /* synthetic */ e h;

    b(e eVar, IBinder iBinder) {
        this.g = iBinder;
        this.h = eVar;
    }

    @Override // com.google.android.play.integrity.internal.w0
    public final void b() {
        this.h.a.n = (IInterface) this.h.a.i.a(this.g);
        f.r(this.h.a);
        this.h.a.g = false;
        Iterator it = this.h.a.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.h.a.d.clear();
    }
}
