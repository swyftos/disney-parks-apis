package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemAddFriendLoaderBinding implements a {
    public final VistaRadialLoader loaderLoadingMessage;
    private final FrameLayout rootView;

    private ItemAddFriendLoaderBinding(FrameLayout frameLayout, VistaRadialLoader vistaRadialLoader) {
        this.rootView = frameLayout;
        this.loaderLoadingMessage = vistaRadialLoader;
    }

    public static ItemAddFriendLoaderBinding bind(View view) {
        int i = R.id.loader_loading_message;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA != null) {
            return new ItemAddFriendLoaderBinding((FrameLayout) view, vistaRadialLoaderA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemAddFriendLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemAddFriendLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_add_friend_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
