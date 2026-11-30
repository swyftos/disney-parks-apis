package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceWebMagicAccessCardBinding implements a {
    private final LinearLayout rootView;
    public final HKDLToolbar toolbar;
    public final FrameLayout webContainerCard;

    private CommerceWebMagicAccessCardBinding(LinearLayout linearLayout, HKDLToolbar hKDLToolbar, FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.toolbar = hKDLToolbar;
        this.webContainerCard = frameLayout;
    }

    public static CommerceWebMagicAccessCardBinding bind(View view) {
        int i = R.id.toolbar;
        HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
        if (hKDLToolbar != null) {
            i = R.id.webContainerCard;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                return new CommerceWebMagicAccessCardBinding((LinearLayout) view, hKDLToolbar, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceWebMagicAccessCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceWebMagicAccessCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_web_magic_access_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
