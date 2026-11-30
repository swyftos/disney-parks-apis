package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.AccessibilityRadioButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class IncInviteToPlanShareSectionBinding implements a {
    public final AccessibilityRadioButton radioPlanViewAll;
    public final AccessibilityRadioButton radioPlanViewShared;
    public final RadioGroup radioShareSelect;
    private final View rootView;

    private IncInviteToPlanShareSectionBinding(View view, AccessibilityRadioButton accessibilityRadioButton, AccessibilityRadioButton accessibilityRadioButton2, RadioGroup radioGroup) {
        this.rootView = view;
        this.radioPlanViewAll = accessibilityRadioButton;
        this.radioPlanViewShared = accessibilityRadioButton2;
        this.radioShareSelect = radioGroup;
    }

    public static IncInviteToPlanShareSectionBinding bind(View view) {
        int i = R.id.radio_plan_view_all;
        AccessibilityRadioButton accessibilityRadioButton = (AccessibilityRadioButton) b.a(view, i);
        if (accessibilityRadioButton != null) {
            i = R.id.radio_plan_view_shared;
            AccessibilityRadioButton accessibilityRadioButton2 = (AccessibilityRadioButton) b.a(view, i);
            if (accessibilityRadioButton2 != null) {
                i = R.id.radio_share_select;
                RadioGroup radioGroup = (RadioGroup) b.a(view, i);
                if (radioGroup != null) {
                    return new IncInviteToPlanShareSectionBinding(view, accessibilityRadioButton, accessibilityRadioButton2, radioGroup);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncInviteToPlanShareSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.inc_invite_to_plan_share_section, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
