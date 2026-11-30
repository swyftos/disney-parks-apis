package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceCollectableListFragmentBinding implements a {
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;
    public final HKDLToolbar toolBar;

    private CommerceCollectableListFragmentBinding(LinearLayout linearLayout, RecyclerView recyclerView, HKDLToolbar hKDLToolbar) {
        this.rootView = linearLayout;
        this.recyclerView = recyclerView;
        this.toolBar = hKDLToolbar;
    }

    public static CommerceCollectableListFragmentBinding bind(View view) {
        int i = R.id.recyclerView;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.toolBar;
            HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
            if (hKDLToolbar != null) {
                return new CommerceCollectableListFragmentBinding((LinearLayout) view, recyclerViewA, hKDLToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceCollectableListFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceCollectableListFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_collectable_list_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
