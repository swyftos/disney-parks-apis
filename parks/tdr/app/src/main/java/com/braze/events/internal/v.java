package com.braze.events.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14487a;

    public v(ArrayList arrayList) {
        kotlin.jvm.internal.t.f(arrayList, "logs");
        this.f14487a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && kotlin.jvm.internal.t.a(this.f14487a, ((v) obj).f14487a);
    }

    public final int hashCode() {
        return this.f14487a.hashCode();
    }

    public final String toString() {
        return "SdkDebuggerSendLogEvent(logs=" + this.f14487a + ")";
    }
}
