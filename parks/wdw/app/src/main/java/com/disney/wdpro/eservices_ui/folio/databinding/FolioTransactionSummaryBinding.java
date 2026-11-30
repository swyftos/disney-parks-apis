package com.disney.wdpro.eservices_ui.folio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.folio.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class FolioTransactionSummaryBinding implements a {
    public final GlueTextView folioDisclaimer;
    public final GlueTextView folioTotalCharges;
    public final GlueTextView folioTotalChargesLabel;
    public final ConstraintLayout folioTotalChargesLayout;
    public final GlueTextView folioTotalPayments;
    public final GlueTextView folioTotalPaymentsLabel;
    public final ConstraintLayout folioTotalPaymentsLayout;
    private final ConstraintLayout rootView;

    private FolioTransactionSummaryBinding(ConstraintLayout constraintLayout, GlueTextView glueTextView, GlueTextView glueTextView2, GlueTextView glueTextView3, ConstraintLayout constraintLayout2, GlueTextView glueTextView4, GlueTextView glueTextView5, ConstraintLayout constraintLayout3) {
        this.rootView = constraintLayout;
        this.folioDisclaimer = glueTextView;
        this.folioTotalCharges = glueTextView2;
        this.folioTotalChargesLabel = glueTextView3;
        this.folioTotalChargesLayout = constraintLayout2;
        this.folioTotalPayments = glueTextView4;
        this.folioTotalPaymentsLabel = glueTextView5;
        this.folioTotalPaymentsLayout = constraintLayout3;
    }

    public static FolioTransactionSummaryBinding bind(View view) {
        GlueTextView glueTextViewA;
        GlueTextView glueTextViewA2;
        ConstraintLayout constraintLayoutA;
        GlueTextView glueTextViewA3;
        GlueTextView glueTextViewA4;
        ConstraintLayout constraintLayoutA2;
        int i = R.id.folio_disclaimer;
        GlueTextView glueTextViewA5 = b.a(view, i);
        if (glueTextViewA5 == null || (glueTextViewA = b.a(view, (i = R.id.folio_total_charges))) == null || (glueTextViewA2 = b.a(view, (i = R.id.folio_total_charges_label))) == null || (constraintLayoutA = b.a(view, (i = R.id.folio_total_charges_layout))) == null || (glueTextViewA3 = b.a(view, (i = R.id.folio_total_payments))) == null || (glueTextViewA4 = b.a(view, (i = R.id.folio_total_payments_label))) == null || (constraintLayoutA2 = b.a(view, (i = R.id.folio_total_payments_layout))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FolioTransactionSummaryBinding((ConstraintLayout) view, glueTextViewA5, glueTextViewA, glueTextViewA2, constraintLayoutA, glueTextViewA3, glueTextViewA4, constraintLayoutA2);
    }

    public static FolioTransactionSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FolioTransactionSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.folio_transaction_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
