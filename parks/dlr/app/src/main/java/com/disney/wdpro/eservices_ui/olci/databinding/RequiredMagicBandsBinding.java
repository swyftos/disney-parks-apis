package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.views.MagicBandsOptOutUpdate;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RequiredMagicBandsBinding implements a {
    public final TextView magicBandsTitle;
    public final MagicBandsOptOutUpdate requiredMagicBandsCell;
    private final LinearLayout rootView;

    private RequiredMagicBandsBinding(LinearLayout linearLayout, TextView textView, MagicBandsOptOutUpdate magicBandsOptOutUpdate) {
        this.rootView = linearLayout;
        this.magicBandsTitle = textView;
        this.requiredMagicBandsCell = magicBandsOptOutUpdate;
    }

    public static RequiredMagicBandsBinding bind(View view) {
        int i = R.id.magic_bands_title;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.required_magic_bands_cell;
            MagicBandsOptOutUpdate magicBandsOptOutUpdate = (MagicBandsOptOutUpdate) b.a(view, i);
            if (magicBandsOptOutUpdate != null) {
                return new RequiredMagicBandsBinding((LinearLayout) view, textView, magicBandsOptOutUpdate);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RequiredMagicBandsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RequiredMagicBandsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.required_magic_bands, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
