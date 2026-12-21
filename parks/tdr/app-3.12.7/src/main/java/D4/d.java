package D4;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f1502a;

    d(a aVar) {
        this.f1502a = aVar;
    }

    @Override // D4.c
    public final void a(b bVar) {
        this.f1502a.f1498a = bVar;
        Iterator it = this.f1502a.f1500c.iterator();
        while (it.hasNext()) {
            ((i) it.next()).b(this.f1502a.f1498a);
        }
        this.f1502a.f1500c.clear();
        this.f1502a.f1499b = null;
    }
}
