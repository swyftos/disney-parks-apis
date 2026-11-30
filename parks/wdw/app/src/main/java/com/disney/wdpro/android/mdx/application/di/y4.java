package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.friendsservices.FriendEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class y4 implements jm0.e<FriendEnvironment> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final x4 module;

    private y4(x4 x4Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar, jm0.j<Context> jVar2) {
        this.module = x4Var;
        this.environmentProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static y4 a(x4 x4Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar, jm0.j<Context> jVar2) {
        return new y4(x4Var, jVar, jVar2);
    }

    public static FriendEnvironment c(x4 x4Var, com.disney.wdpro.android.mdx.application.settings.e eVar, Context context) {
        return (FriendEnvironment) jm0.i.e(x4Var.b(eVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FriendEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get(), (Context) this.contextProvider.get());
    }
}
