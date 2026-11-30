package YU;

import Izw.NbY.TEg;
import RfA.TZY;
import android.app.Application;
import android.os.SystemClock;
import android.util.Pair;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class FX implements Observer {
    static String FSPzsf = null;
    static TEg FplLXh = null;
    public static int JcS = 9545;
    public static int MEa = 7740;
    static String UuQjpi;
    static String XGIYIB;
    static String eJaTgY;
    static String euMAJS;
    static String exCsfV;
    static String nHHlqC;
    static String nXbWSn;
    static String wrcYJc;
    static String wxbzcD;
    private UJ VUpRbj;
    private boolean mAacP;
    private long ndjFZg;
    private TZY rNuLz;
    private AX vSKvCa;
    private boolean xZuvEY;
    private ArrayList nfmRTd = new ArrayList();
    private AtomicBoolean VxTUGl = new AtomicBoolean(false);
    private ArrayList XqNPFO = new ArrayList();

    class Fv implements Callable {
        Fv() {
        }

        @Override // java.util.concurrent.Callable
        public Z<Pair<String, String>, Long, Long> call() {
            return FX.this.UNKNwW();
        }
    }

    static {
        UNW(false);
    }

    public FX(Application application, AX ax) {
        O.i(FplLXh, nHHlqC, new Throwable[0]);
        this.ndjFZg = SystemClock.uptimeMillis();
        this.VUpRbj = new UJ(application, ax);
        this.vSKvCa = ax;
    }

    private void FNlPrX() {
        TZY tzy = this.rNuLz;
        if (tzy == null || tzy.isCancelled() || this.rNuLz.isDone()) {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
            this.rNuLz = executorServiceNewFixedThreadPool.submit(new Fv());
            executorServiceNewFixedThreadPool.shutdown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Infinite loop detected, blocks: 45, insns: 0 */
    /* JADX WARN: Code duplicated, block: B:56:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:58:0x02c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x02d2 A[EDGE_INSN: B:62:0x02d2->B:83:? BREAK  A[LOOP:6: B:54:0x02b5->B:86:0x02b5]] */
    /* JADX WARN: Code duplicated, block: B:84:0x02cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x02c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x02b5 A[SYNTHETIC] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public YU.Z<android.util.Pair<java.lang.String, java.lang.String>, java.lang.Long, java.lang.Long> UNKNwW() {
        /*
            Method dump skipped, instruction units count: 751
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: YU.FX.UNKNwW():YU.Z");
    }

    public static /* synthetic */ void UNW(boolean z) {
        if (z) {
            UNW(false);
        }
        UuQjpi = CircleProgressBar.zw("TjkfBG\fxfbAse\tvJG\\\u0002\u0017");
        nXbWSn = CircleProgressBar.zw("tv");
        FSPzsf = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&CGW^PVP\u000ePSO[^^\u000fSCQ]nZ");
        nHHlqC = CircleProgressBar.zw("Pkv{DH@BXHNx&IMWCVV\u0017C\\RZUTB");
        FplLXh = CircleProgressBar.zw("TjkfBGaJL@Gzt");
        wrcYJc = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&CGWhX[\\IOSN\\UuYS[@");
        XGIYIB = CircleProgressBar.zw("TjkfBG\fnTDNk&gMVDM\u0002\u0017");
        exCsfV = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&iMWCVVzOS]\\WC");
        wxbzcD = CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004OL^PWY\u000eY]OS\u000b\u0010");
        eJaTgY = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001b_^DFY[\u0014VlLfs");
        euMAJS = CircleProgressBar.zw("TjkfBG\fGKRTzhAP\u0003X\\_^]INZFX_A\u0016SUZvLl");
    }

    private void XrgxPq() {
        TZY tzy = this.rNuLz;
        if (tzy != null) {
            if (!tzy.isCancelled() && !this.rNuLz.isDone()) {
                this.rNuLz.cancel(true);
            }
            this.rNuLz = null;
        }
    }

    public String getBackgroundEvent() {
        try {
            StringBuilder sb = new StringBuilder();
            for (Pair pair : this.XqNPFO) {
                sb.append(pair.first);
                sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
                sb.append(pair.second);
                sb.append(Constants.SEMICOLON);
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (Exception e) {
            O.e(FplLXh, wrcYJc, e);
            UB.logException(e);
            return "";
        }
    }

    public Z<Pair<String, String>, Long, Long> getSensorData() {
        TZY tzy;
        Z<Pair<String, String>, Long, Long> zUNKNwW = null;
        try {
            TZY tzy2 = this.rNuLz;
            if (tzy2 != null) {
                try {
                    try {
                        zUNKNwW = (Z) tzy2.get();
                    } catch (InterruptedException e) {
                        O.w(FplLXh, wxbzcD + e.getMessage(), new Throwable[0]);
                    }
                } catch (ExecutionException e2) {
                    O.w(FplLXh, wxbzcD + e2.getMessage(), new Throwable[0]);
                }
            }
            if (zUNKNwW != null) {
                return zUNKNwW;
            }
            stop();
            zUNKNwW = UNKNwW();
            if (zUNKNwW != null || (tzy = this.rNuLz) == null) {
                return zUNKNwW;
            }
            try {
                return (Z) tzy.get();
            } catch (InterruptedException e3) {
                O.w(FplLXh, wxbzcD + e3.getMessage(), new Throwable[0]);
                return zUNKNwW;
            } catch (ExecutionException e4) {
                O.w(FplLXh, wxbzcD + e4.getMessage(), new Throwable[0]);
                return zUNKNwW;
            }
        } catch (Exception e5) {
            O.e(FplLXh, exCsfV, e5);
            UB.logException(e5);
            return zUNKNwW;
        }
    }

    public long getTotalEventsCount() {
        return this.nfmRTd.size();
    }

    public boolean isDataAvailable() {
        return this.xZuvEY;
    }

    public boolean isDataUnreliable() {
        return this.VUpRbj.isDataUnreliable();
    }

    public void reset() {
        this.ndjFZg = SystemClock.uptimeMillis();
        this.nfmRTd.clear();
        XrgxPq();
        this.XqNPFO.clear();
    }

    public void start() {
        if (this.nfmRTd.size() < 128 && !this.VxTUGl.get()) {
            if (!this.VUpRbj.register()) {
                O.e(FplLXh, euMAJS, new Throwable[0]);
            } else {
                this.xZuvEY = true;
                this.VUpRbj.addObserver(this);
            }
        }
    }

    public void stop() {
        this.VUpRbj.unregister();
        this.VUpRbj.deleteObservers();
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (this.nfmRTd.size() >= 128) {
                stop();
                FNlPrX();
                return;
            }
            if (this.nfmRTd.size() >= 16 && !this.mAacP) {
                this.mAacP = true;
                this.vSKvCa.onInitSuccess();
            }
            this.nfmRTd.add((FA) obj);
        } catch (Exception e) {
            O.w(FplLXh, eJaTgY, e);
            UB.logException(e);
        }
    }
}
