package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.view.TailorView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityTailorBinding implements ViewBinding {
    public final IncludeBaseBottomTitleBinding includeBottomTitle;
    private final LinearLayout rootView;
    public final LinearLayout tailorFragmentContainer;
    public final TextView tailorTextLimit;
    public final TextView tailorTextTitle;
    public final TailorView tailorView;

    private ActivityTailorBinding(LinearLayout linearLayout, IncludeBaseBottomTitleBinding includeBaseBottomTitleBinding, LinearLayout linearLayout2, TextView textView, TextView textView2, TailorView tailorView) {
        this.rootView = linearLayout;
        this.includeBottomTitle = includeBaseBottomTitleBinding;
        this.tailorFragmentContainer = linearLayout2;
        this.tailorTextLimit = textView;
        this.tailorTextTitle = textView2;
        this.tailorView = tailorView;
    }

    public static ActivityTailorBinding bind(View view) {
        int i = R.id.include_bottom_title;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            IncludeBaseBottomTitleBinding includeBaseBottomTitleBindingBind = IncludeBaseBottomTitleBinding.bind(viewFindChildViewById);
            i = R.id.tailor_fragment_container;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.tailor_text_limit;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.tailor_text_title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.tailor_view;
                        TailorView tailorView = (TailorView) ViewBindings.findChildViewById(view, i);
                        if (tailorView != null) {
                            return new ActivityTailorBinding((LinearLayout) view, includeBaseBottomTitleBindingBind, linearLayout, textView, textView2, tailorView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityTailorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityTailorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_tailor, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
