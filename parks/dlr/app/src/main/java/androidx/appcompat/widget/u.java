package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class u implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f1853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final View f1856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f1857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f1858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1859g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1860h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f1861i = new int[2];

    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = u.this.f1856d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.e();
        }
    }

    public u(View view) {
        this.f1856d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1853a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1854b = tapTimeout;
        this.f1855c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f1858f;
        if (runnable != null) {
            this.f1856d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1857e;
        if (runnable2 != null) {
            this.f1856d.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        DropDownListView dropDownListView;
        View view = this.f1856d;
        n.b bVarB = b();
        if (bVarB != null && bVarB.a() && (dropDownListView = (DropDownListView) bVarB.j()) != null && dropDownListView.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            i(view, motionEventObtainNoHistory);
            j(dropDownListView, motionEventObtainNoHistory);
            boolean zG = dropDownListView.g(motionEventObtainNoHistory, this.f1860h);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z5 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zG && z5) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f1856d;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1860h = motionEvent.getPointerId(0);
            if (this.f1857e == null) {
                this.f1857e = new a();
            }
            view.postDelayed(this.f1857e, this.f1854b);
            if (this.f1858f == null) {
                this.f1858f = new b();
            }
            view.postDelayed(this.f1858f, this.f1855c);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f1860h);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f1853a)) {
                a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            a();
        }
        return false;
    }

    private static boolean h(View view, float f6, float f7, float f8) {
        float f9 = -f8;
        return f6 >= f9 && f7 >= f9 && f6 < ((float) (view.getRight() - view.getLeft())) + f8 && f7 < ((float) (view.getBottom() - view.getTop())) + f8;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1861i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1861i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    public abstract n.b b();

    protected abstract boolean c();

    protected boolean d() {
        n.b bVarB = b();
        if (bVarB == null || !bVarB.a()) {
            return true;
        }
        bVarB.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f1856d;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f1859g = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z5;
        boolean z6 = this.f1859g;
        if (z6) {
            z5 = f(motionEvent) || !d();
        } else {
            z5 = g(motionEvent) && c();
            if (z5) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1856d.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f1859g = z5;
        return z5 || z6;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1859g = false;
        this.f1860h = -1;
        Runnable runnable = this.f1857e;
        if (runnable != null) {
            this.f1856d.removeCallbacks(runnable);
        }
    }
}
