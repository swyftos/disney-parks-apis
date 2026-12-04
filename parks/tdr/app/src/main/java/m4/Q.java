package M4;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Q extends D {
    private final Object a;
    private int b;
    final /* synthetic */ T c;

    Q(T t, int i) {
        this.c = t;
        this.a = T.k(t, i);
        this.b = i;
    }

    private final void a() {
        int i = this.b;
        if (i == -1 || i >= this.c.size() || !C0362m.a(this.a, T.k(this.c, this.b))) {
            this.b = this.c.A(this.a);
        }
    }

    @Override // M4.D, java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // M4.D, java.util.Map.Entry
    public final Object getValue() {
        Map mapP = this.c.p();
        if (mapP != null) {
            return mapP.get(this.a);
        }
        a();
        int i = this.b;
        if (i == -1) {
            return null;
        }
        return T.n(this.c, i);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapP = this.c.p();
        if (mapP != null) {
            return mapP.put(this.a, obj);
        }
        a();
        int i = this.b;
        if (i == -1) {
            this.c.put(this.a, obj);
            return null;
        }
        T t = this.c;
        Object objN = T.n(t, i);
        T.r(t, this.b, obj);
        return objN;
    }
}
