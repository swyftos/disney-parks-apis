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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class RealtimeBlurView extends View {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static int f16610p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f16611q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static b f16612r = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f16613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f16615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f16616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f16618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f16619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Canvas f16620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Paint f16622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Rect f16623k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Rect f16624l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f16625m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f16626n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f16627o;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            int[] iArr = new int[2];
            Bitmap bitmap = RealtimeBlurView.this.f16619g;
            View view = RealtimeBlurView.this.f16625m;
            if (view != null && RealtimeBlurView.this.isShown() && RealtimeBlurView.this.l()) {
                boolean z4 = RealtimeBlurView.this.f16619g != bitmap;
                view.getLocationOnScreen(iArr);
                int i5 = -iArr[0];
                int i6 = -iArr[1];
                RealtimeBlurView.this.getLocationOnScreen(iArr);
                int i7 = i5 + iArr[0];
                int i8 = i6 + iArr[1];
                RealtimeBlurView.this.f16618f.eraseColor(RealtimeBlurView.this.f16614b & 16777215);
                int iSave = RealtimeBlurView.this.f16620h.save();
                RealtimeBlurView.this.f16621i = true;
                RealtimeBlurView.g();
                try {
                    RealtimeBlurView.this.f16620h.scale((RealtimeBlurView.this.f16618f.getWidth() * 1.0f) / RealtimeBlurView.this.getWidth(), (RealtimeBlurView.this.f16618f.getHeight() * 1.0f) / RealtimeBlurView.this.getHeight());
                    RealtimeBlurView.this.f16620h.translate(-i7, -i8);
                    if (view.getBackground() != null) {
                        view.getBackground().draw(RealtimeBlurView.this.f16620h);
                    }
                    view.draw(RealtimeBlurView.this.f16620h);
                } catch (b unused) {
                } finally {
                    RealtimeBlurView.this.f16621i = false;
                    RealtimeBlurView.h();
                    RealtimeBlurView.this.f16620h.restoreToCount(iSave);
                }
                RealtimeBlurView realtimeBlurView = RealtimeBlurView.this;
                realtimeBlurView.j(realtimeBlurView.f16618f, RealtimeBlurView.this.f16619g);
                if (z4 || RealtimeBlurView.this.f16626n) {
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
        this.f16623k = new Rect();
        this.f16624l = new Rect();
        this.f16627o = new a();
        this.f16616d = getBlurImpl();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RealtimeBlurView);
        this.f16615c = typedArrayObtainStyledAttributes.getDimension(R$styleable.RealtimeBlurView_realtimeBlurRadius, TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()));
        this.f16613a = typedArrayObtainStyledAttributes.getFloat(R$styleable.RealtimeBlurView_realtimeDownsampleFactor, 4.0f);
        this.f16614b = typedArrayObtainStyledAttributes.getColor(R$styleable.RealtimeBlurView_realtimeOverlayColor, -1426063361);
        typedArrayObtainStyledAttributes.recycle();
        this.f16622j = new Paint();
    }

    static /* synthetic */ int g() {
        int i5 = f16610p;
        f16610p = i5 + 1;
        return i5;
    }

    static /* synthetic */ int h() {
        int i5 = f16610p;
        f16610p = i5 - 1;
        return i5;
    }

    private void n() {
        Bitmap bitmap = this.f16618f;
        if (bitmap != null) {
            bitmap.recycle();
            this.f16618f = null;
        }
        Bitmap bitmap2 = this.f16619g;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f16619g = null;
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.f16621i) {
            throw f16612r;
        }
        if (f16610p > 0) {
            return;
        }
        super.draw(canvas);
    }

    protected View getActivityDecorView() {
        Context context = getContext();
        for (int i5 = 0; i5 < 4 && context != null && !(context instanceof Activity) && (context instanceof ContextWrapper); i5++) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof Activity) {
            return ((Activity) context).getWindow().getDecorView();
        }
        return null;
    }

    protected c getBlurImpl() {
        if (f16611q == 0) {
            try {
                com.github.mmin18.widget.a aVar = new com.github.mmin18.widget.a();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                aVar.c(getContext(), bitmapCreateBitmap, 4.0f);
                aVar.a();
                bitmapCreateBitmap.recycle();
                f16611q = 3;
            } catch (Throwable unused) {
            }
        }
        if (f16611q == 0) {
            try {
                getClass().getClassLoader().loadClass("androidx.renderscript.RenderScript");
                com.github.mmin18.widget.b bVar = new com.github.mmin18.widget.b();
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                bVar.c(getContext(), bitmapCreateBitmap2, 4.0f);
                bVar.a();
                bitmapCreateBitmap2.recycle();
                f16611q = 1;
            } catch (Throwable unused2) {
            }
        }
        if (f16611q == 0) {
            try {
                getClass().getClassLoader().loadClass("androidx.renderscript.RenderScript");
                e eVar = new e();
                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                eVar.c(getContext(), bitmapCreateBitmap3, 4.0f);
                eVar.a();
                bitmapCreateBitmap3.recycle();
                f16611q = 2;
            } catch (Throwable unused3) {
            }
        }
        if (f16611q == 0) {
            f16611q = -1;
        }
        int i5 = f16611q;
        if (i5 == 1) {
            return new com.github.mmin18.widget.b();
        }
        if (i5 != 2) {
            return i5 != 3 ? new d() : new com.github.mmin18.widget.a();
        }
        return new e();
    }

    protected void j(Bitmap bitmap, Bitmap bitmap2) {
        this.f16616d.b(bitmap, bitmap2);
    }

    protected void k(Canvas canvas, Bitmap bitmap, int i5) {
        if (bitmap != null) {
            this.f16623k.right = bitmap.getWidth();
            this.f16623k.bottom = bitmap.getHeight();
            this.f16624l.right = getWidth();
            this.f16624l.bottom = getHeight();
            canvas.drawBitmap(bitmap, this.f16623k, this.f16624l, (Paint) null);
        }
        this.f16622j.setColor(i5);
        canvas.drawRect(this.f16624l, this.f16622j);
    }

    protected boolean l() {
        Bitmap bitmap;
        float f5 = this.f16615c;
        if (f5 == 0.0f) {
            m();
            return false;
        }
        float f6 = this.f16613a;
        float f7 = f5 / f6;
        if (f7 > 25.0f) {
            f6 = (f6 * f7) / 25.0f;
            f7 = 25.0f;
        }
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(1, (int) (width / f6));
        int iMax2 = Math.max(1, (int) (height / f6));
        boolean z4 = this.f16617e;
        if (this.f16620h == null || (bitmap = this.f16619g) == null || bitmap.getWidth() != iMax || this.f16619g.getHeight() != iMax2) {
            n();
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, config);
                this.f16618f = bitmapCreateBitmap;
                if (bitmapCreateBitmap == null) {
                    m();
                    return false;
                }
                this.f16620h = new Canvas(this.f16618f);
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMax, iMax2, config);
                this.f16619g = bitmapCreateBitmap2;
                if (bitmapCreateBitmap2 == null) {
                    m();
                    return false;
                }
                z4 = true;
            } catch (OutOfMemoryError unused) {
                m();
                return false;
            } catch (Throwable unused2) {
                m();
                return false;
            }
        }
        if (z4) {
            if (!this.f16616d.c(getContext(), this.f16618f, f7)) {
                return false;
            }
            this.f16617e = false;
        }
        return true;
    }

    protected void m() {
        n();
        this.f16616d.a();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        View activityDecorView = getActivityDecorView();
        this.f16625m = activityDecorView;
        if (activityDecorView == null) {
            this.f16626n = false;
            return;
        }
        activityDecorView.getViewTreeObserver().addOnPreDrawListener(this.f16627o);
        boolean z4 = this.f16625m.getRootView() != getRootView();
        this.f16626n = z4;
        if (z4) {
            this.f16625m.postInvalidate();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        View view = this.f16625m;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.f16627o);
        }
        m();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        k(canvas, this.f16619g, this.f16614b);
    }

    public void setBlurRadius(float f5) {
        if (this.f16615c != f5) {
            this.f16615c = f5;
            this.f16617e = true;
            invalidate();
        }
    }

    public void setDownsampleFactor(float f5) {
        if (f5 <= 0.0f) {
            throw new IllegalArgumentException("Downsample factor must be greater than 0.");
        }
        if (this.f16613a != f5) {
            this.f16613a = f5;
            this.f16617e = true;
            n();
            invalidate();
        }
    }

    public void setOverlayColor(int i5) {
        if (this.f16614b != i5) {
            this.f16614b = i5;
            invalidate();
        }
    }
}
