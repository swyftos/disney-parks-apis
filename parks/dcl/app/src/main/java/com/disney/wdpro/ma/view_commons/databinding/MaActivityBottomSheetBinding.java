package com.disney.wdpro.ma.view_commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.view_commons.R$id;
import com.disney.wdpro.ma.view_commons.R$layout;

/* JADX INFO: loaded from: classes4.dex */
public final class MaActivityBottomSheetBinding implements ViewBinding {
    public final FrameLayout backgroundContainer;
    public final ConstraintLayout bottomSheetView;
    public final CoordinatorLayout coordinatorLayout;
    public final FrameLayout fragmentContainer;
    public final CardView modalDesign;
    public final FrameLayout modalDivider;
    private final FrameLayout rootView;

    private MaActivityBottomSheetBinding(FrameLayout frameLayout, FrameLayout frameLayout2, ConstraintLayout constraintLayout, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout3, CardView cardView, FrameLayout frameLayout4) {
        this.rootView = frameLayout;
        this.backgroundContainer = frameLayout2;
        this.bottomSheetView = constraintLayout;
        this.coordinatorLayout = coordinatorLayout;
        this.fragmentContainer = frameLayout3;
        this.modalDesign = cardView;
        this.modalDivider = frameLayout4;
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static MaActivityBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaActivityBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.ma_activity_bottom_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static MaActivityBottomSheetBinding bind(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R$id.bottomSheetView;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R$id.coordinatorLayout;
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ViewBindings.findChildViewById(view, i);
            if (coordinatorLayout != null) {
                i = R$id.fragmentContainer;
                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout2 != null) {
                    i = R$id.modalDesign;
                    CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                    if (cardView != null) {
                        i = R$id.modalDivider;
                        FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout3 != null) {
                            return new MaActivityBottomSheetBinding(frameLayout, frameLayout, constraintLayout, coordinatorLayout, frameLayout2, cardView, frameLayout3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
