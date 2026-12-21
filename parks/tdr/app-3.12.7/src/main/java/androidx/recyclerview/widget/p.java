package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* JADX INFO: compiled from: LinearSmoothScroller.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class p extends RecyclerView.A {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SuppressLint({"UnknownNullness"})
    protected PointF f21852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final DisplayMetrics f21853l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f21855n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final LinearInterpolator f21850i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final DecelerateInterpolator f21851j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f21854m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f21856o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f21857p = 0;

    @SuppressLint({"UnknownNullness"})
    public p(Context context) {
        this.f21853l = context.getResources().getDisplayMetrics();
    }

    private float A() {
        if (!this.f21854m) {
            this.f21855n = v(this.f21853l);
            this.f21854m = true;
        }
        return this.f21855n;
    }

    private int y(int i10, int i11) {
        int i12 = i10 - i11;
        if (i10 * i12 <= 0) {
            return 0;
        }
        return i12;
    }

    protected int B() {
        PointF pointF = this.f21852k;
        if (pointF == null) {
            return 0;
        }
        float f10 = pointF.y;
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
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
        this.f21852k = pointFA;
        this.f21856o = (int) (pointFA.x * 10000.0f);
        this.f21857p = (int) (pointFA.y * 10000.0f);
        aVar.d((int) (this.f21856o * 1.2f), (int) (this.f21857p * 1.2f), (int) (x(ModuleDescriptor.MODULE_VERSION) * 1.2f), this.f21850i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    @SuppressLint({"UnknownNullness"})
    protected void l(int i10, int i11, RecyclerView.B b10, RecyclerView.A.a aVar) {
        if (c() == 0) {
            r();
            return;
        }
        this.f21856o = y(this.f21856o, i10);
        int iY = y(this.f21857p, i11);
        this.f21857p = iY;
        if (this.f21856o == 0 && iY == 0) {
            C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    protected void n() {
        this.f21857p = 0;
        this.f21856o = 0;
        this.f21852k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    @SuppressLint({"UnknownNullness"})
    protected void o(View view, RecyclerView.B b10, RecyclerView.A.a aVar) {
        int iT = t(view, z());
        int iU = u(view, B());
        int iW = w((int) Math.sqrt((iT * iT) + (iU * iU)));
        if (iW > 0) {
            aVar.d(-iT, -iU, iW, this.f21851j);
        }
    }

    public int s(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == -1) {
            return i12 - i10;
        }
        if (i14 != 0) {
            if (i14 == 1) {
                return i13 - i11;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i15 = i12 - i10;
        if (i15 > 0) {
            return i15;
        }
        int i16 = i13 - i11;
        if (i16 < 0) {
            return i16;
        }
        return 0;
    }

    @SuppressLint({"UnknownNullness"})
    public int t(View view, int i10) {
        RecyclerView.p pVarE = e();
        if (pVarE == null || !pVarE.v()) {
            return 0;
        }
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        return s(pVarE.b0(view) - ((ViewGroup.MarginLayoutParams) qVar).leftMargin, pVarE.e0(view) + ((ViewGroup.MarginLayoutParams) qVar).rightMargin, pVarE.getPaddingLeft(), pVarE.v0() - pVarE.getPaddingRight(), i10);
    }

    @SuppressLint({"UnknownNullness"})
    public int u(View view, int i10) {
        RecyclerView.p pVarE = e();
        if (pVarE == null || !pVarE.w()) {
            return 0;
        }
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        return s(pVarE.f0(view) - ((ViewGroup.MarginLayoutParams) qVar).topMargin, pVarE.Z(view) + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin, pVarE.getPaddingTop(), pVarE.h0() - pVarE.getPaddingBottom(), i10);
    }

    @SuppressLint({"UnknownNullness"})
    protected float v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    protected int w(int i10) {
        return (int) Math.ceil(((double) x(i10)) / 0.3356d);
    }

    protected int x(int i10) {
        return (int) Math.ceil(Math.abs(i10) * A());
    }

    protected int z() {
        PointF pointF = this.f21852k;
        if (pointF == null) {
            return 0;
        }
        float f10 = pointF.x;
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    protected void m() {
    }
}
