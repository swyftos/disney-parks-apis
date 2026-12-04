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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements androidx.appcompat.view.menu.g.b, androidx.appcompat.view.menu.n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    e f6557A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f6558p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f6559q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6560r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6561s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private C0776c f6562t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private androidx.appcompat.view.menu.m.a f6563u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    androidx.appcompat.view.menu.g.a f6564v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6565w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6566x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6567y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6568z;

    public interface a {
        boolean a();

        boolean b();
    }

    public static class c extends LinearLayoutCompat.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f6569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f6570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f6571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f6572d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f6573e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f6574f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.f6569a = cVar.f6569a;
        }

        public c(int i5, int i6) {
            super(i5, i6);
            this.f6569a = false;
        }
    }

    private class d implements androidx.appcompat.view.menu.g.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            e eVar = ActionMenuView.this.f6557A;
            return eVar != null && eVar.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.g.a aVar = ActionMenuView.this.f6564v;
            if (aVar != null) {
                aVar.b(gVar);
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
    static int L(View view, int i5, int i6, int i7, int i8) {
        int i9;
        c cVar = (c) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i7) - i8, View.MeasureSpec.getMode(i7));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z4 = false;
        boolean z5 = actionMenuItemView != null && actionMenuItemView.r();
        if (i6 > 0) {
            i9 = 2;
            if (!z5 || i6 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i10 = measuredWidth / i5;
                if (measuredWidth % i5 != 0) {
                    i10++;
                }
                if (!z5 || i10 >= 2) {
                    i9 = i10;
                }
            } else {
                i9 = 0;
            }
        } else {
            i9 = 0;
        }
        if (!cVar.f6569a && z5) {
            z4 = true;
        }
        cVar.f6572d = z4;
        cVar.f6570b = i9;
        view.measure(View.MeasureSpec.makeMeasureSpec(i5 * i9, 1073741824), iMakeMeasureSpec);
        return i9;
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    private void M(int i5, int i6) {
        long j5;
        int i7;
        boolean z4;
        ?? r5;
        int i8;
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i5);
        int size2 = View.MeasureSpec.getSize(i6);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, paddingTop, -2);
        int i9 = size - paddingLeft;
        int i10 = this.f6567y;
        int i11 = i9 / i10;
        int i12 = i9 % i10;
        if (i11 == 0) {
            setMeasuredDimension(i9, 0);
            return;
        }
        int i13 = i10 + (i12 / i11);
        int childCount = getChildCount();
        int iMax = 0;
        int i14 = 0;
        boolean z5 = false;
        int i15 = 0;
        int iMax2 = 0;
        int i16 = 0;
        long j6 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            int i17 = size2;
            if (childAt.getVisibility() == 8) {
                i8 = i13;
            } else {
                boolean z6 = childAt instanceof ActionMenuItemView;
                i15++;
                if (z6) {
                    int i18 = this.f6568z;
                    r5 = 0;
                    childAt.setPadding(i18, 0, i18, 0);
                } else {
                    r5 = 0;
                }
                c cVar = (c) childAt.getLayoutParams();
                cVar.f6574f = r5;
                cVar.f6571c = r5;
                cVar.f6570b = r5;
                cVar.f6572d = r5;
                ((LinearLayout.LayoutParams) cVar).leftMargin = r5;
                ((LinearLayout.LayoutParams) cVar).rightMargin = r5;
                cVar.f6573e = z6 && ((ActionMenuItemView) childAt).r();
                int iL = L(childAt, i13, cVar.f6569a ? 1 : i11, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iL);
                i8 = i13;
                if (cVar.f6572d) {
                    i16++;
                }
                if (cVar.f6569a) {
                    z5 = true;
                }
                i11 -= iL;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iL == 1) {
                    j6 |= (long) (1 << i14);
                }
            }
            i14++;
            size2 = i17;
            i13 = i8;
        }
        int i19 = size2;
        int i20 = i13;
        char c5 = 2;
        boolean z7 = z5 && i15 == 2;
        boolean z8 = false;
        while (true) {
            if (i16 <= 0 || i11 <= 0) {
                j5 = 1;
                break;
            }
            int i21 = Integer.MAX_VALUE;
            long j7 = 0;
            char c6 = c5;
            int i22 = 0;
            int i23 = 0;
            j5 = 1;
            while (i23 < childCount) {
                c cVar2 = (c) getChildAt(i23).getLayoutParams();
                boolean z9 = z7;
                if (cVar2.f6572d) {
                    int i24 = cVar2.f6570b;
                    if (i24 < i21) {
                        j7 = 1 << i23;
                        i21 = i24;
                        i22 = 1;
                    } else if (i24 == i21) {
                        j7 |= 1 << i23;
                        i22++;
                    }
                }
                i23++;
                z7 = z9;
            }
            boolean z10 = z7;
            j6 |= j7;
            if (i22 > i11) {
                break;
            }
            int i25 = i21 + 1;
            int i26 = 0;
            while (i26 < childCount) {
                View childAt2 = getChildAt(i26);
                c cVar3 = (c) childAt2.getLayoutParams();
                long j8 = 1 << i26;
                if ((j7 & j8) == 0) {
                    if (cVar3.f6570b == i25) {
                        j6 |= j8;
                    }
                    i26 = i26;
                } else {
                    if (!z10 || !cVar3.f6573e) {
                        z4 = true;
                    } else if (i11 == 1) {
                        int i27 = this.f6568z;
                        z4 = true;
                        childAt2.setPadding(i27 + i20, 0, i27, 0);
                    } else {
                        z4 = true;
                    }
                    cVar3.f6570b++;
                    cVar3.f6574f = z4;
                    i11--;
                }
                i26++;
            }
            c5 = c6;
            z7 = z10;
            z8 = true;
        }
        boolean z11 = !z5 && i15 == 1;
        if (i11 <= 0 || j6 == 0 || (i11 >= i15 - 1 && !z11 && iMax2 <= 1)) {
            i7 = 0;
        } else {
            float fBitCount = Long.bitCount(j6);
            if (z11) {
                i7 = 0;
            } else {
                if ((j6 & j5) != 0) {
                    i7 = 0;
                    if (!((c) getChildAt(0).getLayoutParams()).f6573e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i7 = 0;
                }
                int i28 = childCount - 1;
                if ((j6 & ((long) (1 << i28))) != 0 && !((c) getChildAt(i28).getLayoutParams()).f6573e) {
                    fBitCount -= 0.5f;
                }
            }
            int i29 = fBitCount > 0.0f ? (int) ((i11 * i20) / fBitCount) : i7;
            boolean z12 = z8;
            for (int i30 = i7; i30 < childCount; i30++) {
                if ((j6 & ((long) (1 << i30))) != 0) {
                    View childAt3 = getChildAt(i30);
                    c cVar4 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar4.f6571c = i29;
                        cVar4.f6574f = true;
                        if (i30 == 0 && !cVar4.f6573e) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = (-i29) / 2;
                        }
                        z12 = true;
                    } else if (cVar4.f6569a) {
                        cVar4.f6571c = i29;
                        cVar4.f6574f = true;
                        ((LinearLayout.LayoutParams) cVar4).rightMargin = (-i29) / 2;
                        z12 = true;
                    } else {
                        if (i30 != 0) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = i29 / 2;
                        }
                        if (i30 != childCount - 1) {
                            ((LinearLayout.LayoutParams) cVar4).rightMargin = i29 / 2;
                        }
                    }
                }
            }
            z8 = z12;
        }
        if (z8) {
            for (int i31 = i7; i31 < childCount; i31++) {
                View childAt4 = getChildAt(i31);
                c cVar5 = (c) childAt4.getLayoutParams();
                if (cVar5.f6574f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar5.f6570b * i20) + cVar5.f6571c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i9, mode != 1073741824 ? iMax : i19);
    }

    public void B() {
        C0776c c0776c = this.f6562t;
        if (c0776c != null) {
            c0776c.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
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

    public c F() {
        c cVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        cVarGenerateDefaultLayoutParams.f6569a = true;
        return cVarGenerateDefaultLayoutParams;
    }

    protected boolean G(int i5) {
        boolean zA = false;
        if (i5 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i5 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i5);
        if (i5 < getChildCount() && (childAt instanceof a)) {
            zA = ((a) childAt).a();
        }
        return (i5 <= 0 || !(childAt2 instanceof a)) ? zA : ((a) childAt2).b() | zA;
    }

    public boolean H() {
        C0776c c0776c = this.f6562t;
        return c0776c != null && c0776c.B();
    }

    public boolean I() {
        C0776c c0776c = this.f6562t;
        return c0776c != null && c0776c.D();
    }

    public boolean J() {
        C0776c c0776c = this.f6562t;
        return c0776c != null && c0776c.E();
    }

    public boolean K() {
        return this.f6561s;
    }

    public androidx.appcompat.view.menu.g N() {
        return this.f6558p;
    }

    public void O(androidx.appcompat.view.menu.m.a aVar, androidx.appcompat.view.menu.g.a aVar2) {
        this.f6563u = aVar;
        this.f6564v = aVar2;
    }

    public boolean P() {
        C0776c c0776c = this.f6562t;
        return c0776c != null && c0776c.K();
    }

    @Override // androidx.appcompat.view.menu.n
    public void a(androidx.appcompat.view.menu.g gVar) {
        this.f6558p = gVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // androidx.appcompat.view.menu.g.b
    public boolean d(androidx.appcompat.view.menu.i iVar) {
        return this.f6558p.L(iVar, 0);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f6558p == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
            this.f6558p = gVar;
            gVar.R(new d());
            C0776c c0776c = new C0776c(context);
            this.f6562t = c0776c;
            c0776c.J(true);
            C0776c c0776c2 = this.f6562t;
            androidx.appcompat.view.menu.m.a bVar = this.f6563u;
            if (bVar == null) {
                bVar = new b();
            }
            c0776c2.e(bVar);
            this.f6558p.c(this.f6562t, this.f6559q);
            this.f6562t.H(this);
        }
        return this.f6558p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f6562t.A();
    }

    public int getPopupTheme() {
        return this.f6560r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0776c c0776c = this.f6562t;
        if (c0776c != null) {
            c0776c.g(false);
            if (this.f6562t.E()) {
                this.f6562t.B();
                this.f6562t.K();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        B();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        int width;
        int paddingLeft;
        if (!this.f6565w) {
            super.onLayout(z4, i5, i6, i7, i8);
            return;
        }
        int childCount = getChildCount();
        int i9 = (i8 - i6) / 2;
        int dividerWidth = getDividerWidth();
        int i10 = i7 - i5;
        int paddingRight = (i10 - getPaddingRight()) - getPaddingLeft();
        boolean zB = f0.b(this);
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f6569a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (G(i13)) {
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
                    int i14 = i9 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i14, width, measuredHeight + i14);
                    paddingRight -= measuredWidth;
                    i11 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    G(i13);
                    i12++;
                }
            }
        }
        if (childCount == 1 && i11 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i15 = (i10 / 2) - (measuredWidth2 / 2);
            int i16 = i9 - (measuredHeight2 / 2);
            childAt2.layout(i15, i16, measuredWidth2 + i15, measuredHeight2 + i16);
            return;
        }
        int i17 = i12 - (i11 ^ 1);
        int iMax = Math.max(0, i17 > 0 ? paddingRight / i17 : 0);
        if (zB) {
            int width2 = getWidth() - getPaddingRight();
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt3 = getChildAt(i18);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f6569a) {
                    int i19 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i20 = i9 - (measuredHeight3 / 2);
                    childAt3.layout(i19 - measuredWidth3, i20, i19, measuredHeight3 + i20);
                    width2 = i19 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt4 = getChildAt(i21);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f6569a) {
                int i22 = paddingLeft2 + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i23 = i9 - (measuredHeight4 / 2);
                childAt4.layout(i22, i23, i22 + measuredWidth4, measuredHeight4 + i23);
                paddingLeft2 = i22 + measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i5, int i6) {
        androidx.appcompat.view.menu.g gVar;
        boolean z4 = this.f6565w;
        boolean z5 = View.MeasureSpec.getMode(i5) == 1073741824;
        this.f6565w = z5;
        if (z4 != z5) {
            this.f6566x = 0;
        }
        int size = View.MeasureSpec.getSize(i5);
        if (this.f6565w && (gVar = this.f6558p) != null && size != this.f6566x) {
            this.f6566x = size;
            gVar.K(true);
        }
        int childCount = getChildCount();
        if (this.f6565w && childCount > 0) {
            M(i5, i6);
            return;
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            c cVar = (c) getChildAt(i7).getLayoutParams();
            ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
            ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
        }
        super.onMeasure(i5, i6);
    }

    public void setExpandedActionViewsExclusive(boolean z4) {
        this.f6562t.G(z4);
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.f6557A = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f6562t.I(drawable);
    }

    public void setOverflowReserved(boolean z4) {
        this.f6561s = z4;
    }

    public void setPopupTheme(int i5) {
        if (this.f6560r != i5) {
            this.f6560r = i5;
            if (i5 == 0) {
                this.f6559q = getContext();
            } else {
                this.f6559q = new ContextThemeWrapper(getContext(), i5);
            }
        }
    }

    public void setPresenter(C0776c c0776c) {
        this.f6562t = c0776c;
        c0776c.H(this);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f5 = context.getResources().getDisplayMetrics().density;
        this.f6567y = (int) (56.0f * f5);
        this.f6568z = (int) (f5 * 4.0f);
        this.f6559q = context;
        this.f6560r = 0;
    }

    private static class b implements androidx.appcompat.view.menu.m.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z4) {
        }
    }
}
