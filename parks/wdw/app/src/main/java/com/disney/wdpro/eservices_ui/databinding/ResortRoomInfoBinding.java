package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortRoomInfoBinding implements a {
    public final GlueTextView confirmationLabel;
    public final AppCompatTextView confirmationValue;
    public final GlueTextView packageDetailsLabel;
    public final AppCompatTextView packageDetailsValue;
    public final LinearLayout roomTypesParentLayout;
    private final ConstraintLayout rootView;

    private ResortRoomInfoBinding(ConstraintLayout constraintLayout, GlueTextView glueTextView, AppCompatTextView appCompatTextView, GlueTextView glueTextView2, AppCompatTextView appCompatTextView2, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.confirmationLabel = glueTextView;
        this.confirmationValue = appCompatTextView;
        this.packageDetailsLabel = glueTextView2;
        this.packageDetailsValue = appCompatTextView2;
        this.roomTypesParentLayout = linearLayout;
    }

    public static ResortRoomInfoBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        GlueTextView glueTextViewA;
        AppCompatTextView appCompatTextViewA2;
        int i = R.id.confirmation_label;
        GlueTextView glueTextViewA2 = b.a(view, i);
        if (glueTextViewA2 != null && (appCompatTextViewA = b.a(view, (i = R.id.confirmation_value))) != null && (glueTextViewA = b.a(view, (i = R.id.package_details_label))) != null && (appCompatTextViewA2 = b.a(view, (i = R.id.package_details_value))) != null) {
            i = R.id.room_types_parent_layout;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                return new ResortRoomInfoBinding((ConstraintLayout) view, glueTextViewA2, appCompatTextViewA, glueTextViewA, appCompatTextViewA2, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ResortRoomInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortRoomInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_room_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
