package p029c1;

import M0.C1466a;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import androidx.media3.common.util.GlUtil;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p016b1.h;

/* JADX INFO: compiled from: SphericalGLSurfaceView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l extends GLSurfaceView {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f23052m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<b> f23053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SensorManager f23054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Sensor f23055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f23056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f23057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m f23058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f23059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SurfaceTexture f23060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Surface f23061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f23062j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f23063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f23064l;

    /* JADX INFO: compiled from: SphericalGLSurfaceView.java */
    final class a implements GLSurfaceView.Renderer, m.a, d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f23065a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f23068d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float[] f23069e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float[] f23070f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f23071g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f23072h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f23066b = new float[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float[] f23067c = new float[16];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float[] f23073i = new float[16];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float[] f23074j = new float[16];

        public a(i iVar) {
            float[] fArr = new float[16];
            this.f23068d = fArr;
            float[] fArr2 = new float[16];
            this.f23069e = fArr2;
            float[] fArr3 = new float[16];
            this.f23070f = fArr3;
            this.f23065a = iVar;
            GlUtil.k(fArr);
            GlUtil.k(fArr2);
            GlUtil.k(fArr3);
            this.f23072h = 3.1415927f;
        }

        private float c(float f10) {
            if (f10 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d);
            }
            return 90.0f;
        }

        private void d() {
            Matrix.setRotateM(this.f23069e, 0, -this.f23071g, (float) Math.cos(this.f23072h), (float) Math.sin(this.f23072h), 0.0f);
        }

        @Override // c1.d.a
        public synchronized void a(float[] fArr, float f10) {
            float[] fArr2 = this.f23068d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f23072h = -f10;
            d();
        }

        @Override // c1.m.a
        public synchronized void b(PointF pointF) {
            this.f23071g = pointF.y;
            d();
            Matrix.setRotateM(this.f23070f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f23074j, 0, this.f23068d, 0, this.f23070f, 0);
                Matrix.multiplyMM(this.f23073i, 0, this.f23069e, 0, this.f23074j, 0);
            }
            Matrix.multiplyMM(this.f23067c, 0, this.f23066b, 0, this.f23073i, 0);
            this.f23065a.b(this.f23067c, false);
        }

        @Override // c1.m.a
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return l.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f23066b, 0, c(f10), f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            l.this.e(this.f23065a.d());
        }
    }

    /* JADX INFO: compiled from: SphericalGLSurfaceView.java */
    public interface b {
        void B(Surface surface);

        void D(Surface surface);
    }

    public l(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(l lVar) {
        Surface surface = lVar.f23061i;
        if (surface != null) {
            Iterator<b> it = lVar.f23053a.iterator();
            while (it.hasNext()) {
                it.next().B(surface);
            }
        }
        f(lVar.f23060h, surface);
        lVar.f23060h = null;
        lVar.f23061i = null;
    }

    public static /* synthetic */ void b(l lVar, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = lVar.f23060h;
        Surface surface = lVar.f23061i;
        Surface surface2 = new Surface(surfaceTexture);
        lVar.f23060h = surfaceTexture;
        lVar.f23061i = surface2;
        Iterator<b> it = lVar.f23053a.iterator();
        while (it.hasNext()) {
            it.next().D(surface2);
        }
        f(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(final SurfaceTexture surfaceTexture) {
        this.f23057e.post(new Runnable() { // from class: c1.k
            @Override // java.lang.Runnable
            public final void run() {
                l.b(this.f23050a, surfaceTexture);
            }
        });
    }

    private static void f(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    private void h() {
        boolean z10 = this.f23062j && this.f23063k;
        Sensor sensor = this.f23055c;
        if (sensor == null || z10 == this.f23064l) {
            return;
        }
        if (z10) {
            this.f23054b.registerListener(this.f23056d, sensor, 0);
        } else {
            this.f23054b.unregisterListener(this.f23056d);
        }
        this.f23064l = z10;
    }

    public void d(b bVar) {
        this.f23053a.add(bVar);
    }

    public void g(b bVar) {
        this.f23053a.remove(bVar);
    }

    public p029c1.a getCameraMotionListener() {
        return this.f23059g;
    }

    public h getVideoFrameMetadataListener() {
        return this.f23059g;
    }

    public Surface getVideoSurface() {
        return this.f23061i;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f23057e.post(new Runnable() { // from class: c1.j
            @Override // java.lang.Runnable
            public final void run() {
                l.a(this.f23049a);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f23063k = false;
        h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f23063k = true;
        h();
    }

    public void setDefaultStereoMode(int i10) {
        this.f23059g.e(i10);
    }

    public void setUseSensorRotation(boolean z10) {
        this.f23062j = z10;
        h();
    }

    public l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23053a = new CopyOnWriteArrayList<>();
        this.f23057e = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) C1466a.e(context.getSystemService("sensor"));
        this.f23054b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f23055c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        i iVar = new i();
        this.f23059g = iVar;
        a aVar = new a(iVar);
        m mVar = new m(context, aVar, 25.0f);
        this.f23058f = mVar;
        this.f23056d = new d(((WindowManager) C1466a.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), mVar, aVar);
        this.f23062j = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(mVar);
    }
}
