package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ButtonCancelReservationBinding implements a {
    public final TextView btnDetailRemove;
    public final RelativeLayout myPlansActionContainer;
    private final RelativeLayout rootView;
    public final TextView txtDetailRemoveNot;

    private ButtonCancelReservationBinding(RelativeLayout relativeLayout, TextView textView, RelativeLayout relativeLayout2, TextView textView2) {
        this.rootView = relativeLayout;
        this.btnDetailRemove = textView;
        this.myPlansActionContainer = relativeLayout2;
        this.txtDetailRemoveNot = textView2;
    }

    public static ButtonCancelReservationBinding bind(View view) {
        int i = R.id.btn_detail_remove;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            int i2 = R.id.txt_detail_remove_not;
            TextView textView2 = (TextView) b.a(view, i2);
            if (textView2 != null) {
                return new ButtonCancelReservationBinding(relativeLayout, textView, relativeLayout, textView2);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ButtonCancelReservationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ButtonCancelReservationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.button_cancel_reservation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
