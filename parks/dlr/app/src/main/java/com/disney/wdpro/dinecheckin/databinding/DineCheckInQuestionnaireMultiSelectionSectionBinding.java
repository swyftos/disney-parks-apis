package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInHeaderDivider;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInQuestionnaireMultiSelectionSectionBinding implements a {
    public final CheckInCollapsibleSectionHeader collapsibleSectionHeader;
    public final ConstraintLayout contentLayout;
    public final View divider;
    public final ConstraintLayout dividerLayout;
    public final CheckInHeaderDivider headerDivider;
    public final SectionInlineMessage inlineMessage;
    public final Button nextButton;
    public final ConstraintLayout nextButtonLayout;
    private final View rootView;
    public final TableLayout tableLayout;
    public final TextView title;

    private DineCheckInQuestionnaireMultiSelectionSectionBinding(View view, CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, ConstraintLayout constraintLayout, View view2, ConstraintLayout constraintLayout2, CheckInHeaderDivider checkInHeaderDivider, SectionInlineMessage sectionInlineMessage, Button button, ConstraintLayout constraintLayout3, TableLayout tableLayout, TextView textView) {
        this.rootView = view;
        this.collapsibleSectionHeader = checkInCollapsibleSectionHeader;
        this.contentLayout = constraintLayout;
        this.divider = view2;
        this.dividerLayout = constraintLayout2;
        this.headerDivider = checkInHeaderDivider;
        this.inlineMessage = sectionInlineMessage;
        this.nextButton = button;
        this.nextButtonLayout = constraintLayout3;
        this.tableLayout = tableLayout;
        this.title = textView;
    }

    public static DineCheckInQuestionnaireMultiSelectionSectionBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        int i = R.id.collapsibleSectionHeader;
        CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader = (CheckInCollapsibleSectionHeader) b.a(view, i);
        if (checkInCollapsibleSectionHeader != null && (constraintLayoutA = b.a(view, (i = R.id.contentLayout))) != null && (viewA = b.a(view, (i = R.id.divider))) != null && (constraintLayoutA2 = b.a(view, (i = R.id.dividerLayout))) != null) {
            i = R.id.headerDivider;
            CheckInHeaderDivider checkInHeaderDivider = (CheckInHeaderDivider) b.a(view, i);
            if (checkInHeaderDivider != null) {
                i = R.id.inlineMessage;
                SectionInlineMessage sectionInlineMessage = (SectionInlineMessage) b.a(view, i);
                if (sectionInlineMessage != null) {
                    i = R.id.nextButton;
                    Button button = (Button) b.a(view, i);
                    if (button != null && (constraintLayoutA3 = b.a(view, (i = R.id.nextButtonLayout))) != null) {
                        i = R.id.tableLayout;
                        TableLayout tableLayout = (TableLayout) b.a(view, i);
                        if (tableLayout != null) {
                            i = R.id.title;
                            TextView textView = (TextView) b.a(view, i);
                            if (textView != null) {
                                return new DineCheckInQuestionnaireMultiSelectionSectionBinding(view, checkInCollapsibleSectionHeader, constraintLayoutA, viewA, constraintLayoutA2, checkInHeaderDivider, sectionInlineMessage, button, constraintLayoutA3, tableLayout, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInQuestionnaireMultiSelectionSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.dine_check_in_questionnaire_multi_selection_section, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
