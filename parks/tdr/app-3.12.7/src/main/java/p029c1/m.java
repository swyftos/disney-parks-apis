package p029c1;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: TouchTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class m extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, d.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f23078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f23079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final GestureDetector f23080e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f23076a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f23077b = new PointF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile float f23081f = 3.1415927f;

    /* JADX INFO: compiled from: TouchTracker.java */
    public interface a {
        void b(PointF pointF);

        default boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public m(Context context, a aVar, float f10) {
        this.f23078c = aVar;
        this.f23079d = f10;
        this.f23080e = new GestureDetector(context, this);
    }

    @Override // c1.d.a
    public void a(float[] fArr, float f10) {
        this.f23081f = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f23076a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f23076a.x) / this.f23079d;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f23076a;
        float f12 = (y10 - pointF.y) / this.f23079d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f23081f;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f23077b;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = pointF2.y + (fSin * x10) + (fCos * f12);
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        this.f23078c.b(this.f23077b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f23078c.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f23080e.onTouchEvent(motionEvent);
    }
}
