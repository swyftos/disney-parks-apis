package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class W2 implements Runnable {
    private final URL a;
    private final String b;
    final /* synthetic */ X2 c;
    private final T4.m d;

    public W2(X2 x2, String str, URL url, byte[] bArr, Map map, T4.m mVar, byte[] bArr2) {
        this.c = x2;
        C0819m.f(str);
        C0819m.l(url);
        C0819m.l(mVar);
        this.a = url;
        this.d = mVar;
        this.b = str;
    }

    private final void b(final int i, final Exception exc, final byte[] bArr, final Map map) {
        this.c.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.V2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(i, exc, bArr, map);
            }
        });
    }

    final /* synthetic */ void a(int i, Exception exc, byte[] bArr, Map map) {
        T4.m mVar = this.d;
        mVar.a.h(this.b, i, exc, bArr, map);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.android.gms.measurement.internal.W2] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int responseCode;
        Throwable th;
        HttpURLConnection httpURLConnection;
        ?? r4;
        IOException e;
        ?? r9;
        InputStream inputStream;
        this.c.g();
        try {
            X2 x2 = this.c;
            URLConnection uRLConnectionOpenConnection = this.a.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            x2.a.z();
            r4 = 60000;
            r9 = 60000;
            httpURLConnection.setConnectTimeout(60000);
            x2.a.z();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                responseCode = httpURLConnection.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = inputStream.read(bArr);
                                    if (i <= 0) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        inputStream.close();
                                        httpURLConnection.disconnect();
                                        b(responseCode, null, byteArray, headerFields);
                                        return;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        r9 = 0;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        b(responseCode, e, null, r9);
                    } catch (Throwable th4) {
                        th = th4;
                        r4 = 0;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        b(responseCode, null, null, r4);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    b(responseCode, e, null, r9);
                } catch (Throwable th5) {
                    th = th5;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    b(responseCode, null, null, r4);
                    throw th;
                }
            } catch (IOException e4) {
                responseCode = 0;
                e = e4;
            } catch (Throwable th6) {
                responseCode = 0;
                th = th6;
            }
        } catch (IOException e9) {
            responseCode = 0;
            e = e9;
            httpURLConnection = null;
            r9 = 0;
        } catch (Throwable th7) {
            responseCode = 0;
            th = th7;
            httpURLConnection = null;
            r4 = 0;
        }
    }
}
