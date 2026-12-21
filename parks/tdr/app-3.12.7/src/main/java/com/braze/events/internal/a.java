package com.braze.events.internal;

import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f23922a;

    public a(JSONObject bannersData) {
        C4448t.f(bannersData, "bannersData");
        this.f23922a = bannersData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && C4448t.a(this.f23922a, ((a) obj).f23922a);
    }

    public final int hashCode() {
        return this.f23922a.hashCode();
    }

    public final String toString() {
        return "BannersReceivedEvent(bannersData=" + this.f23922a + ")";
    }
}
