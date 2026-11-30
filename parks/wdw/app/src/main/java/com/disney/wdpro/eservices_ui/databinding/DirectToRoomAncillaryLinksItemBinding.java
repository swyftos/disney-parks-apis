package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class DirectToRoomAncillaryLinksItemBinding implements a {
    public final AppCompatTextView ancillaryLinkIcon;
    public final AppCompatTextView ancillaryLinkTitle;
    public final View miniBar;
    private final ConstraintLayout rootView;

    private DirectToRoomAncillaryLinksItemBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, View view) {
        this.rootView = constraintLayout;
        this.ancillaryLinkIcon = appCompatTextView;
        this.ancillaryLinkTitle = appCompatTextView2;
        this.miniBar = view;
    }

    public static DirectToRoomAncillaryLinksItemBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        View viewA;
        int i = R.id.ancillary_link_icon;
        AppCompatTextView appCompatTextViewA2 = b.a(view, i);
        if (appCompatTextViewA2 == null || (appCompatTextViewA = b.a(view, (i = R.id.ancillary_link_title))) == null || (viewA = b.a(view, (i = R.id.miniBar))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new DirectToRoomAncillaryLinksItemBinding((ConstraintLayout) view, appCompatTextViewA2, appCompatTextViewA, viewA);
    }

    public static DirectToRoomAncillaryLinksItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DirectToRoomAncillaryLinksItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.direct_to_room_ancillary_links_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
