package com.braze.models;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface k extends IPutIntoJson {
    default String a() {
        String string = ((com.braze.models.outgoing.event.b) this).getJsonObject().toString();
        C4448t.e(string, "toString(...)");
        return string;
    }
}
