package com.braze.events.internal;

import org.json.JSONArray;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONArray f23951a;

    public i(JSONArray featureFlagsData) {
        C4448t.f(featureFlagsData, "featureFlagsData");
        this.f23951a = featureFlagsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && C4448t.a(this.f23951a, ((i) obj).f23951a);
    }

    public final int hashCode() {
        return this.f23951a.hashCode();
    }

    public final String toString() {
        return "FeatureFlagsReceivedEvent(featureFlagsData=" + this.f23951a + ")";
    }
}
