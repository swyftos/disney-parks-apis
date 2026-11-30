package com.disney.wdpro.eservices_ui.folio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.folio.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class FolioTransactionDateBinding implements a {
    public final ImageView myPlansStickyHeaderShadow;
    private final ConstraintLayout rootView;
    public final AppCompatTextView transactionDate;
    public final ConstraintLayout transactionSection;
    public final View view2;

    private FolioTransactionDateBinding(ConstraintLayout constraintLayout, ImageView imageView, AppCompatTextView appCompatTextView, ConstraintLayout constraintLayout2, View view) {
        this.rootView = constraintLayout;
        this.myPlansStickyHeaderShadow = imageView;
        this.transactionDate = appCompatTextView;
        this.transactionSection = constraintLayout2;
        this.view2 = view;
    }

    public static FolioTransactionDateBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        int i = R.id.my_plans_sticky_header_shadow;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (appCompatTextViewA = b.a(view, (i = R.id.transaction_date))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.view2;
            View viewA = b.a(view, i);
            if (viewA != null) {
                return new FolioTransactionDateBinding(constraintLayout, imageView, appCompatTextViewA, constraintLayout, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FolioTransactionDateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FolioTransactionDateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.folio_transaction_date, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
