package N3;

import Q3.k;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ViewTarget.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Deprecated
public abstract class j<T extends View, Z> extends N3.a<Z> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f9234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f9235g = R$id.glide_custom_view_target_tag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f9236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f9237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnAttachStateChangeListener f9238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9240e;

    /* JADX INFO: compiled from: ViewTarget.java */
    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f9241e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f9242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<h> f9243b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f9244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0094a f9245d;

        /* JADX INFO: renamed from: N3.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewTarget.java */
        private static final class ViewTreeObserverOnPreDrawListenerC0094a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference<a> f9246a;

            ViewTreeObserverOnPreDrawListenerC0094a(a aVar) {
                this.f9246a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f9246a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(View view) {
            this.f9242a = view;
        }

        private static int c(Context context) {
            if (f9241e == null) {
                Display defaultDisplay = ((WindowManager) k.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f9241e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f9241e.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f9244c && this.f9242a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f9242a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f9242a.getContext());
        }

        private int f() {
            int paddingTop = this.f9242a.getPaddingTop() + this.f9242a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f9242a.getLayoutParams();
            return e(this.f9242a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f9242a.getPaddingLeft() + this.f9242a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f9242a.getLayoutParams();
            return e(this.f9242a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            Iterator it = new ArrayList(this.f9243b).iterator();
            while (it.hasNext()) {
                ((h) it.next()).e(i10, i11);
            }
        }

        void a() {
            if (this.f9243b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f9242a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f9245d);
            }
            this.f9245d = null;
            this.f9243b.clear();
        }

        void d(h hVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                hVar.e(iG, iF);
                return;
            }
            if (!this.f9243b.contains(hVar)) {
                this.f9243b.add(hVar);
            }
            if (this.f9245d == null) {
                ViewTreeObserver viewTreeObserver = this.f9242a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0094a viewTreeObserverOnPreDrawListenerC0094a = new ViewTreeObserverOnPreDrawListenerC0094a(this);
                this.f9245d = viewTreeObserverOnPreDrawListenerC0094a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0094a);
            }
        }

        void k(h hVar) {
            this.f9243b.remove(hVar);
        }
    }

    public j(T t10) {
        this.f9236a = (T) k.d(t10);
        this.f9237b = new a(t10);
    }

    private Object i() {
        return this.f9236a.getTag(f9235g);
    }

    private void l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f9238c;
        if (onAttachStateChangeListener == null || this.f9240e) {
            return;
        }
        this.f9236a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f9240e = true;
    }

    private void m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f9238c;
        if (onAttachStateChangeListener == null || !this.f9240e) {
            return;
        }
        this.f9236a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f9240e = false;
    }

    private void n(Object obj) {
        f9234f = true;
        this.f9236a.setTag(f9235g, obj);
    }

    @Override // N3.i
    public void a(M3.e eVar) {
        n(eVar);
    }

    @Override // N3.a, N3.i
    public void e(Drawable drawable) {
        super.e(drawable);
        l();
    }

    @Override // N3.i
    public M3.e f() {
        Object objI = i();
        if (objI == null) {
            return null;
        }
        if (objI instanceof M3.e) {
            return (M3.e) objI;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // N3.a, N3.i
    public void g(Drawable drawable) {
        super.g(drawable);
        this.f9237b.b();
        if (this.f9239d) {
            return;
        }
        m();
    }

    @Override // N3.i
    public void h(h hVar) {
        this.f9237b.d(hVar);
    }

    @Override // N3.i
    public void k(h hVar) {
        this.f9237b.k(hVar);
    }

    public String toString() {
        return "Target for: " + this.f9236a;
    }
}
