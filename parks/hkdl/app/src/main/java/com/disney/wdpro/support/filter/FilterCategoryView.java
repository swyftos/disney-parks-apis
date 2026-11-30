package com.disney.wdpro.support.filter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import bp.m;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import com.disney.wdpro.support.views.n;
import com.disney.wdpro.support.widget.CheckableButton;
import com.disney.wdpro.support.widget.DrawerPillButton;
import com.disney.wdpro.support.widget.k;
import com.google.common.base.h;
import com.google.common.base.p;
import com.google.common.collect.u0;
import e80.r;
import e80.s;
import j70.g;
import j70.i;
import j70.j;
import j70.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class FilterCategoryView extends LinearLayout {
    private b buttonManager;
    private final List<CheckableButton> checkableButtonList;
    private String collapseIcon;
    private String collapseText;
    private final List<DrawerPillButton> drawerPillButtonList;
    private String expandIcon;
    private String expandText;
    private ExpandableFlowLayout expandableFlowLayout;
    private r filterGroup;
    private final List<s> filterItems;
    private LayoutInflater inflater;
    private c listener;
    private d pillButtonManager;
    private Collection<s> selectedFilters;
    private e selectionMode;
    private f state;
    private TextView txtGroupName;
    private TextView txtToggleButton;
    private boolean usePillStyle;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$support$filter$FilterCategoryView$ViewState;

        static {
            int[] iArr = new int[f.values().length];
            $SwitchMap$com$disney$wdpro$support$filter$FilterCategoryView$ViewState = iArr;
            try {
                iArr[f.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$filter$FilterCategoryView$ViewState[f.COLLAPSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class b {
        private final View.OnClickListener onClickListener;

        private View.OnClickListener c() {
            return new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.e(view);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(View view) {
            CheckableButton checkableButton = (CheckableButton) view;
            for (CheckableButton checkableButton2 : FilterCategoryView.this.checkableButtonList) {
                if (checkableButton2 != checkableButton) {
                    checkableButton2.setChecked(false);
                }
            }
        }

        public void b() {
            Iterator it = FilterCategoryView.this.checkableButtonList.iterator();
            while (it.hasNext()) {
                ((CheckableButton) it.next()).setChecked(false);
            }
        }

        public void d() {
            for (CheckableButton checkableButton : FilterCategoryView.this.checkableButtonList) {
                checkableButton.setOnClickListener(null);
                checkableButton.setTypeface(com.disney.wdpro.support.font.a.c(FilterCategoryView.this.getContext()));
            }
            if (FilterCategoryView.this.selectionMode == e.SINGLE) {
                for (CheckableButton checkableButton2 : FilterCategoryView.this.checkableButtonList) {
                    if (checkableButton2 != null) {
                        checkableButton2.setOnClickListener(this.onClickListener);
                    }
                }
            }
        }

        private b() {
            this.onClickListener = c();
        }
    }

    public interface c {
        void a(f fVar);

        void b(s sVar, boolean z);
    }

    private final class d {
        private final n onClickListener;

        class a extends n {
            a() {
            }

            @Override // com.disney.wdpro.support.views.n
            public void onDebouncedClick(View view) {
                DrawerPillButton drawerPillButton = (DrawerPillButton) view;
                for (DrawerPillButton drawerPillButton2 : FilterCategoryView.this.drawerPillButtonList) {
                    if (drawerPillButton2 != drawerPillButton) {
                        drawerPillButton2.setSelected(false);
                    }
                }
            }
        }

        private n b() {
            return new a();
        }

        public void a() {
            Iterator it = FilterCategoryView.this.drawerPillButtonList.iterator();
            while (it.hasNext()) {
                ((DrawerPillButton) it.next()).setSelected(false);
            }
        }

        public void c() {
            Iterator it = FilterCategoryView.this.drawerPillButtonList.iterator();
            while (it.hasNext()) {
                ((DrawerPillButton) it.next()).setOnClickListener(null);
            }
            if (FilterCategoryView.this.selectionMode == e.SINGLE) {
                for (DrawerPillButton drawerPillButton : FilterCategoryView.this.drawerPillButtonList) {
                    if (drawerPillButton != null) {
                        drawerPillButton.setOnClickListener(this.onClickListener);
                    }
                }
            }
        }

        private d() {
            this.onClickListener = b();
        }
    }

    public enum e {
        SINGLE,
        MULTIPLE
    }

    public enum f {
        NOT_EXPANDABLE,
        EXPANDED,
        COLLAPSED
    }

    public FilterCategoryView(Context context, boolean z) {
        super(context);
        this.checkableButtonList = u0.h();
        this.drawerPillButtonList = u0.h();
        this.filterItems = u0.h();
        this.collapseText = m.a(getContext().getString(l.filter_collapse_text_default));
        this.collapseIcon = getContext().getString(l.filter_collapse_icon_default);
        this.expandText = m.a(getContext().getString(l.filter_expand_text_default));
        this.expandIcon = getContext().getString(l.filter_expand_icon_default);
        this.usePillStyle = z;
        q();
    }

    private void A(CheckableButton checkableButton, s sVar) {
        v80.b.e(checkableButton, new k70.d(getContext()).l(sVar.getValue()).l(checkableButton.isChecked() ? m.a(getResources().getString(l.accessibility_selected)) : getResources().getString(l.letter_split)).l(m.e(getResources().getString(l.accessibility_filter_items_counter), new Object[]{Integer.valueOf(this.filterItems.indexOf(sVar) + 1), Integer.valueOf(this.filterItems.size())})).toString());
    }

    private void B(DrawerPillButton drawerPillButton, s sVar) {
        v80.b.e(drawerPillButton, new k70.d(getContext()).l(sVar.getValue()).l(drawerPillButton.isSelected() ? m.a(getResources().getString(l.accessibility_selected)) : getResources().getString(l.letter_split)).l(m.e(getResources().getString(l.accessibility_filter_items_counter), new Object[]{Integer.valueOf(this.filterItems.indexOf(sVar) + 1), Integer.valueOf(this.filterItems.size())})).toString());
    }

    private void l(List<s> list) {
        if (bp.d.a(list)) {
            return;
        }
        if (this.usePillStyle) {
            this.drawerPillButtonList.addAll(u0.n(list, new h() { // from class: e80.f
                public final Object apply(Object obj) {
                    return this.a.p((s) obj);
                }
            }));
        } else {
            this.checkableButtonList.addAll(u0.n(list, new h() { // from class: e80.g
                public final Object apply(Object obj) {
                    return this.a.o((s) obj);
                }
            }));
        }
    }

    private void m() {
        this.txtGroupName.setContentDescription(this.usePillStyle ? getResources().getQuantityString(j.accessibility_filter_group_title, this.drawerPillButtonList.size(), this.txtGroupName.getText().toString(), Integer.valueOf(this.drawerPillButtonList.size())) : getResources().getQuantityString(j.accessibility_filter_group_title, this.checkableButtonList.size(), this.txtGroupName.getText().toString(), Integer.valueOf(this.checkableButtonList.size())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CheckableButton o(final s sVar) {
        boolean z = false;
        CheckableButton checkableButton = (CheckableButton) this.inflater.inflate(i.item_filter_button, (ViewGroup) this.expandableFlowLayout, false);
        checkableButton.setText(sVar.getValue());
        Collection<s> collection = this.selectedFilters;
        if (collection != null && collection.contains(sVar)) {
            z = true;
        }
        checkableButton.setChecked(z);
        A(checkableButton, sVar);
        checkableButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: e80.k
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                this.a.r(sVar, compoundButton, z2);
            }
        });
        this.expandableFlowLayout.addView(checkableButton);
        return checkableButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DrawerPillButton p(final s sVar) {
        boolean z = false;
        DrawerPillButton drawerPillButton = (DrawerPillButton) this.inflater.inflate(i.item_fast_filter_button, (ViewGroup) this.expandableFlowLayout, false);
        drawerPillButton.e(true);
        drawerPillButton.setText(sVar.getValue());
        Collection<s> collection = this.selectedFilters;
        if (collection != null && collection.contains(sVar)) {
            z = true;
        }
        drawerPillButton.setSelected(z);
        B(drawerPillButton, sVar);
        drawerPillButton.setOnCheckedChangeListener(new k() { // from class: e80.e
            @Override // com.disney.wdpro.support.widget.k
            public final void a(View view, boolean z2) {
                this.a.s(sVar, view, z2);
            }
        });
        this.expandableFlowLayout.addView(drawerPillButton);
        return drawerPillButton;
    }

    private void q() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.inflater = layoutInflaterFrom;
        layoutInflaterFrom.inflate(i.item_filter_radio, (ViewGroup) this, true);
        if (this.usePillStyle) {
            this.pillButtonManager = new d();
        } else {
            this.buttonManager = new b();
        }
        this.selectionMode = e.MULTIPLE;
        this.txtGroupName = (TextView) findViewById(g.group_header);
        this.txtToggleButton = (TextView) findViewById(g.more_options_tv);
        this.expandableFlowLayout = (ExpandableFlowLayout) findViewById(g.options_layout);
        this.txtToggleButton.setOnClickListener(new View.OnClickListener() { // from class: e80.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.t(view);
            }
        });
        this.expandableFlowLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: e80.i
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.v(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(s sVar, CompoundButton compoundButton, boolean z) {
        if (this.usePillStyle) {
            y();
        } else {
            x();
        }
        c cVar = this.listener;
        if (cVar != null) {
            cVar.b(sVar, z);
        }
        compoundButton.announceForAccessibility(z ? m.a(getResources().getString(l.accessibility_selected)) : m.a(getResources().getString(l.accessibility_unselected)));
        A((CheckableButton) compoundButton, sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(s sVar, View view, boolean z) {
        if (this.usePillStyle) {
            y();
        } else {
            x();
        }
        c cVar = this.listener;
        if (cVar != null) {
            cVar.b(sVar, z);
        }
        view.announceForAccessibility(z ? m.a(getResources().getString(l.accessibility_selected)) : m.a(getResources().getString(l.accessibility_unselected)));
        B((DrawerPillButton) view, sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        if (this.expandableFlowLayout.h()) {
            C(f.COLLAPSED, true);
        } else {
            C(f.EXPANDED, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        this.txtToggleButton.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.expandableFlowLayout.g()) {
            return;
        }
        this.txtToggleButton.post(new Runnable() { // from class: e80.l
            @Override // java.lang.Runnable
            public final void run() {
                this.a.u();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(f fVar) {
        v80.b.e(this.txtToggleButton, new k70.d(getContext()).l(f.COLLAPSED.equals(fVar) ? m.a(getResources().getString(l.accessibility_filter_more_options)) : m.a(getResources().getString(l.accessibility_filter_fewer_options))).toString());
    }

    private void x() {
        Iterator<CheckableButton> it = this.checkableButtonList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().isChecked()) {
                i++;
            }
        }
        if (i <= 0) {
            this.txtGroupName.setText(this.filterGroup.w1());
            return;
        }
        String strW1 = this.filterGroup.w1();
        this.txtGroupName.setText(m.e(getContext().getString(l.filter_group_counter), new Object[]{strW1, Integer.valueOf(i)}));
    }

    private void y() {
        String strW1 = this.filterGroup.w1();
        this.txtGroupName.setText(m.e(getContext().getString(l.filter_group_no_counter), new Object[]{strW1}));
    }

    public void C(final f fVar, boolean z) {
        this.state = fVar;
        int i = a.$SwitchMap$com$disney$wdpro$support$filter$FilterCategoryView$ViewState[fVar.ordinal()];
        if (i == 1) {
            if (this.usePillStyle) {
                this.txtToggleButton.setText(this.collapseText);
                String strE = b0.e(this.collapseIcon);
                if (strE != null) {
                    this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(new c80.a(getContext(), j70.f.peptasia, strE, 18.0f, Integer.valueOf(j70.c.show_more_filter)), (Drawable) null, (Drawable) null, (Drawable) null);
                }
                this.txtToggleButton.setTextSize(0, getResources().getDimension(j70.d.font_size_12));
            } else {
                this.txtToggleButton.setText(m.a(getContext().getString(l.filter_less_options)));
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(j70.e.minus_icon, 0, 0, 0);
            }
            if (!this.expandableFlowLayout.h()) {
                this.expandableFlowLayout.j(z);
            }
        } else if (i != 2) {
            if (!this.expandableFlowLayout.h()) {
                this.expandableFlowLayout.j(z);
            }
            this.txtToggleButton.setVisibility(8);
        } else {
            if (this.usePillStyle) {
                this.txtToggleButton.setText(this.expandText);
                String strE2 = b0.e(this.expandIcon);
                if (strE2 != null) {
                    this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(new c80.a(getContext(), j70.f.peptasia, strE2, 18.0f, Integer.valueOf(j70.c.show_more_filter)), (Drawable) null, (Drawable) null, (Drawable) null);
                }
                this.txtToggleButton.setTextSize(0, getResources().getDimension(j70.d.font_size_12));
            } else {
                this.txtToggleButton.setText(m.a(getContext().getString(l.filter_less_options)));
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(j70.e.minus_icon, 0, 0, 0);
            }
            if (this.expandableFlowLayout.h()) {
                this.expandableFlowLayout.j(z);
            }
        }
        c cVar = this.listener;
        if (cVar != null) {
            cVar.a(fVar);
        }
        this.txtToggleButton.postDelayed(new Runnable() { // from class: e80.j
            @Override // java.lang.Runnable
            public final void run() {
                this.a.w(fVar);
            }
        }, 1000L);
    }

    public void D(boolean z) {
        this.txtToggleButton.setVisibility(z ? 0 : 8);
    }

    public r getFilterGroup() {
        return this.filterGroup;
    }

    public f getState() {
        return this.state;
    }

    public void n() {
        if (this.usePillStyle) {
            this.pillButtonManager.a();
        } else {
            this.buttonManager.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setFilterGroup(r rVar) {
        p.t(rVar, "Filter Group should not be null.");
        this.filterGroup = rVar;
    }

    public void setItems(List<s> list) {
        this.filterItems.clear();
        this.filterItems.addAll(list);
        if (this.usePillStyle) {
            this.drawerPillButtonList.clear();
            Iterator<s> it = list.iterator();
            while (it.hasNext()) {
                this.drawerPillButtonList.add(p(it.next()));
            }
        } else {
            this.checkableButtonList.clear();
            Iterator<s> it2 = list.iterator();
            while (it2.hasNext()) {
                this.checkableButtonList.add(o(it2.next()));
            }
        }
        if (this.usePillStyle) {
            this.pillButtonManager.c();
            y();
        } else {
            this.buttonManager.d();
            x();
        }
        m();
    }

    public void setItemsByGroup(Map<String, List<s>> map) {
        if (this.usePillStyle) {
            this.drawerPillButtonList.clear();
        } else {
            this.checkableButtonList.clear();
        }
        this.filterItems.clear();
        String strW1 = this.filterGroup.w1();
        for (Map.Entry<String, List<s>> entry : map.entrySet()) {
            List<s> value = entry.getValue();
            if (!bp.d.a(value)) {
                if (entry.getKey().equals(strW1)) {
                    this.filterItems.addAll(0, value);
                } else {
                    this.filterItems.addAll(value);
                }
            }
        }
        l(map.get(strW1));
        for (Map.Entry<String, List<s>> entry2 : map.entrySet()) {
            String key = entry2.getKey();
            if (!key.equals(strW1)) {
                TextView textView = (TextView) this.inflater.inflate(i.item_filter_subcategory, (ViewGroup) this.expandableFlowLayout, false);
                textView.setText(key);
                this.expandableFlowLayout.addView(textView);
                if (!this.expandableFlowLayout.f() && !this.filterGroup.f1().contains(key)) {
                    this.expandableFlowLayout.setFirstCollapsibleView(textView);
                }
                l(entry2.getValue());
            }
        }
        if (this.usePillStyle) {
            this.pillButtonManager.c();
            y();
        } else {
            this.buttonManager.d();
            x();
        }
        m();
    }

    public void setListener(c cVar) {
        this.listener = cVar;
    }

    public void setNotCollapsibleLines(Integer num) {
        this.expandableFlowLayout.setNotCollapsibleLines(num);
    }

    public void setSelectedFilters(Collection<s> collection) {
        this.selectedFilters = collection;
    }

    public void setSelectionMode(e eVar) {
        this.selectionMode = eVar;
        if (this.usePillStyle) {
            this.pillButtonManager.c();
        } else {
            this.buttonManager.d();
        }
    }

    public void setState(f fVar) {
        C(fVar, false);
    }

    public void z(String str, String str2, String str3, String str4) {
        if (str != null) {
            this.collapseText = str;
        }
        if (str3 != null) {
            this.expandText = str3;
        }
        if (str2 != null) {
            this.collapseIcon = str2;
        }
        if (str4 != null) {
            this.expandIcon = str4;
        }
        int i = j70.f.peptasia;
        int i2 = j70.c.show_more_filter;
        f fVar = this.state;
        if (fVar == f.EXPANDED) {
            this.txtToggleButton.setText(this.collapseText);
            String strE = b0.e(str2);
            if (strE != null) {
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(new c80.a(getContext(), i, strE, 18, Integer.valueOf(i2)), (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (fVar == f.COLLAPSED) {
            this.txtToggleButton.setText(this.expandText);
            String strE2 = b0.e(str4);
            if (strE2 != null) {
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(new c80.a(getContext(), i, strE2, 18, Integer.valueOf(i2)), (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
    }
}
