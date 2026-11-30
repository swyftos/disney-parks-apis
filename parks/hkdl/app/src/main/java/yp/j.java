package yp;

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
import com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j implements s9.a {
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

    private j(ConstraintLayout constraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, FrameLayout frameLayout, TextView textView3, Button button, ConstraintLayout constraintLayout3, TextView textView4, TextView textView5, View view, LinearLayout linearLayout2, SectionInlineMessage sectionInlineMessage, ConstraintLayout constraintLayout4, TextView textView6, ImageView imageView, ConstraintLayout constraintLayout5, TextView textView7, TextView textView8, TextView textView9, View view2, TextView textView10, CheckInPhoneNumberFloatLabelTextField checkInPhoneNumberFloatLabelTextField, TextView textView11, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ScrollView scrollView, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout3, TextView textView15, TextView textView16) {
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

    public static j a(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        View viewA2;
        ConstraintLayout constraintLayoutA4;
        ConstraintLayout constraintLayoutA5;
        int i = op.d.checkInHeader;
        LinearLayout linearLayout = (LinearLayout) s9.b.a(view, i);
        if (linearLayout != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = op.d.checkInTime;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                i = op.d.checkInTimeSubtitle;
                TextView textView2 = (TextView) s9.b.a(view, i);
                if (textView2 != null) {
                    i = op.d.clockContainer;
                    FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
                    if (frameLayout != null) {
                        i = op.d.clockIcon;
                        TextView textView3 = (TextView) s9.b.a(view, i);
                        if (textView3 != null) {
                            i = op.d.contactInformationButton;
                            Button button = (Button) s9.b.a(view, i);
                            if (button != null && (constraintLayoutA = s9.b.a(view, (i = op.d.contactInformationButtonLayout))) != null) {
                                i = op.d.facilityLocation;
                                TextView textView4 = (TextView) s9.b.a(view, i);
                                if (textView4 != null) {
                                    i = op.d.facilityName;
                                    TextView textView5 = (TextView) s9.b.a(view, i);
                                    if (textView5 != null && (viewA = s9.b.a(view, (i = op.d.gradient))) != null) {
                                        i = op.d.headerFacilityContainer;
                                        LinearLayout linearLayout2 = (LinearLayout) s9.b.a(view, i);
                                        if (linearLayout2 != null) {
                                            i = op.d.inlineMessage;
                                            SectionInlineMessage sectionInlineMessage = (SectionInlineMessage) s9.b.a(view, i);
                                            if (sectionInlineMessage != null && (constraintLayoutA2 = s9.b.a(view, (i = op.d.notificationContentLayout))) != null) {
                                                i = op.d.notificationHeader;
                                                TextView textView6 = (TextView) s9.b.a(view, i);
                                                if (textView6 != null) {
                                                    i = op.d.notificationHeaderIcon;
                                                    ImageView imageView = (ImageView) s9.b.a(view, i);
                                                    if (imageView != null && (constraintLayoutA3 = s9.b.a(view, (i = op.d.notificationLayout))) != null) {
                                                        i = op.d.notificationSubHeader;
                                                        TextView textView7 = (TextView) s9.b.a(view, i);
                                                        if (textView7 != null) {
                                                            i = op.d.notificationSubHeaderIcon;
                                                            TextView textView8 = (TextView) s9.b.a(view, i);
                                                            if (textView8 != null) {
                                                                i = op.d.phoneNumberErrorIcon;
                                                                TextView textView9 = (TextView) s9.b.a(view, i);
                                                                if (textView9 != null && (viewA2 = s9.b.a(view, (i = op.d.phoneNumberErrorLine))) != null) {
                                                                    i = op.d.phoneNumberErrorMessage;
                                                                    TextView textView10 = (TextView) s9.b.a(view, i);
                                                                    if (textView10 != null) {
                                                                        i = op.d.phoneNumberTextField;
                                                                        CheckInPhoneNumberFloatLabelTextField checkInPhoneNumberFloatLabelTextField = (CheckInPhoneNumberFloatLabelTextField) s9.b.a(view, i);
                                                                        if (checkInPhoneNumberFloatLabelTextField != null) {
                                                                            i = op.d.privacyInformationMessage;
                                                                            TextView textView11 = (TextView) s9.b.a(view, i);
                                                                            if (textView11 != null && (constraintLayoutA4 = s9.b.a(view, (i = op.d.questionnaireHeader))) != null && (constraintLayoutA5 = s9.b.a(view, (i = op.d.questionnaireScrollContentLayout))) != null) {
                                                                                i = op.d.questionnaireScrollView;
                                                                                ScrollView scrollView = (ScrollView) s9.b.a(view, i);
                                                                                if (scrollView != null) {
                                                                                    i = op.d.textMessageContactDisclaimer;
                                                                                    TextView textView12 = (TextView) s9.b.a(view, i);
                                                                                    if (textView12 != null) {
                                                                                        i = op.d.usPhoneNumberPrompt;
                                                                                        TextView textView13 = (TextView) s9.b.a(view, i);
                                                                                        if (textView13 != null) {
                                                                                            i = op.d.usPhoneNumberPromptIcon;
                                                                                            TextView textView14 = (TextView) s9.b.a(view, i);
                                                                                            if (textView14 != null) {
                                                                                                i = op.d.walkUpHeader;
                                                                                                LinearLayout linearLayout3 = (LinearLayout) s9.b.a(view, i);
                                                                                                if (linearLayout3 != null) {
                                                                                                    i = op.d.walkUpTime;
                                                                                                    TextView textView15 = (TextView) s9.b.a(view, i);
                                                                                                    if (textView15 != null) {
                                                                                                        i = op.d.walkUpTimeSubtitle;
                                                                                                        TextView textView16 = (TextView) s9.b.a(view, i);
                                                                                                        if (textView16 != null) {
                                                                                                            return new j(constraintLayout, linearLayout, constraintLayout, textView, textView2, frameLayout, textView3, button, constraintLayoutA, textView4, textView5, viewA, linearLayout2, sectionInlineMessage, constraintLayoutA2, textView6, imageView, constraintLayoutA3, textView7, textView8, textView9, viewA2, textView10, checkInPhoneNumberFloatLabelTextField, textView11, constraintLayoutA4, constraintLayoutA5, scrollView, textView12, textView13, textView14, linearLayout3, textView15, textView16);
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

    public static j c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static j d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(op.e.dine_check_in_questionnaire_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
