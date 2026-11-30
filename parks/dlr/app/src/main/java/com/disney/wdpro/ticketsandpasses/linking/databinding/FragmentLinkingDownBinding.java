package com.disney.wdpro.ticketsandpasses.linking.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.linking.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class FragmentLinkingDownBinding implements a {
    public final FrameLayout btnGoToUrl;
    public final TextView btnGoToUrlText;
    public final TextView linkingDownMessage;
    private final LinearLayout rootView;

    private FragmentLinkingDownBinding(LinearLayout linearLayout, FrameLayout frameLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.btnGoToUrl = frameLayout;
        this.btnGoToUrlText = textView;
        this.linkingDownMessage = textView2;
    }

    public static FragmentLinkingDownBinding bind(View view) {
        int i = R.id.btn_go_to_url;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.btn_go_to_url_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.linking_down_message;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new FragmentLinkingDownBinding((LinearLayout) view, frameLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentLinkingDownBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLinkingDownBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_linking_down, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
