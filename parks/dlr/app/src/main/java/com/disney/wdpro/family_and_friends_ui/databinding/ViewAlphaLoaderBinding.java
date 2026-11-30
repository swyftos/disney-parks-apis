package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ViewAlphaLoaderBinding implements a {
    public final LinearLayout containerAlphaLoader;
    public final VistaRadialLoader progressFooterLoader;
    private final RelativeLayout rootView;
    public final TextView tvFooterLoaderMsg;

    private ViewAlphaLoaderBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, VistaRadialLoader vistaRadialLoader, TextView textView) {
        this.rootView = relativeLayout;
        this.containerAlphaLoader = linearLayout;
        this.progressFooterLoader = vistaRadialLoader;
        this.tvFooterLoaderMsg = textView;
    }

    public static ViewAlphaLoaderBinding bind(View view) {
        VistaRadialLoader vistaRadialLoaderA;
        int i = R.id.container_alpha_loader;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null && (vistaRadialLoaderA = b.a(view, (i = R.id.progress_footer_loader))) != null) {
            i = R.id.tv_footer_loader_msg;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ViewAlphaLoaderBinding((RelativeLayout) view, linearLayout, vistaRadialLoaderA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewAlphaLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewAlphaLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_alpha_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
