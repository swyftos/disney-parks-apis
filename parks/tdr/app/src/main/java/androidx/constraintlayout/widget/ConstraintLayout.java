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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static h f7995x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SparseArray<View> f7996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<androidx.constraintlayout.widget.b> f7997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected X.f f7998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f8003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f8004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f8005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected androidx.constraintlayout.widget.c f8006k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f8007l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HashMap<String, Integer> f8008m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f8009n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f8010o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f8011p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f8012q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f8013r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f8014s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private SparseArray<X.e> f8015t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    c f8016u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8017v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8018w;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8019a;

        static {
            int[] iArr = new int[X.e.b.values().length];
            f8019a = iArr;
            try {
                iArr[X.e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8019a[X.e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8019a[X.e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8019a[X.e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class c implements Y.b.InterfaceC0061b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f8096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8098c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8099d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f8100e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8101f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f8102g;

        public c(ConstraintLayout constraintLayout) {
            this.f8096a = constraintLayout;
        }

        private boolean d(int i5, int i6, int i7) {
            if (i5 == i6) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i5);
            View.MeasureSpec.getSize(i5);
            int mode2 = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i7 == size;
            }
            return false;
        }

        @Override // Y.b.InterfaceC0061b
        public final void a() {
            int childCount = this.f8096a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = this.f8096a.getChildAt(i5);
                if (childAt instanceof g) {
                    ((g) childAt).a(this.f8096a);
                }
            }
            int size = this.f8096a.f7997b.size();
            if (size > 0) {
                for (int i6 = 0; i6 < size; i6++) {
                    ((androidx.constraintlayout.widget.b) this.f8096a.f7997b.get(i6)).p(this.f8096a);
                }
            }
        }

        @Override // Y.b.InterfaceC0061b
        @SuppressLint({"WrongCall"})
        public final void b(X.e eVar, Y.b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i5;
            if (eVar == null) {
                return;
            }
            if (eVar.T() == 8 && !eVar.h0()) {
                aVar.f5171e = 0;
                aVar.f5172f = 0;
                aVar.f5173g = 0;
                return;
            }
            if (eVar.I() == null) {
                return;
            }
            X.e.b bVar = aVar.f5167a;
            X.e.b bVar2 = aVar.f5168b;
            int i6 = aVar.f5169c;
            int i7 = aVar.f5170d;
            int i8 = this.f8097b + this.f8098c;
            int i9 = this.f8099d;
            View view = (View) eVar.q();
            int[] iArr = a.f8019a;
            int i10 = iArr[bVar.ordinal()];
            if (i10 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
            } else if (i10 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f8101f, i9, -2);
            } else if (i10 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f8101f, i9 + eVar.z(), -1);
            } else if (i10 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f8101f, i9, -2);
                boolean z4 = eVar.f4861w == 1;
                int i11 = aVar.f5176j;
                if (i11 == Y.b.a.f5165l || i11 == Y.b.a.f5166m) {
                    boolean z5 = view.getMeasuredHeight() == eVar.v();
                    if (aVar.f5176j == Y.b.a.f5166m || !z4 || ((z4 && z5) || (view instanceof g) || eVar.l0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.U(), 1073741824);
                    }
                }
            }
            int i12 = iArr[bVar2.ordinal()];
            if (i12 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
            } else if (i12 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f8102g, i8, -2);
            } else if (i12 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f8102g, i8 + eVar.S(), -1);
            } else if (i12 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f8102g, i8, -2);
                boolean z6 = eVar.f4863x == 1;
                int i13 = aVar.f5176j;
                if (i13 == Y.b.a.f5165l || i13 == Y.b.a.f5166m) {
                    boolean z7 = view.getMeasuredWidth() == eVar.U();
                    if (aVar.f5176j == Y.b.a.f5166m || !z6 || ((z6 && z7) || (view instanceof g) || eVar.m0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                    }
                }
            }
            X.f fVar = (X.f) eVar.I();
            if (fVar != null && j.b(ConstraintLayout.this.f8004i, 256) && view.getMeasuredWidth() == eVar.U() && view.getMeasuredWidth() < fVar.U() && view.getMeasuredHeight() == eVar.v() && view.getMeasuredHeight() < fVar.v() && view.getBaseline() == eVar.n() && !eVar.k0() && d(eVar.A(), iMakeMeasureSpec, eVar.U()) && d(eVar.B(), iMakeMeasureSpec2, eVar.v())) {
                aVar.f5171e = eVar.U();
                aVar.f5172f = eVar.v();
                aVar.f5173g = eVar.n();
                return;
            }
            X.e.b bVar3 = X.e.b.MATCH_CONSTRAINT;
            boolean z8 = bVar == bVar3;
            boolean z9 = bVar2 == bVar3;
            X.e.b bVar4 = X.e.b.MATCH_PARENT;
            boolean z10 = bVar2 == bVar4 || bVar2 == X.e.b.FIXED;
            boolean z11 = bVar == bVar4 || bVar == X.e.b.FIXED;
            boolean z12 = z8 && eVar.f4824d0 > 0.0f;
            boolean z13 = z9 && eVar.f4824d0 > 0.0f;
            if (view == null) {
                return;
            }
            b bVar5 = (b) view.getLayoutParams();
            int i14 = aVar.f5176j;
            if (i14 != Y.b.a.f5165l && i14 != Y.b.a.f5166m && z8 && eVar.f4861w == 0 && z9 && eVar.f4863x == 0) {
                i5 = -1;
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
                int i15 = eVar.f4867z;
                iMax = i15 > 0 ? Math.max(i15, measuredWidth) : measuredWidth;
                int i16 = eVar.f4781A;
                if (i16 > 0) {
                    iMax = Math.min(i16, iMax);
                }
                int i17 = eVar.f4785C;
                iMax2 = i17 > 0 ? Math.max(i17, measuredHeight) : measuredHeight;
                boolean z14 = z11;
                int i18 = eVar.f4787D;
                if (i18 > 0) {
                    iMax2 = Math.min(i18, iMax2);
                }
                if (!j.b(ConstraintLayout.this.f8004i, 1)) {
                    if (z12 && z10) {
                        iMax = (int) ((iMax2 * eVar.f4824d0) + 0.5f);
                    } else if (z13 && z14) {
                        iMax2 = (int) ((iMax / eVar.f4824d0) + 0.5f);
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
                i5 = -1;
            }
            boolean z15 = baseline != i5;
            aVar.f5175i = (iMax == aVar.f5169c && iMax2 == aVar.f5170d) ? false : true;
            if (bVar5.f8059g0) {
                z15 = true;
            }
            if (z15 && baseline != -1 && eVar.n() != baseline) {
                aVar.f5175i = true;
            }
            aVar.f5171e = iMax;
            aVar.f5172f = iMax2;
            aVar.f5174h = z15;
            aVar.f5173g = baseline;
        }

        public void c(int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f8097b = i7;
            this.f8098c = i8;
            this.f8099d = i9;
            this.f8100e = i10;
            this.f8101f = i5;
            this.f8102g = i6;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7996a = new SparseArray<>();
        this.f7997b = new ArrayList<>(4);
        this.f7998c = new X.f();
        this.f7999d = 0;
        this.f8000e = 0;
        this.f8001f = Integer.MAX_VALUE;
        this.f8002g = Integer.MAX_VALUE;
        this.f8003h = true;
        this.f8004i = 257;
        this.f8005j = null;
        this.f8006k = null;
        this.f8007l = -1;
        this.f8008m = new HashMap<>();
        this.f8009n = -1;
        this.f8010o = -1;
        this.f8011p = -1;
        this.f8012q = -1;
        this.f8013r = 0;
        this.f8014s = 0;
        this.f8015t = new SparseArray<>();
        this.f8016u = new c(this);
        this.f8017v = 0;
        this.f8018w = 0;
        v(attributeSet, 0, 0);
    }

    private void B() {
        ConstraintLayout constraintLayout;
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            X.e eVarU = u(getChildAt(i5));
            if (eVarU != null) {
                eVarU.r0();
            }
        }
        if (zIsInEditMode) {
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    C(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    s(childAt.getId()).z0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f8007l != -1) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt2 = getChildAt(i7);
                if (childAt2.getId() == this.f8007l && (childAt2 instanceof e)) {
                    this.f8005j = ((e) childAt2).getConstraintSet();
                }
            }
        }
        d dVar = this.f8005j;
        if (dVar != null) {
            dVar.d(this, true);
        }
        this.f7998c.r1();
        int size = this.f7997b.size();
        if (size > 0) {
            for (int i8 = 0; i8 < size; i8++) {
                this.f7997b.get(i8).r(this);
            }
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt3 = getChildAt(i9);
            if (childAt3 instanceof g) {
                ((g) childAt3).b(this);
            }
        }
        this.f8015t.clear();
        this.f8015t.put(0, this.f7998c);
        this.f8015t.put(getId(), this.f7998c);
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt4 = getChildAt(i10);
            this.f8015t.put(childAt4.getId(), u(childAt4));
        }
        int i11 = 0;
        while (i11 < childCount) {
            View childAt5 = this.getChildAt(i11);
            X.e eVarU2 = this.u(childAt5);
            if (eVarU2 == null) {
                constraintLayout = this;
            } else {
                b bVar = (b) childAt5.getLayoutParams();
                this.f7998c.b(eVarU2);
                constraintLayout = this;
                constraintLayout.l(zIsInEditMode, childAt5, eVarU2, bVar, this.f8015t);
            }
            i11++;
            this = constraintLayout;
        }
    }

    private void E(X.e eVar, b bVar, SparseArray<X.e> sparseArray, int i5, X.d.b bVar2) {
        View view = this.f7996a.get(i5);
        X.e eVar2 = sparseArray.get(i5);
        if (eVar2 == null || view == null || !(view.getLayoutParams() instanceof b)) {
            return;
        }
        bVar.f8059g0 = true;
        X.d.b bVar3 = X.d.b.BASELINE;
        if (bVar2 == bVar3) {
            b bVar4 = (b) view.getLayoutParams();
            bVar4.f8059g0 = true;
            bVar4.f8089v0.H0(true);
        }
        eVar.m(bVar3).a(eVar2.m(bVar2), bVar.f8023D, bVar.f8022C, true);
        eVar.H0(true);
        eVar.m(X.d.b.TOP).p();
        eVar.m(X.d.b.BOTTOM).p();
    }

    private boolean F() {
        int childCount = getChildCount();
        boolean z4 = false;
        for (int i5 = 0; i5 < childCount; i5++) {
            if (getChildAt(i5).isLayoutRequested()) {
                z4 = true;
                break;
            }
        }
        if (z4) {
            B();
        }
        return z4;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static h getSharedValues() {
        if (f7995x == null) {
            f7995x = new h();
        }
        return f7995x;
    }

    private final X.e s(int i5) {
        if (i5 == 0) {
            return this.f7998c;
        }
        View viewFindViewById = this.f7996a.get(i5);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i5)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f7998c;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((b) viewFindViewById.getLayoutParams()).f8089v0;
    }

    private void v(AttributeSet attributeSet, int i5, int i6) {
        this.f7998c.y0(this);
        this.f7998c.R1(this.f8016u);
        this.f7996a.put(getId(), this);
        this.f8005j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout, i5, i6);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.f7999d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f7999d);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.f8000e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f8000e);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.f8001f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f8001f);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.f8002g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f8002g);
                } else if (index == R$styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.f8004i = typedArrayObtainStyledAttributes.getInt(index, this.f8004i);
                } else if (index == R$styleable.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            y(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f8006k = null;
                        }
                    }
                } else if (index == R$styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        d dVar = new d();
                        this.f8005j = dVar;
                        dVar.o(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f8005j = null;
                    }
                    this.f8007l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f7998c.S1(this.f8004i);
    }

    private void x() {
        this.f8003h = true;
        this.f8009n = -1;
        this.f8010o = -1;
        this.f8011p = -1;
        this.f8012q = -1;
        this.f8013r = 0;
        this.f8014s = 0;
    }

    protected void A(X.f fVar, int i5, int i6, int i7) {
        int i8;
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i9 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.f8016u.c(i6, i7, iMax, iMax2, paddingWidth, i9);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (w()) {
                i8 = iMax4;
            }
            int i10 = size - paddingWidth;
            int i11 = size2 - i9;
            D(fVar, mode, i10, mode2, i11);
            fVar.N1(i5, mode, i10, mode2, i11, this.f8009n, this.f8010o, i8, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i8 = iMax3;
        int i12 = size - paddingWidth;
        int i13 = size2 - i9;
        D(fVar, mode, i12, mode2, i13);
        fVar.N1(i5, mode, i12, mode2, i13, this.f8009n, this.f8010o, i8, iMax);
    }

    public void C(int i5, Object obj, Object obj2) {
        if (i5 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f8008m == null) {
                this.f8008m = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f8008m.put(strSubstring, num);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 X.e$b) = (r2v3 X.e$b), (r2v0 X.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    protected void D(X.f fVar, int i5, int i6, int i7, int i8) {
        X.e.b bVar;
        c cVar = this.f8016u;
        int i9 = cVar.f8100e;
        int i10 = cVar.f8099d;
        X.e.b bVar2 = X.e.b.FIXED;
        int childCount = getChildCount();
        if (i5 == Integer.MIN_VALUE) {
            bVar = X.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i6 = Math.max(0, this.f7999d);
            }
        } else if (i5 == 0) {
            bVar = X.e.b.WRAP_CONTENT;
            i6 = childCount == 0 ? Math.max(0, this.f7999d) : 0;
        } else if (i5 != 1073741824) {
            bVar = bVar2;
        } else {
            i6 = Math.min(this.f8001f - i10, i6);
            bVar = bVar2;
        }
        if (i7 == Integer.MIN_VALUE) {
            bVar2 = X.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i8 = Math.max(0, this.f8000e);
            }
        } else if (i7 == 0) {
            bVar2 = X.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i8 = Math.max(0, this.f8000e);
            } else {
                i8 = 0;
            }
        } else if (i7 != 1073741824) {
            i8 = 0;
        } else {
            i8 = Math.min(this.f8002g - i9, i8);
        }
        if (i6 != fVar.U() || i8 != fVar.v()) {
            fVar.J1();
        }
        fVar.j1(0);
        fVar.k1(0);
        fVar.U0(this.f8001f - i10);
        fVar.T0(this.f8002g - i9);
        fVar.X0(0);
        fVar.W0(0);
        fVar.M0(bVar);
        fVar.h1(i6);
        fVar.d1(bVar2);
        fVar.I0(i8);
        fVar.X0(this.f7999d - i10);
        fVar.W0(this.f8000e - i9);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f7997b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i5 = 0; i5 < size; i5++) {
                this.f7997b.get(i5).q(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i7 = Integer.parseInt(strArrSplit[0]);
                        int i8 = Integer.parseInt(strArrSplit[1]);
                        int i9 = Integer.parseInt(strArrSplit[2]);
                        int i10 = (int) ((i7 / 1080.0f) * width);
                        int i11 = (int) ((i8 / 1920.0f) * height);
                        int i12 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f5 = i10;
                        float f6 = i11;
                        float f7 = i10 + ((int) ((i9 / 1080.0f) * width));
                        canvas.drawLine(f5, f6, f7, f6, paint);
                        float f8 = i11 + i12;
                        canvas.drawLine(f7, f6, f7, f8, paint);
                        canvas.drawLine(f7, f8, f5, f8, paint);
                        canvas.drawLine(f5, f8, f5, f6, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f5, f6, f7, f8, paint);
                        canvas.drawLine(f5, f8, f7, f6, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void forceLayout() {
        x();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.f8002g;
    }

    public int getMaxWidth() {
        return this.f8001f;
    }

    public int getMinHeight() {
        return this.f8000e;
    }

    public int getMinWidth() {
        return this.f7999d;
    }

    public int getOptimizationLevel() {
        return this.f7998c.G1();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.f7998c.f4845o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.f7998c.f4845o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.f7998c.f4845o = "parent";
            }
        }
        if (this.f7998c.r() == null) {
            X.f fVar = this.f7998c;
            fVar.z0(fVar.f4845o);
            Log.v("ConstraintLayout", " setDebugName " + this.f7998c.r());
        }
        for (X.e eVar : this.f7998c.o1()) {
            View view = (View) eVar.q();
            if (view != null) {
                if (eVar.f4845o == null && (id = view.getId()) != -1) {
                    eVar.f4845o = getContext().getResources().getResourceEntryName(id);
                }
                if (eVar.r() == null) {
                    eVar.z0(eVar.f4845o);
                    Log.v("ConstraintLayout", " setDebugName " + eVar.r());
                }
            }
        }
        this.f7998c.M(sb);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    protected void l(boolean z4, View view, X.e eVar, b bVar, SparseArray<X.e> sparseArray) {
        X.e eVar2;
        X.e eVar3;
        X.e eVar4;
        X.e eVar5;
        b bVar2;
        X.e eVar6;
        float f5;
        int i5;
        bVar.a();
        bVar.f8091w0 = false;
        eVar.g1(view.getVisibility());
        if (bVar.f8065j0) {
            eVar.Q0(true);
            eVar.g1(8);
        }
        eVar.y0(view);
        if (view instanceof androidx.constraintlayout.widget.b) {
            ((androidx.constraintlayout.widget.b) view).n(eVar, this.f7998c.L1());
        }
        if (bVar.f8061h0) {
            X.g gVar = (X.g) eVar;
            int i6 = bVar.f8083s0;
            int i7 = bVar.f8085t0;
            float f6 = bVar.f8087u0;
            if (f6 != -1.0f) {
                gVar.w1(f6);
                return;
            } else if (i6 != -1) {
                gVar.u1(i6);
                return;
            } else {
                if (i7 != -1) {
                    gVar.v1(i7);
                    return;
                }
                return;
            }
        }
        int i8 = bVar.f8069l0;
        int i9 = bVar.f8071m0;
        int i10 = bVar.f8073n0;
        int i11 = bVar.f8075o0;
        int i12 = bVar.f8077p0;
        int i13 = bVar.f8079q0;
        float f7 = bVar.f8081r0;
        int i14 = bVar.f8076p;
        if (i14 != -1) {
            X.e eVar7 = sparseArray.get(i14);
            if (eVar7 != null) {
                eVar.j(eVar7, bVar.f8080r, bVar.f8078q);
            }
            eVar6 = eVar;
            bVar2 = bVar;
        } else {
            if (i8 != -1) {
                X.e eVar8 = sparseArray.get(i8);
                if (eVar8 != null) {
                    X.d.b bVar3 = X.d.b.LEFT;
                    eVar.c0(bVar3, eVar8, bVar3, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i12);
                }
            } else if (i9 != -1 && (eVar2 = sparseArray.get(i9)) != null) {
                eVar.c0(X.d.b.LEFT, eVar2, X.d.b.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i12);
            }
            if (i10 != -1) {
                X.e eVar9 = sparseArray.get(i10);
                if (eVar9 != null) {
                    eVar.c0(X.d.b.RIGHT, eVar9, X.d.b.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i13);
                }
            } else if (i11 != -1 && (eVar3 = sparseArray.get(i11)) != null) {
                X.d.b bVar4 = X.d.b.RIGHT;
                eVar.c0(bVar4, eVar3, bVar4, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i13);
            }
            int i15 = bVar.f8062i;
            if (i15 != -1) {
                X.e eVar10 = sparseArray.get(i15);
                if (eVar10 != null) {
                    X.d.b bVar5 = X.d.b.TOP;
                    eVar.c0(bVar5, eVar10, bVar5, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f8092x);
                }
            } else {
                int i16 = bVar.f8064j;
                if (i16 != -1 && (eVar4 = sparseArray.get(i16)) != null) {
                    eVar.c0(X.d.b.TOP, eVar4, X.d.b.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f8092x);
                }
            }
            int i17 = bVar.f8066k;
            if (i17 != -1) {
                X.e eVar11 = sparseArray.get(i17);
                if (eVar11 != null) {
                    eVar.c0(X.d.b.BOTTOM, eVar11, X.d.b.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f8094z);
                }
            } else {
                int i18 = bVar.f8068l;
                if (i18 != -1 && (eVar5 = sparseArray.get(i18)) != null) {
                    X.d.b bVar6 = X.d.b.BOTTOM;
                    eVar.c0(bVar6, eVar5, bVar6, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f8094z);
                }
            }
            int i19 = bVar.f8070m;
            if (i19 != -1) {
                bVar2 = bVar;
                E(eVar, bVar2, sparseArray, i19, X.d.b.BASELINE);
            } else {
                bVar2 = bVar;
                int i20 = bVar2.f8072n;
                if (i20 != -1) {
                    E(eVar, bVar2, sparseArray, i20, X.d.b.TOP);
                } else {
                    int i21 = bVar2.f8074o;
                    if (i21 != -1) {
                        E(eVar, bVar2, sparseArray, i21, X.d.b.BOTTOM);
                        eVar6 = eVar;
                    }
                    if (f7 >= 0.0f) {
                        eVar6.J0(f7);
                    }
                    f5 = bVar2.f8027H;
                    if (f5 >= 0.0f) {
                        eVar6.a1(f5);
                    }
                }
            }
            eVar6 = eVar;
            if (f7 >= 0.0f) {
                eVar6.J0(f7);
            }
            f5 = bVar2.f8027H;
            if (f5 >= 0.0f) {
                eVar6.a1(f5);
            }
        }
        if (z4 && ((i5 = bVar2.f8043X) != -1 || bVar2.f8044Y != -1)) {
            eVar6.Y0(i5, bVar2.f8044Y);
        }
        if (bVar2.f8055e0) {
            eVar6.M0(X.e.b.FIXED);
            eVar6.h1(((ViewGroup.MarginLayoutParams) bVar2).width);
            if (((ViewGroup.MarginLayoutParams) bVar2).width == -2) {
                eVar6.M0(X.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).width == -1) {
            if (bVar2.f8047a0) {
                eVar6.M0(X.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.M0(X.e.b.MATCH_PARENT);
            }
            eVar6.m(X.d.b.LEFT).f4766g = ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
            eVar6.m(X.d.b.RIGHT).f4766g = ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
        } else {
            eVar6.M0(X.e.b.MATCH_CONSTRAINT);
            eVar6.h1(0);
        }
        if (bVar2.f8057f0) {
            eVar6.d1(X.e.b.FIXED);
            eVar6.I0(((ViewGroup.MarginLayoutParams) bVar2).height);
            if (((ViewGroup.MarginLayoutParams) bVar2).height == -2) {
                eVar6.d1(X.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).height == -1) {
            if (bVar2.f8049b0) {
                eVar6.d1(X.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.d1(X.e.b.MATCH_PARENT);
            }
            eVar6.m(X.d.b.TOP).f4766g = ((ViewGroup.MarginLayoutParams) bVar2).topMargin;
            eVar6.m(X.d.b.BOTTOM).f4766g = ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
        } else {
            eVar6.d1(X.e.b.MATCH_CONSTRAINT);
            eVar6.I0(0);
        }
        eVar6.A0(bVar2.f8028I);
        eVar6.O0(bVar2.f8031L);
        eVar6.f1(bVar2.f8032M);
        eVar6.K0(bVar2.f8033N);
        eVar6.b1(bVar2.f8034O);
        eVar6.i1(bVar2.f8053d0);
        eVar6.N0(bVar2.f8035P, bVar2.f8037R, bVar2.f8039T, bVar2.f8041V);
        eVar6.e1(bVar2.f8036Q, bVar2.f8038S, bVar2.f8040U, bVar2.f8042W);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            b bVar = (b) childAt.getLayoutParams();
            X.e eVar = bVar.f8089v0;
            if ((childAt.getVisibility() != 8 || bVar.f8061h0 || bVar.f8063i0 || bVar.f8067k0 || zIsInEditMode) && !bVar.f8065j0) {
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
        int size = this.f7997b.size();
        if (size > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.f7997b.get(i10).o(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        if (this.f8017v == i5) {
            int i7 = this.f8018w;
        }
        if (!this.f8003h) {
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                if (getChildAt(i8).isLayoutRequested()) {
                    this.f8003h = true;
                    break;
                }
            }
        }
        this.f8017v = i5;
        this.f8018w = i6;
        this.f7998c.U1(w());
        if (this.f8003h) {
            this.f8003h = false;
            if (F()) {
                this.f7998c.W1();
            }
        }
        A(this.f7998c, this.f8004i, i5, i6);
        z(i5, i6, this.f7998c.U(), this.f7998c.v(), this.f7998c.M1(), this.f7998c.K1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        X.e eVarU = u(view);
        if ((view instanceof Guideline) && !(eVarU instanceof X.g)) {
            b bVar = (b) view.getLayoutParams();
            X.g gVar = new X.g();
            bVar.f8089v0 = gVar;
            bVar.f8061h0 = true;
            gVar.x1(bVar.f8045Z);
        }
        if (view instanceof androidx.constraintlayout.widget.b) {
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) view;
            bVar2.s();
            ((b) view.getLayoutParams()).f8063i0 = true;
            if (!this.f7997b.contains(bVar2)) {
                this.f7997b.add(bVar2);
            }
        }
        this.f7996a.put(view.getId(), view);
        this.f8003h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f7996a.remove(view.getId());
        this.f7998c.q1(u(view));
        this.f7997b.remove(view);
        this.f8003h = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public Object r(int i5, Object obj) {
        if (i5 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.f8008m;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f8008m.get(str);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        x();
        super.requestLayout();
    }

    public void setConstraintSet(d dVar) {
        this.f8005j = dVar;
    }

    @Override // android.view.View
    public void setId(int i5) {
        this.f7996a.remove(getId());
        super.setId(i5);
        this.f7996a.put(getId(), this);
    }

    public void setMaxHeight(int i5) {
        if (i5 == this.f8002g) {
            return;
        }
        this.f8002g = i5;
        requestLayout();
    }

    public void setMaxWidth(int i5) {
        if (i5 == this.f8001f) {
            return;
        }
        this.f8001f = i5;
        requestLayout();
    }

    public void setMinHeight(int i5) {
        if (i5 == this.f8000e) {
            return;
        }
        this.f8000e = i5;
        requestLayout();
    }

    public void setMinWidth(int i5) {
        if (i5 == this.f7999d) {
            return;
        }
        this.f7999d = i5;
        requestLayout();
    }

    public void setOnConstraintsChanged(f fVar) {
        androidx.constraintlayout.widget.c cVar = this.f8006k;
        if (cVar != null) {
            cVar.c(fVar);
        }
    }

    public void setOptimizationLevel(int i5) {
        this.f8004i = i5;
        this.f7998c.S1(i5);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public View t(int i5) {
        return this.f7996a.get(i5);
    }

    public final X.e u(View view) {
        if (view == this) {
            return this.f7998c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f8089v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f8089v0;
        }
        return null;
    }

    protected boolean w() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    protected void y(int i5) {
        this.f8006k = new androidx.constraintlayout.widget.c(getContext(), this, i5);
    }

    protected void z(int i5, int i6, int i7, int i8, boolean z4, boolean z5) {
        c cVar = this.f8016u;
        int i9 = cVar.f8100e;
        int iResolveSizeAndState = View.resolveSizeAndState(i7 + cVar.f8099d, i5, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i8 + i9, i6, 0) & 16777215;
        int iMin = Math.min(this.f8001f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f8002g, iResolveSizeAndState2);
        if (z4) {
            iMin |= 16777216;
        }
        if (z5) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f8009n = iMin;
        this.f8010o = iMin2;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f7996a = new SparseArray<>();
        this.f7997b = new ArrayList<>(4);
        this.f7998c = new X.f();
        this.f7999d = 0;
        this.f8000e = 0;
        this.f8001f = Integer.MAX_VALUE;
        this.f8002g = Integer.MAX_VALUE;
        this.f8003h = true;
        this.f8004i = 257;
        this.f8005j = null;
        this.f8006k = null;
        this.f8007l = -1;
        this.f8008m = new HashMap<>();
        this.f8009n = -1;
        this.f8010o = -1;
        this.f8011p = -1;
        this.f8012q = -1;
        this.f8013r = 0;
        this.f8014s = 0;
        this.f8015t = new SparseArray<>();
        this.f8016u = new c(this);
        this.f8017v = 0;
        this.f8018w = 0;
        v(attributeSet, i5, 0);
    }

    public static class b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f8020A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f8021B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f8022C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f8023D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        boolean f8024E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        boolean f8025F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public float f8026G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public float f8027H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public String f8028I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        float f8029J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        int f8030K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public float f8031L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public float f8032M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f8033N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public int f8034O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f8035P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f8036Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f8037R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f8038S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f8039T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public int f8040U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public float f8041V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public float f8042W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public int f8043X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public int f8044Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public int f8045Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8046a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f8047a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8048b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public boolean f8049b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f8050c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public String f8051c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f8052d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f8053d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8054e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        boolean f8055e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f8056f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        boolean f8057f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f8058g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        boolean f8059g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f8060h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        boolean f8061h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f8062i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        boolean f8063i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f8064j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        boolean f8065j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f8066k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        boolean f8067k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f8068l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f8069l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f8070m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        int f8071m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f8072n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        int f8073n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f8074o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        int f8075o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f8076p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        int f8077p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f8078q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        int f8079q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f8080r;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        float f8081r0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f8082s;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        int f8083s0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f8084t;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        int f8085t0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f8086u;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        float f8087u0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f8088v;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        X.e f8089v0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f8090w;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public boolean f8091w0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f8092x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f8093y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f8094z;

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f8095a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f8095a = sparseIntArray;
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
            this.f8046a = -1;
            this.f8048b = -1;
            this.f8050c = -1.0f;
            this.f8052d = true;
            this.f8054e = -1;
            this.f8056f = -1;
            this.f8058g = -1;
            this.f8060h = -1;
            this.f8062i = -1;
            this.f8064j = -1;
            this.f8066k = -1;
            this.f8068l = -1;
            this.f8070m = -1;
            this.f8072n = -1;
            this.f8074o = -1;
            this.f8076p = -1;
            this.f8078q = 0;
            this.f8080r = 0.0f;
            this.f8082s = -1;
            this.f8084t = -1;
            this.f8086u = -1;
            this.f8088v = -1;
            this.f8090w = Integer.MIN_VALUE;
            this.f8092x = Integer.MIN_VALUE;
            this.f8093y = Integer.MIN_VALUE;
            this.f8094z = Integer.MIN_VALUE;
            this.f8020A = Integer.MIN_VALUE;
            this.f8021B = Integer.MIN_VALUE;
            this.f8022C = Integer.MIN_VALUE;
            this.f8023D = 0;
            this.f8024E = true;
            this.f8025F = true;
            this.f8026G = 0.5f;
            this.f8027H = 0.5f;
            this.f8028I = null;
            this.f8029J = 0.0f;
            this.f8030K = 1;
            this.f8031L = -1.0f;
            this.f8032M = -1.0f;
            this.f8033N = 0;
            this.f8034O = 0;
            this.f8035P = 0;
            this.f8036Q = 0;
            this.f8037R = 0;
            this.f8038S = 0;
            this.f8039T = 0;
            this.f8040U = 0;
            this.f8041V = 1.0f;
            this.f8042W = 1.0f;
            this.f8043X = -1;
            this.f8044Y = -1;
            this.f8045Z = -1;
            this.f8047a0 = false;
            this.f8049b0 = false;
            this.f8051c0 = null;
            this.f8053d0 = 0;
            this.f8055e0 = true;
            this.f8057f0 = true;
            this.f8059g0 = false;
            this.f8061h0 = false;
            this.f8063i0 = false;
            this.f8065j0 = false;
            this.f8067k0 = false;
            this.f8069l0 = -1;
            this.f8071m0 = -1;
            this.f8073n0 = -1;
            this.f8075o0 = -1;
            this.f8077p0 = Integer.MIN_VALUE;
            this.f8079q0 = Integer.MIN_VALUE;
            this.f8081r0 = 0.5f;
            this.f8089v0 = new X.e();
            this.f8091w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                int i6 = a.f8095a.get(index);
                switch (i6) {
                    case 1:
                        this.f8045Z = typedArrayObtainStyledAttributes.getInt(index, this.f8045Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f8076p);
                        this.f8076p = resourceId;
                        if (resourceId == -1) {
                            this.f8076p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f8078q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8078q);
                        break;
                    case 4:
                        float f5 = typedArrayObtainStyledAttributes.getFloat(index, this.f8080r) % 360.0f;
                        this.f8080r = f5;
                        if (f5 < 0.0f) {
                            this.f8080r = (360.0f - f5) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f8046a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f8046a);
                        break;
                    case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        this.f8048b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f8048b);
                        break;
                    case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        this.f8050c = typedArrayObtainStyledAttributes.getFloat(index, this.f8050c);
                        break;
                    case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8054e);
                        this.f8054e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f8054e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8056f);
                        this.f8056f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f8056f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8058g);
                        this.f8058g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f8058g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8060h);
                        this.f8060h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f8060h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8062i);
                        this.f8062i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f8062i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8064j);
                        this.f8064j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f8064j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8066k);
                        this.f8066k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f8066k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8068l);
                        this.f8068l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f8068l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8070m);
                        this.f8070m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f8070m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8082s);
                        this.f8082s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f8082s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8084t);
                        this.f8084t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f8084t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8086u);
                        this.f8086u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f8086u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8088v);
                        this.f8088v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f8088v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f8090w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8090w);
                        break;
                    case 22:
                        this.f8092x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8092x);
                        break;
                    case 23:
                        this.f8093y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8093y);
                        break;
                    case 24:
                        this.f8094z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8094z);
                        break;
                    case 25:
                        this.f8020A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8020A);
                        break;
                    case 26:
                        this.f8021B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8021B);
                        break;
                    case 27:
                        this.f8047a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f8047a0);
                        break;
                    case 28:
                        this.f8049b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f8049b0);
                        break;
                    case 29:
                        this.f8026G = typedArrayObtainStyledAttributes.getFloat(index, this.f8026G);
                        break;
                    case 30:
                        this.f8027H = typedArrayObtainStyledAttributes.getFloat(index, this.f8027H);
                        break;
                    case 31:
                        int i7 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f8035P = i7;
                        if (i7 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i8 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f8036Q = i8;
                        if (i8 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f8037R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8037R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f8037R) == -2) {
                                this.f8037R = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f8039T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8039T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f8039T) == -2) {
                                this.f8039T = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f8041V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f8041V));
                        this.f8035P = 2;
                        break;
                    case 36:
                        try {
                            this.f8038S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8038S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f8038S) == -2) {
                                this.f8038S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f8040U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8040U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f8040U) == -2) {
                                this.f8040U = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f8042W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f8042W));
                        this.f8036Q = 2;
                        break;
                    default:
                        switch (i6) {
                            case 44:
                                d.t(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f8031L = typedArrayObtainStyledAttributes.getFloat(index, this.f8031L);
                                break;
                            case 46:
                                this.f8032M = typedArrayObtainStyledAttributes.getFloat(index, this.f8032M);
                                break;
                            case 47:
                                this.f8033N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f8034O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f8043X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f8043X);
                                break;
                            case 50:
                                this.f8044Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f8044Y);
                                break;
                            case 51:
                                this.f8051c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8072n);
                                this.f8072n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f8072n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f8074o);
                                this.f8074o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f8074o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.f8023D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8023D);
                                break;
                            case 55:
                                this.f8022C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f8022C);
                                break;
                            default:
                                switch (i6) {
                                    case 64:
                                        d.r(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.f8024E = true;
                                        break;
                                    case 65:
                                        d.r(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.f8025F = true;
                                        break;
                                    case 66:
                                        this.f8053d0 = typedArrayObtainStyledAttributes.getInt(index, this.f8053d0);
                                        break;
                                    case 67:
                                        this.f8052d = typedArrayObtainStyledAttributes.getBoolean(index, this.f8052d);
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
            this.f8061h0 = false;
            this.f8055e0 = true;
            this.f8057f0 = true;
            int i5 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i5 == -2 && this.f8047a0) {
                this.f8055e0 = false;
                if (this.f8035P == 0) {
                    this.f8035P = 1;
                }
            }
            int i6 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i6 == -2 && this.f8049b0) {
                this.f8057f0 = false;
                if (this.f8036Q == 0) {
                    this.f8036Q = 1;
                }
            }
            if (i5 == 0 || i5 == -1) {
                this.f8055e0 = false;
                if (i5 == 0 && this.f8035P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f8047a0 = true;
                }
            }
            if (i6 == 0 || i6 == -1) {
                this.f8057f0 = false;
                if (i6 == 0 && this.f8036Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f8049b0 = true;
                }
            }
            if (this.f8050c == -1.0f && this.f8046a == -1 && this.f8048b == -1) {
                return;
            }
            this.f8061h0 = true;
            this.f8055e0 = true;
            this.f8057f0 = true;
            if (!(this.f8089v0 instanceof X.g)) {
                this.f8089v0 = new X.g();
            }
            ((X.g) this.f8089v0).x1(this.f8045Z);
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
        public void resolveLayoutDirection(int i5) {
            int i6;
            int i7;
            int i8;
            int i9;
            int i10 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i11 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i5);
            boolean z4 = false;
            boolean z5 = 1 == getLayoutDirection();
            this.f8073n0 = -1;
            this.f8075o0 = -1;
            this.f8069l0 = -1;
            this.f8071m0 = -1;
            this.f8077p0 = this.f8090w;
            this.f8079q0 = this.f8093y;
            float f5 = this.f8026G;
            this.f8081r0 = f5;
            int i12 = this.f8046a;
            this.f8083s0 = i12;
            int i13 = this.f8048b;
            this.f8085t0 = i13;
            float f6 = this.f8050c;
            this.f8087u0 = f6;
            if (z5) {
                int i14 = this.f8082s;
                if (i14 != -1) {
                    this.f8073n0 = i14;
                } else {
                    int i15 = this.f8084t;
                    if (i15 != -1) {
                        this.f8075o0 = i15;
                    } else {
                        i6 = this.f8086u;
                        if (i6 != -1) {
                            this.f8071m0 = i6;
                            z4 = true;
                        }
                        i7 = this.f8088v;
                        if (i7 != -1) {
                            this.f8069l0 = i7;
                            z4 = true;
                        }
                        i8 = this.f8020A;
                        if (i8 != Integer.MIN_VALUE) {
                            this.f8079q0 = i8;
                        }
                        i9 = this.f8021B;
                        if (i9 != Integer.MIN_VALUE) {
                            this.f8077p0 = i9;
                        }
                        if (z4) {
                            this.f8081r0 = 1.0f - f5;
                        }
                        if (this.f8061h0 && this.f8045Z == 1 && this.f8052d) {
                            if (f6 != -1.0f) {
                                this.f8087u0 = 1.0f - f6;
                                this.f8083s0 = -1;
                                this.f8085t0 = -1;
                            } else if (i12 != -1) {
                                this.f8085t0 = i12;
                                this.f8083s0 = -1;
                                this.f8087u0 = -1.0f;
                            } else if (i13 != -1) {
                                this.f8083s0 = i13;
                                this.f8085t0 = -1;
                                this.f8087u0 = -1.0f;
                            }
                        }
                    }
                }
                z4 = true;
                i6 = this.f8086u;
                if (i6 != -1) {
                    this.f8071m0 = i6;
                    z4 = true;
                }
                i7 = this.f8088v;
                if (i7 != -1) {
                    this.f8069l0 = i7;
                    z4 = true;
                }
                i8 = this.f8020A;
                if (i8 != Integer.MIN_VALUE) {
                    this.f8079q0 = i8;
                }
                i9 = this.f8021B;
                if (i9 != Integer.MIN_VALUE) {
                    this.f8077p0 = i9;
                }
                if (z4) {
                    this.f8081r0 = 1.0f - f5;
                }
                if (this.f8061h0) {
                    if (f6 != -1.0f) {
                        this.f8087u0 = 1.0f - f6;
                        this.f8083s0 = -1;
                        this.f8085t0 = -1;
                    } else if (i12 != -1) {
                        this.f8085t0 = i12;
                        this.f8083s0 = -1;
                        this.f8087u0 = -1.0f;
                    } else if (i13 != -1) {
                        this.f8083s0 = i13;
                        this.f8085t0 = -1;
                        this.f8087u0 = -1.0f;
                    }
                }
            } else {
                int i16 = this.f8082s;
                if (i16 != -1) {
                    this.f8071m0 = i16;
                }
                int i17 = this.f8084t;
                if (i17 != -1) {
                    this.f8069l0 = i17;
                }
                int i18 = this.f8086u;
                if (i18 != -1) {
                    this.f8073n0 = i18;
                }
                int i19 = this.f8088v;
                if (i19 != -1) {
                    this.f8075o0 = i19;
                }
                int i20 = this.f8020A;
                if (i20 != Integer.MIN_VALUE) {
                    this.f8077p0 = i20;
                }
                int i21 = this.f8021B;
                if (i21 != Integer.MIN_VALUE) {
                    this.f8079q0 = i21;
                }
            }
            if (this.f8086u == -1 && this.f8088v == -1 && this.f8084t == -1 && this.f8082s == -1) {
                int i22 = this.f8058g;
                if (i22 != -1) {
                    this.f8073n0 = i22;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i11 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i11;
                    }
                } else {
                    int i23 = this.f8060h;
                    if (i23 != -1) {
                        this.f8075o0 = i23;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i11 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i11;
                        }
                    }
                }
                int i24 = this.f8054e;
                if (i24 != -1) {
                    this.f8069l0 = i24;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i10 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i10;
                    return;
                }
                int i25 = this.f8056f;
                if (i25 != -1) {
                    this.f8071m0 = i25;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i10 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i10;
                }
            }
        }

        public b(int i5, int i6) {
            super(i5, i6);
            this.f8046a = -1;
            this.f8048b = -1;
            this.f8050c = -1.0f;
            this.f8052d = true;
            this.f8054e = -1;
            this.f8056f = -1;
            this.f8058g = -1;
            this.f8060h = -1;
            this.f8062i = -1;
            this.f8064j = -1;
            this.f8066k = -1;
            this.f8068l = -1;
            this.f8070m = -1;
            this.f8072n = -1;
            this.f8074o = -1;
            this.f8076p = -1;
            this.f8078q = 0;
            this.f8080r = 0.0f;
            this.f8082s = -1;
            this.f8084t = -1;
            this.f8086u = -1;
            this.f8088v = -1;
            this.f8090w = Integer.MIN_VALUE;
            this.f8092x = Integer.MIN_VALUE;
            this.f8093y = Integer.MIN_VALUE;
            this.f8094z = Integer.MIN_VALUE;
            this.f8020A = Integer.MIN_VALUE;
            this.f8021B = Integer.MIN_VALUE;
            this.f8022C = Integer.MIN_VALUE;
            this.f8023D = 0;
            this.f8024E = true;
            this.f8025F = true;
            this.f8026G = 0.5f;
            this.f8027H = 0.5f;
            this.f8028I = null;
            this.f8029J = 0.0f;
            this.f8030K = 1;
            this.f8031L = -1.0f;
            this.f8032M = -1.0f;
            this.f8033N = 0;
            this.f8034O = 0;
            this.f8035P = 0;
            this.f8036Q = 0;
            this.f8037R = 0;
            this.f8038S = 0;
            this.f8039T = 0;
            this.f8040U = 0;
            this.f8041V = 1.0f;
            this.f8042W = 1.0f;
            this.f8043X = -1;
            this.f8044Y = -1;
            this.f8045Z = -1;
            this.f8047a0 = false;
            this.f8049b0 = false;
            this.f8051c0 = null;
            this.f8053d0 = 0;
            this.f8055e0 = true;
            this.f8057f0 = true;
            this.f8059g0 = false;
            this.f8061h0 = false;
            this.f8063i0 = false;
            this.f8065j0 = false;
            this.f8067k0 = false;
            this.f8069l0 = -1;
            this.f8071m0 = -1;
            this.f8073n0 = -1;
            this.f8075o0 = -1;
            this.f8077p0 = Integer.MIN_VALUE;
            this.f8079q0 = Integer.MIN_VALUE;
            this.f8081r0 = 0.5f;
            this.f8089v0 = new X.e();
            this.f8091w0 = false;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8046a = -1;
            this.f8048b = -1;
            this.f8050c = -1.0f;
            this.f8052d = true;
            this.f8054e = -1;
            this.f8056f = -1;
            this.f8058g = -1;
            this.f8060h = -1;
            this.f8062i = -1;
            this.f8064j = -1;
            this.f8066k = -1;
            this.f8068l = -1;
            this.f8070m = -1;
            this.f8072n = -1;
            this.f8074o = -1;
            this.f8076p = -1;
            this.f8078q = 0;
            this.f8080r = 0.0f;
            this.f8082s = -1;
            this.f8084t = -1;
            this.f8086u = -1;
            this.f8088v = -1;
            this.f8090w = Integer.MIN_VALUE;
            this.f8092x = Integer.MIN_VALUE;
            this.f8093y = Integer.MIN_VALUE;
            this.f8094z = Integer.MIN_VALUE;
            this.f8020A = Integer.MIN_VALUE;
            this.f8021B = Integer.MIN_VALUE;
            this.f8022C = Integer.MIN_VALUE;
            this.f8023D = 0;
            this.f8024E = true;
            this.f8025F = true;
            this.f8026G = 0.5f;
            this.f8027H = 0.5f;
            this.f8028I = null;
            this.f8029J = 0.0f;
            this.f8030K = 1;
            this.f8031L = -1.0f;
            this.f8032M = -1.0f;
            this.f8033N = 0;
            this.f8034O = 0;
            this.f8035P = 0;
            this.f8036Q = 0;
            this.f8037R = 0;
            this.f8038S = 0;
            this.f8039T = 0;
            this.f8040U = 0;
            this.f8041V = 1.0f;
            this.f8042W = 1.0f;
            this.f8043X = -1;
            this.f8044Y = -1;
            this.f8045Z = -1;
            this.f8047a0 = false;
            this.f8049b0 = false;
            this.f8051c0 = null;
            this.f8053d0 = 0;
            this.f8055e0 = true;
            this.f8057f0 = true;
            this.f8059g0 = false;
            this.f8061h0 = false;
            this.f8063i0 = false;
            this.f8065j0 = false;
            this.f8067k0 = false;
            this.f8069l0 = -1;
            this.f8071m0 = -1;
            this.f8073n0 = -1;
            this.f8075o0 = -1;
            this.f8077p0 = Integer.MIN_VALUE;
            this.f8079q0 = Integer.MIN_VALUE;
            this.f8081r0 = 0.5f;
            this.f8089v0 = new X.e();
            this.f8091w0 = false;
        }
    }
}
