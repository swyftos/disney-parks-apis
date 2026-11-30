package YU;

import Mlz.IIT.NiC;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Window;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class Ui implements Observer {
    private static final NiC ArBksJ = Locale.US;
    private long FZSPGa;
    private int FtMrm;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private int Uegdaw;
    private Future rNuLz;

    /* JADX INFO: Incorrect field signature: Lint; */
    private DecimalFormat xYvJML;
    private long ABTkwk = 0;

    /* JADX INFO: Incorrect field signature: LLwa/KAz/LsQ; */
    private long FjApvY = 0;
    private String Usatez = "";
    private ArrayList nfmRTd = new ArrayList();
    private AtomicBoolean VxTUGl = new AtomicBoolean(false);

    class Uh implements Callable {
        Uh() {
        }

        @Override // java.util.concurrent.Callable
        public Pair<String, Long> call() {
            return Ui.this.UNKNwW();
        }
    }

    public Ui() {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(ArBksJ);
        this.xYvJML = decimalFormat;
        decimalFormat.applyPattern(Constants.NUMERAL);
    }

    private void FNlPrX() {
        Future future = this.rNuLz;
        if (future == null || future.isCancelled() || this.rNuLz.isDone()) {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
            this.rNuLz = executorServiceNewFixedThreadPool.submit(new Uh());
            executorServiceNewFixedThreadPool.shutdown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Pair<String, Long> UNKNwW() {
        if (this.nfmRTd.isEmpty()) {
            return new Pair<>("", 0L);
        }
        try {
            if (!this.VxTUGl.compareAndSet(false, true)) {
                return null;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            for (Av av : this.nfmRTd) {
                this.Usatez += (av.getEventType() + AnalyticsConstants.ANALYTICS_DELIMITER + av.getDifferenceTime() + AnalyticsConstants.ANALYTICS_DELIMITER + this.xYvJML.format(av.getEventX()) + AnalyticsConstants.ANALYTICS_DELIMITER + this.xYvJML.format(av.getEventY()) + AnalyticsConstants.ANALYTICS_DELIMITER + av.getPointerCount() + CircleProgressBar.zw("543") + av.getToolType() + CircleProgressBar.zw("5(.4"));
                this.FZSPGa += av.getDifferenceTime() + ((long) av.getEventType()) + M.toNumber(this.xYvJML.format(av.getEventX())) + M.toNumber(this.xYvJML.format(av.getEventY()));
                jUptimeMillis = jUptimeMillis;
            }
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            O.i(CircleProgressBar.zw("MjjlEdMECFEm"), CircleProgressBar.zw("MjjlE\ti]GOT?EKWM^\u0003\u0018") + this.nfmRTd.size() + CircleProgressBar.zw("9-r`[L\u0016\u000b") + this.Uegdaw + CircleProgressBar.zw("5%j\u007fIF[E\u0018\u0001") + this.FtMrm + ")", new Throwable[0]);
            String strZw = CircleProgressBar.zw("MjjlEdMECFEm");
            StringBuilder sb = new StringBuilder();
            sb.append(CircleProgressBar.zw("MjjlE\t\u007foa@L|+pKNO\u0003\u0018"));
            sb.append(jUptimeMillis2 - jUptimeMillis);
            sb.append(CircleProgressBar.zw("tv"));
            O.i(strZw, sb.toString(), new Throwable[0]);
            return new Pair<>(this.Usatez, Long.valueOf(this.FZSPGa));
        } catch (Exception e) {
            O.w(CircleProgressBar.zw("MjjlEdMECFEm"), CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&CGW^PVP\u000eISNQY\u0010J@PZGi"), e);
            UB.logException(e);
            return new Pair<>("", 0L);
        } finally {
            this.VxTUGl.set(false);
        }
    }

    private void XrgxPq() {
        Future future = this.rNuLz;
        if (future != null) {
            if (!future.isCancelled() && !this.rNuLz.isDone()) {
                this.rNuLz.cancel(true);
            }
            this.rNuLz = null;
        }
    }

    public Pair<String, Long> getSensorData() {
        Pair<String, Long> pair;
        Future future;
        Future future2 = this.rNuLz;
        if (future2 != null) {
            try {
                pair = (Pair) future2.get();
            } catch (InterruptedException e) {
                O.w(CircleProgressBar.zw("MjjlEdMECFEm"), CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004VL_ZP\u0017J\\HZ\b\u0011") + e.getMessage(), new Throwable[0]);
                pair = null;
            } catch (ExecutionException e2) {
                O.w(CircleProgressBar.zw("MjjlEdMECFEm"), CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004VL_ZP\u0017J\\HZ\b\u0011") + e2.getMessage(), new Throwable[0]);
                pair = null;
            }
        } else {
            pair = null;
        }
        if (pair != null) {
            return pair;
        }
        Pair<String, Long> pairUNKNwW = UNKNwW();
        if (pairUNKNwW != null || (future = this.rNuLz) == null) {
            return pairUNKNwW;
        }
        try {
            return (Pair) future.get();
        } catch (InterruptedException e3) {
            O.w(CircleProgressBar.zw("MjjlEdMECFEm"), CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004VL_ZP\u0017J\\HZ\b\u0011") + e3.getMessage(), new Throwable[0]);
            return pairUNKNwW;
        } catch (ExecutionException e4) {
            O.w(CircleProgressBar.zw("MjjlEdMECFEm"), CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004VL_ZP\u0017J\\HZ\b\u0011") + e4.getMessage(), new Throwable[0]);
            return pairUNKNwW;
        }
    }

    public long getTotalTouchEventsCount() {
        return this.FjApvY;
    }

    public void listen(Window window) {
        O.i(CircleProgressBar.zw("MjjlEdMECFEm"), CircleProgressBar.zw("Ull{HGEEE\u0001Oq&SKMNVO"), new Throwable[0]);
        this.ABTkwk = SystemClock.uptimeMillis();
        R r = new R(window.getCallback());
        window.setCallback(r);
        r.addObserver(this);
    }

    public void reset() {
        this.Uegdaw = 0;
        this.FtMrm = 0;
        this.FjApvY = 0L;
        this.Usatez = "";
        this.FZSPGa = 0L;
        this.ABTkwk = SystemClock.uptimeMillis();
        this.nfmRTd.clear();
        XrgxPq();
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (obj != null) {
            try {
                if (this.VxTUGl.get()) {
                    return;
                }
                this.FjApvY++;
                UX ux = (UX) obj;
                int pointerCount = ux.getEvent().getPointerCount();
                if (ux.getType() != 1 || this.Uegdaw >= 50) {
                    if (ux.getType() == 1 || this.FtMrm >= 50) {
                        return;
                    }
                }
                if (ux.getType() == 1) {
                    for (int i = 0; i < pointerCount; i++) {
                        if (this.Uegdaw < 50) {
                            this.nfmRTd.add(new Av(ux.getEventType(), ux.getEvent().getEventTime() - this.ABTkwk, ux.getType(), pointerCount, ux.getEvent().getY(i), ux.getEvent().getX(i), ux.getEvent().getToolType(i)));
                            this.Uegdaw++;
                        }
                    }
                }
                if (ux.getType() != 1) {
                    this.nfmRTd.add(new Av(ux.getEventType(), ux.getEvent().getEventTime() - this.ABTkwk, ux.getType(), pointerCount, ux.getEvent().getY(), ux.getEvent().getX(), ux.getEvent().getToolType(ux.getEvent().getActionIndex())));
                    this.FtMrm++;
                }
                if (this.Uegdaw >= 50 && this.FtMrm >= 50) {
                    FNlPrX();
                }
                this.ABTkwk = ux.getEvent().getEventTime();
            } catch (Exception e) {
                O.w(CircleProgressBar.zw("MjjlEdMECFEm"), CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001bF^EL^\u0015QE\u007fG|"), e);
                UB.logException(e);
            }
        }
    }
}
