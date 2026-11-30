package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ActivityCheckinBinding implements a {
    public final FrameLayout fragmentContainer;
    public final CommonErrorEntryBinding olciEntryError;
    private final ConstraintLayout rootView;

    private ActivityCheckinBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, CommonErrorEntryBinding commonErrorEntryBinding) {
        this.rootView = constraintLayout;
        this.fragmentContainer = frameLayout;
        this.olciEntryError = commonErrorEntryBinding;
    }

    public static ActivityCheckinBinding bind(View view) {
        View viewA;
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout == null || (viewA = b.a(view, (i = R.id.olci_entry_error))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ActivityCheckinBinding((ConstraintLayout) view, frameLayout, CommonErrorEntryBinding.bind(viewA));
    }

    public static ActivityCheckinBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityCheckinBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_checkin, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
