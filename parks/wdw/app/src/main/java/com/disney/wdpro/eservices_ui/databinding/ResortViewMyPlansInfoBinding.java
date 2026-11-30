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
public final class ResortViewMyPlansInfoBinding implements a {
    private final ConstraintLayout rootView;
    public final Button viewMyPlansButton;
    public final ConstraintLayout viewMyPlansContainer;
    public final GlueTextView viewMyPlansDescription;

    private ResortViewMyPlansInfoBinding(ConstraintLayout constraintLayout, Button button, ConstraintLayout constraintLayout2, GlueTextView glueTextView) {
        this.rootView = constraintLayout;
        this.viewMyPlansButton = button;
        this.viewMyPlansContainer = constraintLayout2;
        this.viewMyPlansDescription = glueTextView;
    }

    public static ResortViewMyPlansInfoBinding bind(View view) {
        int i = R.id.view_my_plans_button;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i2 = R.id.view_my_plans_description;
            GlueTextView glueTextViewA = b.a(view, i2);
            if (glueTextViewA != null) {
                return new ResortViewMyPlansInfoBinding(constraintLayout, button, constraintLayout, glueTextViewA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ResortViewMyPlansInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortViewMyPlansInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_view_my_plans_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
