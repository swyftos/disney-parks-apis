package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements IPutIntoJson {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14797a;

    public b(String str) {
        t.f(str, "apiKey");
        this.f14797a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && t.a(this.f14797a, ((b) obj).f14797a);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getJsonKey() {
        return this.f14797a;
    }

    public final int hashCode() {
        return this.f14797a.hashCode();
    }

    public final String toString() {
        return this.f14797a;
    }
}
