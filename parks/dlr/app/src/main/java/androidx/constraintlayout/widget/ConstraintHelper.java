package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import e4.i;
import e4.j;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class ConstraintHelper extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int[] f6837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f6838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f6839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected i f6840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f6841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f6842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f6843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View[] f6844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected HashMap<Integer, String> f6845i;

    public ConstraintHelper(Context context) {
        super(context);
        this.f6837a = new int[32];
        this.f6841e = false;
        this.f6844h = null;
        this.f6845i = new HashMap<>();
        this.f6839c = context;
        p(null);
    }

    private void e(String str) {
        if (str == null || str.length() == 0 || this.f6839c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iN = n(strTrim);
        if (iN != 0) {
            this.f6845i.put(Integer.valueOf(iN), strTrim);
            f(iN);
        }
    }

    private void f(int i6) {
        if (i6 == getId()) {
            return;
        }
        int i7 = this.f6838b + 1;
        int[] iArr = this.f6837a;
        if (i7 > iArr.length) {
            this.f6837a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f6837a;
        int i8 = this.f6838b;
        iArr2[i8] = i6;
        this.f6838b = i8 + 1;
    }

    private void g(String str) {
        if (str == null || str.length() == 0 || this.f6839c == null) {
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
            if ((layoutParams instanceof ConstraintLayout.b) && strTrim.equals(((ConstraintLayout.b) layoutParams).f6852c0) && childAt.getId() != -1) {
                f(childAt.getId());
            }
        }
    }

    private int[] l(View view, String str) {
        String[] strArrSplit = str.split(",");
        view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i6 = 0;
        for (String str2 : strArrSplit) {
            int iN = n(str2.trim());
            if (iN != 0) {
                iArr[i6] = iN;
                i6++;
            }
        }
        return i6 != strArrSplit.length ? Arrays.copyOf(iArr, i6) : iArr;
    }

    private int m(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f6839c.getResources()) == null) {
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

    private int n(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iM = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                iM = ((Integer) designInformation).intValue();
            }
        }
        if (iM == 0 && constraintLayout != null) {
            iM = m(constraintLayout, str);
        }
        if (iM == 0) {
            try {
                iM = e.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iM == 0 ? this.f6839c.getResources().getIdentifier(str, "id", this.f6839c.getPackageName()) : iM;
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f6837a, this.f6838b);
    }

    public void h(View view) {
        if (view == this || view.getId() == -1 || view.getParent() == null) {
            return;
        }
        this.f6842f = null;
        f(view.getId());
        requestLayout();
    }

    protected void i() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        j((ConstraintLayout) parent);
    }

    protected void j(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i6 = 0; i6 < this.f6838b; i6++) {
            View viewById = constraintLayout.getViewById(this.f6837a[i6]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    protected void k(ConstraintLayout constraintLayout) {
    }

    protected View[] o(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f6844h;
        if (viewArr == null || viewArr.length != this.f6838b) {
            this.f6844h = new View[this.f6838b];
        }
        for (int i6 = 0; i6 < this.f6838b; i6++) {
            this.f6844h[i6] = constraintLayout.getViewById(this.f6837a[i6]);
        }
        return this.f6844h;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f6842f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f6843g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f6841e) {
            super.onMeasure(i6, i7);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void p(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.f7144n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.G1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f6842f = string;
                    setIds(string);
                } else if (index == f.H1) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f6843g = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void q(c.a aVar, j jVar, ConstraintLayout.b bVar, SparseArray<e4.e> sparseArray) {
        c.b bVar2 = aVar.f6954e;
        int[] iArr = bVar2.f6992k0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar2.f6994l0;
            if (str != null) {
                if (str.length() > 0) {
                    c.b bVar3 = aVar.f6954e;
                    bVar3.f6992k0 = l(this, bVar3.f6994l0);
                } else {
                    aVar.f6954e.f6992k0 = null;
                }
            }
        }
        if (jVar == null) {
            return;
        }
        jVar.b();
        if (aVar.f6954e.f6992k0 == null) {
            return;
        }
        int i6 = 0;
        while (true) {
            int[] iArr2 = aVar.f6954e.f6992k0;
            if (i6 >= iArr2.length) {
                return;
            }
            e4.e eVar = sparseArray.get(iArr2[i6]);
            if (eVar != null) {
                jVar.c(eVar);
            }
            i6++;
        }
    }

    public void r(e4.e eVar, boolean z5) {
    }

    public void s(ConstraintLayout constraintLayout) {
    }

    protected void setIds(String str) {
        this.f6842f = str;
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f6838b = 0;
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
        this.f6843g = str;
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f6838b = 0;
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
        this.f6842f = null;
        this.f6838b = 0;
        for (int i6 : iArr) {
            f(i6);
        }
    }

    @Override // android.view.View
    public void setTag(int i6, Object obj) {
        super.setTag(i6, obj);
        if (obj == null && this.f6842f == null) {
            f(i6);
        }
    }

    public void t(ConstraintLayout constraintLayout) {
    }

    public void u(ConstraintLayout constraintLayout) {
    }

    public void v(ConstraintLayout constraintLayout) {
        String str;
        int iM;
        if (isInEditMode()) {
            setIds(this.f6842f);
        }
        i iVar = this.f6840d;
        if (iVar == null) {
            return;
        }
        iVar.b();
        for (int i6 = 0; i6 < this.f6838b; i6++) {
            int i7 = this.f6837a[i6];
            View viewById = constraintLayout.getViewById(i7);
            if (viewById == null && (iM = m(constraintLayout, (str = this.f6845i.get(Integer.valueOf(i7))))) != 0) {
                this.f6837a[i6] = iM;
                this.f6845i.put(Integer.valueOf(iM), str);
                viewById = constraintLayout.getViewById(iM);
            }
            if (viewById != null) {
                this.f6840d.c(constraintLayout.getViewWidget(viewById));
            }
        }
        this.f6840d.a(constraintLayout.mLayoutWidget);
    }

    public void w(e4.f fVar, i iVar, SparseArray<e4.e> sparseArray) {
        iVar.b();
        for (int i6 = 0; i6 < this.f6838b; i6++) {
            iVar.c(sparseArray.get(this.f6837a[i6]));
        }
    }

    public void x() {
        if (this.f6840d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f6890v0 = (e4.e) this.f6840d;
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6837a = new int[32];
        this.f6841e = false;
        this.f6844h = null;
        this.f6845i = new HashMap<>();
        this.f6839c = context;
        p(attributeSet);
    }
}
