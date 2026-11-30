package YU;

import android.app.Application;
import android.os.SystemClock;
import android.util.Pair;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Fq {
    static String haKNBq;
    static String nRXaGA;
    static String qSeUwH;
    static String qYsxkj;
    static String wKKKtf;
    private boolean FZiMdN;
    private final Y VUpRbj;
    private final String VYuAUs = nRXaGA;
    private String VfKGjc;
    private String ehVhUW;
    private String ekFnz;
    private boolean hYSuRj;
    private String nWMJaA;
    private String qVtYUQ;

    /* JADX INFO: Incorrect field signature: Lshort; */
    private String qpUxOp;
    private String wSdXFd;
    private String xWqtxJ;

    class Fc implements Runnable {
        static Ruc ARMmXc;
        static String nRXaGA;
        static String nXbWSn;
        static String xissSI;
        final /* synthetic */ Application nOmfPb;

        static {
            AdW(false);
        }

        Fc(Application application) {
            this.nOmfPb = application;
        }

        public static /* synthetic */ void AdW(boolean z) {
            if (z) {
                AdW(false);
            }
            ARMmXc = CircleProgressBar.zw("]`ifNLeEDN\r?uPCQ^\\\\");
            nXbWSn = CircleProgressBar.zw("tv");
            nRXaGA = CircleProgressBar.zw("Z\\Y\\TZXNOhNyiiCMK^]E");
            xissSI = CircleProgressBar.zw("]`ifNLeEDN\rKoIG\u0019\n");
        }

        @Override // java.lang.Runnable
        public void run() {
            O.i(nRXaGA, ARMmXc, new Throwable[0]);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                Fq fq = Fq.this;
                fq.xWqtxJ = fq.VUpRbj.getInfo(this.nOmfPb);
                Fq fq2 = Fq.this;
                fq2.VfKGjc = fq2.VUpRbj.getSimOperator(this.nOmfPb);
                Fq fq3 = Fq.this;
                fq3.ekFnz = fq3.VUpRbj.getSig(this.nOmfPb);
                Fq fq4 = Fq.this;
                fq4.qpUxOp = fq4.VUpRbj.getAppVersion(this.nOmfPb);
                Fq fq5 = Fq.this;
                fq5.ehVhUW = fq5.VUpRbj.getPlatformType();
                Fq.this.nWMJaA = UZ.getCurrentTimestamp();
                Fq.this.qVtYUQ = UZ.installationTimestampDate(this.nOmfPb);
                Fq fq6 = Fq.this;
                fq6.wSdXFd = fq6.nqwSRj();
                Q.FbGfvi = SystemClock.uptimeMillis() - jUptimeMillis;
                Fq fq7 = Fq.this;
                fq7.hYSuRj = fq7.VUpRbj.isBiometricEnabledAndEnrolled(this.nOmfPb);
                Fq fq8 = Fq.this;
                fq8.FZiMdN = fq8.VUpRbj.isFingerprintAvailableAndEnrolled(this.nOmfPb);
                O.i(nRXaGA, xissSI + Q.FbGfvi + nXbWSn, new Throwable[0]);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    static {
        FCP(false);
    }

    public Fq() {
        String str = wKKKtf;
        this.xWqtxJ = str;
        this.VfKGjc = str;
        this.ekFnz = str;
        this.qpUxOp = str;
        this.ehVhUW = str;
        this.qVtYUQ = str;
        this.nWMJaA = str;
        this.wSdXFd = qSeUwH;
        this.VUpRbj = new Y();
    }

    public static /* synthetic */ void FCP(boolean z) {
        if (z) {
            FCP(false);
        }
        nRXaGA = CircleProgressBar.zw("Z\\Y\\TZXNOhNyiiCMK^]E");
        haKNBq = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&CGWd\\OsKKUXWx^IY");
        qSeUwH = CircleProgressBar.zw("}`ynXEX\u0006KOFp");
        wKKKtf = CircleProgressBar.zw("44");
        qYsxkj = CircleProgressBar.zw("473<\u0001\u0004\u0019\u001b\u000e\f\u0013/7");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String nqwSRj() {
        try {
            ArrayList<Pair> arrayList = new ArrayList();
            arrayList.add(new Pair(qYsxkj, this.VUpRbj.getCPUArchitecture()));
            StringBuilder sb = new StringBuilder();
            for (Pair pair : arrayList) {
                sb.append(pair.first);
                sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
                sb.append(pair.second);
            }
            return sb.toString();
        } catch (Exception e) {
            O.e(nRXaGA, haKNBq, e);
            UB.logException(e);
            return qSeUwH;
        }
    }

    public void captureData(Application application) {
        new Thread(new Fc(application)).start();
    }

    public String getDeviceInfo() {
        return this.VfKGjc + AnalyticsConstants.ANALYTICS_DELIMITER + this.ekFnz + AnalyticsConstants.ANALYTICS_DELIMITER + this.qpUxOp + AnalyticsConstants.ANALYTICS_DELIMITER + this.ehVhUW + AnalyticsConstants.ANALYTICS_DELIMITER + this.qVtYUQ + AnalyticsConstants.ANALYTICS_DELIMITER + this.nWMJaA;
    }

    public String getNewDeviceInfo() {
        return this.wSdXFd;
    }

    public String getSensorData() {
        return this.xWqtxJ;
    }

    public boolean isBiometricEnabled() {
        return this.hYSuRj;
    }

    public boolean isFingerprintAvailableAndEnrolled() {
        return this.FZiMdN;
    }

    public void setAll(Application application) {
        try {
            captureData(application);
        } catch (Exception unused) {
        }
    }
}
