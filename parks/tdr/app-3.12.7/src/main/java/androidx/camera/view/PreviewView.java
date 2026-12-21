package androidx.camera.view;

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
import androidx.p013lifecycle.LiveData;
import java.util.concurrent.atomic.AtomicReference;
import p159m0.Q;
import p261u.G;
import p261u.O;
import p261u.S;
import p261u.X;
import p261u.n0;
import p261u.p0;
import p300x.InterfaceC5676y;
import p300x.InterfaceC5677z;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class PreviewView extends FrameLayout {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final c f17051o = c.PERFORMANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f17052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    i f17053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final O.g f17054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final androidx.camera.view.e f17055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f17056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final androidx.p013lifecycle.t<e> f17057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final AtomicReference<androidx.camera.view.d> f17058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    j f17059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final P.a f17060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    InterfaceC5676y f17061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MotionEvent f17062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f17063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final View.OnLayoutChangeListener f17064m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final X.c f17065n;

    class a implements X.c {
        a() {
        }

        public static /* synthetic */ void c(a aVar, androidx.camera.view.d dVar, InterfaceC5677z interfaceC5677z) {
            if (O.d.a(PreviewView.this.f17058g, dVar, null)) {
                dVar.i(e.IDLE);
            }
            dVar.f();
            interfaceC5677z.n().b(dVar);
        }

        public static /* synthetic */ void d(a aVar, InterfaceC5677z interfaceC5677z, n0 n0Var, n0.h hVar) {
            PreviewView previewView;
            i iVar;
            aVar.getClass();
            O.a("PreviewView", "Preview transformation info updated. " + hVar);
            PreviewView.this.f17055d.r(hVar, n0Var.o(), interfaceC5677z.k().d() == 0);
            if (hVar.d() == -1 || ((iVar = (previewView = PreviewView.this).f17053b) != null && (iVar instanceof n))) {
                PreviewView.this.f17056e = true;
            } else {
                previewView.f17056e = false;
            }
            PreviewView.this.d();
        }

        @Override // u.X.c
        public void a(final n0 n0Var) {
            i nVar;
            if (!p313y.p.c()) {
                androidx.core.content.a.f(PreviewView.this.getContext()).execute(new Runnable() { // from class: androidx.camera.view.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewView.this.f17065n.a(n0Var);
                    }
                });
                return;
            }
            O.a("PreviewView", "Surface requested by Preview.");
            final InterfaceC5677z interfaceC5677zL = n0Var.l();
            PreviewView.this.f17061j = interfaceC5677zL.k();
            PreviewView.this.f17059h.c(interfaceC5677zL.d().d());
            n0Var.t(androidx.core.content.a.f(PreviewView.this.getContext()), new n0.i() { // from class: androidx.camera.view.g
                @Override // u.n0.i
                public final void a(n0.h hVar) {
                    PreviewView.a.d(this.f17112a, interfaceC5677zL, n0Var, hVar);
                }
            });
            PreviewView previewView = PreviewView.this;
            if (!PreviewView.e(previewView.f17053b, n0Var, previewView.f17052a)) {
                PreviewView previewView2 = PreviewView.this;
                if (PreviewView.f(n0Var, previewView2.f17052a)) {
                    PreviewView previewView3 = PreviewView.this;
                    nVar = new t(previewView3, previewView3.f17055d);
                } else {
                    PreviewView previewView4 = PreviewView.this;
                    nVar = new n(previewView4, previewView4.f17055d);
                }
                previewView2.f17053b = nVar;
            }
            InterfaceC5676y interfaceC5676yK = interfaceC5677zL.k();
            PreviewView previewView5 = PreviewView.this;
            final androidx.camera.view.d dVar = new androidx.camera.view.d(interfaceC5676yK, previewView5.f17057f, previewView5.f17053b);
            PreviewView.this.f17058g.set(dVar);
            interfaceC5677zL.n().a(androidx.core.content.a.f(PreviewView.this.getContext()), dVar);
            PreviewView.this.f17053b.g(n0Var, new i.a() { // from class: androidx.camera.view.h
                @Override // androidx.camera.view.i.a
                public final void a() {
                    PreviewView.a.c(this.f17115a, dVar, interfaceC5677zL);
                }
            });
            PreviewView previewView6 = PreviewView.this;
            if (previewView6.indexOfChild(previewView6.f17054c) == -1) {
                PreviewView previewView7 = PreviewView.this;
                previewView7.addView(previewView7.f17054c);
            }
            PreviewView.this.getClass();
        }
    }

    public enum c {
        PERFORMANCE(0),
        COMPATIBLE(1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f17071a;

        c(int i10) {
            this.f17071a = i10;
        }

        static c b(int i10) {
            for (c cVar : values()) {
                if (cVar.f17071a == i10) {
                    return cVar;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i10);
        }

        int g() {
            return this.f17071a;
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
        private final int f17079a;

        d(int i10) {
            this.f17079a = i10;
        }

        static d b(int i10) {
            for (d dVar : values()) {
                if (dVar.f17079a == i10) {
                    return dVar;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i10);
        }

        int g() {
            return this.f17079a;
        }
    }

    public enum e {
        IDLE,
        STREAMING
    }

    public PreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static /* synthetic */ void a(PreviewView previewView, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        previewView.getClass();
        if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
            return;
        }
        previewView.d();
        previewView.b(true);
    }

    private void b(boolean z10) {
        p313y.p.a();
        getViewPort();
    }

    static boolean e(i iVar, n0 n0Var, c cVar) {
        return (iVar instanceof n) && !f(n0Var, cVar);
    }

    static boolean f(n0 n0Var, c cVar) {
        boolean zEquals = n0Var.l().k().j().equals("androidx.camera.camera2.legacy");
        boolean z10 = (androidx.camera.view.internal.compat.quirk.a.b(SurfaceViewStretchedQuirk.class) == null && androidx.camera.view.internal.compat.quirk.a.b(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (zEquals || z10) {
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
        displayManager.registerDisplayListener(this.f17063l, new Handler(Looper.getMainLooper()));
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService("display");
    }

    private G.i getScreenFlashInternal() {
        return this.f17054c.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i10 = 1;
        if (iOrdinal != 1) {
            i10 = 2;
            if (iOrdinal != 2) {
                i10 = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i10;
    }

    private void h() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.f17063l);
    }

    private void setScreenFlashUiInfo(G.i iVar) {
        O.a("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    @SuppressLint({"WrongConstant"})
    public p0 c(int i10) {
        p313y.p.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new p0.a(new Rational(getWidth(), getHeight()), i10).c(getViewPortScaleType()).b(getLayoutDirection()).a();
    }

    void d() {
        p313y.p.a();
        if (this.f17053b != null) {
            i();
            this.f17053b.h();
        }
        this.f17059h.b(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public Bitmap getBitmap() {
        p313y.p.a();
        i iVar = this.f17053b;
        if (iVar == null) {
            return null;
        }
        return iVar.a();
    }

    public O.a getController() {
        p313y.p.a();
        return null;
    }

    public c getImplementationMode() {
        p313y.p.a();
        return this.f17052a;
    }

    public S getMeteringPointFactory() {
        p313y.p.a();
        return this.f17059h;
    }

    public R.a getOutputTransform() {
        Matrix matrixJ;
        p313y.p.a();
        try {
            matrixJ = this.f17055d.j(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixJ = null;
        }
        Rect rectI = this.f17055d.i();
        if (matrixJ == null || rectI == null) {
            O.a("PreviewView", "Transform info is not ready");
            return null;
        }
        matrixJ.preConcat(p313y.q.b(rectI));
        if (this.f17053b instanceof t) {
            matrixJ.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            O.l("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new R.a(matrixJ, new Size(rectI.width(), rectI.height()));
    }

    public LiveData<e> getPreviewStreamState() {
        return this.f17057f;
    }

    public d getScaleType() {
        p313y.p.a();
        return this.f17055d.g();
    }

    public G.i getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        p313y.p.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return this.f17055d.h(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public X.c getSurfaceProvider() {
        p313y.p.a();
        return this.f17065n;
    }

    public p0 getViewPort() {
        p313y.p.a();
        if (getDisplay() == null) {
            return null;
        }
        return c(getDisplay().getRotation());
    }

    void i() {
        Display display;
        InterfaceC5676y interfaceC5676y;
        if (!this.f17056e || (display = getDisplay()) == null || (interfaceC5676y = this.f17061j) == null) {
            return;
        }
        this.f17055d.o(interfaceC5676y.k(display.getRotation()), display.getRotation());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
        addOnLayoutChangeListener(this.f17064m);
        i iVar = this.f17053b;
        if (iVar != null) {
            iVar.d();
        }
        b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f17064m);
        i iVar = this.f17053b;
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
        this.f17062k = null;
        return super.performClick();
    }

    public void setController(O.a aVar) {
        p313y.p.a();
        b(false);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(c cVar) {
        p313y.p.a();
        this.f17052a = cVar;
        c cVar2 = c.PERFORMANCE;
    }

    public void setScaleType(d dVar) {
        p313y.p.a();
        this.f17055d.q(dVar);
        d();
        b(false);
    }

    public void setScreenFlashOverlayColor(int i10) {
        this.f17054c.setBackgroundColor(i10);
    }

    public void setScreenFlashWindow(Window window) {
        p313y.p.a();
        this.f17054c.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        c cVar = f17051o;
        this.f17052a = cVar;
        androidx.camera.view.e eVar = new androidx.camera.view.e();
        this.f17055d = eVar;
        this.f17056e = true;
        this.f17057f = new androidx.p013lifecycle.t<>(e.IDLE);
        this.f17058g = new AtomicReference<>();
        this.f17059h = new j(eVar);
        this.f17063l = new b();
        this.f17064m = new View.OnLayoutChangeListener() { // from class: O.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                PreviewView.a(this.f9350a, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f17065n = new a();
        p313y.p.a();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.PreviewView, i10, i11);
        Q.i0(this, context, R$styleable.PreviewView, attributeSet, typedArrayObtainStyledAttributes, i10, i11);
        try {
            setScaleType(d.b(typedArrayObtainStyledAttributes.getInteger(R$styleable.PreviewView_scaleType, eVar.g().g())));
            setImplementationMode(c.b(typedArrayObtainStyledAttributes.getInteger(R$styleable.PreviewView_implementationMode, cVar.g())));
            typedArrayObtainStyledAttributes.recycle();
            this.f17060i = new P.a(context, new P.a.b() { // from class: O.c
            });
            if (getBackground() == null) {
                setBackgroundColor(androidx.core.content.a.c(getContext(), R.color.black));
            }
            O.g gVar = new O.g(context);
            this.f17054c = gVar;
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
        public void onDisplayChanged(int i10) {
            Display display = PreviewView.this.getDisplay();
            if (display == null || display.getDisplayId() != i10) {
                return;
            }
            PreviewView.this.d();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }
}
