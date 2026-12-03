package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: compiled from: ForwardingListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class J implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final View f6666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f6667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f6668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f6671i = new int[2];

    /* JADX INFO: compiled from: ForwardingListener.java */
    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = J.this.f6666d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: compiled from: ForwardingListener.java */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            J.this.e();
        }
    }

    public J(View view) {
        this.f6666d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f6663a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f6664b = tapTimeout;
        this.f6665c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f6668f;
        if (runnable != null) {
            this.f6666d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f6667e;
        if (runnable2 != null) {
            this.f6666d.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        H h5;
        View view = this.f6666d;
        androidx.appcompat.view.menu.p pVarB = b();
        if (pVarB != null && pVarB.a() && (h5 = (H) pVarB.p()) != null && h5.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            i(view, motionEventObtainNoHistory);
            j(h5, motionEventObtainNoHistory);
            boolean zE = h5.e(motionEventObtainNoHistory, this.f6670h);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z4 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zE && z4) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f6666d;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f6670h = motionEvent.getPointerId(0);
            if (this.f6667e == null) {
                this.f6667e = new a();
            }
            view.postDelayed(this.f6667e, this.f6664b);
            if (this.f6668f == null) {
                this.f6668f = new b();
            }
            view.postDelayed(this.f6668f, this.f6665c);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f6670h);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f6663a)) {
                a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            a();
        }
        return false;
    }

    private static boolean h(View view, float f5, float f6, float f7) {
        float f8 = -f7;
        return f5 >= f8 && f6 >= f8 && f5 < ((float) (view.getRight() - view.getLeft())) + f7 && f6 < ((float) (view.getBottom() - view.getTop())) + f7;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f6671i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f6671i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    public abstract androidx.appcompat.view.menu.p b();

    protected abstract boolean c();

    protected boolean d() {
        androidx.appcompat.view.menu.p pVarB = b();
        if (pVarB == null || !pVarB.a()) {
            return true;
        }
        pVarB.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f6666d;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f6669g = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z4;
        boolean z5 = this.f6669g;
        if (z5) {
            z4 = f(motionEvent) || !d();
        } else {
            z4 = g(motionEvent) && c();
            if (z4) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f6666d.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f6669g = z4;
        return z4 || z5;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f6669g = false;
        this.f6670h = -1;
        Runnable runnable = this.f6667e;
        if (runnable != null) {
            this.f6666d.removeCallbacks(runnable);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
