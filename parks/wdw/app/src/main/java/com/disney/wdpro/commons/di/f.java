package com.disney.wdpro.commons.di;

import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes35.dex */
public final class f implements jm0.e<Bus> {

    private static final class a {
        static final f INSTANCE = new f();
    }

    public static f a() {
        return a.INSTANCE;
    }

    public static Bus c() {
        return (Bus) jm0.i.e(c.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bus get() {
        return c();
    }
}
