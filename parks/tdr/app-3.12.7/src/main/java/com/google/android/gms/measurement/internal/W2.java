package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class W2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f29819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ X2 f29821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final S4.m f29822d;

    public W2(X2 x10, String str, URL url, byte[] bArr, Map map, S4.m mVar, byte[] bArr2) {
        this.f29821c = x10;
        C2608m.f(str);
        C2608m.l(url);
        C2608m.l(mVar);
        this.f29819a = url;
        this.f29822d = mVar;
        this.f29820b = str;
    }

    private final void b(final int i10, final Exception exc, final byte[] bArr, final Map map) {
        this.f29821c.f30193a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.V2
            @Override // java.lang.Runnable
            public final void run() {
                this.f29777a.a(i10, exc, bArr, map);
            }
        });
    }

    final /* synthetic */ void a(int i10, Exception exc, byte[] bArr, Map map) {
        S4.m mVar = this.f29822d;
        mVar.f11115a.h(this.f29820b, i10, exc, bArr, map);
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
        ?? r10;
        IOException e10;
        ?? r11;
        InputStream inputStream;
        this.f29821c.g();
        try {
            X2 x10 = this.f29821c;
            URLConnection uRLConnectionOpenConnection = this.f29819a.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            x10.f30193a.z();
            r10 = 60000;
            r11 = 60000;
            httpURLConnection.setConnectTimeout(60000);
            x10.f30193a.z();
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
                                    int i10 = inputStream.read(bArr);
                                    if (i10 <= 0) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        inputStream.close();
                                        httpURLConnection.disconnect();
                                        b(responseCode, null, byteArray, headerFields);
                                        return;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i10);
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
                    } catch (IOException e11) {
                        e10 = e11;
                        r11 = 0;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        b(responseCode, e10, null, r11);
                    } catch (Throwable th4) {
                        th = th4;
                        r10 = 0;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        b(responseCode, null, null, r10);
                        throw th;
                    }
                } catch (IOException e12) {
                    e10 = e12;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    b(responseCode, e10, null, r11);
                } catch (Throwable th5) {
                    th = th5;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    b(responseCode, null, null, r10);
                    throw th;
                }
            } catch (IOException e13) {
                responseCode = 0;
                e10 = e13;
            } catch (Throwable th6) {
                responseCode = 0;
                th = th6;
            }
        } catch (IOException e14) {
            responseCode = 0;
            e10 = e14;
            httpURLConnection = null;
            r11 = 0;
        } catch (Throwable th7) {
            responseCode = 0;
            th = th7;
            httpURLConnection = null;
            r10 = 0;
        }
    }
}
