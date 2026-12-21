package YU;

import JIB.EhM;
import JpG.GKG.EOl;
import android.app.Application;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.webkit.ConsoleMessage;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.cyberfend.cyfsecurity.CYFManager;
import com.cyberfend.cyfsecurity.CYFMonitor;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.WebViewInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Us {
    public static int Isq = 2443;
    private static final String VYuAUs = Us.class.toString();
    public static int bQe = 7531;
    private String UqZlhL;
    private WebView afhdJ;
    private KwE eGrLPH;
    private EOl iLVgMM;
    private String iwpcbH;
    private String xuHLdS;
    private Handler UbYChC = new Handler(Looper.getMainLooper());
    private String iuMjHm = CircleProgressBar.zw("%$[@n}u{g\u0001HkkH\u001c\u001fBMU[\u0010\u0001^TVH\u000e\u0013EVFZj](nY\u0014.xv`tWG#:ukk8dQx!\u007f}rebs{`=YyMI]On@@KBFU\n\u0001WNLiW[\u001c\u0012\u0007\u0015Eh]\u001fAAW \fTKLxGQX$<(em`q`{qT'r~}q8vhaw}p~x^ny#^rM61\u001c\rTEWYWF\u0017\u0000\u0014\\R\\V\u0004\r\u001b[BXL\b");

    class Aw implements X.v {
        Aw() {
        }

        @Override // YU.X.v
        public void finishLoading() {
            Us.this.imuKqm();
        }
    }

    @Instrumented
    class Fp implements Runnable {
        static String UOqptN;
        static String XVwKYF;
        static String ehfjvi;
        static String wuMMCw;

        class Fd implements Runnable {
            Fd() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Us.this.inCjlL();
            }
        }

        static {
            AGN(false);
        }

        Fp() {
        }

        public static /* synthetic */ void AGN(boolean z) {
            if (z) {
                AGN(false);
            }
            ehfjvi = CircleProgressBar.zw("n`}yDL[hCBHz(@@");
            wuMMCw = CircleProgressBar.zw("SV]}DMKN");
            UOqptN = CircleProgressBar.zw("xgpzY\u0013NGCOK");
            XVwKYF = CircleProgressBar.zw("n`}yDL[\u0005FC");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Us.this.afhdJ != null) {
                Us.this.afhdJ.stopLoading();
                Us.this.afhdJ.removeJavascriptInterface(wuMMCw);
                WebView webView = Us.this.afhdJ;
                String str = UOqptN;
                if (webView == null) {
                    webView.loadUrl(str);
                } else {
                    WebViewInstrumentation.loadUrl(webView, str);
                }
                WebView.setWebContentsDebuggingEnabled(false);
                Us.this.afhdJ.getSettings().setJavaScriptEnabled(false);
                Us.this.eGrLPH.deleteDatabase(XVwKYF);
                Us.this.eGrLPH.deleteDatabase(ehfjvi);
                Us.this.afhdJ.clearHistory();
                Us.this.afhdJ.clearCache(true);
                Us.this.afhdJ.setWebViewClient(null);
                Us.this.afhdJ.setWebChromeClient(null);
                WebView webView2 = Us.this.afhdJ;
                String str2 = UOqptN;
                if (webView2 == null) {
                    webView2.loadUrl(str2);
                } else {
                    WebViewInstrumentation.loadUrl(webView2, str2);
                }
                Us.this.afhdJ.clearFormData();
                Us.this.afhdJ.clearSslPreferences();
                Us.this.afhdJ.clearFocus();
                Us.this.afhdJ.clearView();
                Us.this.afhdJ.removeAllViewsInLayout();
                Us.this.afhdJ.removeAllViews();
                Us.this.afhdJ.clearAnimation();
                Us.this.UbYChC.postDelayed(new Fd(), 50L);
            }
        }
    }

    class Fw extends WebViewClient {
        final /* synthetic */ EhM qwaaue;

        Fw(Us us) {
            this.qwaaue = us;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            this.qwaaue.icwaRE();
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            this.qwaaue.icwaRE();
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            this.qwaaue.icwaRE();
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    class Uc extends WebChromeClient {
        Uc() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }
    }

    public Us(Application application, String str, String str2) {
        this.eGrLPH = null;
        try {
            this.eGrLPH = application;
            this.xuHLdS = str;
            this.UqZlhL = str2;
            this.iwpcbH = null;
            AuhFOi();
        } catch (Exception e) {
            UB.logException(e);
        }
    }

    private void AuhFOi() {
        try {
            this.afhdJ = new WebView(this.eGrLPH);
            if (this.iLVgMM == null) {
                this.iLVgMM = new X(this.eGrLPH, new Aw());
            }
            if ((this.eGrLPH.getApplicationInfo().flags & 2) != 0) {
                WebView.setWebContentsDebuggingEnabled(true);
            }
            loadUrl();
        } catch (Exception e) {
            UB.logException(e);
        }
    }

    private void hpZdKM() {
        try {
            this.UbYChC.post(new Fp());
        } catch (Exception e) {
            UB.logException(e);
        }
    }

    private void hxbrIk() {
        String str = this.UqZlhL;
        this.iwpcbH = str;
        if (str != null) {
            UA.getInstance().saveSSHash(M.hashStringSHA256(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void icwaRE() {
        CYFManager manager;
        int i;
        int i2;
        Ue.getInstance().checkJSFetchIntegrity(Boolean.FALSE);
        hxbrIk();
        hpZdKM();
        this.iLVgMM.clearValues();
        if (N.isConnectedToInternet().booleanValue()) {
            if (CYFMonitor.getManager().getDciStatus() == 2) {
                CYFMonitor.getManager().setDciStatus(5);
                if ((Isq ^ 2443) == 0) {
                    return;
                }
            } else if (CYFMonitor.getManager().getDciStatus() == 4) {
                manager = CYFMonitor.getManager();
                i = 7;
            } else {
                CYFMonitor.getManager().setDciStatus(8);
                if (Isq > 2442) {
                    return;
                }
            }
            do {
                i2 = Isq;
            } while (i2 + 39 != 72);
            while (true) {
                Isq = ((Isq >> 8) + i2) * 105;
            }
        } else {
            manager = CYFMonitor.getManager();
            i = 6;
        }
        manager.setDciStatus(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[SYNTHETIC] */
    public void imuKqm() {
        CYFManager manager;
        int i;
        int i2;
        int i3;
        Ue.getInstance().checkJSFetchIntegrity(Boolean.TRUE);
        hxbrIk();
        hpZdKM();
        if (CYFMonitor.getManager().getDciStatus() != 3) {
            if (CYFMonitor.getManager().getDciStatus() == 2) {
                if (Isq <= 2442) {
                    while (true) {
                        int i4 = Isq;
                        if (i4 + 156 == 22) {
                            Isq = (i4 % 31) + i4;
                        }
                    }
                } else {
                    manager = CYFMonitor.getManager();
                    i = 10;
                }
            } else if (this.UqZlhL == null) {
                CYFMonitor.getManager().setDciStatus(9);
                if (bQe > 7530) {
                    return;
                }
                if (Isq > 2442) {
                    while (true) {
                        i2 = bQe;
                        i3 = i2 + 26;
                        if (i3 != 31) {
                            if (i3 != 50) {
                                bQe = (i2 % 71) * 40;
                            } else if (i3 != 58) {
                            }
                            while (true) {
                                bQe = ((bQe >> 71) ^ 3228) % 50;
                            }
                        } else {
                            bQe = (i2 % 22) * 58;
                            if (Isq <= 2442) {
                            }
                        }
                    }
                }
            } else {
                manager = CYFMonitor.getManager();
                i = 1;
            }
            manager.setDciStatus(i);
            return;
        }
        CYFMonitor.getManager().setDciStatus(11);
        int i5 = Isq;
        if (i5 <= 2442) {
            while (Isq + 91 != 42) {
            }
            while (true) {
                Isq >>= 29;
            }
        } else {
            if (bQe > 7530) {
                return;
            }
            if ((i5 ^ 2443) == 0) {
                while (true) {
                    i2 = bQe;
                    i3 = i2 + 26;
                    if (i3 != 31) {
                        if (i3 != 50) {
                            bQe = (i2 % 71) * 40;
                        } else if (i3 != 58) {
                        }
                        while (true) {
                            bQe = ((bQe >> 71) ^ 3228) % 50;
                        }
                    } else {
                        bQe = (i2 % 22) * 58;
                        if (Isq <= 2442) {
                        }
                    }
                }
            }
        }
        while (true) {
            int i6 = Isq;
            if (i6 + 65 == 4) {
                Isq = ((i6 + i6) + i6) >> 65;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void inCjlL() {
        this.afhdJ.destroy();
        this.afhdJ = null;
    }

    public void configure(Application application, String str, String str2) {
        try {
            this.eGrLPH = application;
            this.xuHLdS = str;
            this.UqZlhL = str2;
            AuhFOi();
        } catch (Exception e) {
            UB.logException(e);
        }
    }

    public String getJsSignals() {
        EOl eOl = this.iLVgMM;
        if (eOl == null || !eOl.getDCIEnabled().booleanValue()) {
            return null;
        }
        return this.iLVgMM.getJsSignals();
    }

    public String[] getOrder() {
        EOl eOl = this.iLVgMM;
        if (eOl == null) {
            return null;
        }
        eOl.getOrder();
        return null;
    }

    public Integer getRefreshInterval() {
        return this.iLVgMM.getRefreshInterval();
    }

    public String getServerSideSignal() {
        return this.iwpcbH;
    }

    public Boolean isDCISignalAvailable() {
        return Boolean.valueOf((this.iwpcbH == null || getJsSignals() == null) ? false : true);
    }

    public void loadUrl() {
        try {
            this.afhdJ.getSettings().setJavaScriptEnabled(true);
            this.afhdJ.getSettings().setCacheMode(2);
            this.afhdJ.addJavascriptInterface(this.iLVgMM, CircleProgressBar.zw("SV]}DMKN"));
            this.afhdJ.setWebChromeClient(new Uc());
            this.afhdJ.setWebViewClient(new Fw(this));
            Uri.Builder builderBuildUpon = Uri.parse(this.xuHLdS).buildUpon();
            builderBuildUpon.appendPath(CircleProgressBar.zw("Fvzl"));
            builderBuildUpon.appendPath(CircleProgressBar.zw("jatPNAMGNDNxc\nHP"));
            builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("vv"), CircleProgressBar.zw("xk{}B@H"));
            builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("jq~}Y]EFG"), this.iLVgMM.startTime());
            builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("j|l{HDzNPRIph"), this.iLVgMM.systemVersion());
            builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("tj{jA"), this.iLVgMM.model());
            builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("}`ifNLdJPEW~tAvZZ\\"), this.iLVgMM.hardWareType());
            builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("xuoFILB_KGIzt"), this.iLVgMM.appIdentifier());
            builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("}`ifNLeO"), this.iLVgMM.androidId());
            if (this.UqZlhL != null) {
                builderBuildUpon.appendQueryParameter(CircleProgressBar.zw("j`myH[\u007fBFDsvaJCO"), this.UqZlhL);
            }
            this.afhdJ.loadData(this.iuMjHm.replace(CircleProgressBar.zw("B^J]atq"), builderBuildUpon.toString()), CircleProgressBar.zw("m`g{\u0002AXFN\u001a\u0000|nEPPOM\u0005bz{\u0011\u0003"), null);
            if (this.UqZlhL != null) {
                CYFMonitor.getManager().setDciStatus(14);
            }
        } catch (Exception e) {
            UB.logException(e);
        }
    }
}
