package com.go.disney.disneycruise.onboard.pin.ui.adapter.delegate;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.go.disney.disneycruise.onboard.pin.R;
import com.go.disney.disneycruise.onboard.util.LengthValidator;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PinCreationFormDelegate implements Delegate<ViewHolder, Void> {
    private OnPinFieldInteractionListener onPinFieldInteractionListener;

    public interface OnPinFieldInteractionListener {
        void onPinFieldChanged(String str, String str2);

        void onPinFormSelected();
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, Void r2) {
    }

    public PinCreationFormDelegate(OnPinFieldInteractionListener onPinFieldInteractionListener) {
        this.onPinFieldInteractionListener = onPinFieldInteractionListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private View.OnTouchListener onTouchListener;
        private FloatLabelTextField pinConfirmationField;
        private FloatLabelTextField pinField;
        private TextWatcher pinTextWatcher;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.delegate_pin_creation_form, viewGroup, false));
            this.onTouchListener = new View.OnTouchListener() { // from class: com.go.disney.disneycruise.onboard.pin.ui.adapter.delegate.PinCreationFormDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f$0.lambda$new$0(view, motionEvent);
                }
            };
            this.pinTextWatcher = new TextWatcher() { // from class: com.go.disney.disneycruise.onboard.pin.ui.adapter.delegate.PinCreationFormDelegate.ViewHolder.1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    if (PinCreationFormDelegate.this.onPinFieldInteractionListener != null) {
                        PinCreationFormDelegate.this.onPinFieldInteractionListener.onPinFieldChanged(ViewHolder.this.pinField.getText(), ViewHolder.this.pinConfirmationField.getText());
                    }
                }
            };
            this.pinField = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.pin_field);
            this.pinConfirmationField = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.pin_confirmation_field);
            bindPinField(this.pinField);
            bindPinField(this.pinConfirmationField);
        }

        private void bindPinField(FloatLabelTextField floatLabelTextField) {
            floatLabelTextField.setErrorMessage(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.pin_field_error_message));
            floatLabelTextField.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
            floatLabelTextField.addValidator(new LengthValidator(4));
            floatLabelTextField.getEditText().addTextChangedListener(this.pinTextWatcher);
            floatLabelTextField.getEditText().setOnTouchListener(this.onTouchListener);
            floatLabelTextField.getEditText().setInputType(2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$new$0(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 1 || PinCreationFormDelegate.this.onPinFieldInteractionListener == null) {
                return false;
            }
            PinCreationFormDelegate.this.onPinFieldInteractionListener.onPinFormSelected();
            return false;
        }
    }
}
