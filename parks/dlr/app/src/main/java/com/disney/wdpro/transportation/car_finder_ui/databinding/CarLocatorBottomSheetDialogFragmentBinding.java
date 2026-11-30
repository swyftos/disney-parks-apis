package com.disney.wdpro.transportation.car_finder_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.transportation.car_finder_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CarLocatorBottomSheetDialogFragmentBinding implements a {
    public final ImageButton closeButton;
    public final CoordinatorLayout containerBottomSheet;
    public final View divider;
    public final FrameLayout fragmentContainer;
    public final ConstraintLayout header;
    public final View pullUpView;
    private final CoordinatorLayout rootView;
    public final AppCompatTextView title;

    private CarLocatorBottomSheetDialogFragmentBinding(CoordinatorLayout coordinatorLayout, ImageButton imageButton, CoordinatorLayout coordinatorLayout2, View view, FrameLayout frameLayout, ConstraintLayout constraintLayout, View view2, AppCompatTextView appCompatTextView) {
        this.rootView = coordinatorLayout;
        this.closeButton = imageButton;
        this.containerBottomSheet = coordinatorLayout2;
        this.divider = view;
        this.fragmentContainer = frameLayout;
        this.header = constraintLayout;
        this.pullUpView = view2;
        this.title = appCompatTextView;
    }

    public static CarLocatorBottomSheetDialogFragmentBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        AppCompatTextView appCompatTextViewA;
        int i = R.id.close_button;
        ImageButton imageButton = (ImageButton) b.a(view, i);
        if (imageButton != null) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
            i = R.id.divider;
            View viewA2 = b.a(view, i);
            if (viewA2 != null) {
                i = R.id.fragment_container;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null && (constraintLayoutA = b.a(view, (i = R.id.header))) != null && (viewA = b.a(view, (i = R.id.pull_up_view))) != null && (appCompatTextViewA = b.a(view, (i = R.id.title))) != null) {
                    return new CarLocatorBottomSheetDialogFragmentBinding(coordinatorLayout, imageButton, coordinatorLayout, viewA2, frameLayout, constraintLayoutA, viewA, appCompatTextViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CarLocatorBottomSheetDialogFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CarLocatorBottomSheetDialogFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.car_locator_bottom_sheet_dialog_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
