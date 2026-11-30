package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ew2 {
    public final String a;
    public final c8 b;
    public final n5 c;
    public final Consumer d;

    public ew2(String str, c8 c8Var, n5 n5Var, Consumer consumer) {
        vc0.j(str, "subscriptionId");
        vc0.j(consumer, "responseHandler");
        this.a = str;
        this.b = c8Var;
        this.c = n5Var;
        this.d = consumer;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ew2)) {
            return false;
        }
        ew2 ew2Var = (ew2) obj;
        return vc0.f(this.a, ew2Var.a) && this.b.equals(ew2Var.b) && this.c.equals(ew2Var.c) && vc0.f(this.d, ew2Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "WebSocketSession(subscriptionId=" + this.a + ", request=" + this.b + ", webSocket=" + this.c + ", responseHandler=" + this.d + ')';
    }
}
