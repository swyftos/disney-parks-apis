package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PassTypeSelectionMulanDialogBinding implements ViewBinding {
    public final TextView childPassDescription;
    public final LinearLayout childPassLayout;
    public final TextView childPassTitle;
    public final TextView disabledPassDescription;
    public final LinearLayout disabledPassLayout;
    public final TextView disabledPassTitle;
    public final TextView otherPassDescription;
    public final LinearLayout otherPassLayout;
    public final TextView otherPassTitle;
    public final TextView passTypeSelectionDialogNote;
    public final TextView passTypeSelectionDialogTitle;
    private final LinearLayout rootView;
    public final TextView seniorPassDescription;
    public final LinearLayout seniorPassLayout;
    public final TextView seniorPassTitle;

    private PassTypeSelectionMulanDialogBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2, TextView textView3, LinearLayout linearLayout3, TextView textView4, TextView textView5, LinearLayout linearLayout4, TextView textView6, TextView textView7, TextView textView8, TextView textView9, LinearLayout linearLayout5, TextView textView10) {
        this.rootView = linearLayout;
        this.childPassDescription = textView;
        this.childPassLayout = linearLayout2;
        this.childPassTitle = textView2;
        this.disabledPassDescription = textView3;
        this.disabledPassLayout = linearLayout3;
        this.disabledPassTitle = textView4;
        this.otherPassDescription = textView5;
        this.otherPassLayout = linearLayout4;
        this.otherPassTitle = textView6;
        this.passTypeSelectionDialogNote = textView7;
        this.passTypeSelectionDialogTitle = textView8;
        this.seniorPassDescription = textView9;
        this.seniorPassLayout = linearLayout5;
        this.seniorPassTitle = textView10;
    }

    public static PassTypeSelectionMulanDialogBinding bind(View view) {
        int i = R.id.child_pass_description;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.child_pass_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.child_pass_title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.disabled_pass_description;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.disabled_pass_layout;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.disabled_pass_title;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R.id.other_pass_description;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView5 != null) {
                                    i = R.id.other_pass_layout;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.other_pass_title;
                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView6 != null) {
                                            i = R.id.pass_type_selection_dialog_note;
                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView7 != null) {
                                                i = R.id.pass_type_selection_dialog_title;
                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView8 != null) {
                                                    i = R.id.senior_pass_description;
                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView9 != null) {
                                                        i = R.id.senior_pass_layout;
                                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout4 != null) {
                                                            i = R.id.senior_pass_title;
                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView10 != null) {
                                                                return new PassTypeSelectionMulanDialogBinding((LinearLayout) view, textView, linearLayout, textView2, textView3, linearLayout2, textView4, textView5, linearLayout3, textView6, textView7, textView8, textView9, linearLayout4, textView10);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassTypeSelectionMulanDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassTypeSelectionMulanDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_type_selection_mulan_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
