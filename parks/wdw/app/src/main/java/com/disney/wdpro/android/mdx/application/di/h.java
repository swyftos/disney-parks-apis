package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.park.model.ContactUsValidator;

/* JADX INFO: loaded from: classes32.dex */
public final class h implements jm0.e<ContactUsValidator> {
    private final d module;

    private h(d dVar) {
        this.module = dVar;
    }

    public static h a(d dVar) {
        return new h(dVar);
    }

    public static ContactUsValidator c(d dVar) {
        return (ContactUsValidator) jm0.i.e(dVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContactUsValidator get() {
        return c(this.module);
    }
}
