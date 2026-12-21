package p029c1;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* JADX INFO: compiled from: OrientationListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f23001a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f23002b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f23003c = new float[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f23004d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Display f23005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a[] f23006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23007g;

    /* JADX INFO: compiled from: OrientationListener.java */
    public interface a {
        void a(float[] fArr, float f10);
    }

    public d(Display display, a... aVarArr) {
        this.f23005e = display;
        this.f23006f = aVarArr;
    }

    private float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f23002b);
        SensorManager.getOrientation(this.f23002b, this.f23004d);
        return this.f23004d[2];
    }

    private void b(float[] fArr, float f10) {
        for (a aVar : this.f23006f) {
            aVar.a(fArr, f10);
        }
    }

    private void c(float[] fArr) {
        if (!this.f23007g) {
            c.a(this.f23003c, fArr);
            this.f23007g = true;
        }
        float[] fArr2 = this.f23002b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f23002b, 0, this.f23003c, 0);
    }

    private void d(float[] fArr, int i10) {
        if (i10 != 0) {
            int i11 = 129;
            int i12 = 1;
            if (i10 == 1) {
                i12 = 129;
                i11 = 2;
            } else if (i10 == 2) {
                i12 = 130;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException();
                }
                i11 = 130;
            }
            float[] fArr2 = this.f23002b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f23002b, i11, i12, fArr);
        }
    }

    private static void e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f23001a, sensorEvent.values);
        d(this.f23001a, this.f23005e.getRotation());
        float fA = a(this.f23001a);
        e(this.f23001a);
        c(this.f23001a);
        b(this.f23001a, fA);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
