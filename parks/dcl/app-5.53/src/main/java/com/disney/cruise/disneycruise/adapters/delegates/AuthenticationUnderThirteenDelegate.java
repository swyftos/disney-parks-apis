package com.disney.cruise.disneycruise.adapters.delegates;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.input.validation.EmptyValidator;
import com.disney.wdpro.support.input.validation.LengthValidator;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AuthenticationUnderThirteenDelegate implements Delegate<ViewHolder, Void> {
    private final OnInteractionListener listener;
    private final long pinMaxLength;

    public interface OnInteractionListener {
        void onFormFieldSelected();

        void onFormStateChanged(long permissionPin, boolean completed);

        void onHandledException(Exception e);
    }

    public AuthenticationUnderThirteenDelegate(OnInteractionListener listener, long pinMaxLength) {
        this.listener = listener;
        this.pinMaxLength = pinMaxLength;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, Void aVoid) {
        holder.bind();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final View.OnTouchListener onTouchListener;
        private FloatLabelTextField pinField;
        private TextWatcher textWatcher;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_authentication_minor, parent, false));
            this.onTouchListener = new View.OnTouchListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.AuthenticationUnderThirteenDelegate.ViewHolder.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    if (AuthenticationUnderThirteenDelegate.this.listener == null || event.getAction() != 1) {
                        return false;
                    }
                    AuthenticationUnderThirteenDelegate.this.listener.onFormFieldSelected();
                    return false;
                }
            };
            this.textWatcher = new TextWatcher() { // from class: com.disney.cruise.disneycruise.adapters.delegates.AuthenticationUnderThirteenDelegate.ViewHolder.4
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    long j;
                    try {
                        j = Long.parseLong(s.toString());
                    } catch (NumberFormatException e) {
                        AuthenticationUnderThirteenDelegate.this.listener.onHandledException(e);
                        j = 0;
                    }
                    if (AuthenticationUnderThirteenDelegate.this.listener != null) {
                        AuthenticationUnderThirteenDelegate.this.listener.onFormStateChanged(j, ViewHolder.this.pinField.validate());
                    }
                }
            };
            FloatLabelTextField floatLabelTextField = (FloatLabelTextField) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.authentication_minor_pin_field);
            this.pinField = floatLabelTextField;
            floatLabelTextField.setLabel(parent.getContext().getString(R$string.authentication_minor_pin_field_label, Long.valueOf(AuthenticationUnderThirteenDelegate.this.pinMaxLength)));
            this.pinField.addValidator(new EmptyValidator());
            this.pinField.addValidator(new LengthValidator((int) AuthenticationUnderThirteenDelegate.this.pinMaxLength));
            this.pinField.setErrorMessage(parent.getContext().getString(R$string.authentication_under_thirteen_empty_error_message, Long.valueOf(AuthenticationUnderThirteenDelegate.this.pinMaxLength)));
            this.pinField.getEditText().setInputType(2);
            this.pinField.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter((int) AuthenticationUnderThirteenDelegate.this.pinMaxLength)});
            final View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.authentication_under_thirteen_header);
            viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.AuthenticationUnderThirteenDelegate.ViewHolder.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    viewFindViewById.sendAccessibilityEvent(8);
                    viewFindViewById.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
            this.pinField.getEditText().setImportantForAccessibility(2);
            this.pinField.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.cruise.disneycruise.adapters.delegates.AuthenticationUnderThirteenDelegate.ViewHolder.2
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View v, AccessibilityNodeInfo info) {
                    super.onInitializeAccessibilityNodeInfo(v, info);
                    info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                }
            });
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            this.pinField.setContentDescription(context.getString(R$string.accessibility_editbox_required, context.getString(R$string.authentication_accessibility_permission_pin, Long.valueOf(AuthenticationUnderThirteenDelegate.this.pinMaxLength))));
        }

        public void bind() {
            this.pinField.getEditText().setOnTouchListener(this.onTouchListener);
            this.pinField.getEditText().addTextChangedListener(this.textWatcher);
        }
    }
}
