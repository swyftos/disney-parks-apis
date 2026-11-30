package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.mmdp.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpItemManagePassesEmptyBinding implements a {
    public final TextView noPassesDescription;
    public final TextView noPassesTitle;
    private final ConstraintLayout rootView;

    private MmdpItemManagePassesEmptyBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.noPassesDescription = textView;
        this.noPassesTitle = textView2;
    }

    public static MmdpItemManagePassesEmptyBinding bind(View view) {
        int i = R.id.noPassesDescription;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.noPassesTitle;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new MmdpItemManagePassesEmptyBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpItemManagePassesEmptyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpItemManagePassesEmptyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_item_manage_passes_empty, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
