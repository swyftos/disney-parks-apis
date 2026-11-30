package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SnowballHeaderViewBinding implements ViewBinding {
    public final MaterialTextView headerScreenTextWithoutAutofit;
    private final LinearLayout rootView;
    public final View snowballHeaderHr;
    public final RelativeLayout snowballHeaderLeftContainer;
    public final RelativeLayout snowballHeaderRightContainer;
    public final TextSwitcher snowballHeaderScreenName;
    public final Toolbar snowballToolbar;

    private SnowballHeaderViewBinding(LinearLayout linearLayout, MaterialTextView materialTextView, View view, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextSwitcher textSwitcher, Toolbar toolbar) {
        this.rootView = linearLayout;
        this.headerScreenTextWithoutAutofit = materialTextView;
        this.snowballHeaderHr = view;
        this.snowballHeaderLeftContainer = relativeLayout;
        this.snowballHeaderRightContainer = relativeLayout2;
        this.snowballHeaderScreenName = textSwitcher;
        this.snowballToolbar = toolbar;
    }

    public static SnowballHeaderViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.headerScreenTextWithoutAutofit;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.snowball_header_hr))) != null) {
            i = R.id.snowball_header_left_container;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
            if (relativeLayout != null) {
                i = R.id.snowball_header_right_container;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                if (relativeLayout2 != null) {
                    i = R.id.snowball_header_screen_name;
                    TextSwitcher textSwitcher = (TextSwitcher) ViewBindings.findChildViewById(view, i);
                    if (textSwitcher != null) {
                        i = R.id.snowball_toolbar;
                        Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view, i);
                        if (toolbar != null) {
                            return new SnowballHeaderViewBinding((LinearLayout) view, materialTextView, viewFindChildViewById, relativeLayout, relativeLayout2, textSwitcher, toolbar);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SnowballHeaderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SnowballHeaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.snowball_header_view, viewGroup, false);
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
