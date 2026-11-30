package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInQuestionnaireFragmentBinding implements a {
    public final LinearLayout checkInHeader;
    public final ConstraintLayout checkInRootLayout;
    public final TextView checkInTime;
    public final TextView checkInTimeSubtitle;
    public final FrameLayout clockContainer;
    public final TextView clockIcon;
    public final Button contactInformationButton;
    public final ConstraintLayout contactInformationButtonLayout;
    public final TextView facilityLocation;
    public final TextView facilityName;
    public final View gradient;
    public final LinearLayout headerFacilityContainer;
    public final SectionInlineMessage inlineMessage;
    public final ConstraintLayout notificationContentLayout;
    public final TextView notificationHeader;
    public final ImageView notificationHeaderIcon;
    public final ConstraintLayout notificationLayout;
    public final TextView notificationSubHeader;
    public final TextView notificationSubHeaderIcon;
    public final TextView phoneNumberErrorIcon;
    public final View phoneNumberErrorLine;
    public final TextView phoneNumberErrorMessage;
    public final CheckInPhoneNumberFloatLabelTextField phoneNumberTextField;
    public final TextView privacyInformationMessage;
    public final ConstraintLayout questionnaireHeader;
    public final ConstraintLayout questionnaireScrollContentLayout;
    public final ScrollView questionnaireScrollView;
    private final ConstraintLayout rootView;
    public final TextView textMessageContactDisclaimer;
    public final TextView usPhoneNumberPrompt;
    public final TextView usPhoneNumberPromptIcon;
    public final LinearLayout walkUpHeader;
    public final TextView walkUpTime;
    public final TextView walkUpTimeSubtitle;

    private DineCheckInQuestionnaireFragmentBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, FrameLayout frameLayout, TextView textView3, Button button, ConstraintLayout constraintLayout3, TextView textView4, TextView textView5, View view, LinearLayout linearLayout2, SectionInlineMessage sectionInlineMessage, ConstraintLayout constraintLayout4, TextView textView6, ImageView imageView, ConstraintLayout constraintLayout5, TextView textView7, TextView textView8, TextView textView9, View view2, TextView textView10, CheckInPhoneNumberFloatLabelTextField checkInPhoneNumberFloatLabelTextField, TextView textView11, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ScrollView scrollView, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout3, TextView textView15, TextView textView16) {
        this.rootView = constraintLayout;
        this.checkInHeader = linearLayout;
        this.checkInRootLayout = constraintLayout2;
        this.checkInTime = textView;
        this.checkInTimeSubtitle = textView2;
        this.clockContainer = frameLayout;
        this.clockIcon = textView3;
        this.contactInformationButton = button;
        this.contactInformationButtonLayout = constraintLayout3;
        this.facilityLocation = textView4;
        this.facilityName = textView5;
        this.gradient = view;
        this.headerFacilityContainer = linearLayout2;
        this.inlineMessage = sectionInlineMessage;
        this.notificationContentLayout = constraintLayout4;
        this.notificationHeader = textView6;
        this.notificationHeaderIcon = imageView;
        this.notificationLayout = constraintLayout5;
        this.notificationSubHeader = textView7;
        this.notificationSubHeaderIcon = textView8;
        this.phoneNumberErrorIcon = textView9;
        this.phoneNumberErrorLine = view2;
        this.phoneNumberErrorMessage = textView10;
        this.phoneNumberTextField = checkInPhoneNumberFloatLabelTextField;
        this.privacyInformationMessage = textView11;
        this.questionnaireHeader = constraintLayout6;
        this.questionnaireScrollContentLayout = constraintLayout7;
        this.questionnaireScrollView = scrollView;
        this.textMessageContactDisclaimer = textView12;
        this.usPhoneNumberPrompt = textView13;
        this.usPhoneNumberPromptIcon = textView14;
        this.walkUpHeader = linearLayout3;
        this.walkUpTime = textView15;
        this.walkUpTimeSubtitle = textView16;
    }

    public static DineCheckInQuestionnaireFragmentBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        View viewA2;
        ConstraintLayout constraintLayoutA4;
        ConstraintLayout constraintLayoutA5;
        int i = R.id.checkInHeader;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.checkInTime;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.checkInTimeSubtitle;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.clockContainer;
                    FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                    if (frameLayout != null) {
                        i = R.id.clockIcon;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.contactInformationButton;
                            Button button = (Button) b.a(view, i);
                            if (button != null && (constraintLayoutA = b.a(view, (i = R.id.contactInformationButtonLayout))) != null) {
                                i = R.id.facilityLocation;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.facilityName;
                                    TextView textView5 = (TextView) b.a(view, i);
                                    if (textView5 != null && (viewA = b.a(view, (i = R.id.gradient))) != null) {
                                        i = R.id.headerFacilityContainer;
                                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.inlineMessage;
                                            SectionInlineMessage sectionInlineMessage = (SectionInlineMessage) b.a(view, i);
                                            if (sectionInlineMessage != null && (constraintLayoutA2 = b.a(view, (i = R.id.notificationContentLayout))) != null) {
                                                i = R.id.notificationHeader;
                                                TextView textView6 = (TextView) b.a(view, i);
                                                if (textView6 != null) {
                                                    i = R.id.notificationHeaderIcon;
                                                    ImageView imageView = (ImageView) b.a(view, i);
                                                    if (imageView != null && (constraintLayoutA3 = b.a(view, (i = R.id.notificationLayout))) != null) {
                                                        i = R.id.notificationSubHeader;
                                                        TextView textView7 = (TextView) b.a(view, i);
                                                        if (textView7 != null) {
                                                            i = R.id.notificationSubHeaderIcon;
                                                            TextView textView8 = (TextView) b.a(view, i);
                                                            if (textView8 != null) {
                                                                i = R.id.phoneNumberErrorIcon;
                                                                TextView textView9 = (TextView) b.a(view, i);
                                                                if (textView9 != null && (viewA2 = b.a(view, (i = R.id.phoneNumberErrorLine))) != null) {
                                                                    i = R.id.phoneNumberErrorMessage;
                                                                    TextView textView10 = (TextView) b.a(view, i);
                                                                    if (textView10 != null) {
                                                                        i = R.id.phoneNumberTextField;
                                                                        CheckInPhoneNumberFloatLabelTextField checkInPhoneNumberFloatLabelTextField = (CheckInPhoneNumberFloatLabelTextField) b.a(view, i);
                                                                        if (checkInPhoneNumberFloatLabelTextField != null) {
                                                                            i = R.id.privacyInformationMessage;
                                                                            TextView textView11 = (TextView) b.a(view, i);
                                                                            if (textView11 != null && (constraintLayoutA4 = b.a(view, (i = R.id.questionnaireHeader))) != null && (constraintLayoutA5 = b.a(view, (i = R.id.questionnaireScrollContentLayout))) != null) {
                                                                                i = R.id.questionnaireScrollView;
                                                                                ScrollView scrollView = (ScrollView) b.a(view, i);
                                                                                if (scrollView != null) {
                                                                                    i = R.id.textMessageContactDisclaimer;
                                                                                    TextView textView12 = (TextView) b.a(view, i);
                                                                                    if (textView12 != null) {
                                                                                        i = R.id.usPhoneNumberPrompt;
                                                                                        TextView textView13 = (TextView) b.a(view, i);
                                                                                        if (textView13 != null) {
                                                                                            i = R.id.usPhoneNumberPromptIcon;
                                                                                            TextView textView14 = (TextView) b.a(view, i);
                                                                                            if (textView14 != null) {
                                                                                                i = R.id.walkUpHeader;
                                                                                                LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                                                                                if (linearLayout3 != null) {
                                                                                                    i = R.id.walkUpTime;
                                                                                                    TextView textView15 = (TextView) b.a(view, i);
                                                                                                    if (textView15 != null) {
                                                                                                        i = R.id.walkUpTimeSubtitle;
                                                                                                        TextView textView16 = (TextView) b.a(view, i);
                                                                                                        if (textView16 != null) {
                                                                                                            return new DineCheckInQuestionnaireFragmentBinding(constraintLayout, linearLayout, constraintLayout, textView, textView2, frameLayout, textView3, button, constraintLayoutA, textView4, textView5, viewA, linearLayout2, sectionInlineMessage, constraintLayoutA2, textView6, imageView, constraintLayoutA3, textView7, textView8, textView9, viewA2, textView10, checkInPhoneNumberFloatLabelTextField, textView11, constraintLayoutA4, constraintLayoutA5, scrollView, textView12, textView13, textView14, linearLayout3, textView15, textView16);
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

    public static DineCheckInQuestionnaireFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInQuestionnaireFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_questionnaire_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
