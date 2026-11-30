package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class GuestPickerItemBinding implements a {
    public final ImageView buttonSelect;
    public final RelativeLayout containerGuestPicker;
    public final ImageView imgAvatar;
    private final RelativeLayout rootView;
    public final TextView textviewFirstName;
    public final TextView textviewLastName;

    private GuestPickerItemBinding(RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2, ImageView imageView2, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.buttonSelect = imageView;
        this.containerGuestPicker = relativeLayout2;
        this.imgAvatar = imageView2;
        this.textviewFirstName = textView;
        this.textviewLastName = textView2;
    }

    public static GuestPickerItemBinding bind(View view) {
        int i = R.id.button_select;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i = R.id.img_avatar;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                i = R.id.textview_first_name;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.textview_last_name;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new GuestPickerItemBinding(relativeLayout, imageView, relativeLayout, imageView2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GuestPickerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GuestPickerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.guest_picker_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
