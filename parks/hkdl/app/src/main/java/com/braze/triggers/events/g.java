package com.braze.triggers.events;

import com.braze.models.k;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g extends i {
    public final String e;

    public g(String str, k kVar) {
        this.c = kVar;
        this.e = i.a(str);
    }

    @Override // com.braze.triggers.events.b
    public final String a() {
        return "push_click";
    }
}
