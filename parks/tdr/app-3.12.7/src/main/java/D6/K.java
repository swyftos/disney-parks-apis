package D6;

import com.google.android.gms.common.internal.C2608m;
import java.io.Closeable;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class K implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f1538a;

    /* synthetic */ K(o oVar, J j10) {
        this.f1538a = oVar;
        C2608m.p(((Thread) oVar.f1599d.getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f1538a.f1599d.set(null);
        this.f1538a.d();
    }
}
