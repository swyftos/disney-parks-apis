package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class MeteringPointFactory {
    private Rational mSurfaceAspectRatio;

    public MeteringPointFactory() {
        this(null);
    }

    public static float getDefaultPointSize() {
        return 0.15f;
    }

    protected abstract PointF convertPoint(float f6, float f7);

    public final MeteringPoint createPoint(float f6, float f7) {
        return createPoint(f6, f7, getDefaultPointSize());
    }

    protected void setSurfaceAspectRatio(Rational rational) {
        this.mSurfaceAspectRatio = rational;
    }

    public MeteringPointFactory(Rational rational) {
        this.mSurfaceAspectRatio = rational;
    }

    public final MeteringPoint createPoint(float f6, float f7, float f8) {
        PointF pointFConvertPoint = convertPoint(f6, f7);
        return new MeteringPoint(pointFConvertPoint.x, pointFConvertPoint.y, f8, this.mSurfaceAspectRatio);
    }
}
