package com.disney.wdpro.commons.di;

/* JADX INFO: loaded from: classes35.dex */
public final class i implements jm0.e<an.a> {

    private static final class a {
        static final i INSTANCE = new i();
    }

    public static i a() {
        return a.INSTANCE;
    }

    public static an.a c() {
        return (an.a) jm0.i.e(c.f());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public an.a get() {
        return c();
    }
}
