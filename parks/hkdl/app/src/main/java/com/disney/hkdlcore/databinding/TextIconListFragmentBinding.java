package com.disney.hkdlcore.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class TextIconListFragmentBinding implements a {
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final HKDLToolbar toolBar;

    private TextIconListFragmentBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, HKDLToolbar hKDLToolbar) {
        this.rootView = constraintLayout;
        this.recyclerView = recyclerView;
        this.toolBar = hKDLToolbar;
    }

    public static TextIconListFragmentBinding bind(View view) {
        int i = R.id.recyclerView;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.toolBar;
            HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
            if (hKDLToolbar != null) {
                return new TextIconListFragmentBinding((ConstraintLayout) view, recyclerViewA, hKDLToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TextIconListFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TextIconListFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.text_icon_list_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
