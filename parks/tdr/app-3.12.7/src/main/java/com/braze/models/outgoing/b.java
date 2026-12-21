package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements IPutIntoJson {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24275a;

    public b(String apiKey) {
        C4448t.f(apiKey, "apiKey");
        this.f24275a = apiKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && C4448t.a(this.f24275a, ((b) obj).f24275a);
    }

    @Override // com.braze.models.IPutIntoJson
    public final Object forJsonPut() {
        return this.f24275a;
    }

    public final int hashCode() {
        return this.f24275a.hashCode();
    }

    public final String toString() {
        return this.f24275a;
    }
}
