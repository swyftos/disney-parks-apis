package com.microblink.blinkcard.secured;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract /* synthetic */ class IIIlIllllI {
    public static final /* synthetic */ int[] llIIlIlIIl = {1, 2, 3, 4, 5, 6, 7, 8};

    public static /* synthetic */ int[] IlIllIlIIl(int i) {
        int[] iArr = new int[i];
        System.arraycopy(llIIlIlIIl, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ int llIIlIlIIl(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }
}
