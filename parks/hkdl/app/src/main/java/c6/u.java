package c6;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class u extends s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, List<String>> f10970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f10971g;

    public u(int i6, String str, IOException iOException, Map<String, List<String>> map, k kVar, byte[] bArr) {
        super("Response code: " + i6, iOException, kVar, 2004, 1);
        this.f10968d = i6;
        this.f10969e = str;
        this.f10970f = map;
        this.f10971g = bArr;
    }
}
