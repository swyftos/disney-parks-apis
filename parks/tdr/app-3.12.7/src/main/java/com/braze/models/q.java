package com.braze.models;

import java.util.UUID;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class q implements IPutIntoJson {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f24316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24317b;

    public q(UUID sessionIdUuid) {
        C4448t.f(sessionIdUuid, "sessionIdUuid");
        this.f24316a = sessionIdUuid;
        String string = sessionIdUuid.toString();
        C4448t.e(string, "toString(...)");
        this.f24317b = string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && C4448t.a(this.f24316a, ((q) obj).f24316a);
    }

    @Override // com.braze.models.IPutIntoJson
    public final Object forJsonPut() {
        return this.f24317b;
    }

    public final int hashCode() {
        return this.f24316a.hashCode();
    }

    public final String toString() {
        return this.f24317b;
    }
}
