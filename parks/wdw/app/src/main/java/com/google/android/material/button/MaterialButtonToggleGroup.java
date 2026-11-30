package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.core.view.r0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import gb0.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import qa0.l;
import qa0.m;
import y4.j;

/* JADX INFO: loaded from: classes30.dex */
@Instrumented
public class MaterialButtonToggleGroup extends MaterialButtonGroup {
    private static final int r = l.Widget_MaterialComponents_MaterialButtonToggleGroup;
    private final LinkedHashSet<b> l;
    private boolean m;
    private boolean n;
    private boolean o;
    private final int p;
    private Set<Integer> q;

    class a extends androidx.core.view.a {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.t0(j.h.a(0, 1, MaterialButtonToggleGroup.this.u(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    public interface b {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, qa0.c.materialButtonToggleGroupStyle);
    }

    private String getChildrenA11yClassName() {
        return (this.n ? RadioButton.class : ToggleButton.class).getName();
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && j(i2)) {
                i++;
            }
        }
        return i;
    }

    private boolean j(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    private void r(int i, boolean z) {
        if (i == -1) {
            LogInstrumentation.e("MButtonToggleGroup", "Button ID is not valid: " + i);
            return;
        }
        HashSet hashSet = new HashSet(this.q);
        if (z && !hashSet.contains(Integer.valueOf(i))) {
            if (this.n && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i));
        } else {
            if (z || !hashSet.contains(Integer.valueOf(i))) {
                return;
            }
            if (!this.o || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i));
            }
        }
        y(hashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setA11yClassName(getChildrenA11yClassName());
    }

    private void t(int i, boolean z) {
        Iterator<b> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().a(this, i, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int u(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) == view) {
                return i;
            }
            if ((getChildAt(i2) instanceof MaterialButton) && j(i2)) {
                i++;
            }
        }
        return -1;
    }

    private void x(int i, boolean z) {
        Object objFindViewById = findViewById(i);
        if (objFindViewById instanceof MaterialButton) {
            this.m = true;
            ((MaterialButton) objFindViewById).setChecked(z);
            this.m = false;
        }
    }

    private void y(Set<Integer> set) {
        Set<Integer> set2 = this.q;
        this.q = new HashSet(set);
        for (int i = 0; i < getChildCount(); i++) {
            int id = f(i).getId();
            x(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                t(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    private void z() {
        String childrenA11yClassName = getChildrenA11yClassName();
        for (int i = 0; i < getChildCount(); i++) {
            f(i).setA11yClassName(childrenA11yClassName);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    @Override // com.google.android.material.button.MaterialButtonGroup, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            LogInstrumentation.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        ?? r2 = (MaterialButton) view;
        setupButtonChild(r2);
        r(r2.getId(), r2.isChecked());
        r0.n0((View) r2, new a());
    }

    public int getCheckedButtonId() {
        if (!this.n || this.q.isEmpty()) {
            return -1;
        }
        return this.q.iterator().next().intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            int id = f(i).getId();
            if (this.q.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.p;
        if (i != -1) {
            y(Collections.singleton(Integer.valueOf(i)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        j.j1(accessibilityNodeInfo).s0(j.g.e(1, getVisibleButtonCount(), false, v() ? 1 : 2));
    }

    public void q(b bVar) {
        this.l.add(bVar);
    }

    public void s() {
        y(new HashSet());
    }

    public void setSelectionRequired(boolean z) {
        this.o = z;
    }

    public void setSingleSelection(boolean z) {
        if (this.n != z) {
            this.n = z;
            s();
        }
        z();
    }

    public boolean v() {
        return this.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void w(MaterialButton materialButton, boolean z) {
        if (this.m) {
            return;
        }
        r(materialButton.getId(), z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i) {
        int i2 = r;
        super(ib0.a.d(context, attributeSet, i, i2), attributeSet, i);
        this.l = new LinkedHashSet<>();
        this.m = false;
        this.q = new HashSet();
        TypedArray typedArrayI = com.google.android.material.internal.l.i(getContext(), attributeSet, m.MaterialButtonToggleGroup, i, i2, new int[0]);
        setSingleSelection(typedArrayI.getBoolean(m.MaterialButtonToggleGroup_singleSelection, false));
        this.p = typedArrayI.getResourceId(m.MaterialButtonToggleGroup_checkedButton, -1);
        this.o = typedArrayI.getBoolean(m.MaterialButtonToggleGroup_selectionRequired, false);
        if (this.f == null) {
            this.f = r.c(new gb0.a(BitmapDescriptorFactory.HUE_RED));
        }
        setEnabled(typedArrayI.getBoolean(m.MaterialButtonToggleGroup_android_enabled, true));
        typedArrayI.recycle();
        setImportantForAccessibility(1);
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }
}
