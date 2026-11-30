package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpItemHorizontalDesignListBinding implements a {
    public final TextView categoryTitle;
    public final RecyclerView horizontalDesignList;
    public final ConstraintLayout horizontalSectionListContainer;
    private final ConstraintLayout rootView;

    private MmdpItemHorizontalDesignListBinding(ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.categoryTitle = textView;
        this.horizontalDesignList = recyclerView;
        this.horizontalSectionListContainer = constraintLayout2;
    }

    public static MmdpItemHorizontalDesignListBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.categoryTitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (recyclerViewA = b.a(view, (i = R.id.horizontalDesignList))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new MmdpItemHorizontalDesignListBinding(constraintLayout, textView, recyclerViewA, constraintLayout);
    }

    public static MmdpItemHorizontalDesignListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpItemHorizontalDesignListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_item_horizontal_design_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
