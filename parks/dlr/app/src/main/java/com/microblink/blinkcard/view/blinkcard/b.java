package com.microblink.blinkcard.view.blinkcard;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class b implements a.InterfaceC0076a {
    public final /* synthetic */ LabeledEditText a;

    public b(LabeledEditText labeledEditText) {
        this.a = labeledEditText;
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a.InterfaceC0076a
    public final void a(gg0.b bVar) {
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
