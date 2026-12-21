package L4;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class E implements InterfaceC1294p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Set f5410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Map f5411b;

    E() {
    }

    abstract Map b();

    abstract Set c();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC1294p0) {
            return x().equals(((InterfaceC1294p0) obj).x());
        }
        return false;
    }

    public final int hashCode() {
        return x().hashCode();
    }

    @Override // L4.InterfaceC1294p0
    public final Set q() {
        Set set = this.f5410a;
        if (set != null) {
            return set;
        }
        Set setC = c();
        this.f5410a = setC;
        return setC;
    }

    public final String toString() {
        return x().toString();
    }

    @Override // L4.InterfaceC1294p0
    public final Map x() {
        Map map = this.f5411b;
        if (map != null) {
            return map;
        }
        Map mapB = b();
        this.f5411b = mapB;
        return mapB;
    }
}
