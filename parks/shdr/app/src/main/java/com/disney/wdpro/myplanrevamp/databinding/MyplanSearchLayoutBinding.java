package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.widget.HotWordView;
import com.disney.wdpro.myplanrevamp.widget.SearchEditBarView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanSearchLayoutBinding implements ViewBinding {
    public final HotWordView hotWordView;
    public final MyplanSerachNoResultViewBinding noResultInclude;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final SearchEditBarView searchBar;
    public final ConstraintLayout searchResultCl;
    public final TextView searchTipTv;

    private MyplanSearchLayoutBinding(ConstraintLayout constraintLayout, HotWordView hotWordView, MyplanSerachNoResultViewBinding myplanSerachNoResultViewBinding, RecyclerView recyclerView, SearchEditBarView searchEditBarView, ConstraintLayout constraintLayout2, TextView textView) {
        this.rootView = constraintLayout;
        this.hotWordView = hotWordView;
        this.noResultInclude = myplanSerachNoResultViewBinding;
        this.recyclerView = recyclerView;
        this.searchBar = searchEditBarView;
        this.searchResultCl = constraintLayout2;
        this.searchTipTv = textView;
    }

    public static MyplanSearchLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.hot_word_view;
        HotWordView hotWordView = (HotWordView) ViewBindings.findChildViewById(view, i);
        if (hotWordView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.no_result_include))) != null) {
            MyplanSerachNoResultViewBinding myplanSerachNoResultViewBindingBind = MyplanSerachNoResultViewBinding.bind(viewFindChildViewById);
            i = R.id.recycler_view;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.search_bar;
                SearchEditBarView searchEditBarView = (SearchEditBarView) ViewBindings.findChildViewById(view, i);
                if (searchEditBarView != null) {
                    i = R.id.search_result_cl;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.search_tip_tv;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new MyplanSearchLayoutBinding((ConstraintLayout) view, hotWordView, myplanSerachNoResultViewBindingBind, recyclerView, searchEditBarView, constraintLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MyplanSearchLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanSearchLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_search_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
