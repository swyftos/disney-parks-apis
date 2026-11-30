package jf0;

import com.launchdarkly.sdk.EvaluationReason;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import java.io.Closeable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public interface h extends Closeable {
    void a2(LDContext lDContext);

    void q1(boolean z);

    void setOffline(boolean z);

    void x0(LDContext lDContext, String str, int i, int i2, LDValue lDValue, EvaluationReason evaluationReason, LDValue lDValue2, boolean z, Long l);
}
