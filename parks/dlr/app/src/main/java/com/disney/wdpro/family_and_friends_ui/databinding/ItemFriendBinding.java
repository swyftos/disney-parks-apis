package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemFriendBinding implements a {
    public final RelativeLayout containerAvatarAndDescription;
    public final View fadeView;
    public final LinearLayout friendDataContainer;
    public final ImageView imageAvatar;
    public final TextView playIcon;
    private final RelativeLayout rootView;
    public final TextView textviewAge;
    public final TextView textviewDescription;
    public final TextView textviewFullname;
    public final TextView textviewQrCode;

    private ItemFriendBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, View view, LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = relativeLayout;
        this.containerAvatarAndDescription = relativeLayout2;
        this.fadeView = view;
        this.friendDataContainer = linearLayout;
        this.imageAvatar = imageView;
        this.playIcon = textView;
        this.textviewAge = textView2;
        this.textviewDescription = textView3;
        this.textviewFullname = textView4;
        this.textviewQrCode = textView5;
    }

    public static ItemFriendBinding bind(View view) {
        View viewA;
        int i = R.id.container_avatar_and_description;
        RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
        if (relativeLayout != null && (viewA = b.a(view, (i = R.id.fade_view))) != null) {
            i = R.id.friend_data_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.image_avatar;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.play_icon;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.textview_age;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.textview_description;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.textview_fullname;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.textview_qr_code;
                                    TextView textView5 = (TextView) b.a(view, i);
                                    if (textView5 != null) {
                                        return new ItemFriendBinding((RelativeLayout) view, relativeLayout, viewA, linearLayout, imageView, textView, textView2, textView3, textView4, textView5);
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

    public static ItemFriendBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemFriendBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_friend, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
