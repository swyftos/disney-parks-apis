package com.disney.wdpro.paymentsui.barcodescanner;

import com.google.zxing.t;
import com.google.zxing.u;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class DecoderResultPointCallback implements u {
    private Decoder decoder;

    public DecoderResultPointCallback(Decoder decoder) {
        this.decoder = decoder;
    }

    public void foundPossibleResultPoint(t tVar) {
        Decoder decoder = this.decoder;
        if (decoder != null) {
            decoder.foundPossibleResultPoint(tVar);
        }
    }

    public Decoder getDecoder() {
        return this.decoder;
    }

    public void setDecoder(Decoder decoder) {
        this.decoder = decoder;
    }

    public DecoderResultPointCallback() {
    }
}
