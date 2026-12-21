package Y4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.internal.k;
import com.google.android.material.internal.m;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import p151l5.d;
import p159m0.Q;
import p189o5.g;

/* JADX INFO: compiled from: BadgeDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a extends Drawable implements k.b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f13604n = R$style.Widget_MaterialComponents_Badge;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f13605o = R$attr.badgeStyle;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<Context> f13606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f13607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f13608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f13609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f13610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f13611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f13612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f13613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f13614i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f13615j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f13616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private WeakReference<View> f13617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private WeakReference<FrameLayout> f13618m;

    /* JADX INFO: renamed from: Y4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BadgeDrawable.java */
    class RunnableC0153a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f13619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FrameLayout f13620b;

        RunnableC0153a(View view, FrameLayout frameLayout) {
            this.f13619a = view;
            this.f13620b = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.y(this.f13619a, this.f13620b);
        }
    }

    private a(Context context, int i10, int i11, int i12, b.a aVar) {
        this.f13606a = new WeakReference<>(context);
        m.c(context);
        this.f13609d = new Rect();
        this.f13607b = new g();
        k kVar = new k(this);
        this.f13608c = kVar;
        kVar.e().setTextAlign(Paint.Align.CENTER);
        v(R$style.TextAppearance_MaterialComponents_Badge);
        this.f13610e = new b(context, i10, i11, i12, aVar);
        t();
    }

    private void A() {
        this.f13613h = ((int) Math.pow(10.0d, ((double) h()) - 1.0d)) - 1;
    }

    private void b(Context context, Rect rect, View view) {
        int iK = k();
        int iF = this.f13610e.f();
        if (iF == 8388691 || iF == 8388693) {
            this.f13612g = rect.bottom - iK;
        } else {
            this.f13612g = rect.top + iK;
        }
        if (i() <= 9) {
            float f10 = !l() ? this.f13610e.f13624c : this.f13610e.f13625d;
            this.f13614i = f10;
            this.f13616k = f10;
            this.f13615j = f10;
        } else {
            float f11 = this.f13610e.f13625d;
            this.f13614i = f11;
            this.f13616k = f11;
            this.f13615j = (this.f13608c.f(e()) / 2.0f) + this.f13610e.f13626e;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(l() ? R$dimen.mtrl_badge_text_horizontal_edge_offset : R$dimen.mtrl_badge_horizontal_edge_offset);
        int iJ = j();
        int iF2 = this.f13610e.f();
        if (iF2 == 8388659 || iF2 == 8388691) {
            this.f13611f = Q.y(view) == 0 ? (rect.left - this.f13615j) + dimensionPixelSize + iJ : ((rect.right + this.f13615j) - dimensionPixelSize) - iJ;
        } else {
            this.f13611f = Q.y(view) == 0 ? ((rect.right + this.f13615j) - dimensionPixelSize) - iJ : (rect.left - this.f13615j) + dimensionPixelSize + iJ;
        }
    }

    public static a c(Context context) {
        return new a(context, 0, f13605o, f13604n, null);
    }

    private void d(Canvas canvas) {
        Rect rect = new Rect();
        String strE = e();
        this.f13608c.e().getTextBounds(strE, 0, strE.length(), rect);
        canvas.drawText(strE, this.f13611f, this.f13612g + (rect.height() / 2), this.f13608c.e());
    }

    private String e() {
        if (i() <= this.f13613h) {
            return NumberFormat.getInstance(this.f13610e.o()).format(i());
        }
        Context context = this.f13606a.get();
        return context == null ? "" : String.format(this.f13610e.o(), context.getString(R$string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f13613h), "+");
    }

    private int j() {
        return (l() ? this.f13610e.k() : this.f13610e.l()) + this.f13610e.b();
    }

    private int k() {
        return (l() ? this.f13610e.p() : this.f13610e.q()) + this.f13610e.c();
    }

    private void m() {
        this.f13608c.e().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void n() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.f13610e.e());
        if (this.f13607b.x() != colorStateListValueOf) {
            this.f13607b.Z(colorStateListValueOf);
            invalidateSelf();
        }
    }

    private void o() {
        WeakReference<View> weakReference = this.f13617l;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = this.f13617l.get();
        WeakReference<FrameLayout> weakReference2 = this.f13618m;
        y(view, weakReference2 != null ? weakReference2.get() : null);
    }

    private void p() {
        this.f13608c.e().setColor(this.f13610e.g());
        invalidateSelf();
    }

    private void q() {
        A();
        this.f13608c.i(true);
        z();
        invalidateSelf();
    }

    private void r() {
        this.f13608c.i(true);
        z();
        invalidateSelf();
    }

    private void s() {
        boolean zS = this.f13610e.s();
        setVisible(zS, false);
        if (!c.f13645a || g() == null || zS) {
            return;
        }
        ((ViewGroup) g().getParent()).invalidate();
    }

    private void t() {
        q();
        r();
        m();
        n();
        p();
        o();
        z();
        s();
    }

    private void u(d dVar) {
        Context context;
        if (this.f13608c.d() == dVar || (context = this.f13606a.get()) == null) {
            return;
        }
        this.f13608c.h(dVar, context);
        z();
    }

    private void v(int i10) {
        Context context = this.f13606a.get();
        if (context == null) {
            return;
        }
        u(new d(context, i10));
    }

    private void w(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != R$id.mtrl_anchor_parent) {
            WeakReference<FrameLayout> weakReference = this.f13618m;
            if (weakReference == null || weakReference.get() != viewGroup) {
                x(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(R$id.mtrl_anchor_parent);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.f13618m = new WeakReference<>(frameLayout);
                frameLayout.post(new RunnableC0153a(view, frameLayout));
            }
        }
    }

    private static void x(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void z() {
        Context context = this.f13606a.get();
        WeakReference<View> weakReference = this.f13617l;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f13609d);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.f13618m;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null || c.f13645a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        b(context, rect2, view);
        c.d(this.f13609d, this.f13611f, this.f13612g, this.f13615j, this.f13616k);
        this.f13607b.W(this.f13614i);
        if (rect.equals(this.f13609d)) {
            return;
        }
        this.f13607b.setBounds(this.f13609d);
    }

    @Override // com.google.android.material.internal.k.b
    public void a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f13607b.draw(canvas);
        if (l()) {
            d(canvas);
        }
    }

    public CharSequence f() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!l()) {
            return this.f13610e.i();
        }
        if (this.f13610e.j() == 0 || (context = this.f13606a.get()) == null) {
            return null;
        }
        return i() <= this.f13613h ? context.getResources().getQuantityString(this.f13610e.j(), i(), Integer.valueOf(i())) : context.getString(this.f13610e.h(), Integer.valueOf(this.f13613h));
    }

    public FrameLayout g() {
        WeakReference<FrameLayout> weakReference = this.f13618m;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f13610e.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f13609d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f13609d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public int h() {
        return this.f13610e.m();
    }

    public int i() {
        if (l()) {
            return this.f13610e.n();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public boolean l() {
        return this.f13610e.r();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.k.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f13610e.u(i10);
        m();
    }

    public void y(View view, FrameLayout frameLayout) {
        this.f13617l = new WeakReference<>(view);
        boolean z10 = c.f13645a;
        if (z10 && frameLayout == null) {
            w(view);
        } else {
            this.f13618m = new WeakReference<>(frameLayout);
        }
        if (!z10) {
            x(view);
        }
        z();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
