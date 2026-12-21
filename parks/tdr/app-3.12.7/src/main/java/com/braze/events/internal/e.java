package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e {
    public e() {
        com.braze.requests.c requestInitiatedBy = com.braze.requests.c.DUST_INITIATED;
        C4448t.f(requestInitiatedBy, "requestInitiatedBy");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        com.braze.requests.c cVar = com.braze.requests.c.SESSION_START;
        ((e) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return com.braze.requests.c.DUST_INITIATED.hashCode();
    }

    public final String toString() {
        return "ContentCardRefreshRequestedEvent(requestInitiatedBy=" + com.braze.requests.c.DUST_INITIATED + ")";
    }
}
