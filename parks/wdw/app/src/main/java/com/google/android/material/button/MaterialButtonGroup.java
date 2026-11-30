package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.o;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import gb0.n;
import gb0.r;
import gb0.s;
import gb0.t;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import qa0.l;
import qa0.m;

/* JADX INFO: loaded from: classes30.dex */
@Instrumented
public class MaterialButtonGroup extends LinearLayout {
    private static final int k = l.Widget_Material3_MaterialButtonGroup;
    private final List<n> a;
    private final List<s> b;
    private final b c;
    private final Comparator<MaterialButton> d;
    private Integer[] e;
    r f;
    private s g;
    private int h;
    private t i;
    private boolean j;

    private class b implements MaterialButton.c {
        private b() {
        }

        @Override // com.google.android.material.button.MaterialButton.c
        public void a(MaterialButton materialButton, boolean z) {
            MaterialButtonGroup.this.invalidate();
        }
    }

    public MaterialButtonGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, qa0.c.materialButtonGroupStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ int a(MaterialButtonGroup materialButtonGroup, MaterialButton materialButton, MaterialButton materialButton2) {
        materialButtonGroup.getClass();
        int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
        return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(materialButtonGroup.indexOfChild(materialButton), materialButtonGroup.indexOfChild(materialButton2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    private void b() {
        int iMin;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
            ?? F = f(i);
            MaterialButton materialButtonF = f(i - 1);
            if (this.h <= 0) {
                iMin = Math.min(F.getStrokeWidth(), materialButtonF.getStrokeWidth());
                F.setShouldDrawSurfaceColorStroke(true);
                materialButtonF.setShouldDrawSurfaceColorStroke(true);
            } else {
                F.setShouldDrawSurfaceColorStroke(false);
                materialButtonF.setShouldDrawSurfaceColorStroke(false);
                iMin = 0;
            }
            LinearLayout.LayoutParams layoutParamsD = d(F);
            if (getOrientation() == 0) {
                layoutParamsD.setMarginEnd(0);
                layoutParamsD.setMarginStart(this.h - iMin);
                layoutParamsD.topMargin = 0;
            } else {
                layoutParamsD.bottomMargin = 0;
                layoutParamsD.topMargin = this.h - iMin;
                layoutParamsD.setMarginStart(0);
            }
            F.setLayoutParams(layoutParamsD);
        }
        m(firstVisibleChildIndex);
    }

    private void c() {
        if (this.i == null || getChildCount() == 0) {
            return;
        }
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        int iMin = Integer.MAX_VALUE;
        for (int i = firstVisibleChildIndex; i <= lastVisibleChildIndex; i++) {
            if (j(i)) {
                int iE = e(i);
                if (i != firstVisibleChildIndex && i != lastVisibleChildIndex) {
                    iE /= 2;
                }
                iMin = Math.min(iMin, iE);
            }
        }
        int i2 = firstVisibleChildIndex;
        while (i2 <= lastVisibleChildIndex) {
            if (j(i2)) {
                f(i2).setSizeChange(this.i);
                f(i2).setWidthChangeMax((i2 == firstVisibleChildIndex || i2 == lastVisibleChildIndex) ? iMin : iMin * 2);
            }
            i2++;
        }
    }

    private int e(int i) {
        if (!j(i) || this.i == null) {
            return 0;
        }
        int iMax = Math.max(0, this.i.c(f(i).getWidth()));
        MaterialButton materialButtonI = i(i);
        int allowedWidthDecrease = materialButtonI == null ? 0 : materialButtonI.getAllowedWidthDecrease();
        MaterialButton materialButtonG = g(i);
        return Math.min(iMax, allowedWidthDecrease + (materialButtonG != null ? materialButtonG.getAllowedWidthDecrease() : 0));
    }

    private MaterialButton g(int i) {
        int childCount = getChildCount();
        do {
            i++;
            if (i >= childCount) {
                return null;
            }
        } while (!j(i));
        return f(i);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (j(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (j(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private s.b h(boolean z, boolean z2, int i) {
        s sVar = this.g;
        if (sVar == null || (!z && !z2)) {
            sVar = this.b.get(i);
        }
        return sVar == null ? new s.b(this.a.get(i)) : sVar.i();
    }

    private MaterialButton i(int i) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (j(i2)) {
                return f(i2);
            }
        }
        return null;
    }

    private boolean j(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    private void l() {
        for (int i = 0; i < getChildCount(); i++) {
            f(i).o();
        }
    }

    private void m(int i) {
        if (getChildCount() == 0 || i == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) f(i).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            layoutParams.setMarginEnd(0);
            layoutParams.setMarginStart(0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    private void n() {
        TreeMap treeMap = new TreeMap(this.d);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put(f(i), Integer.valueOf(i));
        }
        this.e = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            LogInstrumentation.e("MButtonGroup", "Child views must be of type MaterialButton.");
            return;
        }
        l();
        this.j = true;
        super.addView(view, i, layoutParams);
        ?? r2 = (MaterialButton) view;
        setGeneratedIdIfNeeded(r2);
        r2.setOnPressedChangeListenerInternal(this.c);
        this.a.add(r2.getShapeAppearanceModel());
        this.b.add(r2.getStateListShapeAppearanceModel());
        r2.setEnabled(isEnabled());
    }

    LinearLayout.LayoutParams d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        n();
        super.dispatchDraw(canvas);
    }

    MaterialButton f(int i) {
        return (MaterialButton) getChildAt(i);
    }

    public t getButtonSizeChange() {
        return this.i;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.e;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        LogInstrumentation.w("MButtonGroup", "Child order wasn't updated");
        return i2;
    }

    public gb0.d getInnerCornerSize() {
        return this.f.e();
    }

    public r getInnerCornerSizeStateList() {
        return this.f;
    }

    public n getShapeAppearance() {
        s sVar = this.g;
        if (sVar == null) {
            return null;
        }
        return sVar.c(true);
    }

    public int getSpacing() {
        return this.h;
    }

    public s getStateListShapeAppearance() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void k(MaterialButton materialButton, int i) {
        int iIndexOfChild = indexOfChild(materialButton);
        if (iIndexOfChild < 0) {
            return;
        }
        MaterialButton materialButtonI = i(iIndexOfChild);
        MaterialButton materialButtonG = g(iIndexOfChild);
        if (materialButtonI == null && materialButtonG == null) {
            return;
        }
        if (materialButtonI == null) {
            materialButtonG.setDisplayedWidthDecrease(i);
        }
        if (materialButtonG == null) {
            materialButtonI.setDisplayedWidthDecrease(i);
        }
        if (materialButtonI == null || materialButtonG == null) {
            return;
        }
        materialButtonI.setDisplayedWidthDecrease(i / 2);
        materialButtonG.setDisplayedWidthDecrease((i + 1) / 2);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    void o() {
        int iH;
        if (!(this.f == null && this.g == null) && this.j) {
            this.j = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int lastVisibleChildIndex = getLastVisibleChildIndex();
            int i = 0;
            while (i < childCount) {
                ?? F = f(i);
                if (F.getVisibility() != 8) {
                    boolean z = i == firstVisibleChildIndex;
                    boolean z2 = i == lastVisibleChildIndex;
                    s.b bVarH = h(z, z2, i);
                    boolean z3 = getOrientation() == 0;
                    boolean zI = o.i(this);
                    if (z3) {
                        iH = z ? 5 : 0;
                        if (z2) {
                            iH |= 10;
                        }
                        if (zI) {
                            iH = s.h(iH);
                        }
                    } else {
                        iH = z ? 3 : 0;
                        if (z2) {
                            iH |= 12;
                        }
                    }
                    s sVarJ = bVarH.n(this.f, ~iH).j();
                    if (sVarJ.f()) {
                        F.setStateListShapeAppearanceModel(sVarJ);
                    } else {
                        F.setShapeAppearanceModel(sVarJ.c(true));
                    }
                }
                i++;
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            l();
            c();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        o();
        b();
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.a.remove(iIndexOfChild);
            this.b.remove(iIndexOfChild);
        }
        this.j = true;
        o();
        l();
        b();
    }

    public void setButtonSizeChange(t tVar) {
        if (this.i != tVar) {
            this.i = tVar;
            c();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        for (int i = 0; i < getChildCount(); i++) {
            f(i).setEnabled(z);
        }
    }

    public void setInnerCornerSize(gb0.d dVar) {
        this.f = r.c(dVar);
        this.j = true;
        o();
        invalidate();
    }

    public void setInnerCornerSizeStateList(r rVar) {
        this.f = rVar;
        this.j = true;
        o();
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (getOrientation() != i) {
            this.j = true;
        }
        super.setOrientation(i);
    }

    public void setShapeAppearance(n nVar) {
        this.g = new s.b(nVar).j();
        this.j = true;
        o();
        invalidate();
    }

    public void setSpacing(int i) {
        this.h = i;
        invalidate();
        requestLayout();
    }

    public void setStateListShapeAppearance(s sVar) {
        this.g = sVar;
        this.j = true;
        o();
        invalidate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonGroup(Context context, AttributeSet attributeSet, int i) {
        int i2 = k;
        super(ib0.a.d(context, attributeSet, i, i2), attributeSet, i);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new b();
        this.d = new Comparator() { // from class: com.google.android.material.button.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MaterialButtonGroup.a(this.a, (MaterialButton) obj, (MaterialButton) obj2);
            }
        };
        this.j = true;
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context2, attributeSet, m.MaterialButtonGroup, i, i2, new int[0]);
        if (typedArrayI.hasValue(m.MaterialButtonGroup_buttonSizeChange)) {
            this.i = t.b(context2, typedArrayI, m.MaterialButtonGroup_buttonSizeChange);
        }
        if (typedArrayI.hasValue(m.MaterialButtonGroup_shapeAppearance)) {
            s sVarB = s.b(context2, typedArrayI, m.MaterialButtonGroup_shapeAppearance);
            this.g = sVarB;
            if (sVarB == null) {
                this.g = new s.b(n.b(context2, typedArrayI.getResourceId(m.MaterialButtonGroup_shapeAppearance, 0), typedArrayI.getResourceId(m.MaterialButtonGroup_shapeAppearanceOverlay, 0)).m()).j();
            }
        }
        if (typedArrayI.hasValue(m.MaterialButtonGroup_innerCornerSize)) {
            this.f = r.b(context2, typedArrayI, m.MaterialButtonGroup_innerCornerSize, new gb0.a(BitmapDescriptorFactory.HUE_RED));
        }
        this.h = typedArrayI.getDimensionPixelSize(m.MaterialButtonGroup_android_spacing, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayI.getBoolean(m.MaterialButtonGroup_android_enabled, true));
        typedArrayI.recycle();
    }
}
