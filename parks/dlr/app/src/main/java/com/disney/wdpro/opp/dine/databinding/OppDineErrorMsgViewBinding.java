package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineErrorMsgViewBinding implements a {
    public final TextView oppDineErrorMsgButton;
    public final ImageView oppDineErrorMsgIcon;
    public final TextView oppDineErrorMsgText;
    public final LinearLayout oppDineErrorStateContainer;
    private final LinearLayout rootView;

    private OppDineErrorMsgViewBinding(LinearLayout linearLayout, TextView textView, ImageView imageView, TextView textView2, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.oppDineErrorMsgButton = textView;
        this.oppDineErrorMsgIcon = imageView;
        this.oppDineErrorMsgText = textView2;
        this.oppDineErrorStateContainer = linearLayout2;
    }

    public static OppDineErrorMsgViewBinding bind(View view) {
        int i = R.id.opp_dine_error_msg_button;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_error_msg_icon;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.opp_dine_error_msg_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    return new OppDineErrorMsgViewBinding(linearLayout, textView, imageView, textView2, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineErrorMsgViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineErrorMsgViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_error_msg_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
