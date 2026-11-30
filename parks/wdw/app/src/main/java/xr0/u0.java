package xr0;

import Rmw.HBN;
import android.app.Application;
import android.os.Build;
import android.provider.Settings;
import android.webkit.JavascriptInterface;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes10.dex */
public class u0 {
    public static int g = 9226;
    private static final String h = "u0";
    private final Application b;
    private String c;
    private final a d;
    private String[] a = null;
    private HBN e = 0;
    private Boolean f = Boolean.TRUE;

    public interface a {
        void a();
    }

    public u0(Application application, a aVar) {
        this.b = application;
        this.d = aVar;
    }

    private String a(String str) {
        try {
            Process processExec = Runtime.getRuntime().exec(str);
            processExec.waitFor();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb.toString().trim();
                }
                sb.append(line);
                sb.append('\n');
            }
        } catch (Exception e) {
            f0.b(e);
            return null;
        }
    }

    private String b(String str) {
        if (str == null) {
            return s0.b("\f,");
        }
        if ((g ^ 9226) == 0) {
            return str;
        }
        while (true) {
            int i = g;
            if (i + 26 == 47) {
                g = (i * 348) % 61;
            }
        }
    }

    @JavascriptInterface
    public String adbStatus() {
        try {
            return String.valueOf(c.d(this.b));
        } catch (Exception e) {
            f0.b(e);
            return s0.b("\f,");
        }
    }

    @JavascriptInterface
    public String androidId() {
        return c.e(this.b);
    }

    @JavascriptInterface
    public String appIdentifier() {
        return this.b.getPackageName();
    }

    @JavascriptInterface
    public String buildId() {
        return b(Build.ID);
    }

    public String c() {
        return this.c;
    }

    @JavascriptInterface
    public String carrierName() {
        return s0.b("\f,");
    }

    @JavascriptInterface
    public String cpuABI() {
        String[] strArr = Build.SUPPORTED_ABIS;
        return (strArr == null || strArr.length <= 0) ? s0.b("ex~n@nU|kka") : b(strArr[0]);
    }

    public String[] d() {
        return this.a;
    }

    @JavascriptInterface
    public String defaultBuildFingerPrintProperties() {
        String strA = a(s0.b("Fxl\u007fGmQ\u0003XF\u0006E[D@O-VGfgU@CHPVC"));
        return strA == null ? s0.b("Ex~n@nU\u000eH\\AKJ\u0000JBmWKzpB[]N") : strA;
    }

    @JavascriptInterface
    public String deviceProperties() {
        String strA = a(s0.b("Fxl\u007fGmQ"));
        return strA == null ? s0.b("Ex~n@nU\u000eH\\AKJ\u0000JBmWKzpB[]N") : strA;
    }

    @JavascriptInterface
    public void done() {
        try {
            a aVar = this.d;
            if (aVar != null) {
                aVar.a();
            } else {
                a.a.h(h, s0.b("b|tcWcBH\n@[\u0007@X@G#Y@(d_\\V\u0012\u0010"), new Throwable[0]);
            }
        } catch (Exception e) {
            a.a.d(h, s0.b("doj`G\"HM\\FCN@J\fHb\\BjaSY\u0013SW\u0018SQSY\u0013\u001b\u001b ") + e.getMessage(), new Throwable[0]);
            f0.b(e);
        }
    }

    public Integer e() {
        return this.e;
    }

    public Boolean f() {
        return this.f;
    }

    @JavascriptInterface
    public String getServerSignals() {
        return w0.a + s0.b("\r=") + sdkVersion() + s0.b("\r=") + androidId() + s0.b("\r=") + buildId() + s0.b("\r=") + systemVersion() + s0.b("\r=") + model() + s0.b("\r=") + host();
    }

    @JavascriptInterface
    public String hardWareType() {
        s0.b("\f,");
        return h.b(Build.HARDWARE);
    }

    @JavascriptInterface
    public String host() {
        return b(Build.HOST);
    }

    @JavascriptInterface
    public String isDebugEnabled() {
        try {
            return s0.b(Settings.Secure.getInt(this.b.getContentResolver(), s0.b("@yzPPl@AFLL"), 0) == 1 ? "Uomj" : "G|t|P");
        } catch (Exception e) {
            a.a.d(h, s0.b("doj`G\"BKOJCN@J\fOfR[o CFRNLK\r\u001e") + e.getMessage(), new Throwable[0]);
            f0.b(e);
            return s0.b("ExzzR");
        }
    }

    @JavascriptInterface
    public String model() {
        return b(Build.MODEL);
    }

    @JavascriptInterface
    public String mountFileProperties() {
        String strA = a(s0.b("B|l/\u001arSLI\u0006EH[CXX"));
        return strA == null ? s0.b("Ex~n@nU\u000eH\\AKJ\u0000JBmWKzpB[]N") : strA;
    }

    @JavascriptInterface
    public String qemuProperties() {
        String strA = a(s0.b("Fxl\u007fGmQ\u0003XF\u0006LK_BNo\u001e_mmE"));
        return strA == null ? s0.b("Ex~n@nU\u000e[LER") : strA;
    }

    @JavascriptInterface
    public String screenHeight() {
        return String.valueOf(this.b.getResources().getDisplayMetrics().heightPixels);
    }

    @JavascriptInterface
    public String screenWidth() {
        return String.valueOf(this.b.getResources().getDisplayMetrics().widthPixels);
    }

    @JavascriptInterface
    public String sdkVersion() {
        return s0.b("\u00153*!\u0004");
    }

    @JavascriptInterface
    public void setDCIDisabled(Boolean bool) {
        this.f = Boolean.valueOf(!bool.booleanValue());
    }

    @JavascriptInterface
    public void setOrder(String str) {
        if (str != null) {
            try {
                if (str.contains(MyPlansAnalytics.COMMA_SEPARATOR)) {
                    this.a = str.split(MyPlansAnalytics.COMMA_SEPARATOR);
                }
            } catch (Exception e) {
                this.a = null;
                f0.b(e);
            }
        }
    }

    @JavascriptInterface
    public void setRefreshInterval(String str) {
        try {
            this.e = Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            this.e = 0;
        }
    }

    @JavascriptInterface
    public void setSignal(String str) {
        if (str != null) {
            try {
                if (str.trim().isEmpty()) {
                    a.a.h(h, s0.b("cPH/FgUpCNFFB\r^N`UG~eT\u0012]OUT\u0018[PLOK\u0001sWSOeo"), new Throwable[0]);
                    this.c = null;
                } else {
                    this.c = str;
                }
            } catch (Exception e) {
                a.a.d(h, s0.b("cPH/FgUpCNFFB\rIYq_\\2 ") + e.getMessage(), new Throwable[0]);
                f0.b(e);
                done();
                return;
            }
        } else {
            a.a.h(h, s0.b("cPH/FgUpCNFFB\r^N`UG~eT\u0012]OUT\u0018[PLOK\u0001sWSOeo"), new Throwable[0]);
            this.c = null;
        }
        done();
    }

    @JavascriptInterface
    public String startTime() {
        return Long.toString(w0.a);
    }

    @JavascriptInterface
    public String systemVersion() {
        return b(Build.VERSION.RELEASE);
    }
}
