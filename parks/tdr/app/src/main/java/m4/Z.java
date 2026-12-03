package M4;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Z extends D implements Serializable {
    final Object a;
    final Object b;

    Z(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // M4.D, java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // M4.D, java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
