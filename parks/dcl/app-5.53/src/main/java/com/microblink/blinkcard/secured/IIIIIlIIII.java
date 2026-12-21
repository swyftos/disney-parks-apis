package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.entities.recognizers.blinkcard.Issuer;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract /* synthetic */ class IIIIIlIIII {
    public static final /* synthetic */ int[] llIIlIlIIl;

    static {
        int[] iArr = new int[Issuer.values().length];
        llIIlIlIIl = iArr;
        try {
            iArr[Issuer.ChinaUnionPay.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            llIIlIlIIl[Issuer.Diners.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            llIIlIlIIl[Issuer.DiscoverCard.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            llIIlIlIIl[Issuer.Jcb.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            llIIlIlIIl[Issuer.Maestro.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            llIIlIlIIl[Issuer.Mastercard.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            llIIlIlIIl[Issuer.Visa.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
