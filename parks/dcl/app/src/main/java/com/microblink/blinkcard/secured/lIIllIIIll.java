package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
