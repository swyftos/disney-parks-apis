package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: ConstraintHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int[] f17475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f17476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f17477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected X.h f17478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f17479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f17480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f17481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View[] f17482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected HashMap<Integer, String> f17483i;

    public b(Context context) {
        super(context);
        this.f17475a = new int[32];
        this.f17479e = false;
        this.f17482h = null;
        this.f17483i = new HashMap<>();
        this.f17477c = context;
        m(null);
    }

    private void d(String str) {
        if (str == null || str.length() == 0 || this.f17477c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iK = k(strTrim);
        if (iK != 0) {
            this.f17483i.put(Integer.valueOf(iK), strTrim);
            e(iK);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    private void e(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f17476b + 1;
        int[] iArr = this.f17475a;
        if (i11 > iArr.length) {
            this.f17475a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f17475a;
        int i12 = this.f17476b;
        iArr2[i12] = i10;
        this.f17476b = i12 + 1;
    }

    private void f(String str) {
        if (str == null || str.length() == 0 || this.f17477c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.b) && strTrim.equals(((ConstraintLayout.b) layoutParams).f17403c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    e(childAt.getId());
                }
            }
        }
    }

    private int j(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f17477c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int k(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iJ = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objS = constraintLayout.s(0, str);
            if (objS instanceof Integer) {
                iJ = ((Integer) objS).intValue();
            }
        }
        if (iJ == 0 && constraintLayout != null) {
            iJ = j(constraintLayout, str);
        }
        if (iJ == 0) {
            try {
                iJ = R$id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iJ == 0 ? this.f17477c.getResources().getIdentifier(str, "id", this.f17477c.getPackageName()) : iJ;
    }

    protected void g() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        h((ConstraintLayout) parent);
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f17475a, this.f17476b);
    }

    protected void h(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f17476b; i10++) {
            View viewU = constraintLayout.u(this.f17475a[i10]);
            if (viewU != null) {
                viewU.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewU.setTranslationZ(viewU.getTranslationZ() + elevation);
                }
            }
        }
    }

    protected View[] l(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f17482h;
        if (viewArr == null || viewArr.length != this.f17476b) {
            this.f17482h = new View[this.f17476b];
        }
        for (int i10 = 0; i10 < this.f17476b; i10++) {
            this.f17482h[i10] = constraintLayout.u(this.f17475a[i10]);
        }
        return this.f17482h;
    }

    protected void m(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f17480f = string;
                    setIds(string);
                } else if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f17481g = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f17480f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f17481g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f17479e) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void r(ConstraintLayout constraintLayout) {
        String str;
        int iJ;
        if (isInEditMode()) {
            setIds(this.f17480f);
        }
        X.h hVar = this.f17478d;
        if (hVar == null) {
            return;
        }
        hVar.c();
        for (int i10 = 0; i10 < this.f17476b; i10++) {
            int i11 = this.f17475a[i10];
            View viewU = constraintLayout.u(i11);
            if (viewU == null && (iJ = j(constraintLayout, (str = this.f17483i.get(Integer.valueOf(i11))))) != 0) {
                this.f17475a[i10] = iJ;
                this.f17483i.put(Integer.valueOf(iJ), str);
                viewU = constraintLayout.u(iJ);
            }
            if (viewU != null) {
                this.f17478d.b(constraintLayout.v(viewU));
            }
        }
        this.f17478d.a(constraintLayout.f17350c);
    }

    public void s() {
        if (this.f17478d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f17441v0 = (X.e) this.f17478d;
        }
    }

    protected void setIds(String str) {
        this.f17480f = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f17476b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                d(str.substring(i10));
                return;
            } else {
                d(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f17481g = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f17476b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                f(str.substring(i10));
                return;
            } else {
                f(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f17480f = null;
        this.f17476b = 0;
        for (int i10 : iArr) {
            e(i10);
        }
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f17480f == null) {
            e(i10);
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17475a = new int[32];
        this.f17479e = false;
        this.f17482h = null;
        this.f17483i = new HashMap<>();
        this.f17477c = context;
        m(attributeSet);
    }

    protected void i(ConstraintLayout constraintLayout) {
    }

    public void o(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public void p(ConstraintLayout constraintLayout) {
    }

    public void q(ConstraintLayout constraintLayout) {
    }

    public void n(X.e eVar, boolean z10) {
    }
}
