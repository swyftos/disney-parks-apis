package com.disney.wdpro.commons.di;

import android.os.Handler;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<Handler> {

    private static final class a {
        static final d INSTANCE = new d();
    }

    public static d a() {
        return a.INSTANCE;
    }

    public static Handler c() {
        return (Handler) tk0.i.e(c.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Handler get() {
        return c();
    }
}
