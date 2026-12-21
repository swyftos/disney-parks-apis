package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardUtils;
import com.microblink.blinkcard.entities.recognizers.blinkcard.Issuer;
import com.microblink.blinkcard.secured.IIIlIIIIlI;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIlIlIIl implements FieldValidator {
    public boolean IlIllIlIIl = false;
    public boolean IllIIIllII = false;
    public IIIlIIIIlI llIIIlllll = new IIIlIIIIlI(new Integer[0]);
    public FieldValidator.ValidationStateListener llIIlIlIIl;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (this.IllIIIllII) {
            this.IllIIIllII = false;
            return;
        }
        Issuer issuerDetermineIssuerFromCardNumberPrefix = BlinkCardUtils.determineIssuerFromCardNumberPrefix(editable.toString().replaceAll(" ", ""));
        HashMap map = IIIlIIIIlI.IlIllIlIIl;
        IIIlIIIIlI iIIlIIIIlI = map.containsKey(issuerDetermineIssuerFromCardNumberPrefix) ? (IIIlIIIIlI) map.get(issuerDetermineIssuerFromCardNumberPrefix) : (IIIlIIIIlI) map.get(Issuer.Other);
        if (this.llIIIlllll != iIIlIIIIlI) {
            this.llIIIlllll = iIIlIIIIlI;
            this.IllIIIllII = true;
            String strReformatValue = reformatValue(editable.toString());
            editable.clear();
            editable.append((CharSequence) strReformatValue);
            return;
        }
        int length = editable.length();
        if (length > 0) {
            int i = length - 1;
            char cCharAt = editable.charAt(i);
            boolean zIsDigit = Character.isDigit(cCharAt);
            if (this.llIIIlllll.llIIlIlIIl.contains(Integer.valueOf(i))) {
                if (this.IlIllIlIIl) {
                    editable.delete(i, length);
                } else if (cCharAt != ' ') {
                    editable.delete(i, length);
                    if (zIsDigit) {
                        editable.append(" ");
                        editable.append(cCharAt);
                    }
                }
            } else if (this.llIIIlllll.llIIlIlIIl.contains(Integer.valueOf(length))) {
                if (!this.IlIllIlIIl) {
                    editable.append(" ");
                }
            } else if (!zIsDigit) {
                editable.delete(i, length);
            }
        }
        FieldValidationState fieldValidationStateValidate = validate(editable.toString());
        if (fieldValidationStateValidate == FieldValidationState.VALID) {
            this.llIIlIlIIl.onValidationStateUpdate(fieldValidationStateValidate);
        }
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
        Issuer issuerDetermineIssuerFromCardNumberPrefix = BlinkCardUtils.determineIssuerFromCardNumberPrefix(str.replaceAll(" ", ""));
        HashMap map = IIIlIIIIlI.IlIllIlIIl;
        IIIlIIIIlI iIIlIIIIlI = map.containsKey(issuerDetermineIssuerFromCardNumberPrefix) ? (IIIlIIIIlI) map.get(issuerDetermineIssuerFromCardNumberPrefix) : (IIIlIIIIlI) map.get(Issuer.Other);
        if (this.llIIIlllll != iIIlIIIIlI) {
            this.llIIIlllll = iIIlIIIIlI;
        }
        IIIlIIIIlI iIIlIIIIlI2 = this.llIIIlllll;
        iIIlIIIIlI2.getClass();
        String strReplaceAll = str.replaceAll(" ", "");
        int length = strReplaceAll.length();
        StringBuilder sb = new StringBuilder();
        Iterator it = iIIlIIIIlI2.llIIlIlIIl.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue() - i2;
            if (i >= length) {
                break;
            }
            if (iIntValue > length) {
                sb.append(strReplaceAll.substring(i, length));
                break;
            }
            sb.append(strReplaceAll.substring(i, iIntValue));
            sb.append(" ");
            i2++;
            i = iIntValue;
        }
        return sb.toString().trim();
    }

    @Override // com.microblink.blinkcard.view.blinkcard.FieldValidator
    public final void registerListener(FieldValidator.ValidationStateListener validationStateListener) {
        this.llIIlIlIIl = validationStateListener;
    }

    @Override // com.microblink.blinkcard.view.blinkcard.FieldValidator
    public final FieldValidationState validate(String str) {
        return BlinkCardUtils.isValidCardNumber(str) ? FieldValidationState.VALID : FieldValidationState.INVALID_CARD_NUMBER;
    }
}
