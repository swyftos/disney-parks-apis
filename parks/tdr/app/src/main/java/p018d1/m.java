package p018d1;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: TouchTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class m extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, d.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f16866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f16867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final GestureDetector f16868e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f16864a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f16865b = new PointF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile float f16869f = 3.1415927f;

    /* JADX INFO: compiled from: TouchTracker.java */
    public interface a {
        void b(PointF pointF);

        default boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public m(Context context, a aVar, float f5) {
        this.f16866c = aVar;
        this.f16867d = f5;
        this.f16868e = new GestureDetector(context, this);
    }

    @Override // d1.d.a
    public void a(float[] fArr, float f5) {
        this.f16869f = -f5;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f16864a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f5, float f6) {
        float x4 = (motionEvent2.getX() - this.f16864a.x) / this.f16867d;
        float y4 = motionEvent2.getY();
        PointF pointF = this.f16864a;
        float f7 = (y4 - pointF.y) / this.f16867d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d5 = this.f16869f;
        float fCos = (float) Math.cos(d5);
        float fSin = (float) Math.sin(d5);
        PointF pointF2 = this.f16865b;
        pointF2.x -= (fCos * x4) - (fSin * f7);
        float f8 = pointF2.y + (fSin * x4) + (fCos * f7);
        pointF2.y = f8;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f8));
        this.f16866c.b(this.f16865b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f16866c.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f16868e.onTouchEvent(motionEvent);
    }
}
