package androidx.media3.datasource;

import O0.g;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, List<String>> f19299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f19300g;

    public HttpDataSource$InvalidResponseCodeException(int i10, String str, IOException iOException, Map<String, List<String>> map, g gVar, byte[] bArr) {
        super("Response code: " + i10, iOException, gVar, 2004, 1);
        this.f19297d = i10;
        this.f19298e = str;
        this.f19299f = map;
        this.f19300g = bArr;
    }
}
