package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.eservices_ui.R;
import z9.a;

/* JADX INFO: loaded from: classes36.dex */
public final class DirectToRoomAncillaryLinksBinding implements a {
    public final LinearLayout ancillaryLinksList;
    private final LinearLayout rootView;

    private DirectToRoomAncillaryLinksBinding(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.ancillaryLinksList = linearLayout2;
    }

    public static DirectToRoomAncillaryLinksBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new DirectToRoomAncillaryLinksBinding(linearLayout, linearLayout);
    }

    public static DirectToRoomAncillaryLinksBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DirectToRoomAncillaryLinksBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.direct_to_room_ancillary_links, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
