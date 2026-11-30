package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceOnePlatformListSectionCellBinding implements a {
    public final HyperionButton btnSection;
    public final LinearLayout container;
    public final View endSpace;
    private final LinearLayout rootView;
    public final View startSpace;

    private CommerceOnePlatformListSectionCellBinding(LinearLayout linearLayout, HyperionButton hyperionButton, LinearLayout linearLayout2, View view, View view2) {
        this.rootView = linearLayout;
        this.btnSection = hyperionButton;
        this.container = linearLayout2;
        this.endSpace = view;
        this.startSpace = view2;
    }

    public static CommerceOnePlatformListSectionCellBinding bind(View view) {
        View viewA;
        int i = R.id.btnSection;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.endSpace;
            View viewA2 = b.a(view, i);
            if (viewA2 != null && (viewA = b.a(view, (i = R.id.startSpace))) != null) {
                return new CommerceOnePlatformListSectionCellBinding(linearLayout, hyperionButtonA, linearLayout, viewA2, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceOnePlatformListSectionCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceOnePlatformListSectionCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_one_platform_list_section_cell, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
