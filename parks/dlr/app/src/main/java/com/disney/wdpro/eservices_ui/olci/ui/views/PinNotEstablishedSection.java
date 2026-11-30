package com.disney.wdpro.eservices_ui.olci.ui.views;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.SetPinSection;
import com.disney.wdpro.eservices_ui.olci.databinding.ItemPinNotEstablishedBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.PinsAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.PinInnerItem;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAccessibilityUtils;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.util.u;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class PinNotEstablishedSection extends PinBaseSection implements CompoundButton.OnCheckedChangeListener {
    private final ItemPinNotEstablishedBinding binding;
    private final View.OnFocusChangeListener checkboxFocusListener;
    private OlciAccessibilityUtils olciAccessibilityUtils;
    private PinsAdapter.OnPinChangedListener onPinChangedListener;
    private PinsAdapter.ValidatorListener validatorListener;

    private class PinTextWatcher implements TextWatcher {
        private final WeakReference<FloatLabelTextField> view;

        PinTextWatcher(FloatLabelTextField floatLabelTextField) {
            this.view = new WeakReference<>(floatLabelTextField);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (this.view.get() == null || PinNotEstablishedSection.this.onPinChangedListener == null) {
                return;
            }
            if (this.view.get() == PinNotEstablishedSection.this.binding.pin1) {
                PinNotEstablishedSection.this.onPinChangedListener.updatePinField(PinNotEstablishedSection.this.item, editable.toString());
            } else if (this.view.get() == PinNotEstablishedSection.this.binding.pin2) {
                PinNotEstablishedSection.this.onPinChangedListener.updateConfirmPinField(PinNotEstablishedSection.this.item, editable.toString());
            }
            if (PinNotEstablishedSection.this.validatorListener != null) {
                PinNotEstablishedSection.this.validatorListener.validateSaveButton();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public PinNotEstablishedSection(Context context, OlciAccessibilityUtils olciAccessibilityUtils, PinsAdapter.ValidatorListener validatorListener, PinsAdapter.OnPinChangedListener onPinChangedListener) {
        this(context, null);
        this.context = context;
        this.validatorListener = validatorListener;
        this.onPinChangedListener = onPinChangedListener;
        this.olciAccessibilityUtils = olciAccessibilityUtils;
    }

    private void configureEditText(EditText editText) {
        editText.setInputType(18);
        editText.setTransformationMethod(new PasswordTransformationMethod());
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
    }

    public static /* synthetic */ void d(View view, boolean z) {
        if (z) {
            u.c(view);
        }
    }

    private void hideKeyboardOnCheckboxFocused() {
        this.binding.checkboxUseForEveryone.setOnFocusChangeListener(this.checkboxFocusListener);
        for (int i = 0; i < this.binding.checkboxUseForEveryone.getChildCount(); i++) {
            this.binding.checkboxUseForEveryone.getChildAt(i).setOnFocusChangeListener(this.checkboxFocusListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setupPinNotEstablished$0(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        this.binding.pin2.getEditText().clearFocus();
        u.c(this.binding.pin2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupPinNotEstablished$1(SetPinSection setPinSection, View view, boolean z) {
        PinsAdapter.ValidatorListener validatorListener = this.validatorListener;
        if (validatorListener == null || z) {
            return;
        }
        PinInnerItem pinInnerItem = this.item;
        ItemPinNotEstablishedBinding itemPinNotEstablishedBinding = this.binding;
        validatorListener.validatePinEntry(pinInnerItem, itemPinNotEstablishedBinding.pin1, itemPinNotEstablishedBinding.pin2, setPinSection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupPinNotEstablished$2(SetPinSection setPinSection, View view, boolean z) {
        PinsAdapter.ValidatorListener validatorListener = this.validatorListener;
        if (validatorListener == null || z) {
            return;
        }
        PinInnerItem pinInnerItem = this.item;
        ItemPinNotEstablishedBinding itemPinNotEstablishedBinding = this.binding;
        validatorListener.validateConfirmPinEntry(pinInnerItem, itemPinNotEstablishedBinding.pin1, itemPinNotEstablishedBinding.pin2, setPinSection);
    }

    private void setupPinNotEstablished(final SetPinSection setPinSection) {
        loadPersonInfo();
        configureEditText(this.binding.pin1.getEditText());
        configureEditText(this.binding.pin2.getEditText());
        String name = this.item.getName();
        this.binding.pin1.setContentDescriptionPrefix(name);
        this.binding.pin1.getEditText().setContentDescription(this.olciAccessibilityUtils.getPinContentDescription(this.item.getTravelPartyCount()));
        this.binding.pin1.getEditText().setImportantForAccessibility(2);
        this.binding.pin2.setContentDescriptionPrefix(name);
        this.binding.pin2.getEditText().setContentDescription(this.olciAccessibilityUtils.getConfirmPinContentDescription(this.item.getTravelPartyCount()));
        this.binding.pin2.getEditText().setImportantForAccessibility(2);
        this.binding.pin1.getEditText().addTextChangedListener(new PinTextWatcher(this.binding.pin1));
        this.binding.pin2.getEditText().addTextChangedListener(new PinTextWatcher(this.binding.pin2));
        this.binding.pin2.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.views.c
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.a.lambda$setupPinNotEstablished$0(textView, i, keyEvent);
            }
        });
        if (this.item.getShowCheckbox()) {
            this.binding.checkboxUseForEveryone.setVisibility(0);
            hideKeyboardOnCheckboxFocused();
        }
        this.binding.pin1.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.views.d
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.lambda$setupPinNotEstablished$1(setPinSection, view, z);
            }
        });
        this.binding.pin2.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.views.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.lambda$setupPinNotEstablished$2(setPinSection, view, z);
            }
        });
        String pin = this.item.getPin();
        this.binding.pin1.setText(TextUtils.isEmpty(pin) ? this.item.getPinField() : pin);
        FloatLabelTextField floatLabelTextField = this.binding.pin2;
        if (TextUtils.isEmpty(pin)) {
            pin = this.item.getConfirmPinField();
        }
        floatLabelTextField.setText(pin);
        if (this.item.getPinError() != -1 && this.item.getPinError() != 1) {
            this.binding.pin1.showOneTimeError(this.item.getPinErrorText());
        }
        if (this.item.getConfirmPinError() != -1 && this.item.getConfirmPinError() != 1) {
            this.binding.pin2.showOneTimeError(this.item.getConfirmPinErrorText());
        }
        if (this.item.getIsLastItem()) {
            this.binding.pinsSectionDivider.setVisibility(8);
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        PinsAdapter.ValidatorListener validatorListener = this.validatorListener;
        if (validatorListener != null) {
            validatorListener.onUseForEveryoneCheckboxChanged(z);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.views.PinBaseSection
    public void setData(PinInnerItem pinInnerItem) {
        super.setData(pinInnerItem);
    }

    public void setPinContent(SetPinSection setPinSection) {
        this.binding.txtPinSet.setText(setPinSection.getSetPin());
        this.binding.pin1.setLabel(setPinSection.getEnterPinPlaceHolder());
        this.binding.pin2.setLabel(setPinSection.getConfirmPinPlaceHolder());
        this.binding.checkboxUseForEveryone.setText(setPinSection.getPinCheckBoxMessage());
        setupPinNotEstablished(setPinSection);
    }

    public PinNotEstablishedSection(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.checkboxFocusListener = new View.OnFocusChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.views.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                PinNotEstablishedSection.d(view, z);
            }
        };
        ItemPinNotEstablishedBinding itemPinNotEstablishedBindingInflate = ItemPinNotEstablishedBinding.inflate(LayoutInflater.from(context), this, true);
        this.binding = itemPinNotEstablishedBindingInflate;
        itemPinNotEstablishedBindingInflate.checkboxUseForEveryone.setOnCheckedChangeListener(this);
        this.txtName = itemPinNotEstablishedBindingInflate.txtPinName;
        this.txtSet = itemPinNotEstablishedBindingInflate.txtPinSet;
        this.imgProfilePicture = itemPinNotEstablishedBindingInflate.imgPinProfilePic;
    }
}
