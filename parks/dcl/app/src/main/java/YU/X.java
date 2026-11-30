package YU;

import Gbt.POh.PgW.GlO;
import android.app.Application;
import android.os.Build;
import android.provider.Settings;
import android.webkit.JavascriptInterface;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class X {
    private static final String VYuAUs = X.class.toString();
    private final Application VBiPNs;
    private GlO hadvmG;

    /* JADX INFO: Incorrect field signature: LIYW; */
    private String[] epebEx = null;
    private String AxbGRc = null;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private Integer AWUvGS = 0;
    private Boolean eHnVlZ = Boolean.TRUE;

    public interface v {
        void finishLoading();
    }

    public X(Application application, v vVar) {
        this.VBiPNs = application;
        this.hadvmG = vVar;
    }

    private String qEMJvf(String str) {
        try {
            Process processExec = Runtime.getRuntime().exec(str);
            processExec.waitFor();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb.toString();
                }
                sb.append(line + "\n");
            }
        } catch (Exception e) {
            UB.logException(e);
            return null;
        }
    }

    @JavascriptInterface
    public String adbStatus() {
        try {
            return String.valueOf(Y.adbStatus(this.VBiPNs));
        } catch (Exception e) {
            UB.logException(e);
            return CircleProgressBar.zw("44");
        }
    }

    @JavascriptInterface
    public String androidId() {
        return Y.getAndroidId(this.VBiPNs);
    }

    @JavascriptInterface
    public String appIdentifier() {
        return this.VBiPNs.getPackageName();
    }

    @JavascriptInterface
    public String buildId() {
        return Build.ID;
    }

    @JavascriptInterface
    public String carrierName() {
        return CircleProgressBar.zw("44");
    }

    public void clearValues() {
        this.AxbGRc = null;
        this.epebEx = null;
    }

    @JavascriptInterface
    public String cpuABI() {
        String[] strArr = Build.SUPPORTED_ABIS;
        return strArr.length > 0 ? strArr[0] : CircleProgressBar.zw("]`ynXEXtcci");
    }

    @JavascriptInterface
    public String defaultBuildFingerPrintProperties() {
        String strQEMJvf = qEMJvf(CircleProgressBar.zw("~`k\u007f_F\\\u000bPN\u000e}sMNG\u0004_QYIXNK@X^["));
        return strQEMJvf == null ? CircleProgressBar.zw("}`ynXEX\u0006@TIsb\tDJD^]E^OUUF") : strQEMJvf;
    }

    @JavascriptInterface
    public String deviceProperties() {
        String strQEMJvf = qEMJvf(CircleProgressBar.zw("~`k\u007f_F\\"));
        return strQEMJvf == null ? CircleProgressBar.zw("}`ynXEX\u0006@TIsb\tDJD^]E^OUUF") : strQEMJvf;
    }

    @JavascriptInterface
    public void done() {
        this.hadvmG.finishLoading();
    }

    public Boolean getDCIEnabled() {
        return this.eHnVlZ;
    }

    public String getJsSignals() {
        return this.AxbGRc;
    }

    public String[] getOrder() {
        return this.epebEx;
    }

    public Integer getRefreshInterval() {
        return this.AWUvGS;
    }

    @JavascriptInterface
    public String getServerSignals() {
        return Q.ndjFZg + CircleProgressBar.zw("5%") + sdkVersion() + CircleProgressBar.zw("5%") + androidId() + CircleProgressBar.zw("5%") + buildId() + CircleProgressBar.zw("5%") + systemVersion() + CircleProgressBar.zw("5%") + model() + CircleProgressBar.zw("5%") + host();
    }

    @JavascriptInterface
    public String hardWareType() {
        CircleProgressBar.zw("44");
        return M.encode(Build.HARDWARE);
    }

    @JavascriptInterface
    public String host() {
        return Build.HOST;
    }

    @JavascriptInterface
    public String isDebugEnabled() {
        try {
            return CircleProgressBar.zw(Settings.Secure.getInt(this.VBiPNs.getContentResolver(), CircleProgressBar.zw("xa}PHGMINDD"), 0) == 1 ? "mwjj" : "\u007fds|H");
        } catch (Exception e) {
            UB.logException(e);
            return CircleProgressBar.zw("}`}zJ");
        }
    }

    @JavascriptInterface
    public String model() {
        return Build.MODEL;
    }

    @JavascriptInterface
    public String mountFileProperties() {
        String strQEMJvf = qEMJvf(CircleProgressBar.zw("zdk/\u0002Y^DA\u000eMpsJVP"));
        return strQEMJvf == null ? CircleProgressBar.zw("}`ynXEX\u0006@TIsb\tDJD^]E^OUUF") : strQEMJvf;
    }

    @JavascriptInterface
    public String qemuProperties() {
        String strQEMJvf = qEMJvf(CircleProgressBar.zw("~`k\u007f_F\\\u000bPN\u000etcVLFF\u0017IRCH"));
        return strQEMJvf == null ? CircleProgressBar.zw("}`ynXEX\u0006SDMj") : strQEMJvf;
    }

    @JavascriptInterface
    public String screenHeight() {
        return String.valueOf(this.VBiPNs.getResources().getDisplayMetrics().heightPixels);
    }

    @JavascriptInterface
    public String screenWidth() {
        return String.valueOf(this.VBiPNs.getResources().getDisplayMetrics().widthPixels);
    }

    @JavascriptInterface
    public String sdkVersion() {
        return CircleProgressBar.zw("-+/!\u0019");
    }

    @JavascriptInterface
    public void setDCIDisabled(Boolean bool) {
        this.eHnVlZ = Boolean.valueOf(!bool.booleanValue());
    }

    @JavascriptInterface
    public void setOrder(String str) {
        if (str != null) {
            try {
                if (str.contains(AnalyticsConstants.ANALYTICS_DELIMITER)) {
                    this.epebEx = str.split(AnalyticsConstants.ANALYTICS_DELIMITER);
                }
            } catch (Exception e) {
                this.epebEx = null;
                UB.logException(e);
            }
        }
    }

    @JavascriptInterface
    public void setRefreshInterval(String str) {
        try {
            this.AWUvGS = Integer.getInteger(str);
        } catch (Exception unused) {
            this.AWUvGS = 0;
        }
    }

    @JavascriptInterface
    public void setSignal(String str) {
        this.AxbGRc = str;
        done();
    }

    @JavascriptInterface
    public String startTime() {
        return Long.toString(Q.ndjFZg);
    }

    @JavascriptInterface
    public String systemVersion() {
        return Build.VERSION.RELEASE;
    }
}
