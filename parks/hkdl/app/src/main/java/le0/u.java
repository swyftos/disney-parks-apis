package le0;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class u implements vd0.u {
    private final j a = new j();

    @Override // vd0.u
    public ce0.b a(String str, vd0.a aVar, int i, int i2, Map<vd0.g, ?> map) {
        if (aVar != vd0.a.UPC_A) {
            throw new IllegalArgumentException("Can only encode UPC-A, but got " + aVar);
        }
        return this.a.a('0' + str, vd0.a.EAN_13, i, i2, map);
    }
}
