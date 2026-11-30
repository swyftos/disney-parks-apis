package j30;

import android.graphics.Rect;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public class n extends q {
    private static final String TAG = "n";

    @Override // j30.q
    protected float c(i30.k kVar, i30.k kVar2) {
        if (kVar.width <= 0 || kVar.height <= 0) {
            return 0.0f;
        }
        i30.k kVarE = kVar.e(kVar2);
        float fPow = (kVarE.width * 1.0f) / kVar.width;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((kVar2.width * 1.0f) / kVarE.width) * ((kVar2.height * 1.0f) / kVarE.height);
        return fPow * (((1.0f / f) / f) / f);
    }

    @Override // j30.q
    public Rect d(i30.k kVar, i30.k kVar2) {
        i30.k kVarE = kVar.e(kVar2);
        LogInstrumentation.i(TAG, "Preview: " + kVar + "; Scaled: " + kVarE + "; Want: " + kVar2);
        int i = (kVarE.width - kVar2.width) / 2;
        int i2 = (kVarE.height - kVar2.height) / 2;
        return new Rect(-i, -i2, kVarE.width - i, kVarE.height - i2);
    }
}
