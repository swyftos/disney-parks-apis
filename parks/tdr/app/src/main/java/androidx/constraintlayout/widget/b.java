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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int[] f8123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f8124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f8125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected X.h f8126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f8127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f8128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f8129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View[] f8130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected HashMap<Integer, String> f8131i;

    public b(Context context) {
        super(context);
        this.f8123a = new int[32];
        this.f8127e = false;
        this.f8130h = null;
        this.f8131i = new HashMap<>();
        this.f8125c = context;
        m(null);
    }

    private void d(String str) {
        if (str == null || str.length() == 0 || this.f8125c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iK = k(strTrim);
        if (iK != 0) {
            this.f8131i.put(Integer.valueOf(iK), strTrim);
            e(iK);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    private void e(int i5) {
        if (i5 == getId()) {
            return;
        }
        int i6 = this.f8124b + 1;
        int[] iArr = this.f8123a;
        if (i6 > iArr.length) {
            this.f8123a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f8123a;
        int i7 = this.f8124b;
        iArr2[i7] = i5;
        this.f8124b = i7 + 1;
    }

    private void f(String str) {
        if (str == null || str.length() == 0 || this.f8125c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = constraintLayout.getChildAt(i5);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.b) && strTrim.equals(((ConstraintLayout.b) layoutParams).f8051c0)) {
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
        if (str == null || constraintLayout == null || (resources = this.f8125c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = constraintLayout.getChildAt(i5);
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
            Object objR = constraintLayout.r(0, str);
            if (objR instanceof Integer) {
                iJ = ((Integer) objR).intValue();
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
        return iJ == 0 ? this.f8125c.getResources().getIdentifier(str, "id", this.f8125c.getPackageName()) : iJ;
    }

    protected void g() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        h((ConstraintLayout) parent);
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f8123a, this.f8124b);
    }

    protected void h(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i5 = 0; i5 < this.f8124b; i5++) {
            View viewT = constraintLayout.t(this.f8123a[i5]);
            if (viewT != null) {
                viewT.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewT.setTranslationZ(viewT.getTranslationZ() + elevation);
                }
            }
        }
    }

    protected View[] l(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f8130h;
        if (viewArr == null || viewArr.length != this.f8124b) {
            this.f8130h = new View[this.f8124b];
        }
        for (int i5 = 0; i5 < this.f8124b; i5++) {
            this.f8130h[i5] = constraintLayout.t(this.f8123a[i5]);
        }
        return this.f8130h;
    }

    protected void m(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f8128f = string;
                    setIds(string);
                } else if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f8129g = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f8128f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f8129g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        if (this.f8127e) {
            super.onMeasure(i5, i6);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void r(ConstraintLayout constraintLayout) {
        String str;
        int iJ;
        if (isInEditMode()) {
            setIds(this.f8128f);
        }
        X.h hVar = this.f8126d;
        if (hVar == null) {
            return;
        }
        hVar.c();
        for (int i5 = 0; i5 < this.f8124b; i5++) {
            int i6 = this.f8123a[i5];
            View viewT = constraintLayout.t(i6);
            if (viewT == null && (iJ = j(constraintLayout, (str = this.f8131i.get(Integer.valueOf(i6))))) != 0) {
                this.f8123a[i5] = iJ;
                this.f8131i.put(Integer.valueOf(iJ), str);
                viewT = constraintLayout.t(iJ);
            }
            if (viewT != null) {
                this.f8126d.b(constraintLayout.u(viewT));
            }
        }
        this.f8126d.a(constraintLayout.f7998c);
    }

    public void s() {
        if (this.f8126d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f8089v0 = (X.e) this.f8126d;
        }
    }

    protected void setIds(String str) {
        this.f8128f = str;
        if (str == null) {
            return;
        }
        int i5 = 0;
        this.f8124b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i5);
            if (iIndexOf == -1) {
                d(str.substring(i5));
                return;
            } else {
                d(str.substring(i5, iIndexOf));
                i5 = iIndexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f8129g = str;
        if (str == null) {
            return;
        }
        int i5 = 0;
        this.f8124b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i5);
            if (iIndexOf == -1) {
                f(str.substring(i5));
                return;
            } else {
                f(str.substring(i5, iIndexOf));
                i5 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f8128f = null;
        this.f8124b = 0;
        for (int i5 : iArr) {
            e(i5);
        }
    }

    @Override // android.view.View
    public void setTag(int i5, Object obj) {
        super.setTag(i5, obj);
        if (obj == null && this.f8128f == null) {
            e(i5);
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8123a = new int[32];
        this.f8127e = false;
        this.f8130h = null;
        this.f8131i = new HashMap<>();
        this.f8125c = context;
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

    public void n(X.e eVar, boolean z4) {
    }
}
