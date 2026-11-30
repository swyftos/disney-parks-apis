package eh0;

import com.microblink.blinkcard.results.ocr.OcrResult;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends yg0.a {
    private final OcrResult b;
    private final String c;

    public a(OcrResult ocrResult, String str, float[] fArr) {
        super(fArr);
        this.b = ocrResult;
        this.c = str;
    }

    public OcrResult b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }
}
