package uw;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class g<T> {
    private final a encryptionHelper;
    private T value;

    g(a aVar, T t) {
        this.encryptionHelper = aVar;
        this.value = t;
    }

    public String a() {
        return this.encryptionHelper.a(GsonInstrumentation.toJson(new Gson(), this.value));
    }
}
