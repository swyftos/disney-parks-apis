package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaWarningViewAdapterBinding implements a {
    private final LinearLayout rootView;
    public final MAWarningView warningView;

    private MaWarningViewAdapterBinding(LinearLayout linearLayout, MAWarningView mAWarningView) {
        this.rootView = linearLayout;
        this.warningView = mAWarningView;
    }

    public static MaWarningViewAdapterBinding bind(View view) {
        int i = R.id.warningView;
        MAWarningView mAWarningViewA = b.a(view, i);
        if (mAWarningViewA != null) {
            return new MaWarningViewAdapterBinding((LinearLayout) view, mAWarningViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaWarningViewAdapterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaWarningViewAdapterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_warning_view_adapter, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
