package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceWrapHeightRecyclerViewBinding implements a {
    public final FrameLayout loHeader;
    private final LinearLayout rootView;
    public final RecyclerView rvWrapHeight;

    private CommerceWrapHeightRecyclerViewBinding(LinearLayout linearLayout, FrameLayout frameLayout, RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.loHeader = frameLayout;
        this.rvWrapHeight = recyclerView;
    }

    public static CommerceWrapHeightRecyclerViewBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.loHeader;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout == null || (recyclerViewA = b.a(view, (i = R.id.rvWrapHeight))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new CommerceWrapHeightRecyclerViewBinding((LinearLayout) view, frameLayout, recyclerViewA);
    }

    public static CommerceWrapHeightRecyclerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceWrapHeightRecyclerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_wrap_height_recycler_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
