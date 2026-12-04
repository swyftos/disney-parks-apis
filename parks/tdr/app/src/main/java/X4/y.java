package X4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class y implements Runnable {
    final /* synthetic */ z a;

    y(z zVar) {
        this.a = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.b) {
            try {
                z zVar = this.a;
                if (zVar.c != null) {
                    zVar.c.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
