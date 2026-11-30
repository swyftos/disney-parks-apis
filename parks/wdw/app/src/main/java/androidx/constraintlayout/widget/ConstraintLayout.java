package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.core.impl.ImageFormatConstants;
import androidx.core.app.NotificationCompat;
import e4.k;
import e4.m;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean MEASURE = false;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.1.4";
    private static g sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected androidx.constraintlayout.widget.b mConstraintLayoutSpec;
    private androidx.constraintlayout.widget.c mConstraintSet;
    private int mConstraintSetId;
    private d mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected e4.f mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    c mMeasurer;
    private b4.e mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<e4.e> mTempMapIdToWidget;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6840a;

        static {
            int[] iArr = new int[e4.e.b.values().length];
            f6840a = iArr;
            try {
                iArr[e4.e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6840a[e4.e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6840a[e4.e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6840a[e4.e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class c implements f4.b.InterfaceC0152b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f6891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f6894d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6895e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f6896f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f6897g;

        public c(ConstraintLayout constraintLayout) {
            this.f6891a = constraintLayout;
        }

        private boolean d(int i6, int i7, int i8) {
            if (i6 == i7) {
                return ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            int mode = View.MeasureSpec.getMode(i6);
            View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int size = View.MeasureSpec.getSize(i7);
            if (mode2 != 1073741824) {
                return false;
            }
            if ((mode == Integer.MIN_VALUE || mode == 0) && i8 == size) {
                return ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            return false;
        }

        @Override // f4.b.InterfaceC0152b
        public final void a() {
            int childCount = this.f6891a.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.f6891a.getChildAt(i6);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).a(this.f6891a);
                }
            }
            int size = this.f6891a.mConstraintHelpers.size();
            if (size > 0) {
                for (int i7 = 0; i7 < size; i7++) {
                    ((ConstraintHelper) this.f6891a.mConstraintHelpers.get(i7)).t(this.f6891a);
                }
            }
        }

        @Override // f4.b.InterfaceC0152b
        @SuppressLint({"WrongCall"})
        public final void b(e4.e eVar, f4.b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i6;
            if (eVar == null) {
                return;
            }
            if (eVar.X() == 8 && !eVar.l0()) {
                aVar.f11194e = 0;
                aVar.f11195f = 0;
                aVar.f11196g = 0;
                return;
            }
            if (eVar.M() == null) {
                return;
            }
            e4.e.b bVar = aVar.f11190a;
            e4.e.b bVar2 = aVar.f11191b;
            int i7 = aVar.f11192c;
            int i8 = aVar.f11193d;
            int i9 = this.f6892b + this.f6893c;
            int i10 = this.f6894d;
            View view = (View) eVar.u();
            int[] iArr = a.f6840a;
            int i11 = iArr[bVar.ordinal()];
            if (i11 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
            } else if (i11 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f6896f, i10, -2);
            } else if (i11 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f6896f, i10 + eVar.D(), -1);
            } else if (i11 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f6896f, i10, -2);
                boolean z5 = eVar.f11013w == 1;
                int i12 = aVar.f11199j;
                if (i12 == f4.b.a.f11188l || i12 == f4.b.a.f11189m) {
                    boolean z6 = view.getMeasuredHeight() == eVar.z();
                    if (aVar.f11199j == f4.b.a.f11189m || !z5 || ((z5 && z6) || (view instanceof Placeholder) || eVar.p0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.Y(), 1073741824);
                    }
                }
            }
            int i13 = iArr[bVar2.ordinal()];
            if (i13 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
            } else if (i13 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f6897g, i9, -2);
            } else if (i13 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f6897g, i9 + eVar.W(), -1);
            } else if (i13 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f6897g, i9, -2);
                boolean z7 = eVar.f11015x == 1;
                int i14 = aVar.f11199j;
                if (i14 == f4.b.a.f11188l || i14 == f4.b.a.f11189m) {
                    boolean z8 = view.getMeasuredWidth() == eVar.Y();
                    if (aVar.f11199j == f4.b.a.f11189m || !z7 || ((z7 && z8) || (view instanceof Placeholder) || eVar.q0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.z(), 1073741824);
                    }
                }
            }
            e4.f fVar = (e4.f) eVar.M();
            if (fVar != null && k.b(ConstraintLayout.this.mOptimizationLevel, 256) && view.getMeasuredWidth() == eVar.Y() && view.getMeasuredWidth() < fVar.Y() && view.getMeasuredHeight() == eVar.z() && view.getMeasuredHeight() < fVar.z() && view.getBaseline() == eVar.r() && !eVar.o0() && d(eVar.E(), iMakeMeasureSpec, eVar.Y()) && d(eVar.F(), iMakeMeasureSpec2, eVar.z())) {
                aVar.f11194e = eVar.Y();
                aVar.f11195f = eVar.z();
                aVar.f11196g = eVar.r();
                return;
            }
            e4.e.b bVar3 = e4.e.b.MATCH_CONSTRAINT;
            boolean z9 = bVar == bVar3;
            boolean z10 = bVar2 == bVar3;
            e4.e.b bVar4 = e4.e.b.MATCH_PARENT;
            boolean z11 = bVar2 == bVar4 || bVar2 == e4.e.b.FIXED;
            boolean z12 = bVar == bVar4 || bVar == e4.e.b.FIXED;
            boolean z13 = z9 && eVar.f10980f0 > 0.0f;
            boolean z14 = z10 && eVar.f10980f0 > 0.0f;
            if (view == null) {
                return;
            }
            b bVar5 = (b) view.getLayoutParams();
            int i15 = aVar.f11199j;
            if (i15 != f4.b.a.f11188l && i15 != f4.b.a.f11189m && z9 && eVar.f11013w == 0 && z10 && eVar.f11015x == 0) {
                i6 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof VirtualLayout) && (eVar instanceof m)) {
                    ((VirtualLayout) view).y((m) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                eVar.Z0(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i16 = eVar.f11019z;
                iMax = i16 > 0 ? Math.max(i16, measuredWidth) : measuredWidth;
                int i17 = eVar.A;
                if (i17 > 0) {
                    iMax = Math.min(i17, iMax);
                }
                int i18 = eVar.C;
                iMax2 = i18 > 0 ? Math.max(i18, measuredHeight) : measuredHeight;
                boolean z15 = z12;
                int i19 = eVar.D;
                if (i19 > 0) {
                    iMax2 = Math.min(i19, iMax2);
                }
                if (!k.b(ConstraintLayout.this.mOptimizationLevel, 1)) {
                    if (z13 && z11) {
                        iMax = (int) ((iMax2 * eVar.f10980f0) + 0.5f);
                    } else if (z14 && z15) {
                        iMax2 = (int) ((iMax / eVar.f10980f0) + 0.5f);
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
                    eVar.Z0(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i6 = -1;
            }
            boolean z16 = baseline != i6 ? ConstraintLayout.USE_CONSTRAINTS_HELPER : false;
            aVar.f11198i = (iMax == aVar.f11192c && iMax2 == aVar.f11193d) ? false : ConstraintLayout.USE_CONSTRAINTS_HELPER;
            if (bVar5.f6854g0) {
                z16 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            if (z16 && baseline != -1 && eVar.r() != baseline) {
                aVar.f11198i = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            }
            aVar.f11194e = iMax;
            aVar.f11195f = iMax2;
            aVar.f11197h = z16;
            aVar.f11196g = baseline;
        }

        public void c(int i6, int i7, int i8, int i9, int i10, int i11) {
            this.f6892b = i8;
            this.f6893c = i9;
            this.f6894d = i10;
            this.f6895e = i11;
            this.f6896f = i6;
            this.f6897g = i7;
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new e4.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(null, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static g getSharedValues() {
        if (sSharedValues == null) {
            sSharedValues = new g();
        }
        return sSharedValues;
    }

    private final e4.e getTargetWidget(int i6) {
        if (i6 == 0) {
            return this.mLayoutWidget;
        }
        View viewFindViewById = this.mChildrenByIds.get(i6);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i6)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.mLayoutWidget;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((b) viewFindViewById.getLayoutParams()).f6884v0;
    }

    private void init(AttributeSet attributeSet, int i6, int i7) {
        this.mLayoutWidget.F0(this);
        this.mLayoutWidget.a2(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.ConstraintLayout_Layout, i6, i7);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                if (index == f.ConstraintLayout_Layout_android_minWidth) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == f.ConstraintLayout_Layout_android_minHeight) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == f.ConstraintLayout_Layout_android_maxWidth) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == f.ConstraintLayout_Layout_android_maxHeight) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == f.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == f.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == f.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                        this.mConstraintSet = cVar;
                        cVar.I(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.b2(this.mOptimizationLevel);
    }

    private void markHierarchyDirty() {
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    private void setChildrenConstraints() {
        ConstraintLayout constraintLayout;
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            e4.e viewWidget = getViewWidget(getChildAt(i6));
            if (viewWidget != null) {
                viewWidget.v0();
            }
        }
        if (zIsInEditMode) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    getTargetWidget(childAt.getId()).G0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.mConstraintSetId != -1) {
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt2 = getChildAt(i8);
                if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof Constraints)) {
                    this.mConstraintSet = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        androidx.constraintlayout.widget.c cVar = this.mConstraintSet;
        if (cVar != null) {
            cVar.k(this, USE_CONSTRAINTS_HELPER);
        }
        this.mLayoutWidget.y1();
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                this.mConstraintHelpers.get(i9).v(this);
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt3 = getChildAt(i10);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).b(this);
            }
        }
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt4 = getChildAt(i11);
            this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
        }
        int i12 = 0;
        while (i12 < childCount) {
            View childAt5 = this.getChildAt(i12);
            e4.e viewWidget2 = this.getViewWidget(childAt5);
            if (viewWidget2 == null) {
                constraintLayout = this;
            } else {
                b bVar = (b) childAt5.getLayoutParams();
                this.mLayoutWidget.c(viewWidget2);
                constraintLayout = this;
                constraintLayout.applyConstraintsFromLayoutParams(zIsInEditMode, childAt5, viewWidget2, bVar, this.mTempMapIdToWidget);
            }
            i12++;
            this = constraintLayout;
        }
    }

    private void setWidgetBaseline(e4.e eVar, b bVar, SparseArray<e4.e> sparseArray, int i6, e4.d.b bVar2) {
        View view = this.mChildrenByIds.get(i6);
        e4.e eVar2 = sparseArray.get(i6);
        if (eVar2 == null || view == null || !(view.getLayoutParams() instanceof b)) {
            return;
        }
        bVar.f6854g0 = USE_CONSTRAINTS_HELPER;
        e4.d.b bVar3 = e4.d.b.BASELINE;
        if (bVar2 == bVar3) {
            b bVar4 = (b) view.getLayoutParams();
            bVar4.f6854g0 = USE_CONSTRAINTS_HELPER;
            bVar4.f6884v0.O0(USE_CONSTRAINTS_HELPER);
        }
        eVar.q(bVar3).b(eVar2.q(bVar2), bVar.D, bVar.C, USE_CONSTRAINTS_HELPER);
        eVar.O0(USE_CONSTRAINTS_HELPER);
        eVar.q(e4.d.b.TOP).q();
        eVar.q(e4.d.b.BOTTOM).q();
    }

    private boolean updateHierarchy() {
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6).isLayoutRequested()) {
                z5 = USE_CONSTRAINTS_HELPER;
                break;
            }
        }
        if (z5) {
            setChildrenConstraints();
        }
        return z5;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    public void applyConstraintsFromLayoutParams(boolean z5, View view, e4.e eVar, b bVar, SparseArray<e4.e> sparseArray) {
        e4.e eVar2;
        e4.e eVar3;
        e4.e eVar4;
        e4.e eVar5;
        b bVar2;
        e4.e eVar6;
        float f6;
        int i6;
        bVar.b();
        bVar.f6886w0 = false;
        eVar.n1(view.getVisibility());
        if (bVar.f6860j0) {
            eVar.X0(USE_CONSTRAINTS_HELPER);
            eVar.n1(8);
        }
        eVar.F0(view);
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).r(eVar, this.mLayoutWidget.U1());
        }
        if (bVar.f6856h0) {
            e4.h hVar = (e4.h) eVar;
            int i7 = bVar.f6878s0;
            int i8 = bVar.f6880t0;
            float f7 = bVar.f6882u0;
            if (f7 != -1.0f) {
                hVar.D1(f7);
                return;
            } else if (i7 != -1) {
                hVar.B1(i7);
                return;
            } else {
                if (i8 != -1) {
                    hVar.C1(i8);
                    return;
                }
                return;
            }
        }
        int i9 = bVar.f6864l0;
        int i10 = bVar.f6866m0;
        int i11 = bVar.f6868n0;
        int i12 = bVar.f6870o0;
        int i13 = bVar.f6872p0;
        int i14 = bVar.f6874q0;
        float f8 = bVar.f6876r0;
        int i15 = bVar.f6871p;
        if (i15 != -1) {
            e4.e eVar7 = sparseArray.get(i15);
            if (eVar7 != null) {
                eVar.m(eVar7, bVar.f6875r, bVar.f6873q);
            }
            eVar6 = eVar;
            bVar2 = bVar;
        } else {
            if (i9 != -1) {
                e4.e eVar8 = sparseArray.get(i9);
                if (eVar8 != null) {
                    e4.d.b bVar3 = e4.d.b.LEFT;
                    eVar.g0(bVar3, eVar8, bVar3, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i13);
                }
            } else if (i10 != -1 && (eVar2 = sparseArray.get(i10)) != null) {
                eVar.g0(e4.d.b.LEFT, eVar2, e4.d.b.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i13);
            }
            if (i11 != -1) {
                e4.e eVar9 = sparseArray.get(i11);
                if (eVar9 != null) {
                    eVar.g0(e4.d.b.RIGHT, eVar9, e4.d.b.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i14);
                }
            } else if (i12 != -1 && (eVar3 = sparseArray.get(i12)) != null) {
                e4.d.b bVar4 = e4.d.b.RIGHT;
                eVar.g0(bVar4, eVar3, bVar4, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i14);
            }
            int i16 = bVar.f6857i;
            if (i16 != -1) {
                e4.e eVar10 = sparseArray.get(i16);
                if (eVar10 != null) {
                    e4.d.b bVar5 = e4.d.b.TOP;
                    eVar.g0(bVar5, eVar10, bVar5, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f6887x);
                }
            } else {
                int i17 = bVar.f6859j;
                if (i17 != -1 && (eVar4 = sparseArray.get(i17)) != null) {
                    eVar.g0(e4.d.b.TOP, eVar4, e4.d.b.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f6887x);
                }
            }
            int i18 = bVar.f6861k;
            if (i18 != -1) {
                e4.e eVar11 = sparseArray.get(i18);
                if (eVar11 != null) {
                    eVar.g0(e4.d.b.BOTTOM, eVar11, e4.d.b.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f6889z);
                }
            } else {
                int i19 = bVar.f6863l;
                if (i19 != -1 && (eVar5 = sparseArray.get(i19)) != null) {
                    e4.d.b bVar6 = e4.d.b.BOTTOM;
                    eVar.g0(bVar6, eVar5, bVar6, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f6889z);
                }
            }
            int i20 = bVar.f6865m;
            if (i20 != -1) {
                bVar2 = bVar;
                setWidgetBaseline(eVar, bVar2, sparseArray, i20, e4.d.b.BASELINE);
            } else {
                bVar2 = bVar;
                int i21 = bVar2.f6867n;
                if (i21 != -1) {
                    setWidgetBaseline(eVar, bVar2, sparseArray, i21, e4.d.b.TOP);
                } else {
                    int i22 = bVar2.f6869o;
                    if (i22 != -1) {
                        setWidgetBaseline(eVar, bVar2, sparseArray, i22, e4.d.b.BOTTOM);
                        eVar6 = eVar;
                    }
                    if (f8 >= 0.0f) {
                        eVar6.Q0(f8);
                    }
                    f6 = bVar2.H;
                    if (f6 >= 0.0f) {
                        eVar6.h1(f6);
                    }
                }
            }
            eVar6 = eVar;
            if (f8 >= 0.0f) {
                eVar6.Q0(f8);
            }
            f6 = bVar2.H;
            if (f6 >= 0.0f) {
                eVar6.h1(f6);
            }
        }
        if (z5 && ((i6 = bVar2.X) != -1 || bVar2.Y != -1)) {
            eVar6.f1(i6, bVar2.Y);
        }
        if (bVar2.f6850e0) {
            eVar6.T0(e4.e.b.FIXED);
            eVar6.o1(((ViewGroup.MarginLayoutParams) bVar2).width);
            if (((ViewGroup.MarginLayoutParams) bVar2).width == -2) {
                eVar6.T0(e4.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).width == -1) {
            if (bVar2.f6842a0) {
                eVar6.T0(e4.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.T0(e4.e.b.MATCH_PARENT);
            }
            eVar6.q(e4.d.b.LEFT).f10965g = ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
            eVar6.q(e4.d.b.RIGHT).f10965g = ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
        } else {
            eVar6.T0(e4.e.b.MATCH_CONSTRAINT);
            eVar6.o1(0);
        }
        if (bVar2.f6852f0) {
            eVar6.k1(e4.e.b.FIXED);
            eVar6.P0(((ViewGroup.MarginLayoutParams) bVar2).height);
            if (((ViewGroup.MarginLayoutParams) bVar2).height == -2) {
                eVar6.k1(e4.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).height == -1) {
            if (bVar2.f6844b0) {
                eVar6.k1(e4.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.k1(e4.e.b.MATCH_PARENT);
            }
            eVar6.q(e4.d.b.TOP).f10965g = ((ViewGroup.MarginLayoutParams) bVar2).topMargin;
            eVar6.q(e4.d.b.BOTTOM).f10965g = ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
        } else {
            eVar6.k1(e4.e.b.MATCH_CONSTRAINT);
            eVar6.P0(0);
        }
        eVar6.H0(bVar2.I);
        eVar6.V0(bVar2.L);
        eVar6.m1(bVar2.M);
        eVar6.R0(bVar2.N);
        eVar6.i1(bVar2.O);
        eVar6.p1(bVar2.f6848d0);
        eVar6.U0(bVar2.P, bVar2.R, bVar2.T, bVar2.V);
        eVar6.l1(bVar2.Q, bVar2.S, bVar2.U, bVar2.W);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.mConstraintHelpers.get(i6).u(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i8 = Integer.parseInt(strArrSplit[0]);
                        int i9 = Integer.parseInt(strArrSplit[1]);
                        int i10 = Integer.parseInt(strArrSplit[2]);
                        int i11 = (int) ((i8 / 1080.0f) * width);
                        int i12 = (int) ((i9 / 1920.0f) * height);
                        int i13 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f6 = i11;
                        float f7 = i12;
                        float f8 = i11 + ((int) ((i10 / 1080.0f) * width));
                        canvas.drawLine(f6, f7, f8, f7, paint);
                        float f9 = i12 + i13;
                        canvas.drawLine(f8, f7, f8, f9, paint);
                        canvas.drawLine(f8, f9, f6, f9, paint);
                        canvas.drawLine(f6, f9, f6, f7, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f6, f7, f8, f9, paint);
                        canvas.drawLine(f6, f9, f8, f7, paint);
                    }
                }
            }
        }
    }

    public void fillMetrics(b4.e eVar) {
        this.mLayoutWidget.M1(eVar);
    }

    @Override // android.view.View
    public void forceLayout() {
        markHierarchyDirty();
        super.forceLayout();
    }

    public Object getDesignInformation(int i6, Object obj) {
        if (i6 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.O1();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.mLayoutWidget.f10997o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.mLayoutWidget.f10997o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.mLayoutWidget.f10997o = "parent";
            }
        }
        if (this.mLayoutWidget.v() == null) {
            e4.f fVar = this.mLayoutWidget;
            fVar.G0(fVar.f10997o);
            this.mLayoutWidget.v();
        }
        for (e4.e eVar : this.mLayoutWidget.v1()) {
            View view = (View) eVar.u();
            if (view != null) {
                if (eVar.f10997o == null && (id = view.getId()) != -1) {
                    eVar.f10997o = getContext().getResources().getResourceEntryName(id);
                }
                if (eVar.v() == null) {
                    eVar.G0(eVar.f10997o);
                    eVar.v();
                }
            }
        }
        this.mLayoutWidget.Q(sb);
        return sb.toString();
    }

    public View getViewById(int i6) {
        return this.mChildrenByIds.get(i6);
    }

    public final e4.e getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f6884v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f6884v0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isRtl() {
        if ((getContext().getApplicationInfo().flags & 4194304) == 0 || 1 != getLayoutDirection()) {
            return false;
        }
        return USE_CONSTRAINTS_HELPER;
    }

    public void loadLayoutDescription(int i6) {
        if (i6 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.b(getContext(), this, i6);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            b bVar = (b) childAt.getLayoutParams();
            e4.e eVar = bVar.f6884v0;
            if ((childAt.getVisibility() != 8 || bVar.f6856h0 || bVar.f6858i0 || bVar.f6862k0 || zIsInEditMode) && !bVar.f6860j0) {
                int iZ = eVar.Z();
                int iA0 = eVar.a0();
                int iY = eVar.Y() + iZ;
                int iZ2 = eVar.z() + iA0;
                childAt.layout(iZ, iA0, iY, iZ2);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iZ, iA0, iY, iZ2);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                this.mConstraintHelpers.get(i11).s(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.mOnMeasureWidthMeasureSpec == i6) {
            int i8 = this.mOnMeasureHeightMeasureSpec;
        }
        if (!this.mDirtyHierarchy) {
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                if (getChildAt(i9).isLayoutRequested()) {
                    this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
                    break;
                }
            }
        }
        this.mOnMeasureWidthMeasureSpec = i6;
        this.mOnMeasureHeightMeasureSpec = i7;
        this.mLayoutWidget.d2(isRtl());
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            if (updateHierarchy()) {
                this.mLayoutWidget.f2();
            }
        }
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i6, i7);
        resolveMeasuredDimension(i6, i7, this.mLayoutWidget.Y(), this.mLayoutWidget.z(), this.mLayoutWidget.V1(), this.mLayoutWidget.T1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        e4.e viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof e4.h)) {
            b bVar = (b) view.getLayoutParams();
            e4.h hVar = new e4.h();
            bVar.f6884v0 = hVar;
            bVar.f6856h0 = USE_CONSTRAINTS_HELPER;
            hVar.E1(bVar.Z);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.x();
            ((b) view.getLayoutParams()).f6858i0 = USE_CONSTRAINTS_HELPER;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        this.mLayoutWidget.x1(getViewWidget(view));
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    protected void parseLayoutDescription(int i6) {
        this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.b(getContext(), this, i6);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        markHierarchyDirty();
        super.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resolveMeasuredDimension(int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
        c cVar = this.mMeasurer;
        int i10 = cVar.f6895e;
        int iResolveSizeAndState = View.resolveSizeAndState(i8 + cVar.f6894d, i6, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i9 + i10, i7, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z5) {
            iMin |= 16777216;
        }
        if (z6) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resolveSystem(e4.f fVar, int i6, int i7, int i8) {
        int i9;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i8);
        int size2 = View.MeasureSpec.getSize(i8);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i10 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.mMeasurer.c(i7, i8, iMax, iMax2, paddingWidth, i10);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (isRtl()) {
                i9 = iMax4;
            }
            int i11 = size - paddingWidth;
            int i12 = size2 - i10;
            setSelfDimensionBehaviour(fVar, mode, i11, mode2, i12);
            fVar.W1(i6, mode, i11, mode2, i12, this.mLastMeasureWidth, this.mLastMeasureHeight, i9, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i9 = iMax3;
        int i13 = size - paddingWidth;
        int i14 = size2 - i10;
        setSelfDimensionBehaviour(fVar, mode, i13, mode2, i14);
        fVar.W1(i6, mode, i13, mode2, i14, this.mLastMeasureWidth, this.mLastMeasureHeight, i9, iMax);
    }

    public void setConstraintSet(androidx.constraintlayout.widget.c cVar) {
        this.mConstraintSet = cVar;
    }

    public void setDesignInformation(int i6, Object obj, Object obj2) {
        if (i6 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.mDesignIds.put(strSubstring, (Integer) obj2);
        }
    }

    @Override // android.view.View
    public void setId(int i6) {
        this.mChildrenByIds.remove(getId());
        super.setId(i6);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i6) {
        if (i6 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i6;
        requestLayout();
    }

    public void setMaxWidth(int i6) {
        if (i6 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i6;
        requestLayout();
    }

    public void setMinHeight(int i6) {
        if (i6 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i6;
        requestLayout();
    }

    public void setMinWidth(int i6) {
        if (i6 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i6;
        requestLayout();
    }

    public void setOnConstraintsChanged(d dVar) {
        androidx.constraintlayout.widget.b bVar = this.mConstraintLayoutSpec;
        if (bVar != null) {
            bVar.c(dVar);
        }
    }

    public void setOptimizationLevel(int i6) {
        this.mOptimizationLevel = i6;
        this.mLayoutWidget.b2(i6);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 e4.e$b) = (r2v3 e4.e$b), (r2v0 e4.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    protected void setSelfDimensionBehaviour(e4.f fVar, int i6, int i7, int i8, int i9) {
        e4.e.b bVar;
        c cVar = this.mMeasurer;
        int i10 = cVar.f6895e;
        int i11 = cVar.f6894d;
        e4.e.b bVar2 = e4.e.b.FIXED;
        int childCount = getChildCount();
        if (i6 == Integer.MIN_VALUE) {
            bVar = e4.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i7 = Math.max(0, this.mMinWidth);
            }
        } else if (i6 == 0) {
            bVar = e4.e.b.WRAP_CONTENT;
            i7 = childCount == 0 ? Math.max(0, this.mMinWidth) : 0;
        } else if (i6 != 1073741824) {
            bVar = bVar2;
        } else {
            i7 = Math.min(this.mMaxWidth - i11, i7);
            bVar = bVar2;
        }
        if (i8 == Integer.MIN_VALUE) {
            bVar2 = e4.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i9 = Math.max(0, this.mMinHeight);
            }
        } else if (i8 == 0) {
            bVar2 = e4.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i9 = Math.max(0, this.mMinHeight);
            } else {
                i9 = 0;
            }
        } else if (i8 != 1073741824) {
            i9 = 0;
        } else {
            i9 = Math.min(this.mMaxHeight - i10, i9);
        }
        if (i7 != fVar.Y() || i9 != fVar.z()) {
            fVar.S1();
        }
        fVar.q1(0);
        fVar.r1(0);
        fVar.b1(this.mMaxWidth - i11);
        fVar.a1(this.mMaxHeight - i10);
        fVar.e1(0);
        fVar.d1(0);
        fVar.T0(bVar);
        fVar.o1(i7);
        fVar.k1(bVar2);
        fVar.P0(i9);
        fVar.e1(this.mMinWidth - i11);
        fVar.d1(this.mMinHeight - i10);
    }

    public void setState(int i6, int i7, int i8) {
        androidx.constraintlayout.widget.b bVar = this.mConstraintLayoutSpec;
        if (bVar != null) {
            bVar.d(i6, i7, i8);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new e4.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new e4.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i6, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new e4.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i6, i7);
    }

    public static class b extends ViewGroup.MarginLayoutParams {
        public int A;
        public int B;
        public int C;
        public int D;
        boolean E;
        boolean F;
        public float G;
        public float H;
        public String I;
        float J;
        int K;
        public float L;
        public float M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public float V;
        public float W;
        public int X;
        public int Y;
        public int Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6841a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f6842a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6843b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public boolean f6844b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f6845c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public String f6846c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f6847d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f6848d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6849e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        boolean f6850e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6851f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        boolean f6852f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6853g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        boolean f6854g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f6855h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        boolean f6856h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f6857i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        boolean f6858i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f6859j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        boolean f6860j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f6861k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        boolean f6862k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f6863l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f6864l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f6865m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        int f6866m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f6867n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        int f6868n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f6869o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        int f6870o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f6871p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        int f6872p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f6873q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        int f6874q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f6875r;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        float f6876r0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f6877s;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        int f6878s0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f6879t;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        int f6880t0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f6881u;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        float f6882u0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f6883v;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        e4.e f6884v0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f6885w;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public boolean f6886w0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f6887x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f6888y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f6889z;

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f6890a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f6890a = sparseIntArray;
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintWidth, 64);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintHeight, 65);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(f.ConstraintLayout_Layout_guidelineUseRtl, 67);
                sparseIntArray.append(f.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_marginBaseline, 54);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_constraintTag, 51);
                sparseIntArray.append(f.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6841a = -1;
            this.f6843b = -1;
            this.f6845c = -1.0f;
            this.f6847d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6849e = -1;
            this.f6851f = -1;
            this.f6853g = -1;
            this.f6855h = -1;
            this.f6857i = -1;
            this.f6859j = -1;
            this.f6861k = -1;
            this.f6863l = -1;
            this.f6865m = -1;
            this.f6867n = -1;
            this.f6869o = -1;
            this.f6871p = -1;
            this.f6873q = 0;
            this.f6875r = 0.0f;
            this.f6877s = -1;
            this.f6879t = -1;
            this.f6881u = -1;
            this.f6883v = -1;
            this.f6885w = androidx.customview.widget.a.INVALID_ID;
            this.f6887x = androidx.customview.widget.a.INVALID_ID;
            this.f6888y = androidx.customview.widget.a.INVALID_ID;
            this.f6889z = androidx.customview.widget.a.INVALID_ID;
            this.A = androidx.customview.widget.a.INVALID_ID;
            this.B = androidx.customview.widget.a.INVALID_ID;
            this.C = androidx.customview.widget.a.INVALID_ID;
            this.D = 0;
            this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f6842a0 = false;
            this.f6844b0 = false;
            this.f6846c0 = null;
            this.f6848d0 = 0;
            this.f6850e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6852f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6854g0 = false;
            this.f6856h0 = false;
            this.f6858i0 = false;
            this.f6860j0 = false;
            this.f6862k0 = false;
            this.f6864l0 = -1;
            this.f6866m0 = -1;
            this.f6868n0 = -1;
            this.f6870o0 = -1;
            this.f6872p0 = androidx.customview.widget.a.INVALID_ID;
            this.f6874q0 = androidx.customview.widget.a.INVALID_ID;
            this.f6876r0 = 0.5f;
            this.f6884v0 = new e4.e();
            this.f6886w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                int i7 = a.f6890a.get(index);
                switch (i7) {
                    case 1:
                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f6871p);
                        this.f6871p = resourceId;
                        if (resourceId == -1) {
                            this.f6871p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f6873q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6873q);
                        break;
                    case 4:
                        float f6 = typedArrayObtainStyledAttributes.getFloat(index, this.f6875r) % 360.0f;
                        this.f6875r = f6;
                        if (f6 < 0.0f) {
                            this.f6875r = (360.0f - f6) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f6841a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6841a);
                        break;
                    case 6:
                        this.f6843b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6843b);
                        break;
                    case 7:
                        this.f6845c = typedArrayObtainStyledAttributes.getFloat(index, this.f6845c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6849e);
                        this.f6849e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f6849e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6851f);
                        this.f6851f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f6851f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6853g);
                        this.f6853g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f6853g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6855h);
                        this.f6855h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f6855h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6857i);
                        this.f6857i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f6857i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6859j);
                        this.f6859j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f6859j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6861k);
                        this.f6861k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f6861k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6863l);
                        this.f6863l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f6863l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6865m);
                        this.f6865m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f6865m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6877s);
                        this.f6877s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f6877s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6879t);
                        this.f6879t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f6879t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6881u);
                        this.f6881u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f6881u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6883v);
                        this.f6883v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f6883v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f6885w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6885w);
                        break;
                    case 22:
                        this.f6887x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6887x);
                        break;
                    case 23:
                        this.f6888y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6888y);
                        break;
                    case 24:
                        this.f6889z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6889z);
                        break;
                    case NotificationCompat.MessagingStyle.MAXIMUM_RETAINED_MESSAGES /* 25 */:
                        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.f6842a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f6842a0);
                        break;
                    case 28:
                        this.f6844b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f6844b0);
                        break;
                    case 29:
                        this.G = typedArrayObtainStyledAttributes.getFloat(index, this.G);
                        break;
                    case 30:
                        this.H = typedArrayObtainStyledAttributes.getFloat(index, this.H);
                        break;
                    case 31:
                        this.P = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.Q = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                        try {
                            this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.R) == -2) {
                                this.R = -2;
                            }
                        }
                        break;
                    case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                        try {
                            this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.T) == -2) {
                                this.T = -2;
                            }
                        }
                        break;
                    case 35:
                        this.V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.V));
                        this.P = 2;
                        break;
                    case 36:
                        try {
                            this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.S) == -2) {
                                this.S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.U) == -2) {
                                this.U = -2;
                            }
                        }
                        break;
                    case 38:
                        this.W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.W));
                        this.Q = 2;
                        break;
                    default:
                        switch (i7) {
                            case 44:
                                androidx.constraintlayout.widget.c.N(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.L = typedArrayObtainStyledAttributes.getFloat(index, this.L);
                                break;
                            case 46:
                                this.M = typedArrayObtainStyledAttributes.getFloat(index, this.M);
                                break;
                            case 47:
                                this.N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.X);
                                break;
                            case 50:
                                this.Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Y);
                                break;
                            case 51:
                                this.f6846c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6867n);
                                this.f6867n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f6867n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6869o);
                                this.f6869o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f6869o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                break;
                            case 55:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            default:
                                switch (i7) {
                                    case 64:
                                        androidx.constraintlayout.widget.c.L(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                                        break;
                                    case 65:
                                        androidx.constraintlayout.widget.c.L(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                                        break;
                                    case 66:
                                        this.f6848d0 = typedArrayObtainStyledAttributes.getInt(index, this.f6848d0);
                                        break;
                                    case 67:
                                        this.f6847d = typedArrayObtainStyledAttributes.getBoolean(index, this.f6847d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            b();
        }

        public String a() {
            return this.f6846c0;
        }

        public void b() {
            this.f6856h0 = false;
            this.f6850e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6852f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            int i6 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i6 == -2 && this.f6842a0) {
                this.f6850e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i7 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i7 == -2 && this.f6844b0) {
                this.f6852f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i6 == 0 || i6 == -1) {
                this.f6850e0 = false;
                if (i6 == 0 && this.P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f6842a0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                }
            }
            if (i7 == 0 || i7 == -1) {
                this.f6852f0 = false;
                if (i7 == 0 && this.Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f6844b0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
                }
            }
            if (this.f6845c == -1.0f && this.f6841a == -1 && this.f6843b == -1) {
                return;
            }
            this.f6856h0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6850e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6852f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            if (!(this.f6884v0 instanceof e4.h)) {
                this.f6884v0 = new e4.h();
            }
            ((e4.h) this.f6884v0).E1(this.Z);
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
        public void resolveLayoutDirection(int i6) {
            int i7;
            int i8;
            int i9;
            int i10;
            int i11 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i12 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i6);
            boolean z5 = false;
            boolean z6 = 1 == getLayoutDirection();
            this.f6868n0 = -1;
            this.f6870o0 = -1;
            this.f6864l0 = -1;
            this.f6866m0 = -1;
            this.f6872p0 = this.f6885w;
            this.f6874q0 = this.f6888y;
            float f6 = this.G;
            this.f6876r0 = f6;
            int i13 = this.f6841a;
            this.f6878s0 = i13;
            int i14 = this.f6843b;
            this.f6880t0 = i14;
            float f7 = this.f6845c;
            this.f6882u0 = f7;
            if (z6) {
                int i15 = this.f6877s;
                if (i15 != -1) {
                    this.f6868n0 = i15;
                } else {
                    int i16 = this.f6879t;
                    if (i16 != -1) {
                        this.f6870o0 = i16;
                    } else {
                        i7 = this.f6881u;
                        if (i7 != -1) {
                            this.f6866m0 = i7;
                            z5 = true;
                        }
                        i8 = this.f6883v;
                        if (i8 != -1) {
                            this.f6864l0 = i8;
                            z5 = true;
                        }
                        i9 = this.A;
                        if (i9 != Integer.MIN_VALUE) {
                            this.f6874q0 = i9;
                        }
                        i10 = this.B;
                        if (i10 != Integer.MIN_VALUE) {
                            this.f6872p0 = i10;
                        }
                        if (z5) {
                            this.f6876r0 = 1.0f - f6;
                        }
                        if (this.f6856h0 && this.Z == 1 && this.f6847d) {
                            if (f7 != -1.0f) {
                                this.f6882u0 = 1.0f - f7;
                                this.f6878s0 = -1;
                                this.f6880t0 = -1;
                            } else if (i13 != -1) {
                                this.f6880t0 = i13;
                                this.f6878s0 = -1;
                                this.f6882u0 = -1.0f;
                            } else if (i14 != -1) {
                                this.f6878s0 = i14;
                                this.f6880t0 = -1;
                                this.f6882u0 = -1.0f;
                            }
                        }
                    }
                }
                z5 = true;
                i7 = this.f6881u;
                if (i7 != -1) {
                    this.f6866m0 = i7;
                    z5 = true;
                }
                i8 = this.f6883v;
                if (i8 != -1) {
                    this.f6864l0 = i8;
                    z5 = true;
                }
                i9 = this.A;
                if (i9 != Integer.MIN_VALUE) {
                    this.f6874q0 = i9;
                }
                i10 = this.B;
                if (i10 != Integer.MIN_VALUE) {
                    this.f6872p0 = i10;
                }
                if (z5) {
                    this.f6876r0 = 1.0f - f6;
                }
                if (this.f6856h0) {
                    if (f7 != -1.0f) {
                        this.f6882u0 = 1.0f - f7;
                        this.f6878s0 = -1;
                        this.f6880t0 = -1;
                    } else if (i13 != -1) {
                        this.f6880t0 = i13;
                        this.f6878s0 = -1;
                        this.f6882u0 = -1.0f;
                    } else if (i14 != -1) {
                        this.f6878s0 = i14;
                        this.f6880t0 = -1;
                        this.f6882u0 = -1.0f;
                    }
                }
            } else {
                int i17 = this.f6877s;
                if (i17 != -1) {
                    this.f6866m0 = i17;
                }
                int i18 = this.f6879t;
                if (i18 != -1) {
                    this.f6864l0 = i18;
                }
                int i19 = this.f6881u;
                if (i19 != -1) {
                    this.f6868n0 = i19;
                }
                int i20 = this.f6883v;
                if (i20 != -1) {
                    this.f6870o0 = i20;
                }
                int i21 = this.A;
                if (i21 != Integer.MIN_VALUE) {
                    this.f6872p0 = i21;
                }
                int i22 = this.B;
                if (i22 != Integer.MIN_VALUE) {
                    this.f6874q0 = i22;
                }
            }
            if (this.f6881u == -1 && this.f6883v == -1 && this.f6879t == -1 && this.f6877s == -1) {
                int i23 = this.f6853g;
                if (i23 != -1) {
                    this.f6868n0 = i23;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i12 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i12;
                    }
                } else {
                    int i24 = this.f6855h;
                    if (i24 != -1) {
                        this.f6870o0 = i24;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i12 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i12;
                        }
                    }
                }
                int i25 = this.f6849e;
                if (i25 != -1) {
                    this.f6864l0 = i25;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i11 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i11;
                    return;
                }
                int i26 = this.f6851f;
                if (i26 != -1) {
                    this.f6866m0 = i26;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i11 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i11;
                }
            }
        }

        public b(int i6, int i7) {
            super(i6, i7);
            this.f6841a = -1;
            this.f6843b = -1;
            this.f6845c = -1.0f;
            this.f6847d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6849e = -1;
            this.f6851f = -1;
            this.f6853g = -1;
            this.f6855h = -1;
            this.f6857i = -1;
            this.f6859j = -1;
            this.f6861k = -1;
            this.f6863l = -1;
            this.f6865m = -1;
            this.f6867n = -1;
            this.f6869o = -1;
            this.f6871p = -1;
            this.f6873q = 0;
            this.f6875r = 0.0f;
            this.f6877s = -1;
            this.f6879t = -1;
            this.f6881u = -1;
            this.f6883v = -1;
            this.f6885w = androidx.customview.widget.a.INVALID_ID;
            this.f6887x = androidx.customview.widget.a.INVALID_ID;
            this.f6888y = androidx.customview.widget.a.INVALID_ID;
            this.f6889z = androidx.customview.widget.a.INVALID_ID;
            this.A = androidx.customview.widget.a.INVALID_ID;
            this.B = androidx.customview.widget.a.INVALID_ID;
            this.C = androidx.customview.widget.a.INVALID_ID;
            this.D = 0;
            this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f6842a0 = false;
            this.f6844b0 = false;
            this.f6846c0 = null;
            this.f6848d0 = 0;
            this.f6850e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6852f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6854g0 = false;
            this.f6856h0 = false;
            this.f6858i0 = false;
            this.f6860j0 = false;
            this.f6862k0 = false;
            this.f6864l0 = -1;
            this.f6866m0 = -1;
            this.f6868n0 = -1;
            this.f6870o0 = -1;
            this.f6872p0 = androidx.customview.widget.a.INVALID_ID;
            this.f6874q0 = androidx.customview.widget.a.INVALID_ID;
            this.f6876r0 = 0.5f;
            this.f6884v0 = new e4.e();
            this.f6886w0 = false;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6841a = -1;
            this.f6843b = -1;
            this.f6845c = -1.0f;
            this.f6847d = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6849e = -1;
            this.f6851f = -1;
            this.f6853g = -1;
            this.f6855h = -1;
            this.f6857i = -1;
            this.f6859j = -1;
            this.f6861k = -1;
            this.f6863l = -1;
            this.f6865m = -1;
            this.f6867n = -1;
            this.f6869o = -1;
            this.f6871p = -1;
            this.f6873q = 0;
            this.f6875r = 0.0f;
            this.f6877s = -1;
            this.f6879t = -1;
            this.f6881u = -1;
            this.f6883v = -1;
            this.f6885w = androidx.customview.widget.a.INVALID_ID;
            this.f6887x = androidx.customview.widget.a.INVALID_ID;
            this.f6888y = androidx.customview.widget.a.INVALID_ID;
            this.f6889z = androidx.customview.widget.a.INVALID_ID;
            this.A = androidx.customview.widget.a.INVALID_ID;
            this.B = androidx.customview.widget.a.INVALID_ID;
            this.C = androidx.customview.widget.a.INVALID_ID;
            this.D = 0;
            this.E = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.F = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f6842a0 = false;
            this.f6844b0 = false;
            this.f6846c0 = null;
            this.f6848d0 = 0;
            this.f6850e0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6852f0 = ConstraintLayout.USE_CONSTRAINTS_HELPER;
            this.f6854g0 = false;
            this.f6856h0 = false;
            this.f6858i0 = false;
            this.f6860j0 = false;
            this.f6862k0 = false;
            this.f6864l0 = -1;
            this.f6866m0 = -1;
            this.f6868n0 = -1;
            this.f6870o0 = -1;
            this.f6872p0 = androidx.customview.widget.a.INVALID_ID;
            this.f6874q0 = androidx.customview.widget.a.INVALID_ID;
            this.f6876r0 = 0.5f;
            this.f6884v0 = new e4.e();
            this.f6886w0 = false;
        }
    }
}
