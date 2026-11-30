package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.hkdluilib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class SelectionViewLayoutBinding implements a {
    public final TextView descTextView;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final TextView titleTextView;

    private SelectionViewLayoutBinding(ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, TextView textView2) {
        this.rootView = constraintLayout;
        this.descTextView = textView;
        this.recyclerView = recyclerView;
        this.titleTextView = textView2;
    }

    public static SelectionViewLayoutBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.descTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (recyclerViewA = b.a(view, (i = R.id.recyclerView))) != null) {
            i = R.id.titleTextView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new SelectionViewLayoutBinding((ConstraintLayout) view, textView, recyclerViewA, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SelectionViewLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SelectionViewLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.selection_view_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
