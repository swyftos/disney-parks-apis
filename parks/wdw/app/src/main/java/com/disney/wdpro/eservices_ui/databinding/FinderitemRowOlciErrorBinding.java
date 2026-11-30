package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class FinderitemRowOlciErrorBinding implements a {
    public final LinearLayout finderDetailOlciErrorView;
    public final AppCompatTextView olciCardLoadingErrorIcon;
    public final GlueTextView olciCardLoadingErrorText;
    private final LinearLayout rootView;

    private FinderitemRowOlciErrorBinding(LinearLayout linearLayout, LinearLayout linearLayout2, AppCompatTextView appCompatTextView, GlueTextView glueTextView) {
        this.rootView = linearLayout;
        this.finderDetailOlciErrorView = linearLayout2;
        this.olciCardLoadingErrorIcon = appCompatTextView;
        this.olciCardLoadingErrorText = glueTextView;
    }

    public static FinderitemRowOlciErrorBinding bind(View view) {
        GlueTextView glueTextViewA;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.olci_card_loading_error_icon;
        AppCompatTextView appCompatTextViewA = b.a(view, i);
        if (appCompatTextViewA == null || (glueTextViewA = b.a(view, (i = R.id.olci_card_loading_error_text))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FinderitemRowOlciErrorBinding(linearLayout, linearLayout, appCompatTextViewA, glueTextViewA);
    }

    public static FinderitemRowOlciErrorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowOlciErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_olci_error, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
