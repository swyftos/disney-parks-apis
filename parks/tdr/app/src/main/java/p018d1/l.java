package p018d1;

import N0.C0574a;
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
import p013c1.h;

/* JADX INFO: compiled from: SphericalGLSurfaceView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l extends GLSurfaceView {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f16840m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<b> f16841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SensorManager f16842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Sensor f16843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f16844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f16845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m f16846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f16847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SurfaceTexture f16848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Surface f16849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f16850j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f16851k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16852l;

    /* JADX INFO: compiled from: SphericalGLSurfaceView.java */
    final class a implements GLSurfaceView.Renderer, m.a, d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f16853a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f16856d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float[] f16857e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float[] f16858f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f16859g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f16860h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f16854b = new float[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float[] f16855c = new float[16];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float[] f16861i = new float[16];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float[] f16862j = new float[16];

        public a(i iVar) {
            float[] fArr = new float[16];
            this.f16856d = fArr;
            float[] fArr2 = new float[16];
            this.f16857e = fArr2;
            float[] fArr3 = new float[16];
            this.f16858f = fArr3;
            this.f16853a = iVar;
            GlUtil.k(fArr);
            GlUtil.k(fArr2);
            GlUtil.k(fArr3);
            this.f16860h = 3.1415927f;
        }

        private float c(float f5) {
            if (f5 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f5))) * 2.0d);
            }
            return 90.0f;
        }

        private void d() {
            Matrix.setRotateM(this.f16857e, 0, -this.f16859g, (float) Math.cos(this.f16860h), (float) Math.sin(this.f16860h), 0.0f);
        }

        @Override // d1.d.a
        public synchronized void a(float[] fArr, float f5) {
            float[] fArr2 = this.f16856d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f16860h = -f5;
            d();
        }

        @Override // d1.m.a
        public synchronized void b(PointF pointF) {
            this.f16859g = pointF.y;
            d();
            Matrix.setRotateM(this.f16858f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f16862j, 0, this.f16856d, 0, this.f16858f, 0);
                Matrix.multiplyMM(this.f16861i, 0, this.f16857e, 0, this.f16862j, 0);
            }
            Matrix.multiplyMM(this.f16855c, 0, this.f16854b, 0, this.f16861i, 0);
            this.f16853a.c(this.f16855c, false);
        }

        @Override // d1.m.a
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return l.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i5, int i6) {
            GLES20.glViewport(0, 0, i5, i6);
            float f5 = i5 / i6;
            Matrix.perspectiveM(this.f16854b, 0, c(f5), f5, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            l.this.e(this.f16853a.d());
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
        Surface surface = lVar.f16849i;
        if (surface != null) {
            Iterator<b> it = lVar.f16841a.iterator();
            while (it.hasNext()) {
                it.next().B(surface);
            }
        }
        f(lVar.f16848h, surface);
        lVar.f16848h = null;
        lVar.f16849i = null;
    }

    public static /* synthetic */ void b(l lVar, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = lVar.f16848h;
        Surface surface = lVar.f16849i;
        Surface surface2 = new Surface(surfaceTexture);
        lVar.f16848h = surfaceTexture;
        lVar.f16849i = surface2;
        Iterator<b> it = lVar.f16841a.iterator();
        while (it.hasNext()) {
            it.next().D(surface2);
        }
        f(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(final SurfaceTexture surfaceTexture) {
        this.f16845e.post(new Runnable() { // from class: d1.k
            @Override // java.lang.Runnable
            public final void run() {
                l.b(this.f16838a, surfaceTexture);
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
        boolean z4 = this.f16850j && this.f16851k;
        Sensor sensor = this.f16843c;
        if (sensor == null || z4 == this.f16852l) {
            return;
        }
        if (z4) {
            this.f16842b.registerListener(this.f16844d, sensor, 0);
        } else {
            this.f16842b.unregisterListener(this.f16844d);
        }
        this.f16852l = z4;
    }

    public void d(b bVar) {
        this.f16841a.add(bVar);
    }

    public void g(b bVar) {
        this.f16841a.remove(bVar);
    }

    public p018d1.a getCameraMotionListener() {
        return this.f16847g;
    }

    public h getVideoFrameMetadataListener() {
        return this.f16847g;
    }

    public Surface getVideoSurface() {
        return this.f16849i;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16845e.post(new Runnable() { // from class: d1.j
            @Override // java.lang.Runnable
            public final void run() {
                l.a(this.f16837a);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f16851k = false;
        h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f16851k = true;
        h();
    }

    public void setDefaultStereoMode(int i5) {
        this.f16847g.e(i5);
    }

    public void setUseSensorRotation(boolean z4) {
        this.f16850j = z4;
        h();
    }

    public l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16841a = new CopyOnWriteArrayList<>();
        this.f16845e = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) C0574a.e(context.getSystemService("sensor"));
        this.f16842b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f16843c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        i iVar = new i();
        this.f16847g = iVar;
        a aVar = new a(iVar);
        m mVar = new m(context, aVar, 25.0f);
        this.f16846f = mVar;
        this.f16844d = new d(((WindowManager) C0574a.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), mVar, aVar);
        this.f16850j = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(mVar);
    }
}
