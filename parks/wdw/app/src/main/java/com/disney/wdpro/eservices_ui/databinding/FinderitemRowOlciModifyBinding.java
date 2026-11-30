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
public final class FinderitemRowOlciModifyBinding implements a {
    public final Button finderDetailModifyOlciButton;
    public final GlueTextView finderDetailModifyOlciHeadline;
    public final ConstraintLayout finderDetailOlciModifyView;
    private final ConstraintLayout rootView;

    private FinderitemRowOlciModifyBinding(ConstraintLayout constraintLayout, Button button, GlueTextView glueTextView, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.finderDetailModifyOlciButton = button;
        this.finderDetailModifyOlciHeadline = glueTextView;
        this.finderDetailOlciModifyView = constraintLayout2;
    }

    public static FinderitemRowOlciModifyBinding bind(View view) {
        GlueTextView glueTextViewA;
        int i = R.id.finder_detail_modify_olci_button;
        Button button = (Button) b.a(view, i);
        if (button == null || (glueTextViewA = b.a(view, (i = R.id.finder_detail_modify_olci_headline))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new FinderitemRowOlciModifyBinding(constraintLayout, button, glueTextViewA, constraintLayout);
    }

    public static FinderitemRowOlciModifyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowOlciModifyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_olci_modify, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
