package kq0;

import Gws.PsW;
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
class r0 extends Observable implements SensorEventListener {
    static String A;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String B;
    static String C;
    static String D;
    static String E;

    /* JADX INFO: Incorrect field signature: Llong; */
    static String F;
    static String G;
    static String q;
    static String r;
    static String s;

    /* JADX INFO: Incorrect field signature: Lshort; */
    static String t;
    static String u;
    static String v;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    static String w;
    static String x;
    static String y;
    static String z;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private final e a;
    private SensorManager b;
    private PsW c;
    private Sensor d;
    private Sensor e;
    private HandlerThread f;

    /* JADX INFO: Incorrect field signature: LMkK/Hug/PKm; */
    private boolean g = false;
    private boolean h = false;
    private boolean i = false;

    /* JADX INFO: Incorrect field signature: LFJP; */
    private boolean j = false;
    private boolean k = false;
    private boolean l = false;
    private long m = 0;
    private float[] n = new float[3];
    private float[] o = new float[3];
    private boolean p = true;

    static {
        a(false);
    }

    r0(Application application, e eVar) {
        this.a = eVar;
        try {
            this.b = (SensorManager) application.getApplicationContext().getSystemService(B);
        } catch (NullPointerException e) {
            a.a.d(q, v, new Throwable[]{e});
            f0.b(e);
        }
    }

    public static /* synthetic */ void a(boolean z2) {
        if (z2) {
            a(false);
        }
        q = s0.b("noqj[v@WCFFkG^XNmU\\");
        r = s0.b("tsjjRkRWO[\bH\\DIEwQZao^\u0012_SJLRPXNH");
        s = s0.b("ltk|\\lF\u0003kJKBBH^DnUZmr");
        t = s0.b("ltk|\\lF\u0003m[IQGYU");
        u = s0.b("ltk|\\lF\u0003gHOIKYCFfDKz");
        v = s0.b("de{jEvHLD\tGI\u000eJI_wY@o CW]IVJ\u0017MXNM[Be");
        w = s0.b("i|vkYgSwB[MFJ\r@Dl@Kz YA\u0013TLT[\u0012\u001d_Z\\OoJ\u0014Sadcz|b|");
        x = s0.b("g|qcPf\u0001WE\tZBID__fB\u000egrYW]NXL^QS\u001cW[Rt[ZDv");
        y = s0.b("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013UKQRPI]O[Nn\u001eQWam~");
        z = s0.b("noqj[v@WCFF\u0007BD__f^Kz Q^A_X\\N\u001eOY\\[Rt[FD`");
        A = s0.b("`qjjTfX\u0003XLON]YIYfT\u0000");
        B = s0.b("Rxv|Zp");
        C = s0.b("noqj[v@WCFF\u0007BD__f^Kz ^]G\u001aPV^JT]W[[eZ");
        D = s0.b("bD^@GkDM^H\\NAC`BpDKfeB");
        E = s0.b("or8|PlRLXZ\bFXLEGbRBm");
        F = s0.b("Sx\u007ffFvDQf@[SKCIY#\u007f\\ae^FRNPWY\u001e");
        G = s0.b("tsjjYk@AFL\bH\\DIEwQZao^\u0012@_WKXL\u001dXZF@.\u0010\u001a");
    }

    public boolean b() {
        return this.l;
    }

    public synchronized boolean c() {
        HandlerThread handlerThread = this.f;
        if (handlerThread != null && handlerThread.isAlive()) {
            a.a.h(q, z, new Throwable[0]);
            return true;
        }
        if (!this.g && !this.h && !this.i) {
            this.c = this.b.getDefaultSensor(1);
            Sensor defaultSensor = this.b.getDefaultSensor(2);
            this.d = defaultSensor;
            if (this.c == null && defaultSensor == null) {
                a.a.d(q, E, new Throwable[0]);
                return false;
            }
            HandlerThread handlerThread2 = new HandlerThread(D);
            this.f = handlerThread2;
            handlerThread2.start();
            Looper looper = this.f.getLooper();
            if (looper == null) {
                a.a.d(q, w, new Throwable[0]);
                return false;
            }
            Handler handler = new Handler(looper);
            a.a.d(q, F + Thread.currentThread(), new Throwable[0]);
            Sensor sensor = this.c;
            if (sensor != null) {
                this.g = this.b.registerListener(this, sensor, 1, handler);
            }
            Sensor sensor2 = this.d;
            if (sensor2 != null) {
                this.h = this.b.registerListener(this, sensor2, 1, handler);
            }
            Sensor defaultSensor2 = this.b.getDefaultSensor(9);
            this.e = defaultSensor2;
            if (defaultSensor2 != null) {
                this.i = this.b.registerListener(this, defaultSensor2, 1, handler);
            }
            if (this.i) {
                this.b.unregisterListener((SensorEventListener) this, (Sensor) this.c);
                this.g = false;
                w0.g = 1;
            } else {
                w0.g = 0;
            }
            this.p = true;
            this.m = SystemClock.uptimeMillis();
            if ((this.g || this.i) && this.h) {
                return true;
            }
            a.a.d(q, x, new Throwable[0]);
            if (!this.g) {
                a.a.d(q, s, new Throwable[0]);
            } else if (!this.i) {
                a.a.d(q, t, new Throwable[0]);
            }
            if (!this.h) {
                a.a.d(q, u, new Throwable[0]);
            }
            e eVar = this.a;
            if (eVar != null) {
                eVar.a(C, com.cyberfend.cyfsecurity.i.ORIENTATION_SENSOR_FAILURE);
            }
            d();
            return false;
        }
        a.a.h(q, A, new Throwable[0]);
        return true;
    }

    public synchronized void d() {
        Sensor sensor;
        Sensor sensor2;
        Sensor sensor3;
        try {
            a.a.d(q, r + Thread.currentThread(), new Throwable[0]);
            if (this.h && (sensor3 = this.d) != null) {
                this.b.unregisterListener(this, sensor3);
                this.h = false;
                this.d = null;
            }
            if (this.i && (sensor2 = this.e) != null) {
                this.b.unregisterListener(this, sensor2);
                this.i = false;
                this.e = null;
            }
            if (this.g && (sensor = this.c) != null) {
                this.b.unregisterListener(this, sensor);
                this.g = false;
                this.c = null;
            }
            this.l = false;
            HandlerThread handlerThread = this.f;
            if (handlerThread != null && handlerThread.isAlive()) {
                this.f.quitSafely();
                this.f = null;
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
            if (!this.l && sensorEvent.accuracy == 0) {
                a.a.h(q, G, new Throwable[0]);
                this.l = true;
            }
            int type = sensorEvent.sensor.getType();
            if (type == 9 || type == 1) {
                this.n = (float[]) sensorEvent.values.clone();
                this.j = true;
            } else if (type == 2) {
                this.o = (float[]) sensorEvent.values.clone();
                this.k = true;
            }
            if (this.j && this.k) {
                long j = this.m;
                if (jUptimeMillis - j >= 100 || w0.e == 1) {
                    long j2 = jUptimeMillis - j;
                    this.m = jUptimeMillis;
                    boolean z2 = w0.e != 0;
                    w0.e = 0;
                    setChanged();
                    notifyObservers(new w(this.n, this.o, this.m, z2 ? 2 : 1, this.p, j2));
                    this.j = false;
                    this.k = false;
                    this.p = false;
                }
            }
        } catch (Exception e) {
            a.a.h(q, y, new Throwable[]{e});
            f0.b(e);
        } catch (OutOfMemoryError e2) {
            a.a.d(q, e2.getMessage(), new Throwable[0]);
        }
    }
}
