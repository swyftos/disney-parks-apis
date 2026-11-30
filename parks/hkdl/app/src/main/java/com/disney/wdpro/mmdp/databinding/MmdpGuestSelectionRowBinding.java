package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.ui.MmdpDisneyCheckBox;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpGuestSelectionRowBinding implements a {
    public final MmdpDisneyCheckBox guestCheckedBox;
    public final TextView guestName;
    private final RelativeLayout rootView;

    private MmdpGuestSelectionRowBinding(RelativeLayout relativeLayout, MmdpDisneyCheckBox mmdpDisneyCheckBox, TextView textView) {
        this.rootView = relativeLayout;
        this.guestCheckedBox = mmdpDisneyCheckBox;
        this.guestName = textView;
    }

    public static MmdpGuestSelectionRowBinding bind(View view) {
        int i = R.id.guestCheckedBox;
        MmdpDisneyCheckBox mmdpDisneyCheckBox = (MmdpDisneyCheckBox) b.a(view, i);
        if (mmdpDisneyCheckBox != null) {
            i = R.id.guestName;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new MmdpGuestSelectionRowBinding((RelativeLayout) view, mmdpDisneyCheckBox, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpGuestSelectionRowBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpGuestSelectionRowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_guest_selection_row, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
