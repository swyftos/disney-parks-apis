package com.disney.wdpro.paymentsui.barcodescanner;

import com.google.zxing.j;
import com.google.zxing.p;
import qe0.m;

/* JADX INFO: loaded from: classes22.dex */
public class InvertedDecoder extends Decoder {
    public InvertedDecoder(p pVar) {
        super(pVar);
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.Decoder
    protected com.google.zxing.c toBitmap(j jVar) {
        return new com.google.zxing.c(new m(jVar.invert()));
    }
}
