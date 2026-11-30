package com.microblink.blinkcard.view.blinkcard;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class b implements a.InterfaceC0058a {
    public final /* synthetic */ LabeledEditText a;

    public b(LabeledEditText labeledEditText) {
        this.a = labeledEditText;
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a.InterfaceC0058a
    public final void a(ah0.b bVar) {
        String strL = LabeledEditText.l(this.a, bVar);
        this.a.i = bVar;
        if (strL != null) {
            this.a.c.setVisibility(0);
            this.a.c.setText(strL);
        } else {
            this.a.c.setVisibility(8);
        }
        this.a.b();
        this.a.f();
    }
}
