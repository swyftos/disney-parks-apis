package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.views.MagicBandsOptOutUpdate;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentEditMagicBandOrderBinding implements a {
    public final MagicBandsOptOutUpdate requiredMagicBandsCell;
    private final RelativeLayout rootView;
    public final Button saveMagicBandButton;

    private FragmentEditMagicBandOrderBinding(RelativeLayout relativeLayout, MagicBandsOptOutUpdate magicBandsOptOutUpdate, Button button) {
        this.rootView = relativeLayout;
        this.requiredMagicBandsCell = magicBandsOptOutUpdate;
        this.saveMagicBandButton = button;
    }

    public static FragmentEditMagicBandOrderBinding bind(View view) {
        int i = R.id.required_magic_bands_cell;
        MagicBandsOptOutUpdate magicBandsOptOutUpdate = (MagicBandsOptOutUpdate) b.a(view, i);
        if (magicBandsOptOutUpdate != null) {
            i = R.id.save_magic_band_button;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                return new FragmentEditMagicBandOrderBinding((RelativeLayout) view, magicBandsOptOutUpdate, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentEditMagicBandOrderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentEditMagicBandOrderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_magic_band_order, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
