package com.disney.wdpro.dlr.di;

import com.disney.wdpro.friendsservices.FriendEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class e6 implements tk0.e<FriendEnvironment> {
    private final y5 module;

    private e6(y5 y5Var) {
        this.module = y5Var;
    }

    public static e6 a(y5 y5Var) {
        return new e6(y5Var);
    }

    public static FriendEnvironment c(y5 y5Var) {
        return (FriendEnvironment) tk0.i.e(y5Var.f());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FriendEnvironment get() {
        return c(this.module);
    }
}
