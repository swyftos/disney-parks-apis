package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.view.blinkcard.FieldValidation;
import com.microblink.blinkcard.view.blinkcard.FieldValidationState;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract /* synthetic */ class IlIIllIIII {
    public static final /* synthetic */ int[] IlIllIlIIl;
    public static final /* synthetic */ int[] llIIlIlIIl;

    static {
        int[] iArr = new int[FieldValidationState.values().length];
        IlIllIlIIl = iArr;
        try {
            iArr[FieldValidationState.VALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            IlIllIlIIl[FieldValidationState.INVALID_CARD_NUMBER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            IlIllIlIIl[FieldValidationState.INVALID_SECURITY_CODE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            IlIllIlIIl[FieldValidationState.INVALID_IBAN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            IlIllIlIIl[FieldValidationState.INVALID_EXPIRY_DATE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            IlIllIlIIl[FieldValidationState.CARD_EXPIRED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            IlIllIlIIl[FieldValidationState.REQUIRED_FIELD_MISSING.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr2 = new int[FieldValidation.values().length];
        llIIlIlIIl = iArr2;
        try {
            iArr2[FieldValidation.CARD_NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            llIIlIlIIl[FieldValidation.EXPIRY_DATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            llIIlIlIIl[FieldValidation.CVV.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            llIIlIlIIl[FieldValidation.OWNER.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            llIIlIlIIl[FieldValidation.IBAN.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
