package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemSelectedGuestCheckBoxBinding implements a {
    public final CheckBox chbxSelectGuestItem;
    public final LinearLayout friendDataContainer;
    public final ImageView imageAvatar;
    private final TableLayout rootView;
    public final GlueTextView textviewAge;
    public final GlueTextView textviewDescription;
    public final GlueTextView textviewFullname;

    private ItemSelectedGuestCheckBoxBinding(TableLayout tableLayout, CheckBox checkBox, LinearLayout linearLayout, ImageView imageView, GlueTextView glueTextView, GlueTextView glueTextView2, GlueTextView glueTextView3) {
        this.rootView = tableLayout;
        this.chbxSelectGuestItem = checkBox;
        this.friendDataContainer = linearLayout;
        this.imageAvatar = imageView;
        this.textviewAge = glueTextView;
        this.textviewDescription = glueTextView2;
        this.textviewFullname = glueTextView3;
    }

    public static ItemSelectedGuestCheckBoxBinding bind(View view) {
        int i = R.id.chbx_select_guest_item;
        CheckBox checkBox = (CheckBox) b.a(view, i);
        if (checkBox != null) {
            i = R.id.friend_data_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.image_avatar;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.textview_age;
                    GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                    if (glueTextView != null) {
                        i = R.id.textview_description;
                        GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
                        if (glueTextView2 != null) {
                            i = R.id.textview_fullname;
                            GlueTextView glueTextView3 = (GlueTextView) b.a(view, i);
                            if (glueTextView3 != null) {
                                return new ItemSelectedGuestCheckBoxBinding((TableLayout) view, checkBox, linearLayout, imageView, glueTextView, glueTextView2, glueTextView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemSelectedGuestCheckBoxBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemSelectedGuestCheckBoxBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_selected_guest_check_box, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TableLayout getRoot() {
        return this.rootView;
    }
}
