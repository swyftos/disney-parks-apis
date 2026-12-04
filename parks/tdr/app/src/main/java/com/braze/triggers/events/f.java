package com.braze.triggers.events;

import com.braze.models.k;
import com.braze.models.outgoing.BrazeProperties;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f15443f;

    public f(String str, BrazeProperties brazeProperties, k kVar) {
        super(brazeProperties, kVar);
        this.f15443f = str;
    }

    @Override // com.braze.triggers.events.b
    public final String a() {
        return "purchase";
    }
}
