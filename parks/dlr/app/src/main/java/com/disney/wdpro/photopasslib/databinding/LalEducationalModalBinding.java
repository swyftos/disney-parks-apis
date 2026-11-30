package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class LalEducationalModalBinding implements a {
    public final ImageView btnClose;
    public final RecyclerView contentRecycler;
    public final LinearLayout lalEducationalModal;
    public final ConstraintLayout lalEducationalModalContainer;
    private final ConstraintLayout rootView;

    private LalEducationalModalBinding(ConstraintLayout constraintLayout, ImageView imageView, RecyclerView recyclerView, LinearLayout linearLayout, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.btnClose = imageView;
        this.contentRecycler = recyclerView;
        this.lalEducationalModal = linearLayout;
        this.lalEducationalModalContainer = constraintLayout2;
    }

    public static LalEducationalModalBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.btn_close;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (recyclerViewA = b.a(view, (i = R.id.content_recycler))) != null) {
            i = R.id.lal_educational_modal;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new LalEducationalModalBinding(constraintLayout, imageView, recyclerViewA, linearLayout, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LalEducationalModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LalEducationalModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.lal_educational_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
