package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.TextViewWithClickableSpans;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FragmentDineUiUnableToPerformActionBinding implements a {
    public final ImageView ivDineNoReservations;
    private final RelativeLayout rootView;
    public final TextViewWithClickableSpans tvDineUnableMessageCall;
    public final TextView tvDineUnableMessageDesc;
    public final TextView tvDineUnablePleaseCall;
    public final TextView tvDineUnablePolicy;

    private FragmentDineUiUnableToPerformActionBinding(RelativeLayout relativeLayout, ImageView imageView, TextViewWithClickableSpans textViewWithClickableSpans, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = relativeLayout;
        this.ivDineNoReservations = imageView;
        this.tvDineUnableMessageCall = textViewWithClickableSpans;
        this.tvDineUnableMessageDesc = textView;
        this.tvDineUnablePleaseCall = textView2;
        this.tvDineUnablePolicy = textView3;
    }

    public static FragmentDineUiUnableToPerformActionBinding bind(View view) {
        int i = R.id.iv_dine_no_reservations;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.tv_dine_unable_message_call;
            TextViewWithClickableSpans textViewWithClickableSpans = (TextViewWithClickableSpans) b.a(view, i);
            if (textViewWithClickableSpans != null) {
                i = R.id.tv_dine_unable_message_desc;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.tv_dine_unable_please_call;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_dine_unable_policy;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new FragmentDineUiUnableToPerformActionBinding((RelativeLayout) view, imageView, textViewWithClickableSpans, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentDineUiUnableToPerformActionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentDineUiUnableToPerformActionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_dine_ui_unable_to_perform_action, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
