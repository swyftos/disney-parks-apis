package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FamilyAndFriendsManagedListItemBinding implements a {
    public final CheckBox chkSelected;
    public final ImageView imgAvatar;
    private final RelativeLayout rootView;
    public final GlueTextView txtFriendsNumber;
    public final TextView txtLine1;
    public final GlueTextView txtLine2;
    public final GlueTextView txtName;

    private FamilyAndFriendsManagedListItemBinding(RelativeLayout relativeLayout, CheckBox checkBox, ImageView imageView, GlueTextView glueTextView, TextView textView, GlueTextView glueTextView2, GlueTextView glueTextView3) {
        this.rootView = relativeLayout;
        this.chkSelected = checkBox;
        this.imgAvatar = imageView;
        this.txtFriendsNumber = glueTextView;
        this.txtLine1 = textView;
        this.txtLine2 = glueTextView2;
        this.txtName = glueTextView3;
    }

    public static FamilyAndFriendsManagedListItemBinding bind(View view) {
        int i = R.id.chk_selected;
        CheckBox checkBox = (CheckBox) b.a(view, i);
        if (checkBox != null) {
            i = R.id.img_avatar;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.txtFriendsNumber;
                GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                if (glueTextView != null) {
                    i = R.id.txt_line1;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.txt_line2;
                        GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
                        if (glueTextView2 != null) {
                            i = R.id.txt_name;
                            GlueTextView glueTextView3 = (GlueTextView) b.a(view, i);
                            if (glueTextView3 != null) {
                                return new FamilyAndFriendsManagedListItemBinding((RelativeLayout) view, checkBox, imageView, glueTextView, textView, glueTextView2, glueTextView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FamilyAndFriendsManagedListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FamilyAndFriendsManagedListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.family_and_friends_managed_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
