package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ButtonRemoveGuestBinding implements a {
    public final TextView btnDetailRemove;
    private final View rootView;

    private ButtonRemoveGuestBinding(View view, TextView textView) {
        this.rootView = view;
        this.btnDetailRemove = textView;
    }

    public static ButtonRemoveGuestBinding bind(View view) {
        int i = R.id.btn_detail_remove;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new ButtonRemoveGuestBinding(view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ButtonRemoveGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.button_remove_guest, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
