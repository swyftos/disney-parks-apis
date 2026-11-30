package kq0;

import Kfd.KxI;
import NJU.Plt.Mjj;
import Tre.TAP.PfS;
import android.app.Application;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import java.util.Observable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
class g extends Observable implements SensorEventListener {
    static String A;
    static Mjj B;
    static String C;
    static String D;
    static String E;
    static String F;
    static String G;
    static KxI H;
    static String I;
    static String J;
    static String K;
    static String L;
    static String M;
    static String N;
    static String y;
    static String z;
    private final PfS a;
    private SensorManager b;
    private Sensor c;
    private Sensor d;
    private HandlerThread e;
    private long f = 0;
    private boolean g = false;
    private boolean h = false;
    private boolean i = false;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private boolean j = false;
    private boolean k = false;

    /* JADX INFO: Incorrect field signature: LGvE/NnS/LTH; */
    private float l = -1.0f;
    private float m = -1.0f;
    private float n = -1.0f;
    private float o = -1.0f;
    private float p = -1.0f;
    private float q = -1.0f;

    /* JADX INFO: Incorrect field signature: LSWK; */
    private float r = -1.0f;

    /* JADX INFO: Incorrect field signature: LSti/MKD; */
    private float s = -1.0f;

    /* JADX INFO: Incorrect field signature: LFYK/EZO/PZL/PcL; */
    private float t = -1.0f;
    private float u = 0.0f;
    private final float[] v = {0.0f, 0.0f, 0.0f};
    private int w = 0;

    /* JADX INFO: Incorrect field signature: Llong; */
    private boolean x = true;

    static {
        d(false);
    }

    public g(Application application, e eVar) {
        this.a = eVar;
        try {
            this.b = (SensorManager) application.getApplicationContext().getSystemService(C);
        } catch (Exception e) {
            a.a.d(B, G, new Throwable[]{e});
            f0.b(e);
        }
    }

    private float[] b(float[] fArr) {
        float fNanoTime = System.nanoTime();
        int i = this.w + 1;
        this.w = i;
        float f = 1.0f / (i / ((fNanoTime - this.u) / 1.0E9f));
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            f = 0.0f;
        }
        float f2 = 0.18f / (f + 0.18f);
        float[] fArr2 = this.v;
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

    public static /* synthetic */ void d(boolean z2) {
        if (z2) {
            d(false);
        }
        y = s0.b("fdj`faNSO\t[SOYYX#");
        z = s0.b("noqj[v@WCFF\u0007BD__f^Kz ^]G\u001aPV^JT]W[[eZ");
        A = s0.b("Riy}ACMOf@[SKCIY#e@zeW[@N\\J\u0017SRHR]OlWGUamo{(");
        B = s0.b("lrlfZlmJY]MIK_");
        C = s0.b("Rxv|Zp");
        D = s0.b("Riy}ACMOf@[SKCIY#bKoiCFVHPVP\u001ePSO[Nn\u001eXHwwogmu}");
        E = s0.b("lrlfZlmJY]MIK_cdN");
        F = s0.b("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013WVL^QS\u001c^DDnJ");
        G = s0.b("de{jEvHLD\tGI\u000eJI_wY@o CW]IVJ\u0017MXNM[Be");
        H = s0.b("`qjjTfX\u0003XLON]YIYfT\u0002(s[[CJPVP");
        I = s0.b("bD^BZvHLDeATZHBNq");
        J = s0.b("i|vkYgSwB[MFJ\r@Dl@Kz YA\u0013TLT[\u0012\u001d_Z\\OoJ\u0014Sadcz|b|");
        K = s0.b("\u0001|vk\u0015CB@OEMUA@I_fB\u000e{tQFFI\u0019");
        L = s0.b("tsjjYk@AFL\bJAYEDm\u0010]mnC]AI\u0019\\VJ\\\u0012\u0015\u001c");
        M = s0.b("g|qcPf\u0001WE\tZBID__fB\u000eeoD[\\T\u0019T^MIYUWS");
        N = s0.b("`qjjTfX\u0003XLON]YIYfT\u0000");
    }

    public boolean a() {
        return this.k;
    }

    synchronized boolean c() {
        HandlerThread handlerThread = this.e;
        if (handlerThread != null && handlerThread.isAlive()) {
            a.a.h(B, H, new Throwable[0]);
            return true;
        }
        if (!this.g && !this.h) {
            a.a.d(B, D + Thread.currentThread(), new Throwable[0]);
            this.c = this.b.getDefaultSensor(1);
            this.d = this.b.getDefaultSensor(4);
            HandlerThread handlerThread2 = new HandlerThread(I);
            this.e = handlerThread2;
            handlerThread2.start();
            Looper looper = this.e.getLooper();
            if (looper == null) {
                a.a.d(B, J, new Throwable[0]);
                return false;
            }
            Handler handler = new Handler(looper);
            this.g = this.b.registerListener(this, this.c, 1, handler);
            this.h = this.b.registerListener(this, this.d, 1, handler);
            a.a.g(B, y + this.h + K + this.g, new Throwable[0]);
            boolean z2 = this.g;
            if (!z2 && !this.h) {
                a.a.d(B, M, new Throwable[0]);
                PfS pfS = this.a;
                if (pfS != null) {
                    pfS.a(z, com.cyberfend.cyfsecurity.i.MOTION_SENSOR_FAILURE);
                }
                e();
                return false;
            }
            this.j = !z2;
            this.i = !this.h;
            this.f = SystemClock.uptimeMillis();
            this.u = System.nanoTime();
            this.w = 0;
            this.x = true;
            return true;
        }
        a.a.h(B, N, new Throwable[0]);
        return true;
    }

    public synchronized void e() {
        Sensor sensor;
        Sensor sensor2;
        try {
            a.a.d(B, A + Thread.currentThread(), new Throwable[0]);
            if (this.h && (sensor2 = this.d) != null) {
                this.b.unregisterListener(this, sensor2);
                this.h = false;
                this.d = null;
            }
            if (this.g && (sensor = this.c) != null) {
                this.b.unregisterListener(this, sensor);
                this.g = false;
                this.c = null;
            }
            this.k = false;
            HandlerThread handlerThread = this.e;
            if (handlerThread != null && handlerThread.isAlive()) {
                this.e.quitSafely();
                this.e = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (!this.k && sensorEvent.accuracy == 0) {
                a.a.h(B, L, new Throwable[0]);
                this.k = true;
            }
            int type = sensorEvent.sensor.getType();
            if (type == 4) {
                if (this.h) {
                    float[] fArr = sensorEvent.values;
                    this.r = fArr[0];
                    this.s = fArr[1];
                    this.t = fArr[2];
                    this.i = true;
                }
            } else if (type == 1 && this.g) {
                float[] fArr2 = sensorEvent.values;
                this.l = fArr2[0];
                this.m = fArr2[1];
                this.n = fArr2[2];
                float[] fArrB = b(fArr2);
                float f = fArrB[0];
                this.o = f;
                float f2 = fArrB[1];
                this.p = f2;
                float f3 = fArrB[2];
                this.l *= -1.0f;
                this.m *= -1.0f;
                this.n *= -1.0f;
                this.o = f * (-1.0f);
                this.p = f2 * (-1.0f);
                this.q = f3 * (-1.0f);
                this.j = true;
            }
            if (this.i && this.j) {
                long j = this.f;
                if (jUptimeMillis - j >= 100 || w0.d == 1) {
                    long j2 = jUptimeMillis - j;
                    this.f = jUptimeMillis;
                    boolean z2 = w0.d != 0;
                    w0.d = 0;
                    setChanged();
                    float f4 = this.l;
                    float f5 = this.m;
                    float f6 = this.n;
                    float f7 = this.o;
                    float f8 = this.p;
                    float f9 = this.q;
                    float f11 = this.r;
                    float f12 = this.s;
                    float f13 = this.t;
                    int i = 2;
                    long j3 = this.f;
                    if (!z2) {
                        i = 1;
                    }
                    notifyObservers(new y(f4, f5, f6, f7, f8, f9, f11, f12, f13, j3, i, this.x, j2));
                    this.i = !this.h;
                    this.j = !this.g;
                    this.x = false;
                }
            }
        } catch (Exception e) {
            a.a.h(B, F, new Throwable[]{e});
            f0.b(e);
        } catch (OutOfMemoryError e2) {
            a.a.d(E, e2.getMessage(), new Throwable[0]);
        }
    }
}
