package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdluilib.view.styletextview.StyleTextView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceBaseRecyclerViewBinding implements a {
    public final View emptyView;
    public final FrameLayout loEmpty;
    public final RecyclerView recyclerView;
    public final SwipeRefreshLayout refresher;
    private final LinearLayout rootView;
    public final StyleTextView title;
    public final HKDLToolbar toolBar;

    private CommerceBaseRecyclerViewBinding(LinearLayout linearLayout, View view, FrameLayout frameLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, StyleTextView styleTextView, HKDLToolbar hKDLToolbar) {
        this.rootView = linearLayout;
        this.emptyView = view;
        this.loEmpty = frameLayout;
        this.recyclerView = recyclerView;
        this.refresher = swipeRefreshLayout;
        this.title = styleTextView;
        this.toolBar = hKDLToolbar;
    }

    public static CommerceBaseRecyclerViewBinding bind(View view) {
        RecyclerView recyclerViewA;
        SwipeRefreshLayout swipeRefreshLayoutA;
        StyleTextView styleTextViewA;
        int i = R.id.emptyView;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.loEmpty;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (recyclerViewA = b.a(view, (i = R.id.recyclerView))) != null && (swipeRefreshLayoutA = b.a(view, (i = R.id.refresher))) != null && (styleTextViewA = b.a(view, (i = R.id.title))) != null) {
                i = R.id.toolBar;
                HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                if (hKDLToolbar != null) {
                    return new CommerceBaseRecyclerViewBinding((LinearLayout) view, viewA, frameLayout, recyclerViewA, swipeRefreshLayoutA, styleTextViewA, hKDLToolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceBaseRecyclerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceBaseRecyclerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_base_recycler_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
