package com.disney.wdpro.itinerary_cache.security;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Instrumented
public class SecurityWrapper<T> {
    private final EncryptionHelper encryptionHelper;
    private T value;

    SecurityWrapper(EncryptionHelper encryptionHelper) {
        this.encryptionHelper = encryptionHelper;
    }

    public String encrypt() {
        return this.encryptionHelper.encrypt(GsonInstrumentation.toJson(new Gson(), this.value));
    }

    public void fromEncrypt(String str, Class<T> cls) {
        this.value = (T) GsonInstrumentation.fromJson(new Gson(), this.encryptionHelper.decrypt(str), cls);
    }

    public T getValue() {
        return this.value;
    }

    SecurityWrapper(EncryptionHelper encryptionHelper, T t) {
        this.encryptionHelper = encryptionHelper;
        this.value = t;
    }
}
