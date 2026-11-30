package com.disney.wdpro.support.filter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import bp.m;
import com.disney.wdpro.commons.f;
import com.google.common.base.p;
import com.google.common.collect.u0;
import com.google.common.collect.u1;
import e80.r;
import e80.s;
import j70.g;
import j70.i;
import j70.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import k70.d;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class b<T> extends f {
    private TextView applyTextView;
    private TextView clearTextView;
    private InterfaceC0013b filterActionsListener;
    private List<FilterCategoryView> filterCategoryViews;
    protected LinearLayout filterGroupContainer;
    protected List<r> filterGroupList;
    private Set<String> listExpandedFilters;
    private Set<String> listUncollapsibleFilters;
    private View scrollViewFilter;
    protected TextView titleScreenTextView;
    private boolean usePillStyle = false;
    private boolean clearingFilters = false;
    protected boolean collapseOnClear = true;

    class a implements FilterCategoryView.c {
        final /* synthetic */ r val$filterGroup;
        final /* synthetic */ FilterCategoryView val$groupView;

        a(FilterCategoryView filterCategoryView, r rVar) {
            this.val$groupView = filterCategoryView;
            this.val$filterGroup = rVar;
        }

        @Override // com.disney.wdpro.support.filter.FilterCategoryView.c
        public void a(FilterCategoryView.f fVar) {
            if (FilterCategoryView.f.NOT_EXPANDABLE != fVar) {
                b.this.U2(this.val$groupView);
                b.this.Z2(fVar, this.val$filterGroup);
            }
            FilterCategoryView.c cVarK2 = b.this.K2();
            if (cVarK2 != null) {
                cVarK2.a(fVar);
            }
        }

        @Override // com.disney.wdpro.support.filter.FilterCategoryView.c
        public void b(s sVar, boolean z) {
            b.this.a3(this.val$filterGroup, sVar, z);
            if (!b.this.clearingFilters) {
                b.this.filterActionsListener.I0(b.this.G2());
            }
            b.this.R2();
            b.this.b3();
            FilterCategoryView.c cVarK2 = b.this.K2();
            if (cVarK2 != null) {
                cVarK2.b(sVar, z);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.filter.b$b, reason: collision with other inner class name */
    public interface InterfaceC0013b {
        void I0(Object obj);

        void J();

        void R0(Object obj);

        void d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        z2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        C2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R2() {
        V2(!O2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U2(View view) {
        LinearLayout linearLayout;
        int iIndexOfChild;
        if (view == null || this.scrollViewFilter == null || (linearLayout = this.filterGroupContainer) == null || (iIndexOfChild = linearLayout.indexOfChild(view)) == -1) {
            return;
        }
        NestedScrollView nestedScrollView = this.scrollViewFilter;
        if (nestedScrollView instanceof ScrollView) {
            ((ScrollView) nestedScrollView).smoothScrollTo(0, this.filterGroupContainer.getChildAt(iIndexOfChild).getTop());
        } else if (nestedScrollView instanceof NestedScrollView) {
            nestedScrollView.W(0, this.filterGroupContainer.getChildAt(iIndexOfChild).getTop());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z2(FilterCategoryView.f fVar, r rVar) {
        if (FilterCategoryView.f.EXPANDED == fVar) {
            this.listExpandedFilters.add(rVar.w1());
        } else {
            this.listExpandedFilters.remove(rVar.w1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        y2();
    }

    public static /* synthetic */ boolean r2(View view, MotionEvent motionEvent) {
        return true;
    }

    protected abstract void A2();

    protected List<FilterCategoryView> B2() {
        ArrayList arrayListH = u0.h();
        for (r rVar : this.filterGroupList) {
            FilterCategoryView filterCategoryView = new FilterCategoryView(getContext(), this.usePillStyle);
            filterCategoryView.setFilterGroup(rVar);
            filterCategoryView.setSelectedFilters(L2(rVar));
            Y2(rVar, filterCategoryView);
            if (rVar.f0().isMultipleSelectionAllowed()) {
                filterCategoryView.setSelectionMode(FilterCategoryView.e.MULTIPLE);
            } else {
                filterCategoryView.setSelectionMode(FilterCategoryView.e.SINGLE);
            }
            if (this.listExpandedFilters.contains(rVar.w1())) {
                filterCategoryView.setState(FilterCategoryView.f.EXPANDED);
            } else {
                filterCategoryView.setState(FilterCategoryView.f.COLLAPSED);
            }
            if (this.listUncollapsibleFilters.contains(rVar.w1())) {
                filterCategoryView.setState(FilterCategoryView.f.EXPANDED);
                filterCategoryView.D(false);
            }
            M2(rVar, filterCategoryView);
            filterCategoryView.setListener(new a(filterCategoryView, rVar));
            arrayListH.add(filterCategoryView);
        }
        return arrayListH;
    }

    protected void C2() {
        this.filterActionsListener.J();
    }

    protected abstract Collection<s> D2();

    protected TextView E2() {
        return this.applyTextView;
    }

    protected TextView F2() {
        return this.clearTextView;
    }

    public abstract T G2();

    /* JADX WARN: Multi-variable type inference failed */
    protected InterfaceC0013b H2(Context context) {
        if (context instanceof InterfaceC0013b) {
            return (InterfaceC0013b) context;
        }
        throw new IllegalStateException("Context must implement FilterActionsListener.");
    }

    protected int I2() {
        return i.filter_fragment;
    }

    public Set<String> J2() {
        return this.listUncollapsibleFilters;
    }

    protected FilterCategoryView.c K2() {
        return null;
    }

    protected abstract Collection<s> L2(r rVar);

    protected void M2(r rVar, FilterCategoryView filterCategoryView) {
    }

    public void N2() {
        if (this.clearTextView != null) {
            v80.b.k(getContext()).q(this.clearTextView);
        }
    }

    protected abstract boolean O2();

    public void S2(List<r> list, Integer num) {
        p.t(list, "Filter Group List should not be null.");
        this.filterGroupList.clear();
        this.filterGroupList.addAll(list);
        this.filterGroupContainer.removeAllViews();
        List<FilterCategoryView> listB2 = B2();
        this.filterCategoryViews = listB2;
        for (FilterCategoryView filterCategoryView : listB2) {
            if (num != null && num.intValue() > 0) {
                filterCategoryView.setState(FilterCategoryView.f.COLLAPSED);
                filterCategoryView.setNotCollapsibleLines(num);
            }
            this.filterGroupContainer.addView(filterCategoryView);
        }
        R2();
        b3();
    }

    public void T2() {
        this.clearingFilters = true;
        for (FilterCategoryView filterCategoryView : this.filterCategoryViews) {
            filterCategoryView.n();
            if (FilterCategoryView.f.EXPANDED == filterCategoryView.getState() && !this.listUncollapsibleFilters.contains(filterCategoryView.getFilterGroup().w1()) && this.collapseOnClear) {
                filterCategoryView.C(FilterCategoryView.f.COLLAPSED, true);
            }
        }
        if (this.collapseOnClear) {
            this.listExpandedFilters.clear();
        }
        this.filterGroupContainer.invalidate();
        A2();
        this.clearingFilters = false;
    }

    protected void V2(boolean z) {
        this.clearTextView.setEnabled(z);
    }

    protected void W2(String str) {
        this.titleScreenTextView.setText(str);
    }

    protected void X2(int i) {
        if (i <= 0) {
            this.titleScreenTextView.setText(getString(l.filter_title));
        } else {
            this.titleScreenTextView.setText(m.e(getResources().getString(l.filter_title_with_counter), new Object[]{Integer.valueOf(i)}));
        }
    }

    protected abstract void Y2(r rVar, FilterCategoryView filterCategoryView);

    protected abstract void a3(r rVar, s sVar, boolean z);

    protected void b3() {
        if (getArguments() == null || !getArguments().containsKey("FILTER_TITLE")) {
            X2(D2().size());
        } else {
            W2(getArguments().getSerializable("FILTER_TITLE").toString());
        }
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        this.filterActionsListener = H2(context);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.listExpandedFilters = u1.f();
        this.listUncollapsibleFilters = u1.f();
        this.filterGroupList = u0.h();
        if (bundle != null) {
            this.listExpandedFilters = (HashSet) bundle.getSerializable("EXPANDED_FILTERS");
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(I2(), viewGroup, false);
        ((ViewGroup) viewInflate.findViewById(g.filter_header)).setOnTouchListener(new View.OnTouchListener() { // from class: e80.n
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return com.disney.wdpro.support.filter.b.r2(view, motionEvent);
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(g.filter_apply);
        this.applyTextView = textView;
        v80.b.e(textView, new d(getContext()).l(m.a(getString(l.accessibility_filter_action_done))).toString());
        this.applyTextView.setOnClickListener(new View.OnClickListener() { // from class: e80.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$1(view);
            }
        });
        this.titleScreenTextView = (TextView) viewInflate.findViewById(g.filter_title);
        TextView textView2 = (TextView) viewInflate.findViewById(g.filter_clear);
        this.clearTextView = textView2;
        v80.b.e(textView2, new d(getContext()).l(m.a(getString(l.accessibility_filter_action_clear))).toString());
        this.clearTextView.setOnClickListener(new View.OnClickListener() { // from class: e80.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.P2(view);
            }
        });
        this.filterGroupContainer = (LinearLayout) viewInflate.findViewById(g.filter_group_container);
        this.scrollViewFilter = viewInflate.findViewById(g.scroll_finder_filter);
        viewInflate.findViewById(g.filter_footer).setOnClickListener(new View.OnClickListener() { // from class: e80.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.Q2(view);
            }
        });
        R2();
        X2(0);
        if (getArguments() != null && getArguments().containsKey("USE_PILL_STYLE_KEY")) {
            this.usePillStyle = getArguments().getBoolean("USE_PILL_STYLE_KEY");
        }
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        N2();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("EXPANDED_FILTERS", (HashSet) this.listExpandedFilters);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (getArguments() == null || !getArguments().containsKey("FILTER_ITEMS")) {
            return;
        }
        S2((List) getArguments().getSerializable("FILTER_ITEMS"), null);
    }

    protected void y2() {
        this.filterActionsListener.R0(G2());
    }

    protected void z2() {
        T2();
        this.filterActionsListener.d0();
        b3();
        V2(false);
        NestedScrollView nestedScrollView = this.scrollViewFilter;
        if (nestedScrollView instanceof ScrollView) {
            ((ScrollView) nestedScrollView).smoothScrollTo(0, 0);
        } else if (nestedScrollView instanceof NestedScrollView) {
            nestedScrollView.W(0, 0);
        }
    }
}
