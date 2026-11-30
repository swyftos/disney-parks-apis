package j6;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class s extends q {
    public final int d;
    public final String e;
    public final Map<String, List<String>> f;
    public final byte[] g;

    public s(int i, String str, IOException iOException, Map<String, List<String>> map, j jVar, byte[] bArr) {
        super("Response code: " + i, iOException, jVar, 2004, 1);
        this.d = i;
        this.e = str;
        this.f = map;
        this.g = bArr;
    }
}
