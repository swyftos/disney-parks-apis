package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemGuestBinding implements a {
    public final CheckBox checkboxSelectUserItem;
    public final View fadeView;
    public final ImageView imageAvatar;
    public final RelativeLayout passholderLayout;
    private final FrameLayout rootView;
    public final TextView textviewAge;
    public final TextView textviewChangePass;
    public final TextView textviewExpireDate;
    public final TextView textviewFullname;
    public final TextView textviewPassType;
    public final TextView textviewUpdateAge;
    public final TextView textviewValueApplied;

    private ItemGuestBinding(FrameLayout frameLayout, CheckBox checkBox, View view, ImageView imageView, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.rootView = frameLayout;
        this.checkboxSelectUserItem = checkBox;
        this.fadeView = view;
        this.imageAvatar = imageView;
        this.passholderLayout = relativeLayout;
        this.textviewAge = textView;
        this.textviewChangePass = textView2;
        this.textviewExpireDate = textView3;
        this.textviewFullname = textView4;
        this.textviewPassType = textView5;
        this.textviewUpdateAge = textView6;
        this.textviewValueApplied = textView7;
    }

    public static ItemGuestBinding bind(View view) {
        View viewA;
        int i = R.id.checkbox_select_user_item;
        CheckBox checkBox = (CheckBox) b.a(view, i);
        if (checkBox != null && (viewA = b.a(view, (i = R.id.fade_view))) != null) {
            i = R.id.image_avatar;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.passholder_layout;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                if (relativeLayout != null) {
                    i = R.id.textview_age;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.textview_change_pass;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.textview_expire_date;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.textview_fullname;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.textview_pass_type;
                                    TextView textView5 = (TextView) b.a(view, i);
                                    if (textView5 != null) {
                                        i = R.id.textview_update_age;
                                        TextView textView6 = (TextView) b.a(view, i);
                                        if (textView6 != null) {
                                            i = R.id.textview_value_applied;
                                            TextView textView7 = (TextView) b.a(view, i);
                                            if (textView7 != null) {
                                                return new ItemGuestBinding((FrameLayout) view, checkBox, viewA, imageView, relativeLayout, textView, textView2, textView3, textView4, textView5, textView6, textView7);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemGuestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
