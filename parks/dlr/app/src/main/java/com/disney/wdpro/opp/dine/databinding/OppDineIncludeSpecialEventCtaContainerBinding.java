package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineIncludeSpecialEventCtaContainerBinding implements a {
    public final LinearLayout oppDineSpecialEventCtaContainer;
    private final LinearLayout rootView;
    public final Button specialEventContinueCta;
    public final Button specialEventSecondaryCta;

    private OppDineIncludeSpecialEventCtaContainerBinding(LinearLayout linearLayout, LinearLayout linearLayout2, Button button, Button button2) {
        this.rootView = linearLayout;
        this.oppDineSpecialEventCtaContainer = linearLayout2;
        this.specialEventContinueCta = button;
        this.specialEventSecondaryCta = button2;
    }

    public static OppDineIncludeSpecialEventCtaContainerBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.special_event_continue_cta;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.special_event_secondary_cta;
            Button button2 = (Button) b.a(view, i);
            if (button2 != null) {
                return new OppDineIncludeSpecialEventCtaContainerBinding(linearLayout, linearLayout, button, button2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineIncludeSpecialEventCtaContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineIncludeSpecialEventCtaContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_include_special_event_cta_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
