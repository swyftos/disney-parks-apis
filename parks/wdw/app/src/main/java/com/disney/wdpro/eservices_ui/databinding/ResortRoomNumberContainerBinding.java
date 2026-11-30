package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.eservices_ui.R;
import z9.a;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortRoomNumberContainerBinding implements a {
    public final LinearLayout resortRoomNumberAndLocationLayoutParent;
    private final LinearLayout rootView;

    private ResortRoomNumberContainerBinding(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.resortRoomNumberAndLocationLayoutParent = linearLayout2;
    }

    public static ResortRoomNumberContainerBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new ResortRoomNumberContainerBinding(linearLayout, linearLayout);
    }

    public static ResortRoomNumberContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortRoomNumberContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_room_number_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
