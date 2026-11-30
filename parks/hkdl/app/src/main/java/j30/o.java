package j30;

import android.graphics.Rect;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class o extends q {
    private static float e(float f) {
        return f < 1.0f ? 1.0f / f : f;
    }

    @Override // j30.q
    protected float c(i30.k kVar, i30.k kVar2) {
        int i = kVar.width;
        if (i <= 0 || kVar.height <= 0) {
            return 0.0f;
        }
        float fE = (1.0f / e((i * 1.0f) / kVar2.width)) / e((kVar.height * 1.0f) / kVar2.height);
        float fE2 = e(((kVar.width * 1.0f) / kVar.height) / ((kVar2.width * 1.0f) / kVar2.height));
        return fE * (((1.0f / fE2) / fE2) / fE2);
    }

    @Override // j30.q
    public Rect d(i30.k kVar, i30.k kVar2) {
        return new Rect(0, 0, kVar2.width, kVar2.height);
    }
}
