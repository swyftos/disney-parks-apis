package com.disney.wdpro.facility.flex;

import jm0.e;

/* JADX INFO: loaded from: classes12.dex */
public final class x implements e<w> {

    private static final class a {
        static final x INSTANCE = new x();
    }

    public static x a() {
        return a.INSTANCE;
    }

    public static w c() {
        return new w();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w get() {
        return c();
    }
}
