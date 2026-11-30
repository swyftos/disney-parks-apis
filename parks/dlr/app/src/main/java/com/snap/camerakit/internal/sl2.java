package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sl2 {
    public final ArrayList a;

    public final boolean equals(Object obj) {
        return (obj instanceof sl2) && this.a.equals(((sl2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiPayload(payloads=" + this.a + ')';
    }
}
