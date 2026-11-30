package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.park.dashboard.utils.a;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes22.dex */
public final class j implements e<a> {
    private final i module;

    private j(i iVar) {
        this.module = iVar;
    }

    public static j a(i iVar) {
        return new j(iVar);
    }

    public static a c(i iVar) {
        return (a) i.e(iVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module);
    }
}
