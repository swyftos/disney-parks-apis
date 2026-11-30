package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class PreCheckInErrorFragmentBinding implements a {
    public final View dividerView;
    public final Button doneButton;
    public final DineCheckInErrorViewBinding errorLayout;
    private final ConstraintLayout rootView;

    private PreCheckInErrorFragmentBinding(ConstraintLayout constraintLayout, View view, Button button, DineCheckInErrorViewBinding dineCheckInErrorViewBinding) {
        this.rootView = constraintLayout;
        this.dividerView = view;
        this.doneButton = button;
        this.errorLayout = dineCheckInErrorViewBinding;
    }

    public static PreCheckInErrorFragmentBinding bind(View view) {
        View viewA;
        int i = R.id.dividerView;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            i = R.id.doneButton;
            Button button = (Button) b.a(view, i);
            if (button != null && (viewA = b.a(view, (i = R.id.errorLayout))) != null) {
                return new PreCheckInErrorFragmentBinding((ConstraintLayout) view, viewA2, button, DineCheckInErrorViewBinding.bind(viewA));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PreCheckInErrorFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PreCheckInErrorFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pre_check_in_error_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
