package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FamilyAndFriendsListItemBinding implements a {
    public final ImageView imgAvatar;
    private final LinearLayout rootView;
    public final LinearLayout textLayout;
    public final GlueTextView txtLine1;
    public final GlueTextView txtLine2;
    public final TextView txtName;
    public final TextView txtSharePhoto;

    private FamilyAndFriendsListItemBinding(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, GlueTextView glueTextView, GlueTextView glueTextView2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.imgAvatar = imageView;
        this.textLayout = linearLayout2;
        this.txtLine1 = glueTextView;
        this.txtLine2 = glueTextView2;
        this.txtName = textView;
        this.txtSharePhoto = textView2;
    }

    public static FamilyAndFriendsListItemBinding bind(View view) {
        int i = R.id.img_avatar;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.text_layout;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.txt_line1;
                GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                if (glueTextView != null) {
                    i = R.id.txt_line2;
                    GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
                    if (glueTextView2 != null) {
                        i = R.id.txt_name;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            i = R.id.txt_share_photo;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                return new FamilyAndFriendsListItemBinding((LinearLayout) view, imageView, linearLayout, glueTextView, glueTextView2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FamilyAndFriendsListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FamilyAndFriendsListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.family_and_friends_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
