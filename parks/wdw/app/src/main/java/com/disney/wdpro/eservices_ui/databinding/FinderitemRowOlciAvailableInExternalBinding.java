package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class FinderitemRowOlciAvailableInExternalBinding implements a {
    public final GlueTextView finderDetailCheckInAvailableInLabel;
    public final AppCompatTextView finderDetailCheckinDaysPending;
    public final ConstraintLayout finderDetailOlciAvailableIn;
    private final ConstraintLayout rootView;

    private FinderitemRowOlciAvailableInExternalBinding(ConstraintLayout constraintLayout, GlueTextView glueTextView, AppCompatTextView appCompatTextView, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.finderDetailCheckInAvailableInLabel = glueTextView;
        this.finderDetailCheckinDaysPending = appCompatTextView;
        this.finderDetailOlciAvailableIn = constraintLayout2;
    }

    public static FinderitemRowOlciAvailableInExternalBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        int i = R.id.finder_detail_check_in_available_in_label;
        GlueTextView glueTextViewA = b.a(view, i);
        if (glueTextViewA == null || (appCompatTextViewA = b.a(view, (i = R.id.finder_detail_checkin_days_pending))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new FinderitemRowOlciAvailableInExternalBinding(constraintLayout, glueTextViewA, appCompatTextViewA, constraintLayout);
    }

    public static FinderitemRowOlciAvailableInExternalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowOlciAvailableInExternalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_olci_available_in_external, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
