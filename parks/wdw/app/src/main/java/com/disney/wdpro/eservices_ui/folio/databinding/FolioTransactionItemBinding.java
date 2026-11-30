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
public final class FolioTransactionItemBinding implements a {
    public final ImageView itemDivider;
    private final ConstraintLayout rootView;
    public final AppCompatTextView transactionAmount;
    public final AppCompatTextView transactionBy;
    public final AppCompatTextView transactionDate;
    public final AppCompatTextView transactionDescription;
    public final AppCompatTextView transactionRoom;
    public final ConstraintLayout transactionSection;
    public final ConstraintLayout transactionSectionContent;
    public final AppCompatTextView transactionType;

    private FolioTransactionItemBinding(ConstraintLayout constraintLayout, ImageView imageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, AppCompatTextView appCompatTextView6) {
        this.rootView = constraintLayout;
        this.itemDivider = imageView;
        this.transactionAmount = appCompatTextView;
        this.transactionBy = appCompatTextView2;
        this.transactionDate = appCompatTextView3;
        this.transactionDescription = appCompatTextView4;
        this.transactionRoom = appCompatTextView5;
        this.transactionSection = constraintLayout2;
        this.transactionSectionContent = constraintLayout3;
        this.transactionType = appCompatTextView6;
    }

    public static FolioTransactionItemBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        AppCompatTextView appCompatTextViewA3;
        AppCompatTextView appCompatTextViewA4;
        AppCompatTextView appCompatTextViewA5;
        AppCompatTextView appCompatTextViewA6;
        int i = R.id.item_divider;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (appCompatTextViewA = b.a(view, (i = R.id.transaction_amount))) != null && (appCompatTextViewA2 = b.a(view, (i = R.id.transaction_by))) != null && (appCompatTextViewA3 = b.a(view, (i = R.id.transaction_date))) != null && (appCompatTextViewA4 = b.a(view, (i = R.id.transaction_description))) != null && (appCompatTextViewA5 = b.a(view, (i = R.id.transaction_room))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.transaction_section_content;
            ConstraintLayout constraintLayoutA = b.a(view, i);
            if (constraintLayoutA != null && (appCompatTextViewA6 = b.a(view, (i = R.id.transaction_type))) != null) {
                return new FolioTransactionItemBinding(constraintLayout, imageView, appCompatTextViewA, appCompatTextViewA2, appCompatTextViewA3, appCompatTextViewA4, appCompatTextViewA5, constraintLayout, constraintLayoutA, appCompatTextViewA6);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FolioTransactionItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FolioTransactionItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.folio_transaction_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
