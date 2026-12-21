package androidx.constraintlayout.widget;

import X.j;
import X.k;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static h f17347x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SparseArray<View> f17348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<androidx.constraintlayout.widget.b> f17349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected X.f f17350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f17355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f17357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected androidx.constraintlayout.widget.c f17358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17359l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HashMap<String, Integer> f17360m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f17361n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f17362o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f17363p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f17364q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f17365r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f17366s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private SparseArray<X.e> f17367t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    c f17368u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f17369v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f17370w;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17371a;

        static {
            int[] iArr = new int[X.e.b.values().length];
            f17371a = iArr;
            try {
                iArr[X.e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17371a[X.e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17371a[X.e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17371a[X.e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class c implements Y.b.InterfaceC0151b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f17448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f17449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f17450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f17451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f17452e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f17453f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f17454g;

        public c(ConstraintLayout constraintLayout) {
            this.f17448a = constraintLayout;
        }

        private boolean d(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i12 == size;
            }
            return false;
        }

        @Override // Y.b.InterfaceC0151b
        public final void a() {
            int childCount = this.f17448a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.f17448a.getChildAt(i10);
                if (childAt instanceof g) {
                    ((g) childAt).a(this.f17448a);
                }
            }
            int size = this.f17448a.f17349b.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((androidx.constraintlayout.widget.b) this.f17448a.f17349b.get(i11)).p(this.f17448a);
                }
            }
        }

        @Override // Y.b.InterfaceC0151b
        @SuppressLint({"WrongCall"})
        public final void b(X.e eVar, Y.b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i10;
            if (eVar == null) {
                return;
            }
            if (eVar.T() == 8 && !eVar.h0()) {
                aVar.f13466e = 0;
                aVar.f13467f = 0;
                aVar.f13468g = 0;
                return;
            }
            if (eVar.I() == null) {
                return;
            }
            X.e.b bVar = aVar.f13462a;
            X.e.b bVar2 = aVar.f13463b;
            int i11 = aVar.f13464c;
            int i12 = aVar.f13465d;
            int i13 = this.f17449b + this.f17450c;
            int i14 = this.f17451d;
            View view = (View) eVar.q();
            int[] iArr = a.f17371a;
            int i15 = iArr[bVar.ordinal()];
            if (i15 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            } else if (i15 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f17453f, i14, -2);
            } else if (i15 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f17453f, i14 + eVar.z(), -1);
            } else if (i15 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f17453f, i14, -2);
                boolean z10 = eVar.f12943w == 1;
                int i16 = aVar.f13471j;
                if (i16 == Y.b.a.f13460l || i16 == Y.b.a.f13461m) {
                    boolean z11 = view.getMeasuredHeight() == eVar.v();
                    if (aVar.f13471j == Y.b.a.f13461m || !z10 || ((z10 && z11) || (view instanceof g) || eVar.l0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.U(), 1073741824);
                    }
                }
            }
            int i17 = iArr[bVar2.ordinal()];
            if (i17 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else if (i17 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f17454g, i13, -2);
            } else if (i17 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f17454g, i13 + eVar.S(), -1);
            } else if (i17 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f17454g, i13, -2);
                boolean z12 = eVar.f12945x == 1;
                int i18 = aVar.f13471j;
                if (i18 == Y.b.a.f13460l || i18 == Y.b.a.f13461m) {
                    boolean z13 = view.getMeasuredWidth() == eVar.U();
                    if (aVar.f13471j == Y.b.a.f13461m || !z12 || ((z12 && z13) || (view instanceof g) || eVar.m0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                    }
                }
            }
            X.f fVar = (X.f) eVar.I();
            if (fVar != null && j.b(ConstraintLayout.this.f17356i, 256) && view.getMeasuredWidth() == eVar.U() && view.getMeasuredWidth() < fVar.U() && view.getMeasuredHeight() == eVar.v() && view.getMeasuredHeight() < fVar.v() && view.getBaseline() == eVar.n() && !eVar.k0() && d(eVar.A(), iMakeMeasureSpec, eVar.U()) && d(eVar.B(), iMakeMeasureSpec2, eVar.v())) {
                aVar.f13466e = eVar.U();
                aVar.f13467f = eVar.v();
                aVar.f13468g = eVar.n();
                return;
            }
            X.e.b bVar3 = X.e.b.MATCH_CONSTRAINT;
            boolean z14 = bVar == bVar3;
            boolean z15 = bVar2 == bVar3;
            X.e.b bVar4 = X.e.b.MATCH_PARENT;
            boolean z16 = bVar2 == bVar4 || bVar2 == X.e.b.FIXED;
            boolean z17 = bVar == bVar4 || bVar == X.e.b.FIXED;
            boolean z18 = z14 && eVar.f12906d0 > 0.0f;
            boolean z19 = z15 && eVar.f12906d0 > 0.0f;
            if (view == null) {
                return;
            }
            b bVar5 = (b) view.getLayoutParams();
            int i19 = aVar.f13471j;
            if (i19 != Y.b.a.f13460l && i19 != Y.b.a.f13461m && z14 && eVar.f12943w == 0 && z15 && eVar.f12945x == 0) {
                i10 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof i) && (eVar instanceof k)) {
                    ((i) view).t((k) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                eVar.S0(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i20 = eVar.f12949z;
                iMax = i20 > 0 ? Math.max(i20, measuredWidth) : measuredWidth;
                int i21 = eVar.f12863A;
                if (i21 > 0) {
                    iMax = Math.min(i21, iMax);
                }
                int i22 = eVar.f12867C;
                iMax2 = i22 > 0 ? Math.max(i22, measuredHeight) : measuredHeight;
                boolean z20 = z17;
                int i23 = eVar.f12869D;
                if (i23 > 0) {
                    iMax2 = Math.min(i23, iMax2);
                }
                if (!j.b(ConstraintLayout.this.f17356i, 1)) {
                    if (z18 && z16) {
                        iMax = (int) ((iMax2 * eVar.f12906d0) + 0.5f);
                    } else if (z19 && z20) {
                        iMax2 = (int) ((iMax / eVar.f12906d0) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    eVar.S0(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i10 = -1;
            }
            boolean z21 = baseline != i10;
            aVar.f13470i = (iMax == aVar.f13464c && iMax2 == aVar.f13465d) ? false : true;
            if (bVar5.f17411g0) {
                z21 = true;
            }
            if (z21 && baseline != -1 && eVar.n() != baseline) {
                aVar.f13470i = true;
            }
            aVar.f13466e = iMax;
            aVar.f13467f = iMax2;
            aVar.f13469h = z21;
            aVar.f13468g = baseline;
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f17449b = i12;
            this.f17450c = i13;
            this.f17451d = i14;
            this.f17452e = i15;
            this.f17453f = i10;
            this.f17454g = i11;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17348a = new SparseArray<>();
        this.f17349b = new ArrayList<>(4);
        this.f17350c = new X.f();
        this.f17351d = 0;
        this.f17352e = 0;
        this.f17353f = Integer.MAX_VALUE;
        this.f17354g = Integer.MAX_VALUE;
        this.f17355h = true;
        this.f17356i = 257;
        this.f17357j = null;
        this.f17358k = null;
        this.f17359l = -1;
        this.f17360m = new HashMap<>();
        this.f17361n = -1;
        this.f17362o = -1;
        this.f17363p = -1;
        this.f17364q = -1;
        this.f17365r = 0;
        this.f17366s = 0;
        this.f17367t = new SparseArray<>();
        this.f17368u = new c(this);
        this.f17369v = 0;
        this.f17370w = 0;
        w(attributeSet, 0, 0);
    }

    private void C() {
        ConstraintLayout constraintLayout;
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            X.e eVarV = v(getChildAt(i10));
            if (eVarV != null) {
                eVarV.r0();
            }
        }
        if (zIsInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    D(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    t(childAt.getId()).z0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f17359l != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = getChildAt(i12);
                if (childAt2.getId() == this.f17359l && (childAt2 instanceof e)) {
                    this.f17357j = ((e) childAt2).getConstraintSet();
                }
            }
        }
        d dVar = this.f17357j;
        if (dVar != null) {
            dVar.d(this, true);
        }
        this.f17350c.r1();
        int size = this.f17349b.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.f17349b.get(i13).r(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt3 = getChildAt(i14);
            if (childAt3 instanceof g) {
                ((g) childAt3).b(this);
            }
        }
        this.f17367t.clear();
        this.f17367t.put(0, this.f17350c);
        this.f17367t.put(getId(), this.f17350c);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt4 = getChildAt(i15);
            this.f17367t.put(childAt4.getId(), v(childAt4));
        }
        int i16 = 0;
        while (i16 < childCount) {
            View childAt5 = this.getChildAt(i16);
            X.e eVarV2 = this.v(childAt5);
            if (eVarV2 == null) {
                constraintLayout = this;
            } else {
                b bVar = (b) childAt5.getLayoutParams();
                this.f17350c.b(eVarV2);
                constraintLayout = this;
                constraintLayout.l(zIsInEditMode, childAt5, eVarV2, bVar, this.f17367t);
            }
            i16++;
            this = constraintLayout;
        }
    }

    private void F(X.e eVar, b bVar, SparseArray<X.e> sparseArray, int i10, X.d.b bVar2) {
        View view = this.f17348a.get(i10);
        X.e eVar2 = sparseArray.get(i10);
        if (eVar2 == null || view == null || !(view.getLayoutParams() instanceof b)) {
            return;
        }
        bVar.f17411g0 = true;
        X.d.b bVar3 = X.d.b.BASELINE;
        if (bVar2 == bVar3) {
            b bVar4 = (b) view.getLayoutParams();
            bVar4.f17411g0 = true;
            bVar4.f17441v0.H0(true);
        }
        eVar.m(bVar3).a(eVar2.m(bVar2), bVar.f17375D, bVar.f17374C, true);
        eVar.H0(true);
        eVar.m(X.d.b.TOP).p();
        eVar.m(X.d.b.BOTTOM).p();
    }

    private boolean G() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            C();
        }
        return z10;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static h getSharedValues() {
        if (f17347x == null) {
            f17347x = new h();
        }
        return f17347x;
    }

    private final X.e t(int i10) {
        if (i10 == 0) {
            return this.f17350c;
        }
        View viewFindViewById = this.f17348a.get(i10);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i10)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f17350c;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((b) viewFindViewById.getLayoutParams()).f17441v0;
    }

    private void w(AttributeSet attributeSet, int i10, int i11) {
        this.f17350c.y0(this);
        this.f17350c.R1(this.f17368u);
        this.f17348a.put(getId(), this);
        this.f17357j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == R$styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.f17351d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17351d);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.f17352e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17352e);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.f17353f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17353f);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.f17354g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17354g);
                } else if (index == R$styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.f17356i = typedArrayObtainStyledAttributes.getInt(index, this.f17356i);
                } else if (index == R$styleable.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            z(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f17358k = null;
                        }
                    }
                } else if (index == R$styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        d dVar = new d();
                        this.f17357j = dVar;
                        dVar.o(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f17357j = null;
                    }
                    this.f17359l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f17350c.S1(this.f17356i);
    }

    private void y() {
        this.f17355h = true;
        this.f17361n = -1;
        this.f17362o = -1;
        this.f17363p = -1;
        this.f17364q = -1;
        this.f17365r = 0;
        this.f17366s = 0;
    }

    protected void A(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.f17368u;
        int i14 = cVar.f17452e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f17451d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.f17353f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f17354g, iResolveSizeAndState2);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f17361n = iMin;
        this.f17362o = iMin2;
    }

    protected void B(X.f fVar, int i10, int i11, int i12) {
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i14 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.f17368u.c(i11, i12, iMax, iMax2, paddingWidth, i14);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (x()) {
                i13 = iMax4;
            }
            int i15 = size - paddingWidth;
            int i16 = size2 - i14;
            E(fVar, mode, i15, mode2, i16);
            fVar.N1(i10, mode, i15, mode2, i16, this.f17361n, this.f17362o, i13, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i13 = iMax3;
        int i17 = size - paddingWidth;
        int i18 = size2 - i14;
        E(fVar, mode, i17, mode2, i18);
        fVar.N1(i10, mode, i17, mode2, i18, this.f17361n, this.f17362o, i13, iMax);
    }

    public void D(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f17360m == null) {
                this.f17360m = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f17360m.put(strSubstring, num);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 X.e$b) = (r2v3 X.e$b), (r2v0 X.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    protected void E(X.f fVar, int i10, int i11, int i12, int i13) {
        X.e.b bVar;
        c cVar = this.f17368u;
        int i14 = cVar.f17452e;
        int i15 = cVar.f17451d;
        X.e.b bVar2 = X.e.b.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            bVar = X.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f17351d);
            }
        } else if (i10 == 0) {
            bVar = X.e.b.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.f17351d) : 0;
        } else if (i10 != 1073741824) {
            bVar = bVar2;
        } else {
            i11 = Math.min(this.f17353f - i15, i11);
            bVar = bVar2;
        }
        if (i12 == Integer.MIN_VALUE) {
            bVar2 = X.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f17352e);
            }
        } else if (i12 == 0) {
            bVar2 = X.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f17352e);
            } else {
                i13 = 0;
            }
        } else if (i12 != 1073741824) {
            i13 = 0;
        } else {
            i13 = Math.min(this.f17354g - i14, i13);
        }
        if (i11 != fVar.U() || i13 != fVar.v()) {
            fVar.J1();
        }
        fVar.j1(0);
        fVar.k1(0);
        fVar.U0(this.f17353f - i15);
        fVar.T0(this.f17354g - i14);
        fVar.X0(0);
        fVar.W0(0);
        fVar.M0(bVar);
        fVar.h1(i11);
        fVar.d1(bVar2);
        fVar.I0(i13);
        fVar.X0(this.f17351d - i15);
        fVar.W0(this.f17352e - i14);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f17349b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.f17349b.get(i10).q(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void forceLayout() {
        y();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.f17354g;
    }

    public int getMaxWidth() {
        return this.f17353f;
    }

    public int getMinHeight() {
        return this.f17352e;
    }

    public int getMinWidth() {
        return this.f17351d;
    }

    public int getOptimizationLevel() {
        return this.f17350c.G1();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb2 = new StringBuilder();
        if (this.f17350c.f12927o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.f17350c.f12927o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.f17350c.f12927o = "parent";
            }
        }
        if (this.f17350c.r() == null) {
            X.f fVar = this.f17350c;
            fVar.z0(fVar.f12927o);
            Log.v("ConstraintLayout", " setDebugName " + this.f17350c.r());
        }
        for (X.e eVar : this.f17350c.o1()) {
            View view = (View) eVar.q();
            if (view != null) {
                if (eVar.f12927o == null && (id = view.getId()) != -1) {
                    eVar.f12927o = getContext().getResources().getResourceEntryName(id);
                }
                if (eVar.r() == null) {
                    eVar.z0(eVar.f12927o);
                    Log.v("ConstraintLayout", " setDebugName " + eVar.r());
                }
            }
        }
        this.f17350c.M(sb2);
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    protected void l(boolean z10, View view, X.e eVar, b bVar, SparseArray<X.e> sparseArray) {
        X.e eVar2;
        X.e eVar3;
        X.e eVar4;
        X.e eVar5;
        b bVar2;
        X.e eVar6;
        float f10;
        int i10;
        bVar.a();
        bVar.f17443w0 = false;
        eVar.g1(view.getVisibility());
        if (bVar.f17417j0) {
            eVar.Q0(true);
            eVar.g1(8);
        }
        eVar.y0(view);
        if (view instanceof androidx.constraintlayout.widget.b) {
            ((androidx.constraintlayout.widget.b) view).n(eVar, this.f17350c.L1());
        }
        if (bVar.f17413h0) {
            X.g gVar = (X.g) eVar;
            int i11 = bVar.f17435s0;
            int i12 = bVar.f17437t0;
            float f11 = bVar.f17439u0;
            if (f11 != -1.0f) {
                gVar.w1(f11);
                return;
            } else if (i11 != -1) {
                gVar.u1(i11);
                return;
            } else {
                if (i12 != -1) {
                    gVar.v1(i12);
                    return;
                }
                return;
            }
        }
        int i13 = bVar.f17421l0;
        int i14 = bVar.f17423m0;
        int i15 = bVar.f17425n0;
        int i16 = bVar.f17427o0;
        int i17 = bVar.f17429p0;
        int i18 = bVar.f17431q0;
        float f12 = bVar.f17433r0;
        int i19 = bVar.f17428p;
        if (i19 != -1) {
            X.e eVar7 = sparseArray.get(i19);
            if (eVar7 != null) {
                eVar.j(eVar7, bVar.f17432r, bVar.f17430q);
            }
            eVar6 = eVar;
            bVar2 = bVar;
        } else {
            if (i13 != -1) {
                X.e eVar8 = sparseArray.get(i13);
                if (eVar8 != null) {
                    X.d.b bVar3 = X.d.b.LEFT;
                    eVar.c0(bVar3, eVar8, bVar3, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
                }
            } else if (i14 != -1 && (eVar2 = sparseArray.get(i14)) != null) {
                eVar.c0(X.d.b.LEFT, eVar2, X.d.b.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
            }
            if (i15 != -1) {
                X.e eVar9 = sparseArray.get(i15);
                if (eVar9 != null) {
                    eVar.c0(X.d.b.RIGHT, eVar9, X.d.b.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
                }
            } else if (i16 != -1 && (eVar3 = sparseArray.get(i16)) != null) {
                X.d.b bVar4 = X.d.b.RIGHT;
                eVar.c0(bVar4, eVar3, bVar4, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
            }
            int i20 = bVar.f17414i;
            if (i20 != -1) {
                X.e eVar10 = sparseArray.get(i20);
                if (eVar10 != null) {
                    X.d.b bVar5 = X.d.b.TOP;
                    eVar.c0(bVar5, eVar10, bVar5, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f17444x);
                }
            } else {
                int i21 = bVar.f17416j;
                if (i21 != -1 && (eVar4 = sparseArray.get(i21)) != null) {
                    eVar.c0(X.d.b.TOP, eVar4, X.d.b.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f17444x);
                }
            }
            int i22 = bVar.f17418k;
            if (i22 != -1) {
                X.e eVar11 = sparseArray.get(i22);
                if (eVar11 != null) {
                    eVar.c0(X.d.b.BOTTOM, eVar11, X.d.b.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f17446z);
                }
            } else {
                int i23 = bVar.f17420l;
                if (i23 != -1 && (eVar5 = sparseArray.get(i23)) != null) {
                    X.d.b bVar6 = X.d.b.BOTTOM;
                    eVar.c0(bVar6, eVar5, bVar6, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f17446z);
                }
            }
            int i24 = bVar.f17422m;
            if (i24 != -1) {
                bVar2 = bVar;
                F(eVar, bVar2, sparseArray, i24, X.d.b.BASELINE);
            } else {
                bVar2 = bVar;
                int i25 = bVar2.f17424n;
                if (i25 != -1) {
                    F(eVar, bVar2, sparseArray, i25, X.d.b.TOP);
                } else {
                    int i26 = bVar2.f17426o;
                    if (i26 != -1) {
                        F(eVar, bVar2, sparseArray, i26, X.d.b.BOTTOM);
                        eVar6 = eVar;
                    }
                    if (f12 >= 0.0f) {
                        eVar6.J0(f12);
                    }
                    f10 = bVar2.f17379H;
                    if (f10 >= 0.0f) {
                        eVar6.a1(f10);
                    }
                }
            }
            eVar6 = eVar;
            if (f12 >= 0.0f) {
                eVar6.J0(f12);
            }
            f10 = bVar2.f17379H;
            if (f10 >= 0.0f) {
                eVar6.a1(f10);
            }
        }
        if (z10 && ((i10 = bVar2.f17395X) != -1 || bVar2.f17396Y != -1)) {
            eVar6.Y0(i10, bVar2.f17396Y);
        }
        if (bVar2.f17407e0) {
            eVar6.M0(X.e.b.FIXED);
            eVar6.h1(((ViewGroup.MarginLayoutParams) bVar2).width);
            if (((ViewGroup.MarginLayoutParams) bVar2).width == -2) {
                eVar6.M0(X.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).width == -1) {
            if (bVar2.f17399a0) {
                eVar6.M0(X.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.M0(X.e.b.MATCH_PARENT);
            }
            eVar6.m(X.d.b.LEFT).f12848g = ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
            eVar6.m(X.d.b.RIGHT).f12848g = ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
        } else {
            eVar6.M0(X.e.b.MATCH_CONSTRAINT);
            eVar6.h1(0);
        }
        if (bVar2.f17409f0) {
            eVar6.d1(X.e.b.FIXED);
            eVar6.I0(((ViewGroup.MarginLayoutParams) bVar2).height);
            if (((ViewGroup.MarginLayoutParams) bVar2).height == -2) {
                eVar6.d1(X.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).height == -1) {
            if (bVar2.f17401b0) {
                eVar6.d1(X.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.d1(X.e.b.MATCH_PARENT);
            }
            eVar6.m(X.d.b.TOP).f12848g = ((ViewGroup.MarginLayoutParams) bVar2).topMargin;
            eVar6.m(X.d.b.BOTTOM).f12848g = ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
        } else {
            eVar6.d1(X.e.b.MATCH_CONSTRAINT);
            eVar6.I0(0);
        }
        eVar6.A0(bVar2.f17380I);
        eVar6.O0(bVar2.f17383L);
        eVar6.f1(bVar2.f17384M);
        eVar6.K0(bVar2.f17385N);
        eVar6.b1(bVar2.f17386O);
        eVar6.i1(bVar2.f17405d0);
        eVar6.N0(bVar2.f17387P, bVar2.f17389R, bVar2.f17391T, bVar2.f17393V);
        eVar6.e1(bVar2.f17388Q, bVar2.f17390S, bVar2.f17392U, bVar2.f17394W);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            X.e eVar = bVar.f17441v0;
            if ((childAt.getVisibility() != 8 || bVar.f17413h0 || bVar.f17415i0 || bVar.f17419k0 || zIsInEditMode) && !bVar.f17417j0) {
                int iV = eVar.V();
                int iW = eVar.W();
                int iU = eVar.U() + iV;
                int iV2 = eVar.v() + iW;
                childAt.layout(iV, iW, iU, iV2);
                if ((childAt instanceof g) && (content = ((g) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iV, iW, iU, iV2);
                }
            }
        }
        int size = this.f17349b.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.f17349b.get(i15).o(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f17369v == i10) {
            int i12 = this.f17370w;
        }
        if (!this.f17355h) {
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                if (getChildAt(i13).isLayoutRequested()) {
                    this.f17355h = true;
                    break;
                }
            }
        }
        this.f17369v = i10;
        this.f17370w = i11;
        this.f17350c.U1(x());
        if (this.f17355h) {
            this.f17355h = false;
            if (G()) {
                this.f17350c.W1();
            }
        }
        B(this.f17350c, this.f17356i, i10, i11);
        A(i10, i11, this.f17350c.U(), this.f17350c.v(), this.f17350c.M1(), this.f17350c.K1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        X.e eVarV = v(view);
        if ((view instanceof Guideline) && !(eVarV instanceof X.g)) {
            b bVar = (b) view.getLayoutParams();
            X.g gVar = new X.g();
            bVar.f17441v0 = gVar;
            bVar.f17413h0 = true;
            gVar.x1(bVar.f17397Z);
        }
        if (view instanceof androidx.constraintlayout.widget.b) {
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) view;
            bVar2.s();
            ((b) view.getLayoutParams()).f17415i0 = true;
            if (!this.f17349b.contains(bVar2)) {
                this.f17349b.add(bVar2);
            }
        }
        this.f17348a.put(view.getId(), view);
        this.f17355h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f17348a.remove(view.getId());
        this.f17350c.q1(v(view));
        this.f17349b.remove(view);
        this.f17355h = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        y();
        super.requestLayout();
    }

    public Object s(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.f17360m;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f17360m.get(str);
    }

    public void setConstraintSet(d dVar) {
        this.f17357j = dVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.f17348a.remove(getId());
        super.setId(i10);
        this.f17348a.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f17354g) {
            return;
        }
        this.f17354g = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f17353f) {
            return;
        }
        this.f17353f = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f17352e) {
            return;
        }
        this.f17352e = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f17351d) {
            return;
        }
        this.f17351d = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(f fVar) {
        androidx.constraintlayout.widget.c cVar = this.f17358k;
        if (cVar != null) {
            cVar.c(fVar);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f17356i = i10;
        this.f17350c.S1(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public View u(int i10) {
        return this.f17348a.get(i10);
    }

    public final X.e v(View view) {
        if (view == this) {
            return this.f17350c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f17441v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f17441v0;
        }
        return null;
    }

    protected boolean x() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    protected void z(int i10) {
        this.f17358k = new androidx.constraintlayout.widget.c(getContext(), this, i10);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f17348a = new SparseArray<>();
        this.f17349b = new ArrayList<>(4);
        this.f17350c = new X.f();
        this.f17351d = 0;
        this.f17352e = 0;
        this.f17353f = Integer.MAX_VALUE;
        this.f17354g = Integer.MAX_VALUE;
        this.f17355h = true;
        this.f17356i = 257;
        this.f17357j = null;
        this.f17358k = null;
        this.f17359l = -1;
        this.f17360m = new HashMap<>();
        this.f17361n = -1;
        this.f17362o = -1;
        this.f17363p = -1;
        this.f17364q = -1;
        this.f17365r = 0;
        this.f17366s = 0;
        this.f17367t = new SparseArray<>();
        this.f17368u = new c(this);
        this.f17369v = 0;
        this.f17370w = 0;
        w(attributeSet, i10, 0);
    }

    public static class b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f17372A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f17373B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f17374C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f17375D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        boolean f17376E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        boolean f17377F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public float f17378G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public float f17379H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public String f17380I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        float f17381J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        int f17382K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public float f17383L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public float f17384M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f17385N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public int f17386O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f17387P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f17388Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f17389R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f17390S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f17391T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public int f17392U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public float f17393V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public float f17394W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public int f17395X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public int f17396Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public int f17397Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17398a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f17399a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17400b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public boolean f17401b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f17402c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public String f17403c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f17404d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f17405d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f17406e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        boolean f17407e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f17408f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        boolean f17409f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f17410g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        boolean f17411g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f17412h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        boolean f17413h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f17414i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        boolean f17415i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f17416j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        boolean f17417j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f17418k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        boolean f17419k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f17420l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f17421l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f17422m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        int f17423m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f17424n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        int f17425n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f17426o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        int f17427o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f17428p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        int f17429p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f17430q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        int f17431q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f17432r;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        float f17433r0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f17434s;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        int f17435s0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f17436t;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        int f17437t0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f17438u;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        float f17439u0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f17440v;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        X.e f17441v0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f17442w;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public boolean f17443w0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f17444x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f17445y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f17446z;

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f17447a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f17447a = sparseIntArray;
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth, 64);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight, 65);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_guidelineUseRtl, 67);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_marginBaseline, 54);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
                sparseIntArray.append(R$styleable.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f17398a = -1;
            this.f17400b = -1;
            this.f17402c = -1.0f;
            this.f17404d = true;
            this.f17406e = -1;
            this.f17408f = -1;
            this.f17410g = -1;
            this.f17412h = -1;
            this.f17414i = -1;
            this.f17416j = -1;
            this.f17418k = -1;
            this.f17420l = -1;
            this.f17422m = -1;
            this.f17424n = -1;
            this.f17426o = -1;
            this.f17428p = -1;
            this.f17430q = 0;
            this.f17432r = 0.0f;
            this.f17434s = -1;
            this.f17436t = -1;
            this.f17438u = -1;
            this.f17440v = -1;
            this.f17442w = Integer.MIN_VALUE;
            this.f17444x = Integer.MIN_VALUE;
            this.f17445y = Integer.MIN_VALUE;
            this.f17446z = Integer.MIN_VALUE;
            this.f17372A = Integer.MIN_VALUE;
            this.f17373B = Integer.MIN_VALUE;
            this.f17374C = Integer.MIN_VALUE;
            this.f17375D = 0;
            this.f17376E = true;
            this.f17377F = true;
            this.f17378G = 0.5f;
            this.f17379H = 0.5f;
            this.f17380I = null;
            this.f17381J = 0.0f;
            this.f17382K = 1;
            this.f17383L = -1.0f;
            this.f17384M = -1.0f;
            this.f17385N = 0;
            this.f17386O = 0;
            this.f17387P = 0;
            this.f17388Q = 0;
            this.f17389R = 0;
            this.f17390S = 0;
            this.f17391T = 0;
            this.f17392U = 0;
            this.f17393V = 1.0f;
            this.f17394W = 1.0f;
            this.f17395X = -1;
            this.f17396Y = -1;
            this.f17397Z = -1;
            this.f17399a0 = false;
            this.f17401b0 = false;
            this.f17403c0 = null;
            this.f17405d0 = 0;
            this.f17407e0 = true;
            this.f17409f0 = true;
            this.f17411g0 = false;
            this.f17413h0 = false;
            this.f17415i0 = false;
            this.f17417j0 = false;
            this.f17419k0 = false;
            this.f17421l0 = -1;
            this.f17423m0 = -1;
            this.f17425n0 = -1;
            this.f17427o0 = -1;
            this.f17429p0 = Integer.MIN_VALUE;
            this.f17431q0 = Integer.MIN_VALUE;
            this.f17433r0 = 0.5f;
            this.f17441v0 = new X.e();
            this.f17443w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = a.f17447a.get(index);
                switch (i11) {
                    case 1:
                        this.f17397Z = typedArrayObtainStyledAttributes.getInt(index, this.f17397Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f17428p);
                        this.f17428p = resourceId;
                        if (resourceId == -1) {
                            this.f17428p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f17430q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17430q);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f17432r) % 360.0f;
                        this.f17432r = f10;
                        if (f10 < 0.0f) {
                            this.f17432r = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f17398a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17398a);
                        break;
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        this.f17400b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17400b);
                        break;
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        this.f17402c = typedArrayObtainStyledAttributes.getFloat(index, this.f17402c);
                        break;
                    case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17406e);
                        this.f17406e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f17406e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17408f);
                        this.f17408f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f17408f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17410g);
                        this.f17410g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f17410g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17412h);
                        this.f17412h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f17412h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17414i);
                        this.f17414i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f17414i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17416j);
                        this.f17416j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f17416j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17418k);
                        this.f17418k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f17418k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17420l);
                        this.f17420l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f17420l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17422m);
                        this.f17422m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f17422m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17434s);
                        this.f17434s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f17434s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17436t);
                        this.f17436t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f17436t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17438u);
                        this.f17438u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f17438u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17440v);
                        this.f17440v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f17440v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f17442w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17442w);
                        break;
                    case 22:
                        this.f17444x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17444x);
                        break;
                    case 23:
                        this.f17445y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17445y);
                        break;
                    case 24:
                        this.f17446z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17446z);
                        break;
                    case 25:
                        this.f17372A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17372A);
                        break;
                    case 26:
                        this.f17373B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17373B);
                        break;
                    case 27:
                        this.f17399a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f17399a0);
                        break;
                    case 28:
                        this.f17401b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f17401b0);
                        break;
                    case 29:
                        this.f17378G = typedArrayObtainStyledAttributes.getFloat(index, this.f17378G);
                        break;
                    case 30:
                        this.f17379H = typedArrayObtainStyledAttributes.getFloat(index, this.f17379H);
                        break;
                    case 31:
                        int i12 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f17387P = i12;
                        if (i12 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f17388Q = i13;
                        if (i13 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f17389R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17389R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f17389R) == -2) {
                                this.f17389R = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f17391T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17391T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f17391T) == -2) {
                                this.f17391T = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f17393V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f17393V));
                        this.f17387P = 2;
                        break;
                    case 36:
                        try {
                            this.f17390S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17390S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f17390S) == -2) {
                                this.f17390S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f17392U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17392U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f17392U) == -2) {
                                this.f17392U = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f17394W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f17394W));
                        this.f17388Q = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                d.t(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f17383L = typedArrayObtainStyledAttributes.getFloat(index, this.f17383L);
                                break;
                            case 46:
                                this.f17384M = typedArrayObtainStyledAttributes.getFloat(index, this.f17384M);
                                break;
                            case 47:
                                this.f17385N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f17386O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f17395X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17395X);
                                break;
                            case 50:
                                this.f17396Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f17396Y);
                                break;
                            case 51:
                                this.f17403c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17424n);
                                this.f17424n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f17424n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f17426o);
                                this.f17426o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f17426o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.f17375D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17375D);
                                break;
                            case 55:
                                this.f17374C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f17374C);
                                break;
                            default:
                                switch (i11) {
                                    case 64:
                                        d.r(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.f17376E = true;
                                        break;
                                    case 65:
                                        d.r(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.f17377F = true;
                                        break;
                                    case 66:
                                        this.f17405d0 = typedArrayObtainStyledAttributes.getInt(index, this.f17405d0);
                                        break;
                                    case 67:
                                        this.f17404d = typedArrayObtainStyledAttributes.getBoolean(index, this.f17404d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.f17413h0 = false;
            this.f17407e0 = true;
            this.f17409f0 = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f17399a0) {
                this.f17407e0 = false;
                if (this.f17387P == 0) {
                    this.f17387P = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f17401b0) {
                this.f17409f0 = false;
                if (this.f17388Q == 0) {
                    this.f17388Q = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f17407e0 = false;
                if (i10 == 0 && this.f17387P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f17399a0 = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f17409f0 = false;
                if (i11 == 0 && this.f17388Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f17401b0 = true;
                }
            }
            if (this.f17402c == -1.0f && this.f17398a == -1 && this.f17400b == -1) {
                return;
            }
            this.f17413h0 = true;
            this.f17407e0 = true;
            this.f17409f0 = true;
            if (!(this.f17441v0 instanceof X.g)) {
                this.f17441v0 = new X.g();
            }
            ((X.g) this.f17441v0).x1(this.f17397Z);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:38:0x007a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x008d  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f17425n0 = -1;
            this.f17427o0 = -1;
            this.f17421l0 = -1;
            this.f17423m0 = -1;
            this.f17429p0 = this.f17442w;
            this.f17431q0 = this.f17445y;
            float f10 = this.f17378G;
            this.f17433r0 = f10;
            int i17 = this.f17398a;
            this.f17435s0 = i17;
            int i18 = this.f17400b;
            this.f17437t0 = i18;
            float f11 = this.f17402c;
            this.f17439u0 = f11;
            if (z11) {
                int i19 = this.f17434s;
                if (i19 != -1) {
                    this.f17425n0 = i19;
                } else {
                    int i20 = this.f17436t;
                    if (i20 != -1) {
                        this.f17427o0 = i20;
                    } else {
                        i11 = this.f17438u;
                        if (i11 != -1) {
                            this.f17423m0 = i11;
                            z10 = true;
                        }
                        i12 = this.f17440v;
                        if (i12 != -1) {
                            this.f17421l0 = i12;
                            z10 = true;
                        }
                        i13 = this.f17372A;
                        if (i13 != Integer.MIN_VALUE) {
                            this.f17431q0 = i13;
                        }
                        i14 = this.f17373B;
                        if (i14 != Integer.MIN_VALUE) {
                            this.f17429p0 = i14;
                        }
                        if (z10) {
                            this.f17433r0 = 1.0f - f10;
                        }
                        if (this.f17413h0 && this.f17397Z == 1 && this.f17404d) {
                            if (f11 != -1.0f) {
                                this.f17439u0 = 1.0f - f11;
                                this.f17435s0 = -1;
                                this.f17437t0 = -1;
                            } else if (i17 != -1) {
                                this.f17437t0 = i17;
                                this.f17435s0 = -1;
                                this.f17439u0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f17435s0 = i18;
                                this.f17437t0 = -1;
                                this.f17439u0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f17438u;
                if (i11 != -1) {
                    this.f17423m0 = i11;
                    z10 = true;
                }
                i12 = this.f17440v;
                if (i12 != -1) {
                    this.f17421l0 = i12;
                    z10 = true;
                }
                i13 = this.f17372A;
                if (i13 != Integer.MIN_VALUE) {
                    this.f17431q0 = i13;
                }
                i14 = this.f17373B;
                if (i14 != Integer.MIN_VALUE) {
                    this.f17429p0 = i14;
                }
                if (z10) {
                    this.f17433r0 = 1.0f - f10;
                }
                if (this.f17413h0) {
                    if (f11 != -1.0f) {
                        this.f17439u0 = 1.0f - f11;
                        this.f17435s0 = -1;
                        this.f17437t0 = -1;
                    } else if (i17 != -1) {
                        this.f17437t0 = i17;
                        this.f17435s0 = -1;
                        this.f17439u0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f17435s0 = i18;
                        this.f17437t0 = -1;
                        this.f17439u0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f17434s;
                if (i21 != -1) {
                    this.f17423m0 = i21;
                }
                int i22 = this.f17436t;
                if (i22 != -1) {
                    this.f17421l0 = i22;
                }
                int i23 = this.f17438u;
                if (i23 != -1) {
                    this.f17425n0 = i23;
                }
                int i24 = this.f17440v;
                if (i24 != -1) {
                    this.f17427o0 = i24;
                }
                int i25 = this.f17372A;
                if (i25 != Integer.MIN_VALUE) {
                    this.f17429p0 = i25;
                }
                int i26 = this.f17373B;
                if (i26 != Integer.MIN_VALUE) {
                    this.f17431q0 = i26;
                }
            }
            if (this.f17438u == -1 && this.f17440v == -1 && this.f17436t == -1 && this.f17434s == -1) {
                int i27 = this.f17410g;
                if (i27 != -1) {
                    this.f17425n0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f17412h;
                    if (i28 != -1) {
                        this.f17427o0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f17406e;
                if (i29 != -1) {
                    this.f17421l0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f17408f;
                if (i30 != -1) {
                    this.f17423m0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f17398a = -1;
            this.f17400b = -1;
            this.f17402c = -1.0f;
            this.f17404d = true;
            this.f17406e = -1;
            this.f17408f = -1;
            this.f17410g = -1;
            this.f17412h = -1;
            this.f17414i = -1;
            this.f17416j = -1;
            this.f17418k = -1;
            this.f17420l = -1;
            this.f17422m = -1;
            this.f17424n = -1;
            this.f17426o = -1;
            this.f17428p = -1;
            this.f17430q = 0;
            this.f17432r = 0.0f;
            this.f17434s = -1;
            this.f17436t = -1;
            this.f17438u = -1;
            this.f17440v = -1;
            this.f17442w = Integer.MIN_VALUE;
            this.f17444x = Integer.MIN_VALUE;
            this.f17445y = Integer.MIN_VALUE;
            this.f17446z = Integer.MIN_VALUE;
            this.f17372A = Integer.MIN_VALUE;
            this.f17373B = Integer.MIN_VALUE;
            this.f17374C = Integer.MIN_VALUE;
            this.f17375D = 0;
            this.f17376E = true;
            this.f17377F = true;
            this.f17378G = 0.5f;
            this.f17379H = 0.5f;
            this.f17380I = null;
            this.f17381J = 0.0f;
            this.f17382K = 1;
            this.f17383L = -1.0f;
            this.f17384M = -1.0f;
            this.f17385N = 0;
            this.f17386O = 0;
            this.f17387P = 0;
            this.f17388Q = 0;
            this.f17389R = 0;
            this.f17390S = 0;
            this.f17391T = 0;
            this.f17392U = 0;
            this.f17393V = 1.0f;
            this.f17394W = 1.0f;
            this.f17395X = -1;
            this.f17396Y = -1;
            this.f17397Z = -1;
            this.f17399a0 = false;
            this.f17401b0 = false;
            this.f17403c0 = null;
            this.f17405d0 = 0;
            this.f17407e0 = true;
            this.f17409f0 = true;
            this.f17411g0 = false;
            this.f17413h0 = false;
            this.f17415i0 = false;
            this.f17417j0 = false;
            this.f17419k0 = false;
            this.f17421l0 = -1;
            this.f17423m0 = -1;
            this.f17425n0 = -1;
            this.f17427o0 = -1;
            this.f17429p0 = Integer.MIN_VALUE;
            this.f17431q0 = Integer.MIN_VALUE;
            this.f17433r0 = 0.5f;
            this.f17441v0 = new X.e();
            this.f17443w0 = false;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f17398a = -1;
            this.f17400b = -1;
            this.f17402c = -1.0f;
            this.f17404d = true;
            this.f17406e = -1;
            this.f17408f = -1;
            this.f17410g = -1;
            this.f17412h = -1;
            this.f17414i = -1;
            this.f17416j = -1;
            this.f17418k = -1;
            this.f17420l = -1;
            this.f17422m = -1;
            this.f17424n = -1;
            this.f17426o = -1;
            this.f17428p = -1;
            this.f17430q = 0;
            this.f17432r = 0.0f;
            this.f17434s = -1;
            this.f17436t = -1;
            this.f17438u = -1;
            this.f17440v = -1;
            this.f17442w = Integer.MIN_VALUE;
            this.f17444x = Integer.MIN_VALUE;
            this.f17445y = Integer.MIN_VALUE;
            this.f17446z = Integer.MIN_VALUE;
            this.f17372A = Integer.MIN_VALUE;
            this.f17373B = Integer.MIN_VALUE;
            this.f17374C = Integer.MIN_VALUE;
            this.f17375D = 0;
            this.f17376E = true;
            this.f17377F = true;
            this.f17378G = 0.5f;
            this.f17379H = 0.5f;
            this.f17380I = null;
            this.f17381J = 0.0f;
            this.f17382K = 1;
            this.f17383L = -1.0f;
            this.f17384M = -1.0f;
            this.f17385N = 0;
            this.f17386O = 0;
            this.f17387P = 0;
            this.f17388Q = 0;
            this.f17389R = 0;
            this.f17390S = 0;
            this.f17391T = 0;
            this.f17392U = 0;
            this.f17393V = 1.0f;
            this.f17394W = 1.0f;
            this.f17395X = -1;
            this.f17396Y = -1;
            this.f17397Z = -1;
            this.f17399a0 = false;
            this.f17401b0 = false;
            this.f17403c0 = null;
            this.f17405d0 = 0;
            this.f17407e0 = true;
            this.f17409f0 = true;
            this.f17411g0 = false;
            this.f17413h0 = false;
            this.f17415i0 = false;
            this.f17417j0 = false;
            this.f17419k0 = false;
            this.f17421l0 = -1;
            this.f17423m0 = -1;
            this.f17425n0 = -1;
            this.f17427o0 = -1;
            this.f17429p0 = Integer.MIN_VALUE;
            this.f17431q0 = Integer.MIN_VALUE;
            this.f17433r0 = 0.5f;
            this.f17441v0 = new X.e();
            this.f17443w0 = false;
        }
    }
}
