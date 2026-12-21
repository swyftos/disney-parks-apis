package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.models.response.m f23966a;

    public w(com.braze.models.response.m serverConfig) {
        C4448t.f(serverConfig, "serverConfig");
        this.f23966a = serverConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && C4448t.a(this.f23966a, ((w) obj).f23966a);
    }

    public final int hashCode() {
        return this.f23966a.hashCode();
    }

    public final String toString() {
        return "ServerConfigReceivedEvent(serverConfig=" + this.f23966a + ")";
    }
}
