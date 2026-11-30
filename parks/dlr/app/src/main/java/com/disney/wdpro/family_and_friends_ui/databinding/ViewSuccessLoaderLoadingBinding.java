package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ViewSuccessLoaderLoadingBinding implements a {
    public final RelativeLayout containerSuccessLoaderLoading;
    public final VistaRadialLoader loaderInvitation;
    private final RelativeLayout rootView;
    public final TextView tvLoaderLoadingMessage;

    private ViewSuccessLoaderLoadingBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, VistaRadialLoader vistaRadialLoader, TextView textView) {
        this.rootView = relativeLayout;
        this.containerSuccessLoaderLoading = relativeLayout2;
        this.loaderInvitation = vistaRadialLoader;
        this.tvLoaderLoadingMessage = textView;
    }

    public static ViewSuccessLoaderLoadingBinding bind(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.loader_invitation;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA != null) {
            i = R.id.tv_loader_loading_message;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ViewSuccessLoaderLoadingBinding(relativeLayout, relativeLayout, vistaRadialLoaderA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewSuccessLoaderLoadingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewSuccessLoaderLoadingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_success_loader_loading, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
