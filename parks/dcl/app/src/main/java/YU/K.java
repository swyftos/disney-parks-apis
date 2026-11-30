package YU;

import android.app.Application;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.util.Pair;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public class K implements Observer {
    static String AlArND = null;
    static String XYigvw = null;
    static String eFrOge = null;
    static String ixdXkX = null;
    static String nMEjgx = null;
    static String nXbWSn = null;
    static String nYjgLY = null;
    public static int pqC = 6022;
    static String qxHLig;
    static String vQgBMe;
    static String wrcYJc;
    static String xTGhlz;
    static String xTXFqv;
    private boolean ABUaWC;
    private FJ VUpRbj;
    private long ndjFZg;
    private Future rNuLz;
    private AX vSKvCa;
    private boolean xZuvEY;
    private ArrayList nfmRTd = new ArrayList();
    private ArrayList XqNPFO = new ArrayList();
    private AtomicBoolean VxTUGl = new AtomicBoolean(false);

    class T implements Callable {
        final /* synthetic */ TYi qwaaue;

        T(K k) {
            this.qwaaue = k;
        }

        @Override // java.util.concurrent.Callable
        public Z<Pair<String, String>, Long, Long> call() {
            return this.qwaaue.UNKNwW();
        }
    }

    static {
        Zn(false);
    }

    public K(Application application, AX ax) {
        O.i(nMEjgx, qxHLig, new Throwable[0]);
        this.ndjFZg = SystemClock.uptimeMillis();
        this.VUpRbj = new FJ(application, ax);
        this.vSKvCa = ax;
    }

    private void FNlPrX() {
        Future future = this.rNuLz;
        if (future == null || future.isCancelled() || this.rNuLz.isDone()) {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
            this.rNuLz = executorServiceNewFixedThreadPool.submit(new T(this));
            executorServiceNewFixedThreadPool.shutdown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Infinite loop detected, blocks: 7, insns: 0 */
    public Z<Pair<String, String>, Long, Long> UNKNwW() {
        int i;
        float f;
        if (this.nfmRTd.size() <= 1) {
            return new Z<>(new Pair("", ""), 0L, 0L);
        }
        if (!this.VxTUGl.compareAndSet(false, true)) {
            return null;
        }
        try {
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                int iPrevPowerOfTwo = (int) Aq.prevPowerOfTwo(this.nfmRTd.size());
                float[] fArr = new float[iPrevPowerOfTwo];
                float[] fArr2 = new float[iPrevPowerOfTwo];
                float[] fArr3 = new float[iPrevPowerOfTwo];
                float[] fArr4 = new float[iPrevPowerOfTwo];
                int i2 = 0;
                try {
                    long time = this.ndjFZg;
                    i = 1;
                    try {
                        Iterator it = this.nfmRTd.iterator();
                        int i3 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                f = 0.0f;
                                break;
                            }
                            UT ut = (UT) it.next();
                            f = 0.0f;
                            float[] fArr5 = new float[9];
                            long j = time;
                            if (SensorManager.getRotationMatrix(fArr5, new float[9], ut.getgData(), ut.getmData())) {
                                float[] fArr6 = new float[3];
                                SensorManager.getOrientation(fArr5, fArr6);
                                float degrees = (float) Math.toDegrees(fArr6[i2]);
                                float degrees2 = (float) Math.toDegrees(fArr6[1]);
                                float degrees3 = (float) Math.toDegrees(fArr6[2]);
                                float f2 = degrees * (-1.0f);
                                if (f2 < 0.0f) {
                                    f2 += 360.0f;
                                }
                                fArr[i3] = f2;
                                fArr2[i3] = degrees2 * (-1.0f);
                                fArr3[i3] = degrees3;
                                long jMax = Math.max(0L, ut.getTime() - j);
                                if (ut.isBackground_event() && i3 != 0) {
                                    long jMax2 = Math.max(0L, ut.getTime_diff());
                                    this.XqNPFO.add(new Pair(Integer.valueOf(i3), Long.valueOf(ut.getTime() - j)));
                                    jMax = jMax2;
                                }
                                fArr4[i3] = jMax;
                                SystemClock.uptimeMillis();
                                ut.getTime();
                            } else {
                                fArr[i3] = 0.0f;
                                fArr2[i3] = 0.0f;
                                fArr3[i3] = 0.0f;
                                O.w(nMEjgx, ixdXkX, new Throwable[i2]);
                            }
                            time = ut.getTime();
                            int i4 = i3 + 1;
                            if (i4 >= iPrevPowerOfTwo) {
                                break;
                            }
                            i3 = i4;
                            i2 = 0;
                        }
                        Pair<String, Long> pairEncode = Fs.encode(fArr);
                        Pair<String, Long> pairEncode2 = Fs.encode(fArr2);
                        Pair<String, Long> pairEncode3 = Fs.encode(fArr3);
                        Pair pair = new Pair(((String) pairEncode.first) + ":" + ((String) pairEncode2.first) + ":" + ((String) pairEncode3.first), (String) Fs.encode(fArr4, f).first);
                        long jLongValue = ((Long) pairEncode.second).longValue() + ((Long) pairEncode2.second).longValue() + ((Long) pairEncode3.second).longValue();
                        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                        O.i(nMEjgx, nYjgLY + iPrevPowerOfTwo + "/" + this.nfmRTd.size(), new Throwable[0]);
                        O.i(nMEjgx, eFrOge + jUptimeMillis2 + nXbWSn, new Throwable[0]);
                        Z<Pair<String, String>, Long, Long> z = new Z<>(pair, Long.valueOf(jLongValue), Long.valueOf((long) iPrevPowerOfTwo));
                        this.VxTUGl.set(false);
                        return z;
                    } catch (Exception e) {
                        e = e;
                        String str = nMEjgx;
                        String str2 = vQgBMe;
                        Throwable[] thArr = new Throwable[i];
                        thArr[0] = e;
                        O.w(str, str2, thArr);
                        UB.logException(e);
                        this.VxTUGl.set(false);
                        if ((pqC ^ 6022) == 0) {
                            return new Z<>(new Pair("", ""), 0L, 0L);
                        }
                        while (true) {
                            int i5 = pqC;
                            if (i5 + Constants.DEFAULT_CARD_HEIGHT == 53) {
                                pqC = ((i5 * 41) ^ 5384) >> 27;
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    i = 1;
                }
            } catch (Throwable th) {
                this.VxTUGl.set(false);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            i = 1;
        }
    }

    private void XrgxPq() {
        int i;
        int i2;
        Future future = this.rNuLz;
        if (future != null) {
            if (!future.isCancelled()) {
                boolean zIsDone = this.rNuLz.isDone();
                if ((pqC ^ 6022) != 0) {
                    while (true) {
                        i = pqC;
                        int i3 = i + 39;
                        if (i3 == 21) {
                            break;
                        }
                        if (i3 == 191) {
                            i2 = ((i >> 2) % 106) * 75;
                        } else if (i3 == 338) {
                            i2 = ((i >> 99) ^ 2850) + i;
                        } else if (i3 == 345) {
                            pqC = ((i % 73) % 3) >> WebSocketProtocol.PAYLOAD_SHORT;
                            break;
                        }
                        pqC = i2;
                    }
                    while (true) {
                        pqC = (pqC % 56) + i;
                    }
                } else if (!zIsDone) {
                    this.rNuLz.cancel(true);
                }
            }
            this.rNuLz = null;
        }
    }

    public static /* synthetic */ void Zn(boolean z) {
        if (z) {
            Zn(false);
        }
        xTXFqv = CircleProgressBar.zw("VwvjC]M_KNN?jMQWOW]E\u000eOY\\[BD]WA]\\t\tnfTEio");
        eFrOge = CircleProgressBar.zw("VwvjC]M_KNN?U`aBFZ\u0015cGPY\u0001\u0012");
        qxHLig = CircleProgressBar.zw("Pkv{DH@BXHNx&KPJOWLVZTSU\u0012\\QAWRQA");
        xTGhlz = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&kPJOWLVZTSU\u007fP^NQPF");
        nYjgLY = CircleProgressBar.zw("VwvjC]M_KNN?CRGM^\u0019{X[SH\u0001\u0012");
        AlArND = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001b]CYJXAUGsFf'X_iev");
        nMEjgx = CircleProgressBar.zw("VwvjC]M_KNNRgJCDOK");
        XYigvw = CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004MQC\\VCOIUT\\\u0011TNBT\u000e\u0013");
        wrcYJc = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&CGWhX[\\IOSN\\UuYS[@");
        nXbWSn = CircleProgressBar.zw("tv");
        ixdXkX = CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004PL^XL^AS\u001cVSEBFN");
        vQgBMe = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&CGW^PVP\u000eRNRW_DNB\\[]:L~bS]\u007f");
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
            O.e(nMEjgx, wrcYJc, e);
            UB.logException(e);
            return "";
        }
    }

    public Z<Pair<String, String>, Long, Long> getSensorData() {
        Future future;
        Z<Pair<String, String>, Long, Long> zUNKNwW = null;
        try {
            Future future2 = this.rNuLz;
            if (future2 != null) {
                try {
                    try {
                        zUNKNwW = (Z) future2.get();
                    } catch (InterruptedException e) {
                        O.w(nMEjgx, XYigvw + e.getMessage(), new Throwable[0]);
                    }
                } catch (ExecutionException e2) {
                    O.w(nMEjgx, XYigvw + e2.getMessage(), new Throwable[0]);
                }
            }
            if (zUNKNwW != null) {
                return zUNKNwW;
            }
            stop();
            zUNKNwW = UNKNwW();
            if (zUNKNwW != null || (future = this.rNuLz) == null) {
                return zUNKNwW;
            }
            try {
                return (Z) future.get();
            } catch (InterruptedException e3) {
                O.w(nMEjgx, XYigvw + e3.getMessage(), new Throwable[0]);
                return zUNKNwW;
            } catch (ExecutionException e4) {
                O.w(nMEjgx, XYigvw + e4.getMessage(), new Throwable[0]);
                return zUNKNwW;
            }
        } catch (Exception e5) {
            O.e(nMEjgx, xTGhlz, e5);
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
                O.e(nMEjgx, xTXFqv, new Throwable[0]);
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
            if (this.nfmRTd.size() >= 16 && !this.ABUaWC) {
                this.ABUaWC = true;
                this.vSKvCa.onInitSuccess();
            }
            this.nfmRTd.add((UT) obj);
        } catch (Exception e) {
            O.w(nMEjgx, AlArND, e);
            UB.logException(e);
        }
    }
}
