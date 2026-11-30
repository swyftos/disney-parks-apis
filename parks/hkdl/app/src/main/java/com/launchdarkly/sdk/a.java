package com.launchdarkly.sdk;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class a {
    private List<LDValue> a = new ArrayList();
    private volatile boolean b = false;

    public a a(LDValue lDValue) {
        if (this.b) {
            this.a = new ArrayList(this.a);
            this.b = false;
        }
        List<LDValue> list = this.a;
        if (lDValue == null) {
            lDValue = LDValue.v();
        }
        list.add(lDValue);
        return this;
    }

    public LDValue b() {
        this.b = true;
        return LDValueArray.B(this.a);
    }
}
