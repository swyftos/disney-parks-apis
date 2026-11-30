package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInHeaderDivider;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInQuestionnaireDropDownMenuSectionBinding implements a {
    public final CheckInCollapsibleSectionHeader collapsibleHeader;
    public final ConstraintLayout contentLayout;
    public final View divider;
    public final ConstraintLayout dividerLayout;
    public final TextView footer;
    public final CheckInHeaderDivider headerDivider;
    public final SectionInlineMessage inlineMessage;
    public final Button nextButton;
    public final ConstraintLayout nextButtonLayout;
    private final View rootView;
    public final AppCompatSpinner spinner;
    public final TextView spinnerArrow;
    public final TextView title;

    private DineCheckInQuestionnaireDropDownMenuSectionBinding(View view, CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, ConstraintLayout constraintLayout, View view2, ConstraintLayout constraintLayout2, TextView textView, CheckInHeaderDivider checkInHeaderDivider, SectionInlineMessage sectionInlineMessage, Button button, ConstraintLayout constraintLayout3, AppCompatSpinner appCompatSpinner, TextView textView2, TextView textView3) {
        this.rootView = view;
        this.collapsibleHeader = checkInCollapsibleSectionHeader;
        this.contentLayout = constraintLayout;
        this.divider = view2;
        this.dividerLayout = constraintLayout2;
        this.footer = textView;
        this.headerDivider = checkInHeaderDivider;
        this.inlineMessage = sectionInlineMessage;
        this.nextButton = button;
        this.nextButtonLayout = constraintLayout3;
        this.spinner = appCompatSpinner;
        this.spinnerArrow = textView2;
        this.title = textView3;
    }

    public static DineCheckInQuestionnaireDropDownMenuSectionBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        AppCompatSpinner appCompatSpinnerA;
        int i = R.id.collapsibleHeader;
        CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader = (CheckInCollapsibleSectionHeader) b.a(view, i);
        if (checkInCollapsibleSectionHeader != null && (constraintLayoutA = b.a(view, (i = R.id.contentLayout))) != null && (viewA = b.a(view, (i = R.id.divider))) != null && (constraintLayoutA2 = b.a(view, (i = R.id.dividerLayout))) != null) {
            i = R.id.footer;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.headerDivider;
                CheckInHeaderDivider checkInHeaderDivider = (CheckInHeaderDivider) b.a(view, i);
                if (checkInHeaderDivider != null) {
                    i = R.id.inlineMessage;
                    SectionInlineMessage sectionInlineMessage = (SectionInlineMessage) b.a(view, i);
                    if (sectionInlineMessage != null) {
                        i = R.id.nextButton;
                        Button button = (Button) b.a(view, i);
                        if (button != null && (constraintLayoutA3 = b.a(view, (i = R.id.nextButtonLayout))) != null && (appCompatSpinnerA = b.a(view, (i = R.id.spinner))) != null) {
                            i = R.id.spinnerArrow;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.title;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    return new DineCheckInQuestionnaireDropDownMenuSectionBinding(view, checkInCollapsibleSectionHeader, constraintLayoutA, viewA, constraintLayoutA2, textView, checkInHeaderDivider, sectionInlineMessage, button, constraintLayoutA3, appCompatSpinnerA, textView2, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInQuestionnaireDropDownMenuSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.dine_check_in_questionnaire_drop_down_menu_section, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
