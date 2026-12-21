package com.disney.cruise.disneycruise.adapters.delegates;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.utils.AccessibilityUtils;
import com.disney.cruise.disneycruise.views.MinMaxLengthValidator;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.input.validation.EmptyValidator;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AuthenticationThirteenPlusDelegate implements Delegate<ViewHolder, AtHomeToOnboardLoginData> {
    private final OnInteractionListener listener;

    public interface OnInteractionListener {
        void onFormFieldSelected();

        void onFormStateChanged(String firstName, String lastName, long stateroom, boolean completed);

        void onHandledException(Exception e);
    }

    public AuthenticationThirteenPlusDelegate(OnInteractionListener listener) {
        this.listener = listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, AtHomeToOnboardLoginData atHomeToOnboardLoginData) {
        holder.bind(atHomeToOnboardLoginData);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private FloatLabelTextField firstNameField;
        private FloatLabelTextField lastNameField;
        private final View.OnTouchListener onTouchListener;
        private FloatLabelTextField stateroomField;
        private TextWatcher textWatcher;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_authentication_thirteen_plus, parent, false));
            this.onTouchListener = new View.OnTouchListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.AuthenticationThirteenPlusDelegate.ViewHolder.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    if (AuthenticationThirteenPlusDelegate.this.listener == null || event.getAction() != 1) {
                        return false;
                    }
                    AuthenticationThirteenPlusDelegate.this.listener.onFormFieldSelected();
                    return false;
                }
            };
            this.textWatcher = new TextWatcher() { // from class: com.disney.cruise.disneycruise.adapters.delegates.AuthenticationThirteenPlusDelegate.ViewHolder.4
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    long j;
                    String text = ViewHolder.this.firstNameField.getText();
                    String text2 = ViewHolder.this.lastNameField.getText();
                    try {
                        j = Long.parseLong(ViewHolder.this.stateroomField.getText());
                    } catch (NumberFormatException e) {
                        AuthenticationThirteenPlusDelegate.this.listener.onHandledException(e);
                        j = 0;
                    }
                    boolean z = ViewHolder.this.firstNameField.validate() && ViewHolder.this.lastNameField.validate() && ViewHolder.this.stateroomField.validate();
                    if (AuthenticationThirteenPlusDelegate.this.listener != null) {
                        AuthenticationThirteenPlusDelegate.this.listener.onFormStateChanged(text, text2, j, z);
                    }
                }
            };
            FloatLabelTextField floatLabelTextField = (FloatLabelTextField) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.authentication_first_name);
            this.firstNameField = floatLabelTextField;
            floatLabelTextField.addValidator(new EmptyValidator());
            FloatLabelTextField floatLabelTextField2 = (FloatLabelTextField) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.authentication_last_name);
            this.lastNameField = floatLabelTextField2;
            floatLabelTextField2.addValidator(new EmptyValidator());
            FloatLabelTextField floatLabelTextField3 = (FloatLabelTextField) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.authentication_stateroom);
            this.stateroomField = floatLabelTextField3;
            floatLabelTextField3.addValidator(new MinMaxLengthValidator(4, 5));
            this.stateroomField.getEditText().setInputType(2);
            this.stateroomField.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
            setupFieldAccessibilityBehavior(this.firstNameField);
            setupFieldAccessibilityBehavior(this.lastNameField);
            setupFieldAccessibilityBehavior(this.stateroomField);
        }

        private void setupFieldAccessibilityBehavior(final FloatLabelTextField field) {
            field.getEditText().setImportantForAccessibility(2);
            field.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.cruise.disneycruise.adapters.delegates.AuthenticationThirteenPlusDelegate.ViewHolder.1
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View v, AccessibilityNodeInfo info) {
                    super.onInitializeAccessibilityNodeInfo(v, info);
                    info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                }

                @Override // android.view.View.AccessibilityDelegate
                public boolean performAccessibilityAction(View host, int action, Bundle args) {
                    if (action == 64) {
                        ViewHolder.this.updateFieldContentDescription(field);
                    }
                    return super.performAccessibilityAction(host, action, args);
                }

                @Override // android.view.View.AccessibilityDelegate
                public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View child, AccessibilityEvent event) {
                    return super.onRequestSendAccessibilityEvent(viewGroup, child, event);
                }
            });
        }

        public void bind(AtHomeToOnboardLoginData atHomeToOnboardLoginData) {
            this.firstNameField.getEditText().setOnTouchListener(this.onTouchListener);
            this.firstNameField.getEditText().addTextChangedListener(this.textWatcher);
            this.lastNameField.getEditText().setOnTouchListener(this.onTouchListener);
            this.lastNameField.getEditText().addTextChangedListener(this.textWatcher);
            this.stateroomField.getEditText().setOnTouchListener(this.onTouchListener);
            this.stateroomField.getEditText().addTextChangedListener(this.textWatcher);
            updateFieldContentDescription(this.firstNameField);
            updateFieldContentDescription(this.lastNameField);
            updateFieldContentDescription(this.stateroomField);
            this.firstNameField.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.AuthenticationThirteenPlusDelegate.ViewHolder.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    ViewHolder.this.firstNameField.sendAccessibilityEvent(8);
                    ViewHolder.this.firstNameField.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
            if (atHomeToOnboardLoginData != null) {
                this.firstNameField.setText(atHomeToOnboardLoginData.getFirstName());
                this.lastNameField.setText(atHomeToOnboardLoginData.getLastName());
                this.stateroomField.setText(atHomeToOnboardLoginData.getStateroom());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateFieldContentDescription(FloatLabelTextField field) {
            AccessibilityUtils.setViewContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext(), field, field.getEditText().getHint().toString(), R$string.accessibility_editbox_required, R$string.accessibility_editbox_required_with_value, field.getEditText().getText().toString());
        }
    }
}
