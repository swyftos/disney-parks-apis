package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class FinderitemRowOlciActiveExternalBinding implements a {
    public final ConstraintLayout finderDetailOlciActiveView;
    public final Button finderDetailStartOlciButton;
    public final GlueTextView finderDetailStartOlciGuestIncentive;
    private final ConstraintLayout rootView;

    private FinderitemRowOlciActiveExternalBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Button button, GlueTextView glueTextView) {
        this.rootView = constraintLayout;
        this.finderDetailOlciActiveView = constraintLayout2;
        this.finderDetailStartOlciButton = button;
        this.finderDetailStartOlciGuestIncentive = glueTextView;
    }

    public static FinderitemRowOlciActiveExternalBinding bind(View view) {
        GlueTextView glueTextViewA;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.finder_detail_start_olci_button;
        Button button = (Button) b.a(view, i);
        if (button == null || (glueTextViewA = b.a(view, (i = R.id.finder_detail_start_olci_guest_incentive))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FinderitemRowOlciActiveExternalBinding(constraintLayout, constraintLayout, button, glueTextViewA);
    }

    public static FinderitemRowOlciActiveExternalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowOlciActiveExternalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_olci_active_external, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
