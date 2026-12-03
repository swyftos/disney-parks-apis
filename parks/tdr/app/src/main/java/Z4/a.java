package Z4;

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
import n0.Q;
import p034m5.d;
import p043p5.g;

/* JADX INFO: compiled from: BadgeDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a extends Drawable implements k.b {
    private static final int n = R$style.Widget_MaterialComponents_Badge;
    private static final int o = R$attr.badgeStyle;
    private final WeakReference<Context> a;
    private final g b;
    private final k c;
    private final Rect d;
    private final b e;
    private float f;
    private float g;
    private int h;
    private float i;
    private float j;
    private float k;
    private WeakReference<View> l;
    private WeakReference<FrameLayout> m;

    /* JADX INFO: renamed from: Z4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BadgeDrawable.java */
    class RunnableC0043a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ FrameLayout b;

        RunnableC0043a(View view, FrameLayout frameLayout) {
            this.a = view;
            this.b = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.y(this.a, this.b);
        }
    }

    private a(Context context, int i, int i2, int i3, b.a aVar) {
        this.a = new WeakReference<>(context);
        m.c(context);
        this.d = new Rect();
        this.b = new g();
        k kVar = new k(this);
        this.c = kVar;
        kVar.e().setTextAlign(Paint.Align.CENTER);
        v(R$style.TextAppearance_MaterialComponents_Badge);
        this.e = new b(context, i, i2, i3, aVar);
        t();
    }

    private void A() {
        this.h = ((int) Math.pow(10.0d, ((double) h()) - 1.0d)) - 1;
    }

    private void b(Context context, Rect rect, View view) {
        int iK = k();
        int iF = this.e.f();
        if (iF == 8388691 || iF == 8388693) {
            this.g = rect.bottom - iK;
        } else {
            this.g = rect.top + iK;
        }
        if (i() <= 9) {
            float f = !l() ? this.e.c : this.e.d;
            this.i = f;
            this.k = f;
            this.j = f;
        } else {
            float f2 = this.e.d;
            this.i = f2;
            this.k = f2;
            this.j = (this.c.f(e()) / 2.0f) + this.e.e;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(l() ? R$dimen.mtrl_badge_text_horizontal_edge_offset : R$dimen.mtrl_badge_horizontal_edge_offset);
        int iJ = j();
        int iF2 = this.e.f();
        if (iF2 == 8388659 || iF2 == 8388691) {
            this.f = Q.y(view) == 0 ? (rect.left - this.j) + dimensionPixelSize + iJ : ((rect.right + this.j) - dimensionPixelSize) - iJ;
        } else {
            this.f = Q.y(view) == 0 ? ((rect.right + this.j) - dimensionPixelSize) - iJ : (rect.left - this.j) + dimensionPixelSize + iJ;
        }
    }

    public static a c(Context context) {
        return new a(context, 0, o, n, null);
    }

    private void d(Canvas canvas) {
        Rect rect = new Rect();
        String strE = e();
        this.c.e().getTextBounds(strE, 0, strE.length(), rect);
        canvas.drawText(strE, this.f, this.g + (rect.height() / 2), this.c.e());
    }

    private String e() {
        if (i() <= this.h) {
            return NumberFormat.getInstance(this.e.o()).format(i());
        }
        Context context = this.a.get();
        return context == null ? "" : String.format(this.e.o(), context.getString(R$string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.h), "+");
    }

    private int j() {
        return (l() ? this.e.k() : this.e.l()) + this.e.b();
    }

    private int k() {
        return (l() ? this.e.p() : this.e.q()) + this.e.c();
    }

    private void m() {
        this.c.e().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void n() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.e.e());
        if (this.b.x() != colorStateListValueOf) {
            this.b.Z(colorStateListValueOf);
            invalidateSelf();
        }
    }

    private void o() {
        WeakReference<View> weakReference = this.l;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = this.l.get();
        WeakReference<FrameLayout> weakReference2 = this.m;
        y(view, weakReference2 != null ? weakReference2.get() : null);
    }

    private void p() {
        this.c.e().setColor(this.e.g());
        invalidateSelf();
    }

    private void q() {
        A();
        this.c.i(true);
        z();
        invalidateSelf();
    }

    private void r() {
        this.c.i(true);
        z();
        invalidateSelf();
    }

    private void s() {
        boolean zS = this.e.s();
        setVisible(zS, false);
        if (!c.a || g() == null || zS) {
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
        if (this.c.d() == dVar || (context = this.a.get()) == null) {
            return;
        }
        this.c.h(dVar, context);
        z();
    }

    private void v(int i) {
        Context context = this.a.get();
        if (context == null) {
            return;
        }
        u(new d(context, i));
    }

    private void w(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != R$id.mtrl_anchor_parent) {
            WeakReference<FrameLayout> weakReference = this.m;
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
                this.m = new WeakReference<>(frameLayout);
                frameLayout.post(new RunnableC0043a(view, frameLayout));
            }
        }
    }

    private static void x(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void z() {
        Context context = this.a.get();
        WeakReference<View> weakReference = this.l;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.d);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.m;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null || c.a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        b(context, rect2, view);
        c.d(this.d, this.f, this.g, this.j, this.k);
        this.b.W(this.i);
        if (rect.equals(this.d)) {
            return;
        }
        this.b.setBounds(this.d);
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
        this.b.draw(canvas);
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
            return this.e.i();
        }
        if (this.e.j() == 0 || (context = this.a.get()) == null) {
            return null;
        }
        return i() <= this.h ? context.getResources().getQuantityString(this.e.j(), i(), Integer.valueOf(i())) : context.getString(this.e.h(), Integer.valueOf(this.h));
    }

    public FrameLayout g() {
        WeakReference<FrameLayout> weakReference = this.m;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.e.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public int h() {
        return this.e.m();
    }

    public int i() {
        if (l()) {
            return this.e.n();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public boolean l() {
        return this.e.r();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.k.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.e.u(i);
        m();
    }

    public void y(View view, FrameLayout frameLayout) {
        this.l = new WeakReference<>(view);
        boolean z = c.a;
        if (z && frameLayout == null) {
            w(view);
        } else {
            this.m = new WeakReference<>(frameLayout);
        }
        if (!z) {
            x(view);
        }
        z();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
