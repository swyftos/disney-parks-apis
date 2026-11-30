package com.disney.wdpro.paymentsui.barcodescanner;

import com.google.zxing.j;
import com.google.zxing.p;
import id0.m;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class MixedDecoder extends Decoder {
    private boolean isInverted;

    public MixedDecoder(p pVar) {
        super(pVar);
        this.isInverted = true;
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.Decoder
    protected com.google.zxing.c toBitmap(j jVar) {
        if (this.isInverted) {
            this.isInverted = false;
            return new com.google.zxing.c(new m(jVar.invert()));
        }
        this.isInverted = true;
        return new com.google.zxing.c(new m(jVar));
    }
}
