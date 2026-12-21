package I3;

import Q3.k;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.nio.ByteBuffer;
import java.util.List;
import p291w3.l;

/* JADX INFO: compiled from: GifDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c extends Drawable implements g.b, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f2742i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f2743j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<X1.a> f2744k;

    /* JADX INFO: compiled from: GifDrawable.java */
    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f2745a;

        a(g gVar) {
            this.f2745a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    public c(Context context, p278v3.a aVar, l<Bitmap> lVar, int i10, int i11, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.c.d(context), aVar, i10, i11, lVar, bitmap)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect d() {
        if (this.f2743j == null) {
            this.f2743j = new Rect();
        }
        return this.f2743j;
    }

    private Paint h() {
        if (this.f2742i == null) {
            this.f2742i = new Paint(2);
        }
        return this.f2742i;
    }

    private void j() {
        List<X1.a> list = this.f2744k;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f2744k.get(i10).a(this);
            }
        }
    }

    private void l() {
        this.f2739f = 0;
    }

    private void n() {
        k.a(!this.f2737d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f2734a.f2745a.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f2735b) {
                return;
            }
            this.f2735b = true;
            this.f2734a.f2745a.r(this);
            invalidateSelf();
        }
    }

    private void o() {
        this.f2735b = false;
        this.f2734a.f2745a.s(this);
    }

    @Override // I3.g.b
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f2739f++;
        }
        int i10 = this.f2740g;
        if (i10 == -1 || this.f2739f < i10) {
            return;
        }
        j();
        stop();
    }

    public ByteBuffer c() {
        return this.f2734a.f2745a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f2737d) {
            return;
        }
        if (this.f2741h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f2741h = false;
        }
        canvas.drawBitmap(this.f2734a.f2745a.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f2734a.f2745a.e();
    }

    public int f() {
        return this.f2734a.f2745a.f();
    }

    public int g() {
        return this.f2734a.f2745a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f2734a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2734a.f2745a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f2734a.f2745a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f2734a.f2745a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f2735b;
    }

    public void k() {
        this.f2737d = true;
        this.f2734a.f2745a.a();
    }

    public void m(l<Bitmap> lVar, Bitmap bitmap) {
        this.f2734a.f2745a.o(lVar, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f2741h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        h().setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        k.a(!this.f2737d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f2738e = z10;
        if (!z10) {
            o();
        } else if (this.f2736c) {
            n();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f2736c = true;
        l();
        if (this.f2738e) {
            n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f2736c = false;
        o();
    }

    c(a aVar) {
        this.f2738e = true;
        this.f2740g = -1;
        this.f2734a = (a) k.d(aVar);
    }
}
