package com.launchdarkly.sdk;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class j {
    private volatile Map<String, LDValue> a = new HashMap();
    private volatile boolean b = false;

    public LDValue a() {
        this.b = true;
        return LDValueObject.B(this.a);
    }

    public j b(String str, int i) {
        return d(str, LDValue.r(i));
    }

    public j c(String str, long j) {
        return d(str, LDValue.s(j));
    }

    public j d(String str, LDValue lDValue) {
        if (this.b) {
            this.a = new HashMap(this.a);
            this.b = false;
        }
        Map<String, LDValue> map = this.a;
        if (lDValue == null) {
            lDValue = LDValue.v();
        }
        map.put(str, lDValue);
        return this;
    }

    public j e(String str, String str2) {
        return d(str, LDValue.t(str2));
    }

    public j f(String str, boolean z) {
        return d(str, LDValue.u(z));
    }
}
