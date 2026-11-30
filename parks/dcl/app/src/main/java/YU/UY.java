package YU;

import OMW.Khq.KRV.ORA;
import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import android.widget.EditText;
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
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class UY {
    static String FGjDWS = null;
    static String FTMOpV = null;
    static String FWPbPC = null;

    /* JADX INFO: Incorrect field signature: Lshort; */
    static String UekqZV = null;
    static String XdYzzH = null;
    public static int npU = 9673;
    static String wXiBSO;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    static String xZcNzt;
    private final Context endhjJ;

    /* JADX INFO: Incorrect field signature: LOMh; */
    private int ifUimd;
    private long ijKdGk;
    private Future rNuLz;
    private ArrayList nfmRTd = new ArrayList();
    private AtomicBoolean VxTUGl = new AtomicBoolean(false);
    private final UU FtHigr = new UU();

    class AG implements Callable {
        AG() {
        }

        @Override // java.util.concurrent.Callable
        public Pair<String, Long> call() {
            return UY.this.UNKNwW();
        }
    }

    private class UU implements Observer {
        static String UekqZV;

        /* JADX INFO: Incorrect field signature: Lshort; */
        static String wIuZhY;

        /* JADX INFO: Incorrect field signature: Lshort; */
        private long ABTkwk;

        /* JADX INFO: Incorrect field signature: LLle/QXf/GPl; */
        private int HJkDO;
        final /* synthetic */ ORA qwaaue;

        static {
            APl(false);
        }

        private UU(UY uy) {
            this.qwaaue = uy;
            this.HJkDO = -1;
        }

        public static /* synthetic */ void APl(boolean z) {
            if (z) {
                APl(false);
            }
            UekqZV = CircleProgressBar.zw("M`g{nAMEEDm~hEEFX");
            wIuZhY = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001bFTH[\u0016V\\RtNm'X_iev");
        }

        public void reset() {
            this.ABTkwk = SystemClock.uptimeMillis();
        }

        @Override // java.util.Observer
        public void update(Observable observable, Object obj) {
            try {
                UY.access$108(this.qwaaue);
                if (obj == null || ((UY) this.qwaaue).nfmRTd.size() >= 50 || ((UY) this.qwaaue).VxTUGl.get() || !(obj instanceof AU)) {
                    return;
                }
                AU au = (AU) obj;
                AU au2 = new AU(au.getTimestamp().longValue() - this.ABTkwk, au.getEventType(), au.getId(), au.getKeyType());
                if (this.HJkDO != au.getId()) {
                    ((UY) this.qwaaue).ifUimd = 0;
                    this.HJkDO = au.getId();
                }
                if (((UY) this.qwaaue).ifUimd < 9) {
                    UY.access$408(this.qwaaue);
                    ((UY) this.qwaaue).nfmRTd.add(au2);
                }
                this.ABTkwk = au.getTimestamp().longValue();
                if (((UY) this.qwaaue).nfmRTd.size() >= 50) {
                    this.qwaaue.FNlPrX();
                }
            } catch (Exception e) {
                O.w(UekqZV, wIuZhY, e);
                UB.logException(e);
            }
        }
    }

    static {
        LE(false);
    }

    public UY(Context context) {
        this.endhjJ = context;
        reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void FNlPrX() {
        Future future = this.rNuLz;
        if (future == null || future.isCancelled() || this.rNuLz.isDone()) {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
            this.rNuLz = executorServiceNewFixedThreadPool.submit(new AG());
            executorServiceNewFixedThreadPool.shutdown();
        }
    }

    public static /* synthetic */ void LE(boolean z) {
        if (z) {
            LE(false);
        }
        wXiBSO = CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004vFRM\u0018SOI]\u0001\u0012");
        XdYzzH = CircleProgressBar.zw("Ull{HGEEE\u0001Oq&AFJ^\u0019LRVI\u0006\u001b");
        xZcNzt = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001bFTH[\u0016PBVt]");
        FGjDWS = CircleProgressBar.zw("5%TjT\t\u007f_PHNx&");
        UekqZV = CircleProgressBar.zw("M`g{nAMEEDm~hEEFX");
        FWPbPC = CircleProgressBar.zw("5%kf@L\u0004FQ\b\u001a?");
        FTMOpV = CircleProgressBar.zw("t@ijC]\fhMTNk<\u0004");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Pair<String, Long> UNKNwW() {
        long jLongValue = 0;
        String str = "";
        if (this.nfmRTd.size() == 0) {
            return new Pair<>("", 0L);
        }
        if (!this.VxTUGl.compareAndSet(false, true)) {
            return null;
        }
        for (AU au : this.nfmRTd) {
            String str2 = au.getEventType() + AnalyticsConstants.ANALYTICS_DELIMITER + au.getTimestamp() + AnalyticsConstants.ANALYTICS_DELIMITER + au.getId();
            if (au.getKeyType() != -1) {
                str2 = str2 + AnalyticsConstants.ANALYTICS_DELIMITER + au.getKeyType();
            }
            String str3 = str2 + Constants.SEMICOLON;
            str = str + str3;
            jLongValue += au.getTimestamp().longValue() + M.toNumber(au.getEventType()) + ((long) au.getId());
            Long lValueOf = Long.valueOf((SystemClock.uptimeMillis() - Q.UYUkKB) - au.getTimestamp().longValue());
            O.d(UekqZV, FTMOpV + this.nfmRTd.size() + FGjDWS + str3 + FWPbPC + lValueOf, new Throwable[0]);
            if (npU <= 9672) {
                while (true) {
                    int i = npU;
                    int i2 = i + 65;
                    if (i2 != 17) {
                        if (i2 != 82) {
                            if (i2 == 234) {
                                npU = ((i + i) >> 38) % 115;
                                break;
                            }
                        } else {
                            while (true) {
                                npU = npU + i + i;
                            }
                        }
                    } else {
                        npU = ((i ^ 1783) + i) * 31;
                    }
                }
            }
        }
        this.VxTUGl.set(false);
        return new Pair<>(str, Long.valueOf(jLongValue));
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

    static /* synthetic */ long access$108(UY uy) {
        long j = uy.ijKdGk;
        uy.ijKdGk = 1 + j;
        return j;
    }

    static /* synthetic */ int access$408(UY uy) {
        int i = uy.ifUimd;
        uy.ifUimd = i + 1;
        return i;
    }

    public Pair<String, Long> getSensorData() {
        Future future;
        Pair<String, Long> pairUNKNwW = null;
        try {
            Future future2 = this.rNuLz;
            if (future2 != null) {
                try {
                    try {
                        pairUNKNwW = (Pair) future2.get();
                    } catch (InterruptedException e) {
                        O.w(UekqZV, wXiBSO + e.getMessage(), new Throwable[0]);
                    }
                } catch (ExecutionException e2) {
                    O.w(UekqZV, wXiBSO + e2.getMessage(), new Throwable[0]);
                }
            }
            if (pairUNKNwW != null) {
                return pairUNKNwW;
            }
            pairUNKNwW = UNKNwW();
            if (pairUNKNwW != null || (future = this.rNuLz) == null) {
                return pairUNKNwW;
            }
            try {
                return (Pair) future.get();
            } catch (InterruptedException e3) {
                O.w(UekqZV, wXiBSO + e3.getMessage(), new Throwable[0]);
                return pairUNKNwW;
            } catch (ExecutionException e4) {
                O.w(UekqZV, wXiBSO + e4.getMessage(), new Throwable[0]);
                return pairUNKNwW;
            }
        } catch (Exception e5) {
            O.w(UekqZV, xZcNzt, e5);
            UB.logException(e5);
            return pairUNKNwW;
        }
    }

    public long getTotalEventsCount() {
        return this.ijKdGk;
    }

    public void listen(EditText editText) {
        O.i(UekqZV, XdYzzH + editText.getId(), new Throwable[0]);
        int iIntToChecksum = M.intToChecksum(editText.getId());
        Fh fh = ((editText.getInputType() & 129) == 129 || (editText.getInputType() & 18) == 18 || (editText.getInputType() & 145) == 145 || (editText.getInputType() & 225) == 225) ? new Fh(this.endhjJ, iIntToChecksum, true) : new Fh(this.endhjJ, iIntToChecksum, false);
        editText.addTextChangedListener(fh);
        fh.addObserver(this.FtHigr);
    }

    public void reset() {
        this.FtHigr.reset();
        this.ifUimd = 0;
        this.ijKdGk = 0L;
        this.nfmRTd.clear();
        XrgxPq();
    }

    public void setFocusListenerObserver(P p) {
        p.addObserver(this.FtHigr);
    }
}
