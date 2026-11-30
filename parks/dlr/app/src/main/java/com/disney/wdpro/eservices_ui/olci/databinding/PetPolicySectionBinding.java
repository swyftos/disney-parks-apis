package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PetPolicySectionBinding implements a {
    public final Button btnEditPetPolicy;
    public final AppCompatTextView petPolicyInformation;
    public final AppCompatTextView petPolicyTitle;
    private final ConstraintLayout rootView;

    private PetPolicySectionBinding(ConstraintLayout constraintLayout, Button button, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.rootView = constraintLayout;
        this.btnEditPetPolicy = button;
        this.petPolicyInformation = appCompatTextView;
        this.petPolicyTitle = appCompatTextView2;
    }

    public static PetPolicySectionBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        int i = R.id.btn_edit_pet_policy;
        Button button = (Button) b.a(view, i);
        if (button == null || (appCompatTextViewA = b.a(view, (i = R.id.pet_policy_information))) == null || (appCompatTextViewA2 = b.a(view, (i = R.id.pet_policy_title))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new PetPolicySectionBinding((ConstraintLayout) view, button, appCompatTextViewA, appCompatTextViewA2);
    }

    public static PetPolicySectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PetPolicySectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pet_policy_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
