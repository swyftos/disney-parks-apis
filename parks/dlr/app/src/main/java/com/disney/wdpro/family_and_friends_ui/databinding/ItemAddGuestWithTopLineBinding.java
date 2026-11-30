package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemAddGuestWithTopLineBinding implements a {
    public final View fadeView;
    public final ImageView imagePlus;
    private final RelativeLayout rootView;

    private ItemAddGuestWithTopLineBinding(RelativeLayout relativeLayout, View view, ImageView imageView) {
        this.rootView = relativeLayout;
        this.fadeView = view;
        this.imagePlus = imageView;
    }

    public static ItemAddGuestWithTopLineBinding bind(View view) {
        int i = R.id.fade_view;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.image_plus;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                return new ItemAddGuestWithTopLineBinding((RelativeLayout) view, viewA, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemAddGuestWithTopLineBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemAddGuestWithTopLineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_add_guest_with_top_line, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
