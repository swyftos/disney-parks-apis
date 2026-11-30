package com.microblink.blinkcard.view.blinkcard;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
