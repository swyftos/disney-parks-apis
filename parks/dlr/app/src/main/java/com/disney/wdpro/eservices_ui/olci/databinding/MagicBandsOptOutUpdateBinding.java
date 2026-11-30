package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class MagicBandsOptOutUpdateBinding implements a {
    public final DisneyCheckBox requiredMagicBandsOptOutCheckbox;
    public final TextView requiredMagicBandsOptOutTitle;
    private final LinearLayout rootView;

    private MagicBandsOptOutUpdateBinding(LinearLayout linearLayout, DisneyCheckBox disneyCheckBox, TextView textView) {
        this.rootView = linearLayout;
        this.requiredMagicBandsOptOutCheckbox = disneyCheckBox;
        this.requiredMagicBandsOptOutTitle = textView;
    }

    public static MagicBandsOptOutUpdateBinding bind(View view) {
        int i = R.id.required_magic_bands_opt_out_checkbox;
        DisneyCheckBox disneyCheckBoxA = b.a(view, i);
        if (disneyCheckBoxA != null) {
            i = R.id.required_magic_bands_opt_out_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new MagicBandsOptOutUpdateBinding((LinearLayout) view, disneyCheckBoxA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MagicBandsOptOutUpdateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MagicBandsOptOutUpdateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.magic_bands_opt_out_update, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
