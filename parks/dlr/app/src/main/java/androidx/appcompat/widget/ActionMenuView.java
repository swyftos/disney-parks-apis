package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements androidx.appcompat.view.menu.f.b, androidx.appcompat.view.menu.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.appcompat.view.menu.f f1448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ActionMenuPresenter f1452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.appcompat.view.menu.k.a f1453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    androidx.appcompat.view.menu.f.a f1454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    e f1459l;

    public interface a {
        boolean a();

        boolean b();
    }

    private static class b implements androidx.appcompat.view.menu.k.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public void b(androidx.appcompat.view.menu.f fVar, boolean z5) {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean c(androidx.appcompat.view.menu.f fVar) {
            return false;
        }
    }

    public static class c extends LinearLayoutCompat.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f1460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f1461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f1462c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f1463d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f1464e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f1465f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super((ViewGroup.LayoutParams) cVar);
            this.f1460a = cVar.f1460a;
        }

        public c(int i6, int i7) {
            super(i6, i7);
            this.f1460a = false;
        }
    }

    private class d implements androidx.appcompat.view.menu.f.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            e eVar = ActionMenuView.this.f1459l;
            return eVar != null && eVar.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void b(androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.f.a aVar = ActionMenuView.this.f1454g;
            if (aVar != null) {
                aVar.b(fVar);
            }
        }
    }

    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    static int o(View view, int i6, int i7, int i8, int i9) {
        int i10;
        c cVar = (c) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i8) - i9, View.MeasureSpec.getMode(i8));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z5 = false;
        boolean z6 = actionMenuItemView != null && actionMenuItemView.c();
        if (i7 > 0) {
            i10 = 2;
            if (!z6 || i7 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i7 * i6, androidx.customview.widget.a.INVALID_ID), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i11 = measuredWidth / i6;
                if (measuredWidth % i6 != 0) {
                    i11++;
                }
                if (!z6 || i11 >= 2) {
                    i10 = i11;
                }
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        if (!cVar.f1460a && z6) {
            z5 = true;
        }
        cVar.f1463d = z5;
        cVar.f1461b = i10;
        view.measure(View.MeasureSpec.makeMeasureSpec(i6 * i10, 1073741824), iMakeMeasureSpec);
        return i10;
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    private void p(int i6, int i7) {
        long j6;
        int i8;
        boolean z5;
        ?? r6;
        int i9;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, paddingTop, -2);
        int i10 = size - paddingLeft;
        int i11 = this.f1457j;
        int i12 = i10 / i11;
        int i13 = i10 % i11;
        if (i12 == 0) {
            setMeasuredDimension(i10, 0);
            return;
        }
        int i14 = i11 + (i13 / i12);
        int childCount = getChildCount();
        int iMax = 0;
        int i15 = 0;
        boolean z6 = false;
        int i16 = 0;
        int iMax2 = 0;
        int i17 = 0;
        long j7 = 0;
        while (i15 < childCount) {
            View childAt = getChildAt(i15);
            int i18 = size2;
            if (childAt.getVisibility() == 8) {
                i9 = i14;
            } else {
                boolean z7 = childAt instanceof ActionMenuItemView;
                i16++;
                if (z7) {
                    int i19 = this.f1458k;
                    r6 = 0;
                    childAt.setPadding(i19, 0, i19, 0);
                } else {
                    r6 = 0;
                }
                c cVar = (c) childAt.getLayoutParams();
                cVar.f1465f = r6;
                cVar.f1462c = r6;
                cVar.f1461b = r6;
                cVar.f1463d = r6;
                ((LinearLayout.LayoutParams) cVar).leftMargin = r6;
                ((LinearLayout.LayoutParams) cVar).rightMargin = r6;
                cVar.f1464e = z7 && ((ActionMenuItemView) childAt).c();
                int iO = o(childAt, i14, cVar.f1460a ? 1 : i12, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iO);
                i9 = i14;
                if (cVar.f1463d) {
                    i17++;
                }
                if (cVar.f1460a) {
                    z6 = true;
                }
                i12 -= iO;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iO == 1) {
                    j7 |= (long) (1 << i15);
                }
            }
            i15++;
            size2 = i18;
            i14 = i9;
        }
        int i20 = size2;
        int i21 = i14;
        char c6 = 2;
        boolean z8 = z6 && i16 == 2;
        boolean z9 = false;
        while (true) {
            if (i17 <= 0 || i12 <= 0) {
                j6 = 1;
                break;
            }
            int i22 = Integer.MAX_VALUE;
            long j8 = 0;
            char c7 = c6;
            int i23 = 0;
            int i24 = 0;
            j6 = 1;
            while (i24 < childCount) {
                c cVar2 = (c) getChildAt(i24).getLayoutParams();
                boolean z10 = z8;
                if (cVar2.f1463d) {
                    int i25 = cVar2.f1461b;
                    if (i25 < i22) {
                        j8 = 1 << i24;
                        i22 = i25;
                        i23 = 1;
                    } else if (i25 == i22) {
                        j8 |= 1 << i24;
                        i23++;
                    }
                }
                i24++;
                z8 = z10;
            }
            boolean z11 = z8;
            j7 |= j8;
            if (i23 > i12) {
                break;
            }
            int i26 = i22 + 1;
            int i27 = 0;
            while (i27 < childCount) {
                View childAt2 = getChildAt(i27);
                c cVar3 = (c) childAt2.getLayoutParams();
                long j9 = 1 << i27;
                if ((j8 & j9) == 0) {
                    if (cVar3.f1461b == i26) {
                        j7 |= j9;
                    }
                    i27 = i27;
                } else {
                    if (!z11 || !cVar3.f1464e) {
                        z5 = true;
                    } else if (i12 == 1) {
                        int i28 = this.f1458k;
                        z5 = true;
                        childAt2.setPadding(i28 + i21, 0, i28, 0);
                    } else {
                        z5 = true;
                    }
                    cVar3.f1461b++;
                    cVar3.f1465f = z5;
                    i12--;
                }
                i27++;
            }
            c6 = c7;
            z8 = z11;
            z9 = true;
        }
        boolean z12 = !z6 && i16 == 1;
        if (i12 <= 0 || j7 == 0 || (i12 >= i16 - 1 && !z12 && iMax2 <= 1)) {
            i8 = 0;
        } else {
            float fBitCount = Long.bitCount(j7);
            if (z12) {
                i8 = 0;
            } else {
                if ((j7 & j6) != 0) {
                    i8 = 0;
                    if (!((c) getChildAt(0).getLayoutParams()).f1464e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i8 = 0;
                }
                int i29 = childCount - 1;
                if ((j7 & ((long) (1 << i29))) != 0 && !((c) getChildAt(i29).getLayoutParams()).f1464e) {
                    fBitCount -= 0.5f;
                }
            }
            int i30 = fBitCount > 0.0f ? (int) ((i12 * i21) / fBitCount) : i8;
            boolean z13 = z9;
            for (int i31 = i8; i31 < childCount; i31++) {
                if ((j7 & ((long) (1 << i31))) != 0) {
                    View childAt3 = getChildAt(i31);
                    c cVar4 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar4.f1462c = i30;
                        cVar4.f1465f = true;
                        if (i31 == 0 && !cVar4.f1464e) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = (-i30) / 2;
                        }
                        z13 = true;
                    } else if (cVar4.f1460a) {
                        cVar4.f1462c = i30;
                        cVar4.f1465f = true;
                        ((LinearLayout.LayoutParams) cVar4).rightMargin = (-i30) / 2;
                        z13 = true;
                    } else {
                        if (i31 != 0) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = i30 / 2;
                        }
                        if (i31 != childCount - 1) {
                            ((LinearLayout.LayoutParams) cVar4).rightMargin = i30 / 2;
                        }
                    }
                }
            }
            z9 = z13;
        }
        if (z9) {
            for (int i32 = i8; i32 < childCount; i32++) {
                View childAt4 = getChildAt(i32);
                c cVar5 = (c) childAt4.getLayoutParams();
                if (cVar5.f1465f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar5.f1461b * i21) + cVar5.f1462c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i10, mode != 1073741824 ? iMax : i20);
    }

    public void a() {
        ActionMenuPresenter actionMenuPresenter = this.f1452e;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.y();
        }
    }

    @Override // androidx.appcompat.view.menu.f.b
    public boolean b(androidx.appcompat.view.menu.h hVar) {
        return this.f1448a.M(hVar, 0);
    }

    @Override // androidx.appcompat.view.menu.l
    public void c(androidx.appcompat.view.menu.f fVar) {
        this.f1448a = fVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public Menu getMenu() {
        if (this.f1448a == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(context);
            this.f1448a = fVar;
            fVar.S(new d());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.f1452e = actionMenuPresenter;
            actionMenuPresenter.J(true);
            ActionMenuPresenter actionMenuPresenter2 = this.f1452e;
            androidx.appcompat.view.menu.k.a bVar = this.f1453f;
            if (bVar == null) {
                bVar = new b();
            }
            actionMenuPresenter2.h(bVar);
            this.f1448a.c(this.f1452e, this.f1449b);
            this.f1452e.H(this);
        }
        return this.f1448a;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f1452e.A();
    }

    public int getPopupTheme() {
        return this.f1450c;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        c cVar = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (((LinearLayout.LayoutParams) cVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
        }
        return cVar;
    }

    public c i() {
        c cVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        cVarGenerateDefaultLayoutParams.f1460a = true;
        return cVarGenerateDefaultLayoutParams;
    }

    protected boolean j(int i6) {
        boolean zA = false;
        if (i6 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i6 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i6);
        if (i6 < getChildCount() && (childAt instanceof a)) {
            zA = ((a) childAt).a();
        }
        return (i6 <= 0 || !(childAt2 instanceof a)) ? zA : ((a) childAt2).b() | zA;
    }

    public boolean k() {
        ActionMenuPresenter actionMenuPresenter = this.f1452e;
        return actionMenuPresenter != null && actionMenuPresenter.B();
    }

    public boolean l() {
        ActionMenuPresenter actionMenuPresenter = this.f1452e;
        return actionMenuPresenter != null && actionMenuPresenter.D();
    }

    public boolean m() {
        ActionMenuPresenter actionMenuPresenter = this.f1452e;
        return actionMenuPresenter != null && actionMenuPresenter.E();
    }

    public boolean n() {
        return this.f1451d;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f1452e;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.d(false);
            if (this.f1452e.E()) {
                this.f1452e.B();
                this.f1452e.K();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int width;
        int paddingLeft;
        if (!this.f1455h) {
            super.onLayout(z5, i6, i7, i8, i9);
            return;
        }
        int childCount = getChildCount();
        int i10 = (i9 - i7) / 2;
        int dividerWidth = getDividerWidth();
        int i11 = i8 - i6;
        int paddingRight = (i11 - getPaddingRight()) - getPaddingLeft();
        boolean zB = o0.b(this);
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f1460a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i14)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zB) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i15 = i10 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i15, width, measuredHeight + i15);
                    paddingRight -= measuredWidth;
                    i12 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    j(i14);
                    i13++;
                }
            }
        }
        if (childCount == 1 && i12 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i16 = (i11 / 2) - (measuredWidth2 / 2);
            int i17 = i10 - (measuredHeight2 / 2);
            childAt2.layout(i16, i17, measuredWidth2 + i16, measuredHeight2 + i17);
            return;
        }
        int i18 = i13 - (i12 ^ 1);
        int iMax = Math.max(0, i18 > 0 ? paddingRight / i18 : 0);
        if (zB) {
            int width2 = getWidth() - getPaddingRight();
            for (int i19 = 0; i19 < childCount; i19++) {
                View childAt3 = getChildAt(i19);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f1460a) {
                    int i20 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i21 = i10 - (measuredHeight3 / 2);
                    childAt3.layout(i20 - measuredWidth3, i21, i20, measuredHeight3 + i21);
                    width2 = i20 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt4 = getChildAt(i22);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f1460a) {
                int i23 = paddingLeft2 + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i24 = i10 - (measuredHeight4 / 2);
                childAt4.layout(i23, i24, i23 + measuredWidth4, measuredHeight4 + i24);
                paddingLeft2 = i23 + measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i6, int i7) {
        androidx.appcompat.view.menu.f fVar;
        boolean z5 = this.f1455h;
        boolean z6 = View.MeasureSpec.getMode(i6) == 1073741824;
        this.f1455h = z6;
        if (z5 != z6) {
            this.f1456i = 0;
        }
        int size = View.MeasureSpec.getSize(i6);
        if (this.f1455h && (fVar = this.f1448a) != null && size != this.f1456i) {
            this.f1456i = size;
            fVar.L(true);
        }
        int childCount = getChildCount();
        if (this.f1455h && childCount > 0) {
            p(i6, i7);
            return;
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            c cVar = (c) getChildAt(i8).getLayoutParams();
            ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
            ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
        }
        super.onMeasure(i6, i7);
    }

    public androidx.appcompat.view.menu.f q() {
        return this.f1448a;
    }

    public void r(androidx.appcompat.view.menu.k.a aVar, androidx.appcompat.view.menu.f.a aVar2) {
        this.f1453f = aVar;
        this.f1454g = aVar2;
    }

    public boolean s() {
        ActionMenuPresenter actionMenuPresenter = this.f1452e;
        return actionMenuPresenter != null && actionMenuPresenter.K();
    }

    public void setExpandedActionViewsExclusive(boolean z5) {
        this.f1452e.G(z5);
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.f1459l = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f1452e.I(drawable);
    }

    public void setOverflowReserved(boolean z5) {
        this.f1451d = z5;
    }

    public void setPopupTheme(int i6) {
        if (this.f1450c != i6) {
            this.f1450c = i6;
            if (i6 == 0) {
                this.f1449b = getContext();
            } else {
                this.f1449b = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f1452e = actionMenuPresenter;
        actionMenuPresenter.H(this);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f1457j = (int) (56.0f * f6);
        this.f1458k = (int) (f6 * 4.0f);
        this.f1449b = context;
        this.f1450c = 0;
    }
}
