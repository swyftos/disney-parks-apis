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
public final class FolioTransactionFooterBinding implements a {
    public final GlueTextView folioFooterDisclaimer;
    public final View itemDivider;
    private final ConstraintLayout rootView;

    private FolioTransactionFooterBinding(ConstraintLayout constraintLayout, GlueTextView glueTextView, View view) {
        this.rootView = constraintLayout;
        this.folioFooterDisclaimer = glueTextView;
        this.itemDivider = view;
    }

    public static FolioTransactionFooterBinding bind(View view) {
        View viewA;
        int i = R.id.folio_footer_disclaimer;
        GlueTextView glueTextViewA = b.a(view, i);
        if (glueTextViewA == null || (viewA = b.a(view, (i = R.id.item_divider))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FolioTransactionFooterBinding((ConstraintLayout) view, glueTextViewA, viewA);
    }

    public static FolioTransactionFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FolioTransactionFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.folio_transaction_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
