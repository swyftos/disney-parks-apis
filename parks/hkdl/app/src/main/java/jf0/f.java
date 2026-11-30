package jf0;

import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.android.ConnectionInformation;
import com.launchdarkly.sdk.android.DataModel$Flag;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public interface f {
    void a(LDContext lDContext, DataModel$Flag dataModel$Flag);

    void b();

    void c(ConnectionInformation.ConnectionMode connectionMode, Throwable th);

    void d(LDContext lDContext, Map<String, DataModel$Flag> map);
}
