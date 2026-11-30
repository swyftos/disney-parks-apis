package com.disney.wdpro.support.filter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import com.disney.wdpro.support.widget.CheckableButton;
import com.disney.wdpro.support.widget.DrawerPillButton;
import com.google.common.collect.n1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class FilterCategoryView extends LinearLayout {
    private static final int CONTENT_DESC_DELAY_FULL_MS = 1000;
    private b buttonManager;
    private final List<CheckableButton> checkableButtonList;
    private String collapseIcon;
    private String collapseText;
    private final List<DrawerPillButton> drawerPillButtonList;
    private String expandIcon;
    private String expandText;
    private ExpandableFlowLayout expandableFlowLayout;
    private u filterGroup;
    private final List<w> filterItems;
    private LayoutInflater inflater;
    private c listener;
    private d pillButtonManager;
    private Collection<w> selectedFilters;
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
            return new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.n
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
                checkableButton.setTypeface(com.disney.wdpro.support.font.a.d(FilterCategoryView.this.getContext()));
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

        void b(w wVar, boolean z);
    }

    private final class d {
        private final com.disney.wdpro.support.views.n onClickListener;

        class a extends com.disney.wdpro.support.views.n {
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

        private com.disney.wdpro.support.views.n b() {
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
        this.checkableButtonList = n1.i();
        this.drawerPillButtonList = n1.i();
        this.filterItems = n1.i();
        this.collapseText = com.disney.wdpro.commons.utils.m.a(getContext().getString(h70.l.filter_collapse_text_default));
        this.collapseIcon = getContext().getString(h70.l.filter_collapse_icon_default);
        this.expandText = com.disney.wdpro.commons.utils.m.a(getContext().getString(h70.l.filter_expand_text_default));
        this.expandIcon = getContext().getString(h70.l.filter_expand_icon_default);
        this.usePillStyle = z;
        q();
    }

    private void A(CheckableButton checkableButton, w wVar) {
        com.disney.wdpro.facility.flex.b.g(checkableButton, new com.disney.wdpro.support.accessibility.d(getContext()).m(wVar.getValue()).m(checkableButton.isChecked() ? com.disney.wdpro.commons.utils.m.a(getResources().getString(h70.l.accessibility_selected)) : getResources().getString(h70.l.letter_split)).m(com.disney.wdpro.commons.utils.m.e(getResources().getString(h70.l.accessibility_filter_items_counter), new Object[]{Integer.valueOf(this.filterItems.indexOf(wVar) + 1), Integer.valueOf(this.filterItems.size())})).toString());
    }

    private void B(DrawerPillButton drawerPillButton, w wVar) {
        com.disney.wdpro.facility.flex.b.g(drawerPillButton, new com.disney.wdpro.support.accessibility.d(getContext()).m(wVar.getValue()).m(drawerPillButton.isSelected() ? com.disney.wdpro.commons.utils.m.a(getResources().getString(h70.l.accessibility_selected)) : getResources().getString(h70.l.letter_split)).m(com.disney.wdpro.commons.utils.m.e(getResources().getString(h70.l.accessibility_filter_items_counter), new Object[]{Integer.valueOf(this.filterItems.indexOf(wVar) + 1), Integer.valueOf(this.filterItems.size())})).toString());
    }

    private void l(List<w> list) {
        if (com.disney.wdpro.commons.utils.d.a(list)) {
            return;
        }
        if (this.usePillStyle) {
            this.drawerPillButtonList.addAll(n1.o(list, new com.google.common.base.k() { // from class: com.disney.wdpro.support.filter.g
                public final Object apply(Object obj) {
                    return this.a.p((w) obj);
                }
            }));
        } else {
            this.checkableButtonList.addAll(n1.o(list, new com.google.common.base.k() { // from class: com.disney.wdpro.support.filter.h
                public final Object apply(Object obj) {
                    return this.a.o((w) obj);
                }
            }));
        }
    }

    private void m() {
        this.txtGroupName.setContentDescription(this.usePillStyle ? getResources().getQuantityString(h70.j.accessibility_filter_group_title, this.drawerPillButtonList.size(), this.txtGroupName.getText().toString(), Integer.valueOf(this.drawerPillButtonList.size())) : getResources().getQuantityString(h70.j.accessibility_filter_group_title, this.checkableButtonList.size(), this.txtGroupName.getText().toString(), Integer.valueOf(this.checkableButtonList.size())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CheckableButton o(final w wVar) {
        boolean z = false;
        CheckableButton checkableButton = (CheckableButton) this.inflater.inflate(h70.i.item_filter_button, (ViewGroup) this.expandableFlowLayout, false);
        checkableButton.setText(wVar.getValue());
        Collection<w> collection = this.selectedFilters;
        if (collection != null && collection.contains(wVar)) {
            z = true;
        }
        checkableButton.setChecked(z);
        A(checkableButton, wVar);
        checkableButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.support.filter.l
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                this.a.r(wVar, compoundButton, z2);
            }
        });
        this.expandableFlowLayout.addView(checkableButton);
        return checkableButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DrawerPillButton p(final w wVar) {
        boolean z = false;
        DrawerPillButton drawerPillButton = (DrawerPillButton) this.inflater.inflate(h70.i.item_fast_filter_button, (ViewGroup) this.expandableFlowLayout, false);
        drawerPillButton.e(true);
        drawerPillButton.setText(wVar.getValue());
        Collection<w> collection = this.selectedFilters;
        if (collection != null && collection.contains(wVar)) {
            z = true;
        }
        drawerPillButton.setSelected(z);
        B(drawerPillButton, wVar);
        drawerPillButton.setOnCheckedChangeListener(new com.disney.wdpro.support.widget.k() { // from class: com.disney.wdpro.support.filter.f
            @Override // com.disney.wdpro.support.widget.k
            public final void a(View view, boolean z2) {
                this.a.s(wVar, view, z2);
            }
        });
        this.expandableFlowLayout.addView(drawerPillButton);
        return drawerPillButton;
    }

    private void q() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.inflater = layoutInflaterFrom;
        layoutInflaterFrom.inflate(h70.i.item_filter_radio, (ViewGroup) this, true);
        if (this.usePillStyle) {
            this.pillButtonManager = new d();
        } else {
            this.buttonManager = new b();
        }
        this.selectionMode = e.MULTIPLE;
        this.txtGroupName = (TextView) findViewById(h70.g.group_header);
        this.txtToggleButton = (TextView) findViewById(h70.g.more_options_tv);
        this.expandableFlowLayout = (ExpandableFlowLayout) findViewById(h70.g.options_layout);
        this.txtToggleButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.filter.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.t(view);
            }
        });
        this.expandableFlowLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.support.filter.j
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.v(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(w wVar, CompoundButton compoundButton, boolean z) {
        if (this.usePillStyle) {
            y();
        } else {
            x();
        }
        c cVar = this.listener;
        if (cVar != null) {
            cVar.b(wVar, z);
        }
        compoundButton.announceForAccessibility(z ? com.disney.wdpro.commons.utils.m.a(getResources().getString(h70.l.accessibility_selected)) : com.disney.wdpro.commons.utils.m.a(getResources().getString(h70.l.accessibility_unselected)));
        A((CheckableButton) compoundButton, wVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(w wVar, View view, boolean z) {
        if (this.usePillStyle) {
            y();
        } else {
            x();
        }
        c cVar = this.listener;
        if (cVar != null) {
            cVar.b(wVar, z);
        }
        view.announceForAccessibility(z ? com.disney.wdpro.commons.utils.m.a(getResources().getString(h70.l.accessibility_selected)) : com.disney.wdpro.commons.utils.m.a(getResources().getString(h70.l.accessibility_unselected)));
        B((DrawerPillButton) view, wVar);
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
        this.txtToggleButton.post(new Runnable() { // from class: com.disney.wdpro.support.filter.m
            @Override // java.lang.Runnable
            public final void run() {
                this.a.u();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(f fVar) {
        com.disney.wdpro.facility.flex.b.g(this.txtToggleButton, new com.disney.wdpro.support.accessibility.d(getContext()).m(f.COLLAPSED.equals(fVar) ? com.disney.wdpro.commons.utils.m.a(getResources().getString(h70.l.accessibility_filter_more_options)) : com.disney.wdpro.commons.utils.m.a(getResources().getString(h70.l.accessibility_filter_fewer_options))).toString());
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
            this.txtGroupName.setText(this.filterGroup.m1());
            return;
        }
        String strM1 = this.filterGroup.m1();
        this.txtGroupName.setText(com.disney.wdpro.commons.utils.m.e(getContext().getString(h70.l.filter_group_counter), new Object[]{strM1, Integer.valueOf(i)}));
    }

    private void y() {
        String strM1 = this.filterGroup.m1();
        this.txtGroupName.setText(com.disney.wdpro.commons.utils.m.e(getContext().getString(h70.l.filter_group_no_counter), new Object[]{strM1}));
    }

    public void C(final f fVar, boolean z) {
        this.state = fVar;
        int i = a.$SwitchMap$com$disney$wdpro$support$filter$FilterCategoryView$ViewState[fVar.ordinal()];
        if (i == 1) {
            if (this.usePillStyle) {
                this.txtToggleButton.setText(this.collapseText);
                String strE = e0.e(this.collapseIcon);
                if (strE != null) {
                    this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(new r70.a(getContext(), h70.f.peptasia, strE, 18.0f, Integer.valueOf(h70.c.show_more_filter)), (Drawable) null, (Drawable) null, (Drawable) null);
                }
                this.txtToggleButton.setTextSize(0, getResources().getDimension(h70.d.font_size_12));
            } else {
                this.txtToggleButton.setText(com.disney.wdpro.commons.utils.m.a(getContext().getString(h70.l.filter_less_options)));
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(h70.e.minus_icon, 0, 0, 0);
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
                String strE2 = e0.e(this.expandIcon);
                if (strE2 != null) {
                    this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(new r70.a(getContext(), h70.f.peptasia, strE2, 18.0f, Integer.valueOf(h70.c.show_more_filter)), (Drawable) null, (Drawable) null, (Drawable) null);
                }
                this.txtToggleButton.setTextSize(0, getResources().getDimension(h70.d.font_size_12));
            } else {
                this.txtToggleButton.setText(com.disney.wdpro.commons.utils.m.a(getContext().getString(h70.l.filter_less_options)));
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(h70.e.minus_icon, 0, 0, 0);
            }
            if (this.expandableFlowLayout.h()) {
                this.expandableFlowLayout.j(z);
            }
        }
        c cVar = this.listener;
        if (cVar != null) {
            cVar.a(fVar);
        }
        this.txtToggleButton.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.filter.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.w(fVar);
            }
        }, 1000L);
    }

    public void D(boolean z) {
        this.txtToggleButton.setVisibility(z ? 0 : 8);
    }

    public u getFilterGroup() {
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

    public void setFilterGroup(u uVar) {
        com.google.common.base.s.t(uVar, "Filter Group should not be null.");
        this.filterGroup = uVar;
    }

    public void setItems(List<w> list) {
        this.filterItems.clear();
        this.filterItems.addAll(list);
        if (this.usePillStyle) {
            this.drawerPillButtonList.clear();
            Iterator<w> it = list.iterator();
            while (it.hasNext()) {
                this.drawerPillButtonList.add(p(it.next()));
            }
        } else {
            this.checkableButtonList.clear();
            Iterator<w> it2 = list.iterator();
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

    public void setItemsByGroup(Map<String, List<w>> map) {
        if (this.usePillStyle) {
            this.drawerPillButtonList.clear();
        } else {
            this.checkableButtonList.clear();
        }
        this.filterItems.clear();
        String strM1 = this.filterGroup.m1();
        for (Map.Entry<String, List<w>> entry : map.entrySet()) {
            List<w> value = entry.getValue();
            if (!com.disney.wdpro.commons.utils.d.a(value)) {
                if (entry.getKey().equals(strM1)) {
                    this.filterItems.addAll(0, value);
                } else {
                    this.filterItems.addAll(value);
                }
            }
        }
        l(map.get(strM1));
        for (Map.Entry<String, List<w>> entry2 : map.entrySet()) {
            String key = entry2.getKey();
            if (!key.equals(strM1)) {
                TextView textView = (TextView) this.inflater.inflate(h70.i.item_filter_subcategory, (ViewGroup) this.expandableFlowLayout, false);
                textView.setText(key);
                this.expandableFlowLayout.addView(textView);
                if (!this.expandableFlowLayout.f() && !this.filterGroup.P0().contains(key)) {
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

    public void setSelectedFilters(Collection<w> collection) {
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
        int i = h70.f.peptasia;
        int i2 = h70.c.show_more_filter;
        f fVar = this.state;
        if (fVar == f.EXPANDED) {
            this.txtToggleButton.setText(this.collapseText);
            String strE = e0.e(str2);
            if (strE != null) {
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(new r70.a(getContext(), i, strE, 18, Integer.valueOf(i2)), (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (fVar == f.COLLAPSED) {
            this.txtToggleButton.setText(this.expandText);
            String strE2 = e0.e(str4);
            if (strE2 != null) {
                this.txtToggleButton.setCompoundDrawablesWithIntrinsicBounds(new r70.a(getContext(), i, strE2, 18, Integer.valueOf(i2)), (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
    }
}
