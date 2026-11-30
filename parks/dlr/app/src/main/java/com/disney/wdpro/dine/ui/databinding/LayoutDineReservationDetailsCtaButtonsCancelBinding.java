package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LayoutDineReservationDetailsCtaButtonsCancelBinding implements a {
    public final ImageView ivCancelBtn;
    public final ImageView ivEditBtn;
    public final RelativeLayout rlCtaCancelButtons;
    public final RelativeLayout rlDineNoGoBack;
    public final RelativeLayout rlDineYesCancel;
    private final RelativeLayout rootView;
    public final TextView tvCancelThisReservation;
    public final TextView tvNoCancel;
    public final TextView tvYesCancel;

    private LayoutDineReservationDetailsCtaButtonsCancelBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = relativeLayout;
        this.ivCancelBtn = imageView;
        this.ivEditBtn = imageView2;
        this.rlCtaCancelButtons = relativeLayout2;
        this.rlDineNoGoBack = relativeLayout3;
        this.rlDineYesCancel = relativeLayout4;
        this.tvCancelThisReservation = textView;
        this.tvNoCancel = textView2;
        this.tvYesCancel = textView3;
    }

    public static LayoutDineReservationDetailsCtaButtonsCancelBinding bind(View view) {
        int i = R.id.iv_cancel_btn;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.iv_edit_btn;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R.id.rl_dine_no_go_back;
                RelativeLayout relativeLayout2 = (RelativeLayout) b.a(view, i);
                if (relativeLayout2 != null) {
                    i = R.id.rl_dine_yes_cancel;
                    RelativeLayout relativeLayout3 = (RelativeLayout) b.a(view, i);
                    if (relativeLayout3 != null) {
                        i = R.id.tv_cancel_this_reservation;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            i = R.id.tv_no_cancel;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.tv_yes_cancel;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    return new LayoutDineReservationDetailsCtaButtonsCancelBinding(relativeLayout, imageView, imageView2, relativeLayout, relativeLayout2, relativeLayout3, textView, textView2, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutDineReservationDetailsCtaButtonsCancelBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutDineReservationDetailsCtaButtonsCancelBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dine_reservation_details_cta_buttons_cancel, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
