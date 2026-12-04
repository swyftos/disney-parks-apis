package com.braze.models;

import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface k extends IPutIntoJson {
    default String a() {
        String string = ((com.braze.models.outgoing.event.b) this).getJsonKey().toString();
        t.e(string, "toString(...)");
        return string;
    }
}
