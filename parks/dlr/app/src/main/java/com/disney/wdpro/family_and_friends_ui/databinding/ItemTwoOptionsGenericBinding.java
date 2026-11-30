package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemTwoOptionsGenericBinding implements a {
    public final View fadeView;
    public final LinearLayout optionsContainer;
    private final RelativeLayout rootView;

    private ItemTwoOptionsGenericBinding(RelativeLayout relativeLayout, View view, LinearLayout linearLayout) {
        this.rootView = relativeLayout;
        this.fadeView = view;
        this.optionsContainer = linearLayout;
    }

    public static ItemTwoOptionsGenericBinding bind(View view) {
        int i = R.id.fade_view;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.options_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                return new ItemTwoOptionsGenericBinding((RelativeLayout) view, viewA, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemTwoOptionsGenericBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemTwoOptionsGenericBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_two_options_generic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
