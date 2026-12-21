package YU;

import GkD.Qiu;
import HsS.ELB;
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
class FJ extends Observable implements SensorEventListener {
    static Qiu AgkbiR;
    static String AlArND;

    /* JADX INFO: Incorrect field signature: Llong; */
    static String VeSZrX;
    static String naHPZv;
    static String njrYaU;
    static String vDKQTC;
    static String vfNhYG;
    static String vkCIZs;
    static ELB wxgiti;
    static String xAbVhA;
    static String xngHxq;
    private Sensor AshnwG;
    private Nfz FFYgYb;
    private Sensor UFpsLE;
    private QVF eBdrtX;
    private final AX vSKvCa;
    private HandlerThread xUXHUN;

    /* JADX INFO: Incorrect field signature: LHvS; */
    private boolean UkUNpL = false;
    private boolean FUWkcj = false;
    private boolean iwbvfb = false;
    private boolean FlpmLE = false;
    private boolean xPlNjU = false;
    private boolean zsSAD = false;
    private long XOCALL = 0;
    private float[] xsOGLP = new float[3];

    /* JADX INFO: Incorrect field signature: Llong; */
    private float[] nuiltV = new float[3];
    private boolean qlzRmK = true;

    static {
        ck(false);
    }

    FJ(Application application, AX ax) {
        this.vSKvCa = ax;
        try {
            this.eBdrtX = (SensorManager) application.getSystemService(vkCIZs);
        } catch (NullPointerException e) {
            O.e(VeSZrX, wxgiti, e);
            UB.logException(e);
        }
    }

    public static /* synthetic */ void ck(boolean z) {
        if (z) {
            ck(false);
        }
        VeSZrX = CircleProgressBar.zw("VwvjC]M_KNNSoWVFD\\J");
        njrYaU = CircleProgressBar.zw("Z\\Y@_@IEV@TviJnJYM]YKO");
        vfNhYG = CircleProgressBar.zw("LkmjA@MIND\u0000ptMGM^XL^AS\u001cHW_C@D\u0015PRnH&)\u0013");
        xngHxq = CircleProgressBar.zw("VwvjC]M_KNN?jMQWOW]E\u000eSSO\u0012X^FB\\U_sSmc");
        AgkbiR = CircleProgressBar.zw("Tll|DGK\u000bo@GqcPMNOM]E");
        AlArND = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001b]CYJXAUGsFf'X_iev");
        naHPZv = CircleProgressBar.zw("Tll|DGK\u000beSAioP[");
        xAbVhA = CircleProgressBar.zw("Tll|DGK\u000bcBCzjAPLG\\LR\\");
        vkCIZs = CircleProgressBar.zw("j`q|B[");
        wxgiti = CircleProgressBar.zw("\\}|j]]EDL\u0001Oq&CGW^PVP\u000eNYUA^B\u000fEPFEsJm");
        vDKQTC = CircleProgressBar.zw("_dvcHM\f_M\u0001RzaMQWOK\u0018X\\TYUFPDFY[\u0014_sZ|bSL~");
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
                O.w(VeSZrX, vfNhYG, new Throwable[0]);
                this.zsSAD = true;
            }
            int type = sensorEvent.sensor.getType();
            if (type == 9 || type == 1) {
                this.xsOGLP = (float[]) sensorEvent.values.clone();
                this.FlpmLE = true;
            } else if (type == 2) {
                this.nuiltV = (float[]) sensorEvent.values.clone();
                this.xPlNjU = true;
            }
            if (this.FlpmLE && this.xPlNjU) {
                long j = this.XOCALL;
                if (jUptimeMillis - j >= 100 || Q.iIwKxB == 1) {
                    long j2 = jUptimeMillis - j;
                    this.XOCALL = jUptimeMillis;
                    boolean z = Q.iIwKxB != 0;
                    Q.iIwKxB = 0;
                    setChanged();
                    notifyObservers(new UT(this.xsOGLP, this.nuiltV, this.XOCALL, z ? 2 : 1, this.qlzRmK, j2));
                    this.FlpmLE = false;
                    this.xPlNjU = false;
                    this.qlzRmK = false;
                }
            }
        } catch (Exception e) {
            O.w(VeSZrX, AlArND, e);
            UB.logException(e);
        }
    }

    public boolean register() {
        this.UFpsLE = this.eBdrtX.getDefaultSensor(1);
        this.AshnwG = this.eBdrtX.getDefaultSensor(2);
        HandlerThread handlerThread = new HandlerThread(njrYaU);
        this.xUXHUN = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.xUXHUN.getLooper());
        this.UkUNpL = this.eBdrtX.registerListener(this, this.UFpsLE, 1, handler);
        this.FUWkcj = this.eBdrtX.registerListener(this, this.AshnwG, 1, handler);
        Sensor defaultSensor = this.eBdrtX.getDefaultSensor(9);
        this.FFYgYb = defaultSensor;
        boolean zRegisterListener = this.eBdrtX.registerListener(this, defaultSensor, 1, handler);
        this.iwbvfb = zRegisterListener;
        if (zRegisterListener) {
            this.eBdrtX.unregisterListener(this, this.UFpsLE);
            this.UkUNpL = false;
            Q.hCBufp = 1;
        } else {
            Q.hCBufp = 0;
        }
        this.qlzRmK = true;
        this.XOCALL = SystemClock.uptimeMillis();
        if ((this.UkUNpL || this.iwbvfb) && this.FUWkcj) {
            return true;
        }
        O.e(VeSZrX, vDKQTC, new Throwable[0]);
        if (!this.UkUNpL) {
            O.e(VeSZrX, xAbVhA, new Throwable[0]);
        } else if (!this.iwbvfb) {
            O.e(VeSZrX, naHPZv, new Throwable[0]);
        }
        if (!this.FUWkcj) {
            O.e(VeSZrX, AgkbiR, new Throwable[0]);
        }
        AX ax = this.vSKvCa;
        if (ax != null) {
            ax.onInitFailure(xngHxq, SDKInitFailure.ORIENTATION_SENSOR_FAILURE);
        }
        unregister();
        return false;
    }

    public void unregister() {
        if (this.FUWkcj) {
            this.eBdrtX.unregisterListener(this, this.AshnwG);
            this.FUWkcj = false;
        }
        if (this.iwbvfb) {
            this.eBdrtX.unregisterListener(this, this.FFYgYb);
            this.iwbvfb = false;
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
