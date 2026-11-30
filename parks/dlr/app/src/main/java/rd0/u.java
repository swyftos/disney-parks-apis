package rd0;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class u implements com.google.zxing.v {
    private final j a = new j();

    @Override // com.google.zxing.v
    public id0.b a(String str, com.google.zxing.a aVar, int i, int i2, Map<com.google.zxing.g, ?> map) {
        if (aVar != com.google.zxing.a.UPC_A) {
            throw new IllegalArgumentException("Can only encode UPC-A, but got " + aVar);
        }
        return this.a.a('0' + str, com.google.zxing.a.EAN_13, i, i2, map);
    }
}
