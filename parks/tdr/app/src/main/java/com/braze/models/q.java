package com.braze.models;

import java.util.UUID;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q implements IPutIntoJson {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f14838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14839b;

    public q(UUID uuid) {
        t.f(uuid, "sessionIdUuid");
        this.f14838a = uuid;
        String string = uuid.toString();
        t.e(string, "toString(...)");
        this.f14839b = string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && t.a(this.f14838a, ((q) obj).f14838a);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getJsonKey() {
        return this.f14839b;
    }

    public final int hashCode() {
        return this.f14838a.hashCode();
    }

    public final String toString() {
        return this.f14839b;
    }
}
