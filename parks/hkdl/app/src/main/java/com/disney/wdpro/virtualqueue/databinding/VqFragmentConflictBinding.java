package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqFragmentConflictBinding implements a {
    public final Button continueButton;
    public final FrameLayout continueWrapper;
    public final RecyclerView itemList;
    private final ConstraintLayout rootView;
    public final ConstraintLayout vqConflictContainer;

    private VqFragmentConflictBinding(ConstraintLayout constraintLayout, Button button, FrameLayout frameLayout, RecyclerView recyclerView, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.continueButton = button;
        this.continueWrapper = frameLayout;
        this.itemList = recyclerView;
        this.vqConflictContainer = constraintLayout2;
    }

    public static VqFragmentConflictBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.continueButton;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.continueWrapper;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (recyclerViewA = b.a(view, (i = R.id.itemList))) != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new VqFragmentConflictBinding(constraintLayout, button, frameLayout, recyclerViewA, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqFragmentConflictBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqFragmentConflictBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_fragment_conflict, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
