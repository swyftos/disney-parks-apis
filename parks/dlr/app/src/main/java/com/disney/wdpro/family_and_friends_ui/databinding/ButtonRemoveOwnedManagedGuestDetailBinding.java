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
public final class ButtonRemoveOwnedManagedGuestDetailBinding implements a {
    public final TextView btnDetailRemove;
    private final LinearLayout rootView;
    public final GlueTextView txtDetailRemoveNot;

    private ButtonRemoveOwnedManagedGuestDetailBinding(LinearLayout linearLayout, TextView textView, GlueTextView glueTextView) {
        this.rootView = linearLayout;
        this.btnDetailRemove = textView;
        this.txtDetailRemoveNot = glueTextView;
    }

    public static ButtonRemoveOwnedManagedGuestDetailBinding bind(View view) {
        int i = R.id.btn_detail_remove;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.txt_detail_remove_not;
            GlueTextView glueTextView = (GlueTextView) b.a(view, i);
            if (glueTextView != null) {
                return new ButtonRemoveOwnedManagedGuestDetailBinding((LinearLayout) view, textView, glueTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ButtonRemoveOwnedManagedGuestDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ButtonRemoveOwnedManagedGuestDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.button_remove_owned_managed_guest_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
