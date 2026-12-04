package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e {
    public e() {
        kotlin.jvm.internal.t.f(com.braze.requests.c.DUST_INITIATED, "requestInitiatedBy");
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
