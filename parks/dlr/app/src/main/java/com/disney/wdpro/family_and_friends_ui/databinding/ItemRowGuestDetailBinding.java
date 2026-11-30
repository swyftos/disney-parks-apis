package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemRowGuestDetailBinding implements a {
    public final GlueTextView detailGuestAge;
    public final ImageView detailGuestAvatar;
    public final LinearLayout detailGuestAvatarInformation;
    public final TextView detailGuestCharacterLink;
    public final GlueTextView detailGuestDescription;
    public final TextView detailGuestName;
    public final TextView detailGuestPlayIcon;
    private final RelativeLayout rootView;

    private ItemRowGuestDetailBinding(RelativeLayout relativeLayout, GlueTextView glueTextView, ImageView imageView, LinearLayout linearLayout, TextView textView, GlueTextView glueTextView2, TextView textView2, TextView textView3) {
        this.rootView = relativeLayout;
        this.detailGuestAge = glueTextView;
        this.detailGuestAvatar = imageView;
        this.detailGuestAvatarInformation = linearLayout;
        this.detailGuestCharacterLink = textView;
        this.detailGuestDescription = glueTextView2;
        this.detailGuestName = textView2;
        this.detailGuestPlayIcon = textView3;
    }

    public static ItemRowGuestDetailBinding bind(View view) {
        int i = R.id.detail_guest_age;
        GlueTextView glueTextView = (GlueTextView) b.a(view, i);
        if (glueTextView != null) {
            i = R.id.detail_guest_avatar;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.detail_guest_avatar_information;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.detail_guest_character_link;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.detail_guest_description;
                        GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
                        if (glueTextView2 != null) {
                            i = R.id.detail_guest_name;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.detail_guest_play_icon;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    return new ItemRowGuestDetailBinding((RelativeLayout) view, glueTextView, imageView, linearLayout, textView, glueTextView2, textView2, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemRowGuestDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemRowGuestDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_row_guest_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
