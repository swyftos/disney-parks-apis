package com.disney.wdpro.media_player_lib.cache;

import com.disney.wdpro.media_player_lib.cache.http.HttpProxyCacheServer;
import com.disney.wdpro.media_player_lib.cache.https.HttpsTrustManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedInputStream;
import java.io.File;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PreloadTask implements Runnable {
    public HttpProxyCacheServer mCacheServer;
    private boolean mIsCanceled;
    private boolean mIsExecuted;
    public int mPosition;
    public String mRawUrl;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    private void start() throws Throwable {
        HttpsURLConnection httpsURLConnection = null;
        try {
            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) NBSInstrumentation.openConnection(new URL(this.mCacheServer.getProxyUrl(this.mRawUrl)).openConnection());
            try {
                httpsURLConnection2.setConnectTimeout(300000);
                httpsURLConnection2.setReadTimeout(30000);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(httpsURLConnection2.getInputStream());
                byte[] bArr = new byte[8192];
                int i = -1;
                do {
                    int i2 = bufferedInputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    i += i2;
                    if (this.mIsCanceled) {
                        break;
                    }
                } while (i < 5242880);
                if (i == -1) {
                    File cacheFile = this.mCacheServer.getCacheFile(this.mRawUrl);
                    if (cacheFile.exists()) {
                        cacheFile.delete();
                    }
                }
                httpsURLConnection2.disconnect();
                HttpsTrustManager.allowAllSSL();
            } catch (Exception unused) {
                httpsURLConnection = httpsURLConnection2;
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                    HttpsTrustManager.allowAllSSL();
                }
            } catch (Throwable th) {
                th = th;
                httpsURLConnection = httpsURLConnection2;
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                    HttpsTrustManager.allowAllSSL();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void cancel() {
        if (this.mIsExecuted) {
            this.mIsCanceled = true;
        }
    }

    public void executeOn(ExecutorService executorService) {
        if (this.mIsExecuted) {
            return;
        }
        this.mIsExecuted = true;
        executorService.submit(this);
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (!this.mIsCanceled) {
            start();
        }
        this.mIsExecuted = false;
        this.mIsCanceled = false;
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
