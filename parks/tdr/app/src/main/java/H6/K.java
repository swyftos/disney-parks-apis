package H6;

import com.google.android.gms.common.internal.C0819m;
import java.io.Closeable;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class K implements Closeable {
    final /* synthetic */ o a;

    /* synthetic */ K(o oVar, J j) {
        this.a = oVar;
        C0819m.p(((Thread) oVar.d.getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.d.set(null);
        this.a.d();
    }
}
