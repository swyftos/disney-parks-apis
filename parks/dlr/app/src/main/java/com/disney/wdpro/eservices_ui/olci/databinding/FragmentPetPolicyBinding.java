package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.support.widget.CustomItemPicker;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentPetPolicyBinding implements a {
    public final AppCompatTextView petsDescription;
    public final Button petsPrimaryBtn;
    public final Button petsSecondaryBtn;
    public final CustomItemPicker petsStepper;
    public final AppCompatTextView petsStepperTitle;
    public final AppCompatTextView petsTermsDescription;
    public final Group petsTermsGroup;
    private final ConstraintLayout rootView;

    private FragmentPetPolicyBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, Button button, Button button2, CustomItemPicker customItemPicker, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, Group group) {
        this.rootView = constraintLayout;
        this.petsDescription = appCompatTextView;
        this.petsPrimaryBtn = button;
        this.petsSecondaryBtn = button2;
        this.petsStepper = customItemPicker;
        this.petsStepperTitle = appCompatTextView2;
        this.petsTermsDescription = appCompatTextView3;
        this.petsTermsGroup = group;
    }

    public static FragmentPetPolicyBinding bind(View view) {
        CustomItemPicker customItemPickerA;
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        Group groupA;
        int i = R.id.pets_description;
        AppCompatTextView appCompatTextViewA3 = b.a(view, i);
        if (appCompatTextViewA3 != null) {
            i = R.id.pets_primary_btn;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                i = R.id.pets_secondary_btn;
                Button button2 = (Button) b.a(view, i);
                if (button2 != null && (customItemPickerA = b.a(view, (i = R.id.pets_stepper))) != null && (appCompatTextViewA = b.a(view, (i = R.id.pets_stepper_title))) != null && (appCompatTextViewA2 = b.a(view, (i = R.id.pets_terms_description))) != null && (groupA = b.a(view, (i = R.id.pets_terms_group))) != null) {
                    return new FragmentPetPolicyBinding((ConstraintLayout) view, appCompatTextViewA3, button, button2, customItemPickerA, appCompatTextViewA, appCompatTextViewA2, groupA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentPetPolicyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPetPolicyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pet_policy, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
