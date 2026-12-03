package androidx.media3.datasource;

import P0.g;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, List<String>> f9947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f9948g;

    public HttpDataSource$InvalidResponseCodeException(int i5, String str, IOException iOException, Map<String, List<String>> map, g gVar, byte[] bArr) {
        super("Response code: " + i5, iOException, gVar, 2004, 1);
        this.f9945d = i5;
        this.f9946e = str;
        this.f9947f = map;
        this.f9948g = bArr;
    }
}
