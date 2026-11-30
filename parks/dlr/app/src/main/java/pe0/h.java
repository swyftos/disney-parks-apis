package pe0;

import com.launchdarkly.sdk.EvaluationReason;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface h extends Closeable {
    void U1(LDContext lDContext);

    void s1(boolean z);

    void setOffline(boolean z);

    void y0(LDContext lDContext, String str, int i, int i2, LDValue lDValue, EvaluationReason evaluationReason, LDValue lDValue2, boolean z, Long l);
}
