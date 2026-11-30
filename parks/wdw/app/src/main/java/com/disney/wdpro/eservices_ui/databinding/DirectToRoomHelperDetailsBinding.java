package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class DirectToRoomHelperDetailsBinding implements a {
    public final DirectToRoomBrandingBinding branding;
    public final DirectToRoomNextStepBinding nextStep;
    private final LinearLayout rootView;

    private DirectToRoomHelperDetailsBinding(LinearLayout linearLayout, DirectToRoomBrandingBinding directToRoomBrandingBinding, DirectToRoomNextStepBinding directToRoomNextStepBinding) {
        this.rootView = linearLayout;
        this.branding = directToRoomBrandingBinding;
        this.nextStep = directToRoomNextStepBinding;
    }

    public static DirectToRoomHelperDetailsBinding bind(View view) {
        int i = R.id.branding;
        View viewA = b.a(view, i);
        if (viewA != null) {
            DirectToRoomBrandingBinding directToRoomBrandingBindingBind = DirectToRoomBrandingBinding.bind(viewA);
            int i2 = R.id.next_step;
            View viewA2 = b.a(view, i2);
            if (viewA2 != null) {
                return new DirectToRoomHelperDetailsBinding((LinearLayout) view, directToRoomBrandingBindingBind, DirectToRoomNextStepBinding.bind(viewA2));
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DirectToRoomHelperDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DirectToRoomHelperDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.direct_to_room_helper_details, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
