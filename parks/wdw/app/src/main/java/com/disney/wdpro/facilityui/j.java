package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<com.disney.wdpro.facilityui.fragments.finder.c> {
    private final d module;

    private j(d dVar) {
        this.module = dVar;
    }

    public static j a(d dVar) {
        return new j(dVar);
    }

    public static com.disney.wdpro.facilityui.fragments.finder.c c(d dVar) {
        return (com.disney.wdpro.facilityui.fragments.finder.c) jm0.i.e(dVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.finder.c get() {
        return c(this.module);
    }
}
