package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.AccessibilityRadioButton;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextAutoCompleteFloatLabelTextField;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import com.disney.wdpro.family_and_friends_ui.ui.view.StringPickerTextField;
import com.disney.wdpro.support.input.DatePickerTextField;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FormAddGuestBinding implements a {
    public final TextView emailInvitationCaption;
    public final View fadeView;
    public final LinearLayout fieldsContainer;
    public final StringPickerTextField guestAgePicker;
    public final DatePickerTextField guestBirthdayPicker;
    public final GlueTextAutoCompleteFloatLabelTextField guestFirstName;
    public final GlueTextAutoCompleteFloatLabelTextField guestInvitationEmail;
    public final LinearLayout guestInvitationMainContainer;
    public final RadioGroup guestInvitationRadioGroup;
    public final GlueTextView guestInvitationRadioGroupTitle;
    public final AccessibilityRadioButton guestInviteGuestOption;
    public final GlueTextAutoCompleteFloatLabelTextField guestLastName;
    public final AccessibilityRadioButton guestManagedGuestOption;
    public final GlueTextAutoCompleteFloatLabelTextField guestMiddleInitial;
    public final StringPickerTextField guestSuffixPicker;
    public final StringPickerTextField guestTitlePicker;
    public final GlueTextView guestWillManageText;
    private final RelativeLayout rootView;

    private FormAddGuestBinding(RelativeLayout relativeLayout, TextView textView, View view, LinearLayout linearLayout, StringPickerTextField stringPickerTextField, DatePickerTextField datePickerTextField, GlueTextAutoCompleteFloatLabelTextField glueTextAutoCompleteFloatLabelTextField, GlueTextAutoCompleteFloatLabelTextField glueTextAutoCompleteFloatLabelTextField2, LinearLayout linearLayout2, RadioGroup radioGroup, GlueTextView glueTextView, AccessibilityRadioButton accessibilityRadioButton, GlueTextAutoCompleteFloatLabelTextField glueTextAutoCompleteFloatLabelTextField3, AccessibilityRadioButton accessibilityRadioButton2, GlueTextAutoCompleteFloatLabelTextField glueTextAutoCompleteFloatLabelTextField4, StringPickerTextField stringPickerTextField2, StringPickerTextField stringPickerTextField3, GlueTextView glueTextView2) {
        this.rootView = relativeLayout;
        this.emailInvitationCaption = textView;
        this.fadeView = view;
        this.fieldsContainer = linearLayout;
        this.guestAgePicker = stringPickerTextField;
        this.guestBirthdayPicker = datePickerTextField;
        this.guestFirstName = glueTextAutoCompleteFloatLabelTextField;
        this.guestInvitationEmail = glueTextAutoCompleteFloatLabelTextField2;
        this.guestInvitationMainContainer = linearLayout2;
        this.guestInvitationRadioGroup = radioGroup;
        this.guestInvitationRadioGroupTitle = glueTextView;
        this.guestInviteGuestOption = accessibilityRadioButton;
        this.guestLastName = glueTextAutoCompleteFloatLabelTextField3;
        this.guestManagedGuestOption = accessibilityRadioButton2;
        this.guestMiddleInitial = glueTextAutoCompleteFloatLabelTextField4;
        this.guestSuffixPicker = stringPickerTextField2;
        this.guestTitlePicker = stringPickerTextField3;
        this.guestWillManageText = glueTextView2;
    }

    public static FormAddGuestBinding bind(View view) {
        View viewA;
        DatePickerTextField datePickerTextFieldA;
        int i = R.id.email_invitation_caption;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (viewA = b.a(view, (i = R.id.fade_view))) != null) {
            i = R.id.fields_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.guest_age_picker;
                StringPickerTextField stringPickerTextField = (StringPickerTextField) b.a(view, i);
                if (stringPickerTextField != null && (datePickerTextFieldA = b.a(view, (i = R.id.guest_birthday_picker))) != null) {
                    i = R.id.guest_first_name;
                    GlueTextAutoCompleteFloatLabelTextField glueTextAutoCompleteFloatLabelTextField = (GlueTextAutoCompleteFloatLabelTextField) b.a(view, i);
                    if (glueTextAutoCompleteFloatLabelTextField != null) {
                        i = R.id.guest_invitation_email;
                        GlueTextAutoCompleteFloatLabelTextField glueTextAutoCompleteFloatLabelTextField2 = (GlueTextAutoCompleteFloatLabelTextField) b.a(view, i);
                        if (glueTextAutoCompleteFloatLabelTextField2 != null) {
                            i = R.id.guest_invitation_main_container;
                            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.guest_invitation_radio_group;
                                RadioGroup radioGroup = (RadioGroup) b.a(view, i);
                                if (radioGroup != null) {
                                    i = R.id.guest_invitation_radio_group_title;
                                    GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                                    if (glueTextView != null) {
                                        i = R.id.guest_invite_guest_option;
                                        AccessibilityRadioButton accessibilityRadioButton = (AccessibilityRadioButton) b.a(view, i);
                                        if (accessibilityRadioButton != null) {
                                            i = R.id.guest_last_name;
                                            GlueTextAutoCompleteFloatLabelTextField glueTextAutoCompleteFloatLabelTextField3 = (GlueTextAutoCompleteFloatLabelTextField) b.a(view, i);
                                            if (glueTextAutoCompleteFloatLabelTextField3 != null) {
                                                i = R.id.guest_managed_guest_option;
                                                AccessibilityRadioButton accessibilityRadioButton2 = (AccessibilityRadioButton) b.a(view, i);
                                                if (accessibilityRadioButton2 != null) {
                                                    i = R.id.guest_middle_initial;
                                                    GlueTextAutoCompleteFloatLabelTextField glueTextAutoCompleteFloatLabelTextField4 = (GlueTextAutoCompleteFloatLabelTextField) b.a(view, i);
                                                    if (glueTextAutoCompleteFloatLabelTextField4 != null) {
                                                        i = R.id.guest_suffix_picker;
                                                        StringPickerTextField stringPickerTextField2 = (StringPickerTextField) b.a(view, i);
                                                        if (stringPickerTextField2 != null) {
                                                            i = R.id.guest_title_picker;
                                                            StringPickerTextField stringPickerTextField3 = (StringPickerTextField) b.a(view, i);
                                                            if (stringPickerTextField3 != null) {
                                                                i = R.id.guest_will_manage_text;
                                                                GlueTextView glueTextView2 = (GlueTextView) b.a(view, i);
                                                                if (glueTextView2 != null) {
                                                                    return new FormAddGuestBinding((RelativeLayout) view, textView, viewA, linearLayout, stringPickerTextField, datePickerTextFieldA, glueTextAutoCompleteFloatLabelTextField, glueTextAutoCompleteFloatLabelTextField2, linearLayout2, radioGroup, glueTextView, accessibilityRadioButton, glueTextAutoCompleteFloatLabelTextField3, accessibilityRadioButton2, glueTextAutoCompleteFloatLabelTextField4, stringPickerTextField2, stringPickerTextField3, glueTextView2);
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

    public static FormAddGuestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FormAddGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.form_add_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
