package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public enum lIIllIIIll {
    INSTANCE;

    public final llIlIlllll IlIllIlIIl;
    public final llIlIlllll llIIlIlIIl;

    lIIllIIIll() {
        llIlIlllll llililllll = new llIlIlllll("BaseCamera2Frame");
        llililllll.start();
        this.llIIlIlIIl = llililllll;
        llIlIlllll llililllll2 = new llIlIlllll("Camera2FullResFrame");
        llililllll2.start();
        this.IlIllIlIIl = llililllll2;
    }
}
