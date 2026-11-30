package com.disney.wdpro.paymentsui.barcodescanner;

import com.google.zxing.j;
import com.google.zxing.p;
import id0.m;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class InvertedDecoder extends Decoder {
    public InvertedDecoder(p pVar) {
        super(pVar);
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.Decoder
    protected com.google.zxing.c toBitmap(j jVar) {
        return new com.google.zxing.c(new m(jVar.invert()));
    }
}
