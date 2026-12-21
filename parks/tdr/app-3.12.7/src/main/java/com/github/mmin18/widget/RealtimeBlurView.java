package com.github.mmin18.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import com.github.mmin18.realtimeblurview.R$styleable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class RealtimeBlurView extends View {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static int f26088p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f26089q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static b f26090r = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f26091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f26093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f26094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f26096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f26097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Canvas f26098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Paint f26100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Rect f26101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Rect f26102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f26103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f26104n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f26105o;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            int[] iArr = new int[2];
            Bitmap bitmap = RealtimeBlurView.this.f26097g;
            View view = RealtimeBlurView.this.f26103m;
            if (view != null && RealtimeBlurView.this.isShown() && RealtimeBlurView.this.l()) {
                boolean z10 = RealtimeBlurView.this.f26097g != bitmap;
                view.getLocationOnScreen(iArr);
                int i10 = -iArr[0];
                int i11 = -iArr[1];
                RealtimeBlurView.this.getLocationOnScreen(iArr);
                int i12 = i10 + iArr[0];
                int i13 = i11 + iArr[1];
                RealtimeBlurView.this.f26096f.eraseColor(RealtimeBlurView.this.f26092b & 16777215);
                int iSave = RealtimeBlurView.this.f26098h.save();
                RealtimeBlurView.this.f26099i = true;
                RealtimeBlurView.g();
                try {
                    RealtimeBlurView.this.f26098h.scale((RealtimeBlurView.this.f26096f.getWidth() * 1.0f) / RealtimeBlurView.this.getWidth(), (RealtimeBlurView.this.f26096f.getHeight() * 1.0f) / RealtimeBlurView.this.getHeight());
                    RealtimeBlurView.this.f26098h.translate(-i12, -i13);
                    if (view.getBackground() != null) {
                        view.getBackground().draw(RealtimeBlurView.this.f26098h);
                    }
                    view.draw(RealtimeBlurView.this.f26098h);
                } catch (b unused) {
                } finally {
                    RealtimeBlurView.this.f26099i = false;
                    RealtimeBlurView.h();
                    RealtimeBlurView.this.f26098h.restoreToCount(iSave);
                }
                RealtimeBlurView realtimeBlurView = RealtimeBlurView.this;
                realtimeBlurView.j(realtimeBlurView.f26096f, RealtimeBlurView.this.f26097g);
                if (z10 || RealtimeBlurView.this.f26104n) {
                    RealtimeBlurView.this.invalidate();
                }
            }
            return true;
        }
    }

    private static class b extends RuntimeException {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public RealtimeBlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26101k = new Rect();
        this.f26102l = new Rect();
        this.f26105o = new a();
        this.f26094d = getBlurImpl();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RealtimeBlurView);
        this.f26093c = typedArrayObtainStyledAttributes.getDimension(R$styleable.RealtimeBlurView_realtimeBlurRadius, TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()));
        this.f26091a = typedArrayObtainStyledAttributes.getFloat(R$styleable.RealtimeBlurView_realtimeDownsampleFactor, 4.0f);
        this.f26092b = typedArrayObtainStyledAttributes.getColor(R$styleable.RealtimeBlurView_realtimeOverlayColor, -1426063361);
        typedArrayObtainStyledAttributes.recycle();
        this.f26100j = new Paint();
    }

    static /* synthetic */ int g() {
        int i10 = f26088p;
        f26088p = i10 + 1;
        return i10;
    }

    static /* synthetic */ int h() {
        int i10 = f26088p;
        f26088p = i10 - 1;
        return i10;
    }

    private void n() {
        Bitmap bitmap = this.f26096f;
        if (bitmap != null) {
            bitmap.recycle();
            this.f26096f = null;
        }
        Bitmap bitmap2 = this.f26097g;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f26097g = null;
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.f26099i) {
            throw f26090r;
        }
        if (f26088p > 0) {
            return;
        }
        super.draw(canvas);
    }

    protected View getActivityDecorView() {
        Context context = getContext();
        for (int i10 = 0; i10 < 4 && context != null && !(context instanceof Activity) && (context instanceof ContextWrapper); i10++) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof Activity) {
            return ((Activity) context).getWindow().getDecorView();
        }
        return null;
    }

    protected c getBlurImpl() {
        if (f26089q == 0) {
            try {
                com.github.mmin18.widget.a aVar = new com.github.mmin18.widget.a();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                aVar.c(getContext(), bitmapCreateBitmap, 4.0f);
                aVar.a();
                bitmapCreateBitmap.recycle();
                f26089q = 3;
            } catch (Throwable unused) {
            }
        }
        if (f26089q == 0) {
            try {
                getClass().getClassLoader().loadClass("androidx.renderscript.RenderScript");
                com.github.mmin18.widget.b bVar = new com.github.mmin18.widget.b();
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                bVar.c(getContext(), bitmapCreateBitmap2, 4.0f);
                bVar.a();
                bitmapCreateBitmap2.recycle();
                f26089q = 1;
            } catch (Throwable unused2) {
            }
        }
        if (f26089q == 0) {
            try {
                getClass().getClassLoader().loadClass("androidx.renderscript.RenderScript");
                e eVar = new e();
                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                eVar.c(getContext(), bitmapCreateBitmap3, 4.0f);
                eVar.a();
                bitmapCreateBitmap3.recycle();
                f26089q = 2;
            } catch (Throwable unused3) {
            }
        }
        if (f26089q == 0) {
            f26089q = -1;
        }
        int i10 = f26089q;
        if (i10 == 1) {
            return new com.github.mmin18.widget.b();
        }
        if (i10 != 2) {
            return i10 != 3 ? new d() : new com.github.mmin18.widget.a();
        }
        return new e();
    }

    protected void j(Bitmap bitmap, Bitmap bitmap2) {
        this.f26094d.b(bitmap, bitmap2);
    }

    protected void k(Canvas canvas, Bitmap bitmap, int i10) {
        if (bitmap != null) {
            this.f26101k.right = bitmap.getWidth();
            this.f26101k.bottom = bitmap.getHeight();
            this.f26102l.right = getWidth();
            this.f26102l.bottom = getHeight();
            canvas.drawBitmap(bitmap, this.f26101k, this.f26102l, (Paint) null);
        }
        this.f26100j.setColor(i10);
        canvas.drawRect(this.f26102l, this.f26100j);
    }

    protected boolean l() {
        Bitmap bitmap;
        float f10 = this.f26093c;
        if (f10 == 0.0f) {
            m();
            return false;
        }
        float f11 = this.f26091a;
        float f12 = f10 / f11;
        if (f12 > 25.0f) {
            f11 = (f11 * f12) / 25.0f;
            f12 = 25.0f;
        }
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(1, (int) (width / f11));
        int iMax2 = Math.max(1, (int) (height / f11));
        boolean z10 = this.f26095e;
        if (this.f26098h == null || (bitmap = this.f26097g) == null || bitmap.getWidth() != iMax || this.f26097g.getHeight() != iMax2) {
            n();
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, config);
                this.f26096f = bitmapCreateBitmap;
                if (bitmapCreateBitmap == null) {
                    m();
                    return false;
                }
                this.f26098h = new Canvas(this.f26096f);
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMax, iMax2, config);
                this.f26097g = bitmapCreateBitmap2;
                if (bitmapCreateBitmap2 == null) {
                    m();
                    return false;
                }
                z10 = true;
            } catch (OutOfMemoryError unused) {
                m();
                return false;
            } catch (Throwable unused2) {
                m();
                return false;
            }
        }
        if (z10) {
            if (!this.f26094d.c(getContext(), this.f26096f, f12)) {
                return false;
            }
            this.f26095e = false;
        }
        return true;
    }

    protected void m() {
        n();
        this.f26094d.a();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        View activityDecorView = getActivityDecorView();
        this.f26103m = activityDecorView;
        if (activityDecorView == null) {
            this.f26104n = false;
            return;
        }
        activityDecorView.getViewTreeObserver().addOnPreDrawListener(this.f26105o);
        boolean z10 = this.f26103m.getRootView() != getRootView();
        this.f26104n = z10;
        if (z10) {
            this.f26103m.postInvalidate();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        View view = this.f26103m;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.f26105o);
        }
        m();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        k(canvas, this.f26097g, this.f26092b);
    }

    public void setBlurRadius(float f10) {
        if (this.f26093c != f10) {
            this.f26093c = f10;
            this.f26095e = true;
            invalidate();
        }
    }

    public void setDownsampleFactor(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Downsample factor must be greater than 0.");
        }
        if (this.f26091a != f10) {
            this.f26091a = f10;
            this.f26095e = true;
            n();
            invalidate();
        }
    }

    public void setOverlayColor(int i10) {
        if (this.f26092b != i10) {
            this.f26092b = i10;
            invalidate();
        }
    }
}
