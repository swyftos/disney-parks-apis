package com.baidu.mapsdkplatform.comapi.commonutils.c;

import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.http.wrapper.HttpManager;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class b implements Runnable {
    private String a;
    private File b;
    private com.baidu.mapsdkplatform.comapi.commonutils.c.a c;
    private c.InterfaceC0096c d;
    private volatile boolean e = false;

    static class a implements HostnameVerifier {
        a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public b(String str, File file, com.baidu.mapsdkplatform.comapi.commonutils.c.a aVar, c.InterfaceC0096c interfaceC0096c) {
        this.a = str;
        this.b = file;
        this.c = aVar;
        this.d = interfaceC0096c;
    }

    public boolean a() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c6 A[Catch: IOException -> 0x00c2, TRY_LEAVE, TryCatch #3 {IOException -> 0x00c2, blocks: (B:34:0x00be, B:38:0x00c6), top: B:57:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd A[Catch: IOException -> 0x00d9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00d9, blocks: (B:44:0x00d5, B:48:0x00dd), top: B:53:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        RandomAccessFile randomAccessFile;
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        try {
            URL url = new URL(this.a);
            if (HttpClient.isHttpsEnable) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                httpsURLConnection.setHostnameVerifier(new a());
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
            }
            httpURLConnection.setRequestMethod(HttpManager.HTTP_GET);
            httpURLConnection.setConnectTimeout(androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS);
            httpURLConnection.setReadTimeout(androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS);
            httpURLConnection.setRequestProperty("Range", "bytes=" + this.c.b() + "-" + this.c.a());
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            randomAccessFile = new RandomAccessFile(this.b, "rw");
            try {
                try {
                    randomAccessFile.seek(this.c.b());
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200 || responseCode == 206) {
                        byte[] bArr = new byte[BmLocated.ALIGN_TOP];
                        inputStream = httpURLConnection.getInputStream();
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                randomAccessFile.write(bArr, 0, i);
                            }
                        }
                    }
                    this.e = true;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    randomAccessFile.close();
                } catch (Exception unused) {
                    this.e = false;
                    this.d.b(this);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    } else if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        throw th;
                    }
                } else if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
            if (inputStream != null) {
                inputStream.close();
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } else if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            throw th;
        }
        this.d.a(this);
    }
}
