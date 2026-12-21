package L4;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Z extends D implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f6181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f6182b;

    Z(Object obj, Object obj2) {
        this.f6181a = obj;
        this.f6182b = obj2;
    }

    @Override // L4.D, java.util.Map.Entry
    public final Object getKey() {
        return this.f6181a;
    }

    @Override // L4.D, java.util.Map.Entry
    public final Object getValue() {
        return this.f6182b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
