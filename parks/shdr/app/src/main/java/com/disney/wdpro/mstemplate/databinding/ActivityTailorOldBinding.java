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
public final class ActivityTailorOldBinding implements ViewBinding {
    public final LinearLayout activityTailorFragmentContainer;
    public final TextView activityTailorTextLimit;
    public final TailorView activityTailorView;
    public final IncludeBaseBottomTitleBinding includeTitle;
    private final LinearLayout rootView;

    private ActivityTailorOldBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TailorView tailorView, IncludeBaseBottomTitleBinding includeBaseBottomTitleBinding) {
        this.rootView = linearLayout;
        this.activityTailorFragmentContainer = linearLayout2;
        this.activityTailorTextLimit = textView;
        this.activityTailorView = tailorView;
        this.includeTitle = includeBaseBottomTitleBinding;
    }

    public static ActivityTailorOldBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.activity_tailor_fragment_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.activity_tailor_text_limit;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.activity_tailor_view;
                TailorView tailorView = (TailorView) ViewBindings.findChildViewById(view, i);
                if (tailorView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.include_title))) != null) {
                    return new ActivityTailorOldBinding((LinearLayout) view, linearLayout, textView, tailorView, IncludeBaseBottomTitleBinding.bind(viewFindChildViewById));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityTailorOldBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityTailorOldBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_tailor_old, viewGroup, false);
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
