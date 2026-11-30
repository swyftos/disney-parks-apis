package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ViewSuccessLoaderSuccessBinding implements a {
    public final RelativeLayout containerSuccessLoaderSuccess;
    private final RelativeLayout rootView;
    public final TextView tvLoaderSuccessMessage;

    private ViewSuccessLoaderSuccessBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView) {
        this.rootView = relativeLayout;
        this.containerSuccessLoaderSuccess = relativeLayout2;
        this.tvLoaderSuccessMessage = textView;
    }

    public static ViewSuccessLoaderSuccessBinding bind(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.tv_loader_success_message;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new ViewSuccessLoaderSuccessBinding(relativeLayout, relativeLayout, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewSuccessLoaderSuccessBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewSuccessLoaderSuccessBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_success_loader_success, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
