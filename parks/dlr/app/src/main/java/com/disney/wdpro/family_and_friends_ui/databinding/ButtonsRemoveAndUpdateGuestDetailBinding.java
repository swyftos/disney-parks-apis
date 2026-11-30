package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ButtonsRemoveAndUpdateGuestDetailBinding implements a {
    public final LinearLayout btnDetailRemove;
    public final TextView btnDetailRemoveIcon;
    public final GlueTextView btnDetailRemoveText;
    public final LinearLayout btnUpdateInfo;
    public final LinearLayout removeUpdateSection;
    private final LinearLayout rootView;
    public final GlueTextView txtDetailRemoveNot;

    private ButtonsRemoveAndUpdateGuestDetailBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, GlueTextView glueTextView, LinearLayout linearLayout3, LinearLayout linearLayout4, GlueTextView glueTextView2) {
        this.rootView = linearLayout;
        this.btnDetailRemove = linearLayout2;
        this.btnDetailRemoveIcon = textView;
        this.btnDetailRemoveText = glueTextView;
        this.btnUpdateInfo = linearLayout3;
        this.removeUpdateSection = linearLayout4;
        this.txtDetailRemoveNot = glueTextView2;
    }

    public static ButtonsRemoveAndUpdateGuestDetailBinding bind(View view) {
        int i = R.id.btn_detail_remove;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.btn_detail_remove_icon;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.btn_detail_remove_text;
                GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                if (glueTextView != null) {
                    i = R.id.btn_update_info;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null) {
                        LinearLayout linearLayout3 = (LinearLayout) view;
                        i = R.id.txt_detail_remove_not;
                        GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
                        if (glueTextView2 != null) {
                            return new ButtonsRemoveAndUpdateGuestDetailBinding(linearLayout3, linearLayout, textView, glueTextView, linearLayout2, linearLayout3, glueTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ButtonsRemoveAndUpdateGuestDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ButtonsRemoveAndUpdateGuestDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.buttons_remove_and_update_guest_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
