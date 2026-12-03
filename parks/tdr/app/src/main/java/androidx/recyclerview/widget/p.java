package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: LinearSmoothScroller.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class p extends RecyclerView.A {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SuppressLint({"UnknownNullness"})
    protected PointF f12500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final DisplayMetrics f12501l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f12503n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final LinearInterpolator f12498i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final DecelerateInterpolator f12499j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f12502m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f12504o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f12505p = 0;

    @SuppressLint({"UnknownNullness"})
    public p(Context context) {
        this.f12501l = context.getResources().getDisplayMetrics();
    }

    private float A() {
        if (!this.f12502m) {
            this.f12503n = v(this.f12501l);
            this.f12502m = true;
        }
        return this.f12503n;
    }

    private int y(int i5, int i6) {
        int i7 = i5 - i6;
        if (i5 * i7 <= 0) {
            return 0;
        }
        return i7;
    }

    protected int B() {
        PointF pointF = this.f12500k;
        if (pointF == null) {
            return 0;
        }
        float f5 = pointF.y;
        if (f5 == 0.0f) {
            return 0;
        }
        return f5 > 0.0f ? 1 : -1;
    }

    @SuppressLint({"UnknownNullness"})
    protected void C(RecyclerView.A.a aVar) {
        PointF pointFA = a(f());
        if (pointFA == null || (pointFA.x == 0.0f && pointFA.y == 0.0f)) {
            aVar.b(f());
            r();
            return;
        }
        i(pointFA);
        this.f12500k = pointFA;
        this.f12504o = (int) (pointFA.x * 10000.0f);
        this.f12505p = (int) (pointFA.y * 10000.0f);
        aVar.d((int) (this.f12504o * 1.2f), (int) (this.f12505p * 1.2f), (int) (x(10000) * 1.2f), this.f12498i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    @SuppressLint({"UnknownNullness"})
    protected void l(int i5, int i6, RecyclerView.B b5, RecyclerView.A.a aVar) {
        if (c() == 0) {
            r();
            return;
        }
        this.f12504o = y(this.f12504o, i5);
        int iY = y(this.f12505p, i6);
        this.f12505p = iY;
        if (this.f12504o == 0 && iY == 0) {
            C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    protected void n() {
        this.f12505p = 0;
        this.f12504o = 0;
        this.f12500k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    @SuppressLint({"UnknownNullness"})
    protected void o(View view, RecyclerView.B b5, RecyclerView.A.a aVar) {
        int iT = t(view, z());
        int iU = u(view, B());
        int iW = w((int) Math.sqrt((iT * iT) + (iU * iU)));
        if (iW > 0) {
            aVar.d(-iT, -iU, iW, this.f12499j);
        }
    }

    public int s(int i5, int i6, int i7, int i8, int i9) {
        if (i9 == -1) {
            return i7 - i5;
        }
        if (i9 != 0) {
            if (i9 == 1) {
                return i8 - i6;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i10 = i7 - i5;
        if (i10 > 0) {
            return i10;
        }
        int i11 = i8 - i6;
        if (i11 < 0) {
            return i11;
        }
        return 0;
    }

    @SuppressLint({"UnknownNullness"})
    public int t(View view, int i5) {
        RecyclerView.p pVarE = e();
        if (pVarE == null || !pVarE.v()) {
            return 0;
        }
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        return s(pVarE.b0(view) - ((ViewGroup.MarginLayoutParams) qVar).leftMargin, pVarE.e0(view) + ((ViewGroup.MarginLayoutParams) qVar).rightMargin, pVarE.getPaddingLeft(), pVarE.v0() - pVarE.getPaddingRight(), i5);
    }

    @SuppressLint({"UnknownNullness"})
    public int u(View view, int i5) {
        RecyclerView.p pVarE = e();
        if (pVarE == null || !pVarE.w()) {
            return 0;
        }
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        return s(pVarE.f0(view) - ((ViewGroup.MarginLayoutParams) qVar).topMargin, pVarE.Z(view) + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin, pVarE.getPaddingTop(), pVarE.h0() - pVarE.getPaddingBottom(), i5);
    }

    @SuppressLint({"UnknownNullness"})
    protected float v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    protected int w(int i5) {
        return (int) Math.ceil(((double) x(i5)) / 0.3356d);
    }

    protected int x(int i5) {
        return (int) Math.ceil(Math.abs(i5) * A());
    }

    protected int z() {
        PointF pointF = this.f12500k;
        if (pointF == null) {
            return 0;
        }
        float f5 = pointF.x;
        if (f5 == 0.0f) {
            return 0;
        }
        return f5 > 0.0f ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    protected void m() {
    }
}
