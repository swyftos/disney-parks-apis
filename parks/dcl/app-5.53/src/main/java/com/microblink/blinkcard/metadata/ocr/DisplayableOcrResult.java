package com.microblink.blinkcard.metadata.ocr;

import com.microblink.blinkcard.metadata.DisplayableObject;
import com.microblink.blinkcard.results.ocr.OcrResult;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class DisplayableOcrResult extends DisplayableObject {
    private final OcrResult IlIllIlIIl;
    private final String IllIIIllII;

    public DisplayableOcrResult(OcrResult ocrResult, String str, float[] fArr) {
        super(fArr);
        this.IlIllIlIIl = ocrResult;
        this.IllIIIllII = str;
    }

    public OcrResult getOcrResult() {
        return this.IlIllIlIIl;
    }

    public String getResultName() {
        return this.IllIIIllII;
    }
}
