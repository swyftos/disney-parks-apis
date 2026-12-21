package L4;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Q extends D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ T f5700c;

    Q(T t10, int i10) {
        this.f5700c = t10;
        this.f5698a = T.j(t10, i10);
        this.f5699b = i10;
    }

    private final void a() {
        int i10 = this.f5699b;
        if (i10 == -1 || i10 >= this.f5700c.size() || !C1260m.a(this.f5698a, T.j(this.f5700c, this.f5699b))) {
            this.f5699b = this.f5700c.A(this.f5698a);
        }
    }

    @Override // L4.D, java.util.Map.Entry
    public final Object getKey() {
        return this.f5698a;
    }

    @Override // L4.D, java.util.Map.Entry
    public final Object getValue() {
        Map mapP = this.f5700c.p();
        if (mapP != null) {
            return mapP.get(this.f5698a);
        }
        a();
        int i10 = this.f5699b;
        if (i10 == -1) {
            return null;
        }
        return T.m(this.f5700c, i10);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapP = this.f5700c.p();
        if (mapP != null) {
            return mapP.put(this.f5698a, obj);
        }
        a();
        int i10 = this.f5699b;
        if (i10 == -1) {
            this.f5700c.put(this.f5698a, obj);
            return null;
        }
        T t10 = this.f5700c;
        Object objM = T.m(t10, i10);
        T.r(t10, this.f5699b, obj);
        return objM;
    }
}
