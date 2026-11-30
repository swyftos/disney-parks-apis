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
public final class ResortCheckInCheckOutInfoBinding implements a {
    public final ConstraintLayout checkInCheckOutContainer;
    public final GlueTextView checkInLabel;
    public final AppCompatTextView checkInValue;
    public final GlueTextView checkOutLabel;
    public final AppCompatTextView checkOutValue;
    private final ConstraintLayout rootView;

    private ResortCheckInCheckOutInfoBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, GlueTextView glueTextView, AppCompatTextView appCompatTextView, GlueTextView glueTextView2, AppCompatTextView appCompatTextView2) {
        this.rootView = constraintLayout;
        this.checkInCheckOutContainer = constraintLayout2;
        this.checkInLabel = glueTextView;
        this.checkInValue = appCompatTextView;
        this.checkOutLabel = glueTextView2;
        this.checkOutValue = appCompatTextView2;
    }

    public static ResortCheckInCheckOutInfoBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        GlueTextView glueTextViewA;
        AppCompatTextView appCompatTextViewA2;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.check_in_label;
        GlueTextView glueTextViewA2 = b.a(view, i);
        if (glueTextViewA2 == null || (appCompatTextViewA = b.a(view, (i = R.id.check_in_value))) == null || (glueTextViewA = b.a(view, (i = R.id.check_out_label))) == null || (appCompatTextViewA2 = b.a(view, (i = R.id.check_out_value))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ResortCheckInCheckOutInfoBinding(constraintLayout, constraintLayout, glueTextViewA2, appCompatTextViewA, glueTextViewA, appCompatTextViewA2);
    }

    public static ResortCheckInCheckOutInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortCheckInCheckOutInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_check_in_check_out_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
