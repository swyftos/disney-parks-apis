package j30;

import android.graphics.Rect;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public class l extends q {
    private static final String TAG = "l";

    @Override // j30.q
    protected float c(i30.k kVar, i30.k kVar2) {
        if (kVar.width <= 0 || kVar.height <= 0) {
            return 0.0f;
        }
        i30.k kVarD = kVar.d(kVar2);
        float fPow = (kVarD.width * 1.0f) / kVar.width;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((kVarD.width * 1.0f) / kVar2.width) + ((kVarD.height * 1.0f) / kVar2.height);
        return fPow * ((1.0f / f) / f);
    }

    @Override // j30.q
    public Rect d(i30.k kVar, i30.k kVar2) {
        i30.k kVarD = kVar.d(kVar2);
        LogInstrumentation.i(TAG, "Preview: " + kVar + "; Scaled: " + kVarD + "; Want: " + kVar2);
        int i = (kVarD.width - kVar2.width) / 2;
        int i2 = (kVarD.height - kVar2.height) / 2;
        return new Rect(-i, -i2, kVarD.width - i, kVarD.height - i2);
    }
}
