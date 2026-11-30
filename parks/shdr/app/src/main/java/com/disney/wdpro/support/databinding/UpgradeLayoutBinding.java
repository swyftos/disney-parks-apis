package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class UpgradeLayoutBinding implements ViewBinding {
    public final LinearLayout grayAreaLayout;
    private final RelativeLayout rootView;
    public final UpgradeDialogBinding upgradeDialogContainer;

    private UpgradeLayoutBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, UpgradeDialogBinding upgradeDialogBinding) {
        this.rootView = relativeLayout;
        this.grayAreaLayout = linearLayout;
        this.upgradeDialogContainer = upgradeDialogBinding;
    }

    public static UpgradeLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.grayAreaLayout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout == null || (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.upgradeDialogContainer))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new UpgradeLayoutBinding((RelativeLayout) view, linearLayout, UpgradeDialogBinding.bind(viewFindChildViewById));
    }

    public static UpgradeLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UpgradeLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.upgrade_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
