package com.microblink.blinkcard.view.blinkcard;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIlIIIllIl implements FieldValidator.ValidationStateListener {
    public final /* synthetic */ LabeledEditText llIIlIlIIl;

    public IIlIIIllIl(LabeledEditText labeledEditText) {
        this.llIIlIlIIl = labeledEditText;
    }

    @Override // com.microblink.blinkcard.view.blinkcard.FieldValidator.ValidationStateListener
    public final void onValidationStateUpdate(FieldValidationState fieldValidationState) {
        String strLlIIlIlIIl = LabeledEditText.llIIlIlIIl(this.llIIlIlIIl, fieldValidationState);
        this.llIIlIlIIl.lIIIIIllll = fieldValidationState;
        if (strLlIIlIlIIl != null) {
            this.llIIlIlIIl.IllIIIllII.setVisibility(0);
            this.llIIlIlIIl.IllIIIllII.setText(strLlIIlIlIIl);
        } else {
            this.llIIlIlIIl.IllIIIllII.setVisibility(8);
        }
        this.llIIlIlIIl.IlIllIlIIl();
        this.llIIlIlIIl.IllIIIllII();
    }
}
