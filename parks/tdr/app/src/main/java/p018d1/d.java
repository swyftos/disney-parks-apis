package p018d1;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* JADX INFO: compiled from: OrientationListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f16789a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f16790b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f16791c = new float[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f16792d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Display f16793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a[] f16794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16795g;

    /* JADX INFO: compiled from: OrientationListener.java */
    public interface a {
        void a(float[] fArr, float f5);
    }

    public d(Display display, a... aVarArr) {
        this.f16793e = display;
        this.f16794f = aVarArr;
    }

    private float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f16790b);
        SensorManager.getOrientation(this.f16790b, this.f16792d);
        return this.f16792d[2];
    }

    private void b(float[] fArr, float f5) {
        for (a aVar : this.f16794f) {
            aVar.a(fArr, f5);
        }
    }

    private void c(float[] fArr) {
        if (!this.f16795g) {
            c.a(this.f16791c, fArr);
            this.f16795g = true;
        }
        float[] fArr2 = this.f16790b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f16790b, 0, this.f16791c, 0);
    }

    private void d(float[] fArr, int i5) {
        if (i5 != 0) {
            int i6 = 129;
            int i7 = 1;
            if (i5 == 1) {
                i7 = 129;
                i6 = 2;
            } else if (i5 == 2) {
                i7 = 130;
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException();
                }
                i6 = 130;
            }
            float[] fArr2 = this.f16790b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f16790b, i6, i7, fArr);
        }
    }

    private static void e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f16789a, sensorEvent.values);
        d(this.f16789a, this.f16793e.getRotation());
        float fA = a(this.f16789a);
        e(this.f16789a);
        c(this.f16789a);
        b(this.f16789a, fA);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i5) {
    }
}
