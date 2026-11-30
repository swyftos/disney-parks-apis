package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.park.R;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityLanguageSwitchBinding implements ViewBinding {
    public final RadioButton chineseSelectButton;
    public final RadioButton englishSelectButton;
    public final MaterialButton languageChangeButton;
    public final RadioGroup languageSwitchGroup;
    private final RelativeLayout rootView;
    public final View titleBar;

    private ActivityLanguageSwitchBinding(RelativeLayout relativeLayout, RadioButton radioButton, RadioButton radioButton2, MaterialButton materialButton, RadioGroup radioGroup, View view) {
        this.rootView = relativeLayout;
        this.chineseSelectButton = radioButton;
        this.englishSelectButton = radioButton2;
        this.languageChangeButton = materialButton;
        this.languageSwitchGroup = radioGroup;
        this.titleBar = view;
    }

    public static ActivityLanguageSwitchBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.chineseSelectButton;
        RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
        if (radioButton != null) {
            i = R.id.englishSelectButton;
            RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i);
            if (radioButton2 != null) {
                i = R.id.languageChangeButton;
                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, i);
                if (materialButton != null) {
                    i = R.id.languageSwitchGroup;
                    RadioGroup radioGroup = (RadioGroup) ViewBindings.findChildViewById(view, i);
                    if (radioGroup != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                        return new ActivityLanguageSwitchBinding((RelativeLayout) view, radioButton, radioButton2, materialButton, radioGroup, viewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityLanguageSwitchBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLanguageSwitchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_language_switch, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
