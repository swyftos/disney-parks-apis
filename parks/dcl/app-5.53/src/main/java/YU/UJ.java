package YU;

import EAx.NLU.FZA.HLY;
import android.app.Application;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.cyberfend.cyfsecurity.SDKInitFailure;
import java.util.Observable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class UJ extends Observable implements SensorEventListener {
    static String VzBiie;
    static String eCAmYn;
    static String eJaTgY;
    static String qBugJl;
    static String vOTwu;
    static String veXxYJ;
    static HgV vkCIZs;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    static String wlrQZS;
    static String wxgiti;
    static String xngHxq;
    private Sensor UFpsLE;
    private SensorManager eBdrtX;
    private Sensor nTxFQZ;
    private final HLY vSKvCa;
    private HandlerThread xUXHUN;
    private long ABTkwk = 0;

    /* JADX INFO: Incorrect field signature: LQEf/OlA; */
    private boolean UkUNpL = false;
    private boolean nqduaq = false;
    private boolean qUvpha = false;
    private boolean ehndrf = false;

    /* JADX INFO: Incorrect field signature: LMZi; */
    private boolean zsSAD = false;
    private float XGXfvs = -1.0f;
    private float UvXxmA = -1.0f;
    private float ngYKSI = -1.0f;
    private float xKRQwO = -1.0f;
    private float itseBs = -1.0f;
    private float FGLYYm = -1.0f;
    private float Ffhgsn = -1.0f;
    private float ANnYLi = -1.0f;
    private float hDJBiu = -1.0f;
    private float ndjFZg = 0.0f;
    private final float[] qBfPbu = {0.0f, 0.0f, 0.0f};
    private int nilPcj = 0;
    private boolean qlzRmK = true;

    static {
        AMp(false);
    }

    public UJ(Application application, AX ax) {
        this.vSKvCa = ax;
        try {
            this.eBdrtX = (SensorManager) application.getSystemService((String) vkCIZs);
        } catch (Exception e) {
            O.e(eCAmYn, wxgiti, e);
            UB.logException(e);
        }
    }

    public static /* synthetic */ void AMp(boolean z) {
        if (z) {
            AMp(false);
        }
        vkCIZs = CircleProgressBar.zw("j`q|B[");
        qBugJl = CircleProgressBar.zw("9dqk\rhOHGMEmiIGWOK\u0018DZ\\HNA\u0011");
        VzBiie = CircleProgressBar.zw("LkmjA@MIND\u0000riPKLD\u0019KR@NSIA\u0011TNBT\u001a\u001d4");
        wlrQZS = CircleProgressBar.zw("Z\\YBB]EDLmIlrALFX");
        xngHxq = CircleProgressBar.zw("VwvjC]M_KNN?jMQWOW]E\u000eSSO\u0012X^FB\\U_sSmc");
        eCAmYn = CircleProgressBar.zw("TjkfBG`BQUEqcV");
        veXxYJ = CircleProgressBar.zw("_dvcHM\f_M\u0001RzaMQWOK\u0018ZAIUT\\\u0011\\FEAQ]\u007f[");
        vOTwu = CircleProgressBar.zw("^|m`~JC[G\u0001SkgPWP\n");
        wxgiti = CircleProgressBar.zw("\\}|j]]EDL\u0001Oq&CGW^PVP\u000eNYUA^B\u000fEPFEsJm");
        eJaTgY = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001b_^DFY[\u0014VlLfs");
    }

    private float[] hFWtDt(float[] fArr) {
        float fNanoTime = System.nanoTime();
        int i = this.nilPcj + 1;
        this.nilPcj = i;
        float f = 1.0f / (i / ((fNanoTime - this.ndjFZg) / 1.0E9f));
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            f = 0.0f;
        }
        float f2 = 0.18f / (f + 0.18f);
        float[] fArr2 = this.qBfPbu;
        float f3 = 1.0f - f2;
        fArr2[0] = (fArr2[0] * f2) + (fArr[0] * f3);
        fArr2[1] = (fArr2[1] * f2) + (fArr[1] * f3);
        fArr2[2] = (f2 * fArr2[2]) + (f3 * fArr[2]);
        float[] fArr3 = {0.0f, 0.0f, 0.0f};
        float f4 = fArr[0] - fArr2[0];
        fArr3[0] = f4;
        fArr3[1] = fArr[1] - fArr2[1];
        fArr3[2] = fArr[2] - fArr2[2];
        if (Float.isNaN(f4) || Float.isInfinite(fArr3[0])) {
            fArr3[0] = 0.0f;
        }
        if (Float.isNaN(fArr3[1]) || Float.isInfinite(fArr3[1])) {
            fArr3[1] = 0.0f;
        }
        if (!Float.isNaN(fArr3[2]) && !Float.isInfinite(fArr3[2])) {
            return fArr3;
        }
        fArr3[2] = 0.0f;
        return fArr3;
    }

    public boolean isDataUnreliable() {
        return this.zsSAD;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (!this.zsSAD && sensorEvent.accuracy == 0) {
                O.w(eCAmYn, VzBiie, new Throwable[0]);
                this.zsSAD = true;
            }
            int type = sensorEvent.sensor.getType();
            if (type == 4) {
                if (this.nqduaq) {
                    float[] fArr = sensorEvent.values;
                    this.Ffhgsn = fArr[0];
                    this.ANnYLi = fArr[1];
                    this.hDJBiu = fArr[2];
                    this.qUvpha = true;
                }
            } else if (type == 1 && this.UkUNpL) {
                float[] fArr2 = sensorEvent.values;
                this.XGXfvs = fArr2[0];
                this.UvXxmA = fArr2[1];
                this.ngYKSI = fArr2[2];
                float[] fArrHFWtDt = hFWtDt(fArr2);
                float f = fArrHFWtDt[0];
                this.xKRQwO = f;
                float f2 = fArrHFWtDt[1];
                this.itseBs = f2;
                float f3 = fArrHFWtDt[2];
                this.XGXfvs *= -1.0f;
                this.UvXxmA *= -1.0f;
                this.ngYKSI *= -1.0f;
                this.xKRQwO = f * (-1.0f);
                this.itseBs = f2 * (-1.0f);
                this.FGLYYm = f3 * (-1.0f);
                this.ehndrf = true;
            }
            if (this.qUvpha && this.ehndrf) {
                long j = this.ABTkwk;
                if (jUptimeMillis - j >= 100 || Q.iVJNGf == 1) {
                    long j2 = jUptimeMillis - j;
                    this.ABTkwk = jUptimeMillis;
                    boolean z = Q.iVJNGf != 0;
                    Q.iVJNGf = 0;
                    setChanged();
                    float f4 = this.XGXfvs;
                    float f5 = this.UvXxmA;
                    float f6 = this.ngYKSI;
                    float f7 = this.xKRQwO;
                    float f8 = this.itseBs;
                    float f9 = this.FGLYYm;
                    float f10 = this.Ffhgsn;
                    float f11 = this.ANnYLi;
                    float f12 = this.hDJBiu;
                    int i = 2;
                    long j3 = this.ABTkwk;
                    if (!z) {
                        i = 1;
                    }
                    notifyObservers(new FA(f4, f5, f6, f7, f8, f9, f10, f11, f12, j3, i, this.qlzRmK, j2));
                    this.qUvpha = !this.nqduaq;
                    this.ehndrf = !this.UkUNpL;
                    this.qlzRmK = false;
                }
            }
        } catch (Exception e) {
            O.w(eCAmYn, eJaTgY, e);
            UB.logException(e);
        }
    }

    boolean register() {
        this.UFpsLE = this.eBdrtX.getDefaultSensor(1);
        this.nTxFQZ = this.eBdrtX.getDefaultSensor(4);
        HandlerThread handlerThread = new HandlerThread(wlrQZS);
        this.xUXHUN = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.xUXHUN.getLooper());
        this.UkUNpL = this.eBdrtX.registerListener(this, this.UFpsLE, 1, handler);
        this.nqduaq = this.eBdrtX.registerListener(this, this.nTxFQZ, 1, handler);
        O.i(eCAmYn, vOTwu + this.nqduaq + qBugJl + this.UkUNpL, new Throwable[0]);
        boolean z = this.UkUNpL;
        if (!z && !this.nqduaq) {
            O.e(eCAmYn, veXxYJ, new Throwable[0]);
            HLY hly = this.vSKvCa;
            if (hly != null) {
                hly.onInitFailure(xngHxq, SDKInitFailure.MOTION_SENSOR_FAILURE);
            }
            unregister();
            return false;
        }
        this.ehndrf = !z;
        this.qUvpha = !this.nqduaq;
        this.ABTkwk = SystemClock.uptimeMillis();
        this.ndjFZg = System.nanoTime();
        this.nilPcj = 0;
        this.qlzRmK = true;
        return true;
    }

    public void unregister() {
        if (this.nqduaq) {
            this.eBdrtX.unregisterListener(this, this.nTxFQZ);
            this.nqduaq = false;
        }
        if (this.UkUNpL) {
            this.eBdrtX.unregisterListener(this, this.UFpsLE);
            this.UkUNpL = false;
        }
        this.zsSAD = false;
        HandlerThread handlerThread = this.xUXHUN;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        this.xUXHUN.quitSafely();
    }
}
