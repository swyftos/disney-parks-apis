package com.launchdarkly.sdk;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class e {
    private List<LDContext> a;

    e() {
    }

    public e a(LDContext lDContext) {
        if (lDContext != null) {
            if (this.a == null) {
                this.a = new ArrayList();
            }
            if (lDContext.v()) {
                for (LDContext lDContext2 : lDContext.multiContexts) {
                    this.a.add(lDContext2);
                }
            } else {
                this.a.add(lDContext);
            }
        }
        return this;
    }

    public LDContext b() {
        List<LDContext> list = this.a;
        if (list == null || list.size() == 0) {
            return LDContext.g("multi-kind context must contain at least one kind");
        }
        if (this.a.size() == 1) {
            return this.a.get(0);
        }
        List<LDContext> list2 = this.a;
        return LDContext.d((LDContext[]) list2.toArray(new LDContext[list2.size()]));
    }
}
