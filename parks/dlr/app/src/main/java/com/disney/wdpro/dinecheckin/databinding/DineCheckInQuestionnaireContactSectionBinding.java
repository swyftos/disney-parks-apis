package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInHeaderDivider;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInQuestionnaireContactSectionBinding implements a {
    public final CheckInCollapsibleSectionHeader contactCollapsibleSectionHeader;
    public final ConstraintLayout contactContentLayout;
    public final View contactDivider;
    public final ConstraintLayout contactDividerLayout;
    public final View contactFirstNameActiveLine;
    public final FrameLayout contactFirstNameLayout;
    public final CheckInNameFloatLabelTextField contactFirstNameTextField;
    public final TextView contactHeader;
    public final View contactLastNameActiveLine;
    public final FrameLayout contactLastNameLayout;
    public final CheckInNameFloatLabelTextField contactLastNameTextField;
    public final Button contactNextButton;
    public final ConstraintLayout contactNextButtonLayout;
    public final CheckInHeaderDivider headerDivider;
    public final SectionInlineMessage inlineMessage;
    private final View rootView;

    private DineCheckInQuestionnaireContactSectionBinding(View view, CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, ConstraintLayout constraintLayout, View view2, ConstraintLayout constraintLayout2, View view3, FrameLayout frameLayout, CheckInNameFloatLabelTextField checkInNameFloatLabelTextField, TextView textView, View view4, FrameLayout frameLayout2, CheckInNameFloatLabelTextField checkInNameFloatLabelTextField2, Button button, ConstraintLayout constraintLayout3, CheckInHeaderDivider checkInHeaderDivider, SectionInlineMessage sectionInlineMessage) {
        this.rootView = view;
        this.contactCollapsibleSectionHeader = checkInCollapsibleSectionHeader;
        this.contactContentLayout = constraintLayout;
        this.contactDivider = view2;
        this.contactDividerLayout = constraintLayout2;
        this.contactFirstNameActiveLine = view3;
        this.contactFirstNameLayout = frameLayout;
        this.contactFirstNameTextField = checkInNameFloatLabelTextField;
        this.contactHeader = textView;
        this.contactLastNameActiveLine = view4;
        this.contactLastNameLayout = frameLayout2;
        this.contactLastNameTextField = checkInNameFloatLabelTextField2;
        this.contactNextButton = button;
        this.contactNextButtonLayout = constraintLayout3;
        this.headerDivider = checkInHeaderDivider;
        this.inlineMessage = sectionInlineMessage;
    }

    public static DineCheckInQuestionnaireContactSectionBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        ConstraintLayout constraintLayoutA2;
        View viewA2;
        View viewA3;
        ConstraintLayout constraintLayoutA3;
        int i = R.id.contactCollapsibleSectionHeader;
        CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader = (CheckInCollapsibleSectionHeader) b.a(view, i);
        if (checkInCollapsibleSectionHeader != null && (constraintLayoutA = b.a(view, (i = R.id.contactContentLayout))) != null && (viewA = b.a(view, (i = R.id.contactDivider))) != null && (constraintLayoutA2 = b.a(view, (i = R.id.contactDividerLayout))) != null && (viewA2 = b.a(view, (i = R.id.contactFirstNameActiveLine))) != null) {
            i = R.id.contactFirstNameLayout;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                i = R.id.contactFirstNameTextField;
                CheckInNameFloatLabelTextField checkInNameFloatLabelTextField = (CheckInNameFloatLabelTextField) b.a(view, i);
                if (checkInNameFloatLabelTextField != null) {
                    i = R.id.contactHeader;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null && (viewA3 = b.a(view, (i = R.id.contactLastNameActiveLine))) != null) {
                        i = R.id.contactLastNameLayout;
                        FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
                        if (frameLayout2 != null) {
                            i = R.id.contactLastNameTextField;
                            CheckInNameFloatLabelTextField checkInNameFloatLabelTextField2 = (CheckInNameFloatLabelTextField) b.a(view, i);
                            if (checkInNameFloatLabelTextField2 != null) {
                                i = R.id.contactNextButton;
                                Button button = (Button) b.a(view, i);
                                if (button != null && (constraintLayoutA3 = b.a(view, (i = R.id.contactNextButtonLayout))) != null) {
                                    i = R.id.headerDivider;
                                    CheckInHeaderDivider checkInHeaderDivider = (CheckInHeaderDivider) b.a(view, i);
                                    if (checkInHeaderDivider != null) {
                                        i = R.id.inlineMessage;
                                        SectionInlineMessage sectionInlineMessage = (SectionInlineMessage) b.a(view, i);
                                        if (sectionInlineMessage != null) {
                                            return new DineCheckInQuestionnaireContactSectionBinding(view, checkInCollapsibleSectionHeader, constraintLayoutA, viewA, constraintLayoutA2, viewA2, frameLayout, checkInNameFloatLabelTextField, textView, viewA3, frameLayout2, checkInNameFloatLabelTextField2, button, constraintLayoutA3, checkInHeaderDivider, sectionInlineMessage);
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

    public static DineCheckInQuestionnaireContactSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.dine_check_in_questionnaire_contact_section, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
