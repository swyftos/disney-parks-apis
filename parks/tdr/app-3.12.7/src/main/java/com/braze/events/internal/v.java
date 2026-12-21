package com.braze.events.internal;

import java.util.ArrayList;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f23965a;

    public v(ArrayList logs) {
        C4448t.f(logs, "logs");
        this.f23965a = logs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && C4448t.a(this.f23965a, ((v) obj).f23965a);
    }

    public final int hashCode() {
        return this.f23965a.hashCode();
    }

    public final String toString() {
        return "SdkDebuggerSendLogEvent(logs=" + this.f23965a + ")";
    }
}
