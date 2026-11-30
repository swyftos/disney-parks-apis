package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemGuestWithAddOnBinding implements a {
    public final CheckBox checkboxSelectUserItem;
    public final ImageView imageAvatar;
    public final RelativeLayout passholderLayout;
    private final RelativeLayout rootView;
    public final TextView textviewFullname;
    public final TextView textviewValueApplied;

    private ItemGuestWithAddOnBinding(RelativeLayout relativeLayout, CheckBox checkBox, ImageView imageView, RelativeLayout relativeLayout2, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.checkboxSelectUserItem = checkBox;
        this.imageAvatar = imageView;
        this.passholderLayout = relativeLayout2;
        this.textviewFullname = textView;
        this.textviewValueApplied = textView2;
    }

    public static ItemGuestWithAddOnBinding bind(View view) {
        int i = R.id.checkbox_select_user_item;
        CheckBox checkBox = (CheckBox) b.a(view, i);
        if (checkBox != null) {
            i = R.id.image_avatar;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.passholder_layout;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                if (relativeLayout != null) {
                    i = R.id.textview_fullname;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.textview_value_applied;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            return new ItemGuestWithAddOnBinding((RelativeLayout) view, checkBox, imageView, relativeLayout, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemGuestWithAddOnBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemGuestWithAddOnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_guest_with_add_on, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
