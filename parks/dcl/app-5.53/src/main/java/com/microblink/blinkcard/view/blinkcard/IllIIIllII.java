package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;
import java.util.Calendar;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IllIIIllII implements FieldValidator {
    public boolean IlIllIlIIl = false;
    public FieldValidator.ValidationStateListener llIIlIlIIl;

    public static FieldValidationState llIIlIlIIl(String str) {
        if (str.length() != 5) {
            return FieldValidationState.INVALID_EXPIRY_DATE;
        }
        try {
            String[] strArrSplit = str.split("/");
            String str2 = strArrSplit[0];
            int i = Integer.parseInt(str2);
            String str3 = "20" + strArrSplit[1];
            int i2 = Integer.parseInt(str3);
            int i3 = Calendar.getInstance().get(1);
            int i4 = Calendar.getInstance().get(2) + 1;
            if (i >= 1 && i <= 12 && str2.length() == 2 && str3.length() == 4) {
                if (i3 <= i2 && (i3 != i2 || i4 <= i)) {
                    return FieldValidationState.VALID;
                }
                return FieldValidationState.CARD_EXPIRED;
            }
            return FieldValidationState.INVALID_EXPIRY_DATE;
        } catch (Exception unused) {
            return FieldValidationState.INVALID_EXPIRY_DATE;
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int numericValue;
        int length = editable.length();
        if (length > 0 && length != 3) {
            int i = length - 1;
            if (Character.getNumericValue(editable.charAt(i)) < 0) {
                editable.delete(i, length);
                return;
            }
        }
        if (length == 1 && (numericValue = Character.getNumericValue(editable.charAt(0))) >= 2 && numericValue <= 9) {
            editable.replace(0, 1, "0" + editable.charAt(0));
        }
        if (length == 2) {
            int numericValue2 = Character.getNumericValue(editable.charAt(0));
            int numericValue3 = Character.getNumericValue(editable.charAt(1));
            if (this.IlIllIlIIl) {
                editable.delete(1, 2);
            } else if (numericValue2 == 1 && (numericValue3 < 0 || numericValue3 > 2)) {
                editable.delete(1, 2);
            } else if (numericValue2 == 0 && numericValue3 == 0) {
                editable.delete(1, 2);
            } else {
                editable.append("/");
            }
        }
        this.llIIlIlIIl.onValidationStateUpdate(length == 5 ? llIIlIlIIl(editable.toString()) : FieldValidationState.VALID);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.IlIllIlIIl = i3 == 0;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.microblink.blinkcard.view.blinkcard.FieldValidator
    public final String reformatValue(String str) {
        return str;
    }

    @Override // com.microblink.blinkcard.view.blinkcard.FieldValidator
    public final void registerListener(FieldValidator.ValidationStateListener validationStateListener) {
        this.llIIlIlIIl = validationStateListener;
    }

    @Override // com.microblink.blinkcard.view.blinkcard.FieldValidator
    public final FieldValidationState validate(String str) {
        return llIIlIlIIl(str);
    }
}
