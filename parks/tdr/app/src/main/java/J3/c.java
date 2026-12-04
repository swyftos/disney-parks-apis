package J3;

import R3.k;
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
import p116x3.l;

/* JADX INFO: compiled from: GifDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c extends Drawable implements g.b, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f1431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f1439i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f1440j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<Y1.a> f1441k;

    /* JADX INFO: compiled from: GifDrawable.java */
    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f1442a;

        a(g gVar) {
            this.f1442a = gVar;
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

    public c(Context context, p111w3.a aVar, l<Bitmap> lVar, int i5, int i6, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.c.d(context), aVar, i5, i6, lVar, bitmap)));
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
        if (this.f1440j == null) {
            this.f1440j = new Rect();
        }
        return this.f1440j;
    }

    private Paint h() {
        if (this.f1439i == null) {
            this.f1439i = new Paint(2);
        }
        return this.f1439i;
    }

    private void j() {
        List<Y1.a> list = this.f1441k;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.f1441k.get(i5).a(this);
            }
        }
    }

    private void l() {
        this.f1436f = 0;
    }

    private void n() {
        k.a(!this.f1434d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f1431a.f1442a.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f1432b) {
                return;
            }
            this.f1432b = true;
            this.f1431a.f1442a.r(this);
            invalidateSelf();
        }
    }

    private void o() {
        this.f1432b = false;
        this.f1431a.f1442a.s(this);
    }

    @Override // J3.g.b
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f1436f++;
        }
        int i5 = this.f1437g;
        if (i5 == -1 || this.f1436f < i5) {
            return;
        }
        j();
        stop();
    }

    public ByteBuffer c() {
        return this.f1431a.f1442a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f1434d) {
            return;
        }
        if (this.f1438h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f1438h = false;
        }
        canvas.drawBitmap(this.f1431a.f1442a.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f1431a.f1442a.e();
    }

    public int f() {
        return this.f1431a.f1442a.f();
    }

    public int g() {
        return this.f1431a.f1442a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f1431a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f1431a.f1442a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f1431a.f1442a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f1431a.f1442a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f1432b;
    }

    public void k() {
        this.f1434d = true;
        this.f1431a.f1442a.a();
    }

    public void m(l<Bitmap> lVar, Bitmap bitmap) {
        this.f1431a.f1442a.o(lVar, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f1438h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        h().setAlpha(i5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z4, boolean z5) {
        k.a(!this.f1434d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f1435e = z4;
        if (!z4) {
            o();
        } else if (this.f1433c) {
            n();
        }
        return super.setVisible(z4, z5);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f1433c = true;
        l();
        if (this.f1435e) {
            n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f1433c = false;
        o();
    }

    c(a aVar) {
        this.f1435e = true;
        this.f1437g = -1;
        this.f1431a = (a) k.d(aVar);
    }
}
