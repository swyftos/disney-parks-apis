package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInHeaderDivider;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInQuestionnaireParentStepperSectionBinding implements a {
    public final CheckInCollapsibleSectionHeader collapsibleSectionHeader;
    public final ConstraintLayout contentLayout;
    public final View divider;
    public final ConstraintLayout dividerLayout;
    public final SectionInlineMessage inlineMessage;
    public final ConstraintLayout nestedSectionLayout;
    public final ConstraintLayout nestedSteppersLayout;
    public final TextView nestedTitle;
    public final Button nextButton;
    public final ConstraintLayout nextButtonLayout;
    public final ConstraintLayout parentSteppersLayout;
    private final View rootView;
    public final TextView subtitle;
    public final TextView title;
    public final CheckInHeaderDivider upperDivider;
    public final TextView warning;

    private DineCheckInQuestionnaireParentStepperSectionBinding(View view, CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, ConstraintLayout constraintLayout, View view2, ConstraintLayout constraintLayout2, SectionInlineMessage sectionInlineMessage, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, TextView textView, Button button, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, TextView textView2, TextView textView3, CheckInHeaderDivider checkInHeaderDivider, TextView textView4) {
        this.rootView = view;
        this.collapsibleSectionHeader = checkInCollapsibleSectionHeader;
        this.contentLayout = constraintLayout;
        this.divider = view2;
        this.dividerLayout = constraintLayout2;
        this.inlineMessage = sectionInlineMessage;
        this.nestedSectionLayout = constraintLayout3;
        this.nestedSteppersLayout = constraintLayout4;
        this.nestedTitle = textView;
        this.nextButton = button;
        this.nextButtonLayout = constraintLayout5;
        this.parentSteppersLayout = constraintLayout6;
        this.subtitle = textView2;
        this.title = textView3;
        this.upperDivider = checkInHeaderDivider;
        this.warning = textView4;
    }

    public static DineCheckInQuestionnaireParentStepperSectionBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        ConstraintLayout constraintLayoutA4;
        ConstraintLayout constraintLayoutA5;
        ConstraintLayout constraintLayoutA6;
        int i = R.id.collapsibleSectionHeader;
        CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader = (CheckInCollapsibleSectionHeader) b.a(view, i);
        if (checkInCollapsibleSectionHeader != null && (constraintLayoutA = b.a(view, (i = R.id.contentLayout))) != null && (viewA = b.a(view, (i = R.id.divider))) != null && (constraintLayoutA2 = b.a(view, (i = R.id.dividerLayout))) != null) {
            i = R.id.inlineMessage;
            SectionInlineMessage sectionInlineMessage = (SectionInlineMessage) b.a(view, i);
            if (sectionInlineMessage != null && (constraintLayoutA3 = b.a(view, (i = R.id.nestedSectionLayout))) != null && (constraintLayoutA4 = b.a(view, (i = R.id.nestedSteppersLayout))) != null) {
                i = R.id.nestedTitle;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.nextButton;
                    Button button = (Button) b.a(view, i);
                    if (button != null && (constraintLayoutA5 = b.a(view, (i = R.id.nextButtonLayout))) != null && (constraintLayoutA6 = b.a(view, (i = R.id.parentSteppersLayout))) != null) {
                        i = R.id.subtitle;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.title;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.upperDivider;
                                CheckInHeaderDivider checkInHeaderDivider = (CheckInHeaderDivider) b.a(view, i);
                                if (checkInHeaderDivider != null) {
                                    i = R.id.warning;
                                    TextView textView4 = (TextView) b.a(view, i);
                                    if (textView4 != null) {
                                        return new DineCheckInQuestionnaireParentStepperSectionBinding(view, checkInCollapsibleSectionHeader, constraintLayoutA, viewA, constraintLayoutA2, sectionInlineMessage, constraintLayoutA3, constraintLayoutA4, textView, button, constraintLayoutA5, constraintLayoutA6, textView2, textView3, checkInHeaderDivider, textView4);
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

    public static DineCheckInQuestionnaireParentStepperSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.dine_check_in_questionnaire_parent_stepper_section, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
