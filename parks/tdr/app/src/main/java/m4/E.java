package M4;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class E implements InterfaceC0396p0 {
    private transient Set a;
    private transient Map b;

    E() {
    }

    abstract Map b();

    abstract Set c();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC0396p0) {
            return x().equals(((InterfaceC0396p0) obj).x());
        }
        return false;
    }

    public final int hashCode() {
        return x().hashCode();
    }

    @Override // M4.InterfaceC0396p0
    public final Set q() {
        Set set = this.a;
        if (set != null) {
            return set;
        }
        Set setC = c();
        this.a = setC;
        return setC;
    }

    public final String toString() {
        return x().toString();
    }

    @Override // M4.InterfaceC0396p0
    public final Map x() {
        Map map = this.b;
        if (map != null) {
            return map;
        }
        Map mapB = b();
        this.b = mapB;
        return mapB;
    }
}
