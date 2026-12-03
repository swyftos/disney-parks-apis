package androidx.camera.view;

import Ta.Q;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.view.PreviewView;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import androidx.p005lifecycle.LiveData;
import java.util.concurrent.atomic.AtomicReference;
import p098u.G;
import p098u.O;
import p098u.S;
import p098u.X;
import p098u.n0;
import p098u.p0;
import p112x.InterfaceC1463y;
import p112x.InterfaceC1464z;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class PreviewView extends FrameLayout {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final c f7699o = c.PERFORMANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f7700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    i f7701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final O.g f7702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final androidx.camera.view.e f7703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f7704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final androidx.p005lifecycle.t<e> f7705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final AtomicReference<androidx.camera.view.d> f7706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    j f7707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final P.a f7708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    InterfaceC1463y f7709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MotionEvent f7710k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f7711l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final View.OnLayoutChangeListener f7712m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final X.c f7713n;

    class a implements X.c {
        a() {
        }

        public static /* synthetic */ void c(a aVar, androidx.camera.view.d dVar, InterfaceC1464z interfaceC1464z) {
            if (O.d.a(PreviewView.this.f7706g, dVar, null)) {
                dVar.i(e.IDLE);
            }
            dVar.f();
            interfaceC1464z.n().b(dVar);
        }

        public static /* synthetic */ void d(a aVar, InterfaceC1464z interfaceC1464z, n0 n0Var, n0.h hVar) {
            PreviewView previewView;
            i iVar;
            aVar.getClass();
            O.a("PreviewView", "Preview transformation info updated. " + hVar);
            PreviewView.this.f7703d.r(hVar, n0Var.o(), interfaceC1464z.k().d() == 0);
            if (hVar.d() == -1 || ((iVar = (previewView = PreviewView.this).f7701b) != null && (iVar instanceof n))) {
                PreviewView.this.f7704e = true;
            } else {
                previewView.f7704e = false;
            }
            PreviewView.this.d();
        }

        @Override // u.X.c
        public void a(final n0 n0Var) {
            i nVar;
            if (!p117y.p.c()) {
                androidx.core.content.a.f(PreviewView.this.getContext()).execute(new Runnable() { // from class: androidx.camera.view.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewView.this.f7713n.a(n0Var);
                    }
                });
                return;
            }
            O.a("PreviewView", "Surface requested by Preview.");
            final InterfaceC1464z interfaceC1464zL = n0Var.l();
            PreviewView.this.f7709j = interfaceC1464zL.k();
            PreviewView.this.f7707h.c(interfaceC1464zL.d().d());
            n0Var.t(androidx.core.content.a.f(PreviewView.this.getContext()), new n0.i() { // from class: androidx.camera.view.g
                @Override // u.n0.i
                public final void a(n0.h hVar) {
                    PreviewView.a.d(this.f7760a, interfaceC1464zL, n0Var, hVar);
                }
            });
            PreviewView previewView = PreviewView.this;
            if (!PreviewView.e(previewView.f7701b, n0Var, previewView.f7700a)) {
                PreviewView previewView2 = PreviewView.this;
                if (PreviewView.f(n0Var, previewView2.f7700a)) {
                    PreviewView previewView3 = PreviewView.this;
                    nVar = new t(previewView3, previewView3.f7703d);
                } else {
                    PreviewView previewView4 = PreviewView.this;
                    nVar = new n(previewView4, previewView4.f7703d);
                }
                previewView2.f7701b = nVar;
            }
            InterfaceC1463y interfaceC1463yK = interfaceC1464zL.k();
            PreviewView previewView5 = PreviewView.this;
            final androidx.camera.view.d dVar = new androidx.camera.view.d(interfaceC1463yK, previewView5.f7705f, previewView5.f7701b);
            PreviewView.this.f7706g.set(dVar);
            interfaceC1464zL.n().a(androidx.core.content.a.f(PreviewView.this.getContext()), dVar);
            PreviewView.this.f7701b.g(n0Var, new i.a() { // from class: androidx.camera.view.h
                @Override // androidx.camera.view.i.a
                public final void a() {
                    PreviewView.a.c(this.f7763a, dVar, interfaceC1464zL);
                }
            });
            PreviewView previewView6 = PreviewView.this;
            if (previewView6.indexOfChild(previewView6.f7702c) == -1) {
                PreviewView previewView7 = PreviewView.this;
                previewView7.addView(previewView7.f7702c);
            }
            PreviewView.this.getClass();
        }
    }

    public enum c {
        PERFORMANCE(0),
        COMPATIBLE(1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7719a;

        c(int i5) {
            this.f7719a = i5;
        }

        static c b(int i5) {
            for (c cVar : values()) {
                if (cVar.f7719a == i5) {
                    return cVar;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i5);
        }

        int g() {
            return this.f7719a;
        }
    }

    public enum d {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7727a;

        d(int i5) {
            this.f7727a = i5;
        }

        static d b(int i5) {
            for (d dVar : values()) {
                if (dVar.f7727a == i5) {
                    return dVar;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i5);
        }

        int g() {
            return this.f7727a;
        }
    }

    public enum e {
        IDLE,
        STREAMING
    }

    public PreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static /* synthetic */ void a(PreviewView previewView, View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        previewView.getClass();
        if (i7 - i5 == i11 - i9 && i8 - i6 == i12 - i10) {
            return;
        }
        previewView.d();
        previewView.b(true);
    }

    private void b(boolean z4) {
        p117y.p.a();
        getViewPort();
    }

    static boolean e(i iVar, n0 n0Var, c cVar) {
        return (iVar instanceof n) && !f(n0Var, cVar);
    }

    static boolean f(n0 n0Var, c cVar) {
        boolean zEquals = n0Var.l().k().j().equals("androidx.camera.camera2.legacy");
        boolean z4 = (androidx.camera.view.internal.compat.quirk.a.b(SurfaceViewStretchedQuirk.class) == null && androidx.camera.view.internal.compat.quirk.a.b(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (zEquals || z4) {
            return true;
        }
        int iOrdinal = cVar.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + cVar);
    }

    private void g() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.registerDisplayListener(this.f7711l, new Handler(Looper.getMainLooper()));
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService("display");
    }

    private G.i getScreenFlashInternal() {
        return this.f7702c.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i5 = 1;
        if (iOrdinal != 1) {
            i5 = 2;
            if (iOrdinal != 2) {
                i5 = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i5;
    }

    private void h() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.f7711l);
    }

    private void setScreenFlashUiInfo(G.i iVar) {
        O.a("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    @SuppressLint({"WrongConstant"})
    public p0 c(int i5) {
        p117y.p.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new p0.a(new Rational(getWidth(), getHeight()), i5).c(getViewPortScaleType()).b(getLayoutDirection()).a();
    }

    void d() {
        p117y.p.a();
        if (this.f7701b != null) {
            i();
            this.f7701b.h();
        }
        this.f7707h.b(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public Bitmap getBitmap() {
        p117y.p.a();
        i iVar = this.f7701b;
        if (iVar == null) {
            return null;
        }
        return iVar.a();
    }

    public O.a getController() {
        p117y.p.a();
        return null;
    }

    public c getImplementationMode() {
        p117y.p.a();
        return this.f7700a;
    }

    public S getMeteringPointFactory() {
        p117y.p.a();
        return this.f7707h;
    }

    public R.a getOutputTransform() {
        Matrix matrixJ;
        p117y.p.a();
        try {
            matrixJ = this.f7703d.j(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixJ = null;
        }
        Rect rectI = this.f7703d.i();
        if (matrixJ == null || rectI == null) {
            O.a("PreviewView", "Transform info is not ready");
            return null;
        }
        matrixJ.preConcat(p117y.q.b(rectI));
        if (this.f7701b instanceof t) {
            matrixJ.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            O.l("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new R.a(matrixJ, new Size(rectI.width(), rectI.height()));
    }

    public LiveData<e> getPreviewStreamState() {
        return this.f7705f;
    }

    public d getScaleType() {
        p117y.p.a();
        return this.f7703d.g();
    }

    public G.i getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        p117y.p.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return this.f7703d.h(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public X.c getSurfaceProvider() {
        p117y.p.a();
        return this.f7713n;
    }

    public p0 getViewPort() {
        p117y.p.a();
        if (getDisplay() == null) {
            return null;
        }
        return c(getDisplay().getRotation());
    }

    void i() {
        Display display;
        InterfaceC1463y interfaceC1463y;
        if (!this.f7704e || (display = getDisplay()) == null || (interfaceC1463y = this.f7709j) == null) {
            return;
        }
        this.f7703d.o(interfaceC1463y.k(display.getRotation()), display.getRotation());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
        addOnLayoutChangeListener(this.f7712m);
        i iVar = this.f7701b;
        if (iVar != null) {
            iVar.d();
        }
        b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f7712m);
        i iVar = this.f7701b;
        if (iVar != null) {
            iVar.e();
        }
        h();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        this.f7710k = null;
        return super.performClick();
    }

    public void setController(O.a aVar) {
        p117y.p.a();
        b(false);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(c cVar) {
        p117y.p.a();
        this.f7700a = cVar;
        c cVar2 = c.PERFORMANCE;
    }

    public void setScaleType(d dVar) {
        p117y.p.a();
        this.f7703d.q(dVar);
        d();
        b(false);
    }

    public void setScreenFlashOverlayColor(int i5) {
        this.f7702c.setBackgroundColor(i5);
    }

    public void setScreenFlashWindow(Window window) {
        p117y.p.a();
        this.f7702c.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        c cVar = f7699o;
        this.f7700a = cVar;
        androidx.camera.view.e eVar = new androidx.camera.view.e();
        this.f7703d = eVar;
        this.f7704e = true;
        this.f7705f = new androidx.p005lifecycle.t<>(e.IDLE);
        this.f7706g = new AtomicReference<>();
        this.f7707h = new j(eVar);
        this.f7711l = new b();
        this.f7712m = new View.OnLayoutChangeListener() { // from class: O.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
                PreviewView.a(this.f3265a, view, i7, i8, i9, i10, i11, i12, i13, i14);
            }
        };
        this.f7713n = new a();
        p117y.p.a();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.PreviewView, i5, i6);
        Q.i0(this, context, R$styleable.PreviewView, attributeSet, typedArrayObtainStyledAttributes, i5, i6);
        try {
            setScaleType(d.b(typedArrayObtainStyledAttributes.getInteger(R$styleable.PreviewView_scaleType, eVar.g().g())));
            setImplementationMode(c.b(typedArrayObtainStyledAttributes.getInteger(R$styleable.PreviewView_implementationMode, cVar.g())));
            typedArrayObtainStyledAttributes.recycle();
            this.f7708i = new P.a(context, new P.a.b() { // from class: O.c
            });
            if (getBackground() == null) {
                setBackgroundColor(androidx.core.content.a.c(getContext(), R.color.black));
            }
            O.g gVar = new O.g(context);
            this.f7702c = gVar;
            gVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    class b implements DisplayManager.DisplayListener {
        b() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i5) {
            Display display = PreviewView.this.getDisplay();
            if (display == null || display.getDisplayId() != i5) {
                return;
            }
            PreviewView.this.d();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i5) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i5) {
        }
    }
}
