package com.disney.wdpro.support.bottombar;

import dl.c;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes22.dex */
public final class q implements e<c> {
    private final p module;

    private q(p pVar) {
        this.module = pVar;
    }

    public static q a(p pVar) {
        return new q(pVar);
    }

    public static c c(p pVar) {
        return (c) i.e(pVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.module);
    }
}
