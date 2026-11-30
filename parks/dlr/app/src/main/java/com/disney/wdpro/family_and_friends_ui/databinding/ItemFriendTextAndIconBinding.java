package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemFriendTextAndIconBinding implements a {
    public final RelativeLayout pencilIconContainer;
    public final GlueTextView pencilIconHeader;
    public final ImageView pencilIconImage;
    private final RelativeLayout rootView;

    private ItemFriendTextAndIconBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, GlueTextView glueTextView, ImageView imageView) {
        this.rootView = relativeLayout;
        this.pencilIconContainer = relativeLayout2;
        this.pencilIconHeader = glueTextView;
        this.pencilIconImage = imageView;
    }

    public static ItemFriendTextAndIconBinding bind(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.pencil_icon_header;
        GlueTextView glueTextView = (GlueTextView) b.a(view, i);
        if (glueTextView != null) {
            i = R.id.pencil_icon_image;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                return new ItemFriendTextAndIconBinding(relativeLayout, relativeLayout, glueTextView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemFriendTextAndIconBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemFriendTextAndIconBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_friend_text_and_icon, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
