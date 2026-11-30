package androidx.constraintlayout.widget;

import a4.i;
import a4.j;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class ConstraintHelper extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int[] f6732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f6733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f6734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected i f6735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f6736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f6737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f6738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View[] f6739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected HashMap<Integer, String> f6740i;

    public ConstraintHelper(Context context) {
        super(context);
        this.f6732a = new int[32];
        this.f6736e = false;
        this.f6739h = null;
        this.f6740i = new HashMap<>();
        this.f6734c = context;
        o(null);
    }

    private void e(String str) {
        if (str == null || str.length() == 0 || this.f6734c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iM = m(strTrim);
        if (iM != 0) {
            this.f6740i.put(Integer.valueOf(iM), strTrim);
            f(iM);
        }
    }

    private void f(int i6) {
        if (i6 == getId()) {
            return;
        }
        int i7 = this.f6733b + 1;
        int[] iArr = this.f6732a;
        if (i7 > iArr.length) {
            this.f6732a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f6732a;
        int i8 = this.f6733b;
        iArr2[i8] = i6;
        this.f6733b = i8 + 1;
    }

    private void g(String str) {
        if (str == null || str.length() == 0 || this.f6734c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.b) && strTrim.equals(((ConstraintLayout.b) layoutParams).f6747c0) && childAt.getId() != -1) {
                f(childAt.getId());
            }
        }
    }

    private int[] k(View view, String str) {
        String[] strArrSplit = str.split(",");
        view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i6 = 0;
        for (String str2 : strArrSplit) {
            int iM = m(str2.trim());
            if (iM != 0) {
                iArr[i6] = iM;
                i6++;
            }
        }
        return i6 != strArrSplit.length ? Arrays.copyOf(iArr, i6) : iArr;
    }

    private int l(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f6734c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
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

    private int m(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iL = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                iL = ((Integer) designInformation).intValue();
            }
        }
        if (iL == 0 && constraintLayout != null) {
            iL = l(constraintLayout, str);
        }
        if (iL == 0) {
            try {
                iL = e.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iL == 0 ? this.f6734c.getResources().getIdentifier(str, "id", this.f6734c.getPackageName()) : iL;
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f6732a, this.f6733b);
    }

    protected void h() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        i((ConstraintLayout) parent);
    }

    protected void i(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i6 = 0; i6 < this.f6733b; i6++) {
            View viewById = constraintLayout.getViewById(this.f6732a[i6]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    protected void j(ConstraintLayout constraintLayout) {
    }

    protected View[] n(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f6739h;
        if (viewArr == null || viewArr.length != this.f6733b) {
            this.f6739h = new View[this.f6733b];
        }
        for (int i6 = 0; i6 < this.f6733b; i6++) {
            this.f6739h[i6] = constraintLayout.getViewById(this.f6732a[i6]);
        }
        return this.f6739h;
    }

    protected void o(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.f7044n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.G1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f6737f = string;
                    setIds(string);
                } else if (index == f.H1) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f6738g = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f6737f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f6738g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f6736e) {
            super.onMeasure(i6, i7);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void p(c.a aVar, j jVar, ConstraintLayout.b bVar, SparseArray<a4.e> sparseArray) {
        c.b bVar2 = aVar.f6849e;
        int[] iArr = bVar2.f6887k0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar2.f6889l0;
            if (str != null) {
                if (str.length() > 0) {
                    c.b bVar3 = aVar.f6849e;
                    bVar3.f6887k0 = k(this, bVar3.f6889l0);
                } else {
                    aVar.f6849e.f6887k0 = null;
                }
            }
        }
        if (jVar == null) {
            return;
        }
        jVar.a();
        if (aVar.f6849e.f6887k0 == null) {
            return;
        }
        int i6 = 0;
        while (true) {
            int[] iArr2 = aVar.f6849e.f6887k0;
            if (i6 >= iArr2.length) {
                return;
            }
            a4.e eVar = sparseArray.get(iArr2[i6]);
            if (eVar != null) {
                jVar.c(eVar);
            }
            i6++;
        }
    }

    public void q(a4.e eVar, boolean z6) {
    }

    public void r(ConstraintLayout constraintLayout) {
    }

    public void s(ConstraintLayout constraintLayout) {
    }

    protected void setIds(String str) {
        this.f6737f = str;
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f6733b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i6);
            if (iIndexOf == -1) {
                e(str.substring(i6));
                return;
            } else {
                e(str.substring(i6, iIndexOf));
                i6 = iIndexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f6738g = str;
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f6733b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i6);
            if (iIndexOf == -1) {
                g(str.substring(i6));
                return;
            } else {
                g(str.substring(i6, iIndexOf));
                i6 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f6737f = null;
        this.f6733b = 0;
        for (int i6 : iArr) {
            f(i6);
        }
    }

    @Override // android.view.View
    public void setTag(int i6, Object obj) {
        super.setTag(i6, obj);
        if (obj == null && this.f6737f == null) {
            f(i6);
        }
    }

    public void t(ConstraintLayout constraintLayout) {
    }

    public void u(a4.f fVar, i iVar, SparseArray<a4.e> sparseArray) {
        iVar.a();
        for (int i6 = 0; i6 < this.f6733b; i6++) {
            iVar.c(sparseArray.get(this.f6732a[i6]));
        }
    }

    public void v(ConstraintLayout constraintLayout) {
        String str;
        int iL;
        if (isInEditMode()) {
            setIds(this.f6737f);
        }
        i iVar = this.f6735d;
        if (iVar == null) {
            return;
        }
        iVar.a();
        for (int i6 = 0; i6 < this.f6733b; i6++) {
            int i7 = this.f6732a[i6];
            View viewById = constraintLayout.getViewById(i7);
            if (viewById == null && (iL = l(constraintLayout, (str = this.f6740i.get(Integer.valueOf(i7))))) != 0) {
                this.f6732a[i6] = iL;
                this.f6740i.put(Integer.valueOf(iL), str);
                viewById = constraintLayout.getViewById(iL);
            }
            if (viewById != null) {
                this.f6735d.c(constraintLayout.getViewWidget(viewById));
            }
        }
        this.f6735d.b(constraintLayout.mLayoutWidget);
    }

    public void w() {
        if (this.f6735d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f6785v0 = (a4.e) this.f6735d;
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6732a = new int[32];
        this.f6736e = false;
        this.f6739h = null;
        this.f6740i = new HashMap<>();
        this.f6734c = context;
        o(attributeSet);
    }
}
