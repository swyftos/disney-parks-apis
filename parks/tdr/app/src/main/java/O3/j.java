package O3;

import R3.k;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Deprecated
public abstract class j<T extends View, Z> extends O3.a<Z> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f3596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f3597g = R$id.glide_custom_view_target_tag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f3598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnAttachStateChangeListener f3600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3602e;

    /* JADX INFO: compiled from: ViewTarget.java */
    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f3603e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f3604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<h> f3605b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3606c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0040a f3607d;

        /* JADX INFO: renamed from: O3.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewTarget.java */
        private static final class ViewTreeObserverOnPreDrawListenerC0040a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference<a> f3608a;

            ViewTreeObserverOnPreDrawListenerC0040a(a aVar) {
                this.f3608a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f3608a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(View view) {
            this.f3604a = view;
        }

        private static int c(Context context) {
            if (f3603e == null) {
                Display defaultDisplay = ((WindowManager) k.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f3603e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f3603e.intValue();
        }

        private int e(int i5, int i6, int i7) {
            int i8 = i6 - i7;
            if (i8 > 0) {
                return i8;
            }
            if (this.f3606c && this.f3604a.isLayoutRequested()) {
                return 0;
            }
            int i9 = i5 - i7;
            if (i9 > 0) {
                return i9;
            }
            if (this.f3604a.isLayoutRequested() || i6 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f3604a.getContext());
        }

        private int f() {
            int paddingTop = this.f3604a.getPaddingTop() + this.f3604a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f3604a.getLayoutParams();
            return e(this.f3604a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f3604a.getPaddingLeft() + this.f3604a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f3604a.getLayoutParams();
            return e(this.f3604a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i5) {
            return i5 > 0 || i5 == Integer.MIN_VALUE;
        }

        private boolean i(int i5, int i6) {
            return h(i5) && h(i6);
        }

        private void j(int i5, int i6) {
            Iterator it = new ArrayList(this.f3605b).iterator();
            while (it.hasNext()) {
                ((h) it.next()).d(i5, i6);
            }
        }

        void a() {
            if (this.f3605b.isEmpty()) {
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
            ViewTreeObserver viewTreeObserver = this.f3604a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f3607d);
            }
            this.f3607d = null;
            this.f3605b.clear();
        }

        void d(h hVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                hVar.d(iG, iF);
                return;
            }
            if (!this.f3605b.contains(hVar)) {
                this.f3605b.add(hVar);
            }
            if (this.f3607d == null) {
                ViewTreeObserver viewTreeObserver = this.f3604a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0040a viewTreeObserverOnPreDrawListenerC0040a = new ViewTreeObserverOnPreDrawListenerC0040a(this);
                this.f3607d = viewTreeObserverOnPreDrawListenerC0040a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0040a);
            }
        }

        void k(h hVar) {
            this.f3605b.remove(hVar);
        }
    }

    public j(T t5) {
        this.f3598a = (T) k.d(t5);
        this.f3599b = new a(t5);
    }

    private Object k() {
        return this.f3598a.getTag(f3597g);
    }

    private void l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f3600c;
        if (onAttachStateChangeListener == null || this.f3602e) {
            return;
        }
        this.f3598a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f3602e = true;
    }

    private void m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f3600c;
        if (onAttachStateChangeListener == null || !this.f3602e) {
            return;
        }
        this.f3598a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f3602e = false;
    }

    private void n(Object obj) {
        f3596f = true;
        this.f3598a.setTag(f3597g, obj);
    }

    @Override // O3.i
    public void a(h hVar) {
        this.f3599b.k(hVar);
    }

    @Override // O3.i
    public void c(h hVar) {
        this.f3599b.d(hVar);
    }

    @Override // O3.i
    public void e(N3.e eVar) {
        n(eVar);
    }

    @Override // O3.a, O3.i
    public void g(Drawable drawable) {
        super.g(drawable);
        l();
    }

    @Override // O3.i
    public N3.e h() {
        Object objK = k();
        if (objK == null) {
            return null;
        }
        if (objK instanceof N3.e) {
            return (N3.e) objK;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // O3.a, O3.i
    public void i(Drawable drawable) {
        super.i(drawable);
        this.f3599b.b();
        if (this.f3601d) {
            return;
        }
        m();
    }

    public String toString() {
        return "Target for: " + this.f3598a;
    }
}
