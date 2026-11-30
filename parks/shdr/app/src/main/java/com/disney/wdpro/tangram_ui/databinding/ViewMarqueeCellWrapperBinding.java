package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.notification.CustomizeMarqueeView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewMarqueeCellWrapperBinding implements ViewBinding {
    public final CustomizeMarqueeView marqueeView;
    public final LinearLayoutCompat messageMoreLayout;
    public final MaterialTextView messageTitleTextview;
    private final LinearLayoutCompat rootView;

    private ViewMarqueeCellWrapperBinding(LinearLayoutCompat linearLayoutCompat, CustomizeMarqueeView customizeMarqueeView, LinearLayoutCompat linearLayoutCompat2, MaterialTextView materialTextView) {
        this.rootView = linearLayoutCompat;
        this.marqueeView = customizeMarqueeView;
        this.messageMoreLayout = linearLayoutCompat2;
        this.messageTitleTextview = materialTextView;
    }

    public static ViewMarqueeCellWrapperBinding bind(View view) {
        int i = R.id.marquee_view;
        CustomizeMarqueeView customizeMarqueeView = (CustomizeMarqueeView) ViewBindings.findChildViewById(view, i);
        if (customizeMarqueeView != null) {
            i = R.id.message_more_layout;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
            if (linearLayoutCompat != null) {
                i = R.id.message_title_textview;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null) {
                    return new ViewMarqueeCellWrapperBinding((LinearLayoutCompat) view, customizeMarqueeView, linearLayoutCompat, materialTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewMarqueeCellWrapperBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewMarqueeCellWrapperBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_marquee_cell_wrapper, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
