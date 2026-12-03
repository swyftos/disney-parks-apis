package E4;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class d implements c {
    final /* synthetic */ a a;

    d(a aVar) {
        this.a = aVar;
    }

    @Override // E4.c
    public final void a(b bVar) {
        this.a.a = bVar;
        Iterator it = this.a.c.iterator();
        while (it.hasNext()) {
            ((i) it.next()).b(this.a.a);
        }
        this.a.c.clear();
        this.a.b = null;
    }
}
