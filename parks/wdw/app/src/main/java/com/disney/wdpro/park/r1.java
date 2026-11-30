package com.disney.wdpro.park;

import java.util.UUID;

/* JADX INFO: loaded from: classes22.dex */
public final class r1 implements jm0.e<UUID> {
    private final n1 module;

    private r1(n1 n1Var) {
        this.module = n1Var;
    }

    public static r1 a(n1 n1Var) {
        return new r1(n1Var);
    }

    public static UUID c(n1 n1Var) {
        return (UUID) jm0.i.e(n1Var.C());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UUID get() {
        return c(this.module);
    }
}
