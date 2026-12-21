package com.disney.cruise.disneycruise.adapters.delegates;

import android.app.DatePickerDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.DatePicker;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.utils.AccessibilityUtils;
import com.disney.wdpro.support.input.DatePickerTextField;
import com.disney.wdpro.support.input.validation.EmptyValidator;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.Calendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AuthenticationHeaderDelegate implements Delegate<ViewHolder, Calendar> {
    private Calendar defaultDate;
    private final OnInteractionListener listener;
    private Calendar maxValidMinorDate;

    public interface OnInteractionListener {
        void onBirthDateFieldClicked();

        void onBirthDateSet(Calendar birthDate);
    }

    public AuthenticationHeaderDelegate(Calendar maxValidMinorDate, Calendar defaultDate, OnInteractionListener listener) {
        this.maxValidMinorDate = maxValidMinorDate;
        this.defaultDate = defaultDate;
        this.listener = listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, Calendar calendar) {
        holder.bind(calendar);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private DatePickerTextField birthdayField;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_authentication_header, parent, false));
            DatePickerTextField datePickerTextField = (DatePickerTextField) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.authentication_birthday_field);
            this.birthdayField = datePickerTextField;
            datePickerTextField.addValidator(new EmptyValidator());
        }

        public void bind(final Calendar birthDate) {
            if (birthDate != null) {
                this.birthdayField.updateText(birthDate);
            }
            this.birthdayField.getEditText().setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.AuthenticationHeaderDelegate.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (AuthenticationHeaderDelegate.this.listener != null) {
                        AuthenticationHeaderDelegate.this.listener.onBirthDateFieldClicked();
                    }
                }
            });
            this.birthdayField.getEditText().setImportantForAccessibility(4);
            this.birthdayField.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.cruise.disneycruise.adapters.delegates.AuthenticationHeaderDelegate.ViewHolder.2
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View v, AccessibilityNodeInfo info) {
                    super.onInitializeAccessibilityNodeInfo(v, info);
                    info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                }
            });
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            DatePickerTextField datePickerTextField = this.birthdayField;
            AccessibilityUtils.setViewContentDescription(context, datePickerTextField, R$string.authentication_birthday_field_label, R$string.accessibility_editbox_required, R$string.accessibility_editbox_required_with_value, datePickerTextField.getEditText().getText().toString());
            this.birthdayField.addOnSetListener(new DatePickerDialog.OnDateSetListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.AuthenticationHeaderDelegate.ViewHolder.3
                @Override // android.app.DatePickerDialog.OnDateSetListener
                public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                    Calendar calendarCreateCalendar = OnBoardDateUtils.createCalendar(year, month, dayOfMonth);
                    ViewHolder.this.configDatePickerBounds(calendarCreateCalendar);
                    if (AuthenticationHeaderDelegate.this.listener != null) {
                        AuthenticationHeaderDelegate.this.listener.onBirthDateSet(calendarCreateCalendar);
                    }
                }
            });
            configDatePickerBounds(birthDate);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void configDatePickerBounds(Calendar birthDate) {
            this.birthdayField.setMaxDate(Calendar.getInstance());
            if (birthDate != null) {
                if (AuthenticationHeaderDelegate.this.isCoppaRestricted(birthDate)) {
                    Calendar currentCalendar = OnBoardDateUtils.getCurrentCalendar();
                    currentCalendar.setTime(AuthenticationHeaderDelegate.this.maxValidMinorDate.getTime());
                    currentCalendar.add(5, 1);
                    this.birthdayField.setMinDate(currentCalendar);
                }
                this.birthdayField.setDefaultDate(birthDate);
                return;
            }
            this.birthdayField.setDefaultDate(AuthenticationHeaderDelegate.this.defaultDate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCoppaRestricted(Calendar birthDate) {
        return OnBoardDateUtils.removeCalendarTime(birthDate).after(this.maxValidMinorDate);
    }
}
