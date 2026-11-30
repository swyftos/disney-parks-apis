package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener;

/* JADX INFO: loaded from: classes22.dex */
public final class p4 implements jm0.e<com.disney.wdpro.aligator.c.b> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.park.deeplink.s> deepLinkDispatcherProvider;
    private final m4 module;
    private final jm0.j<ProfileNavigationListener> profileNavigationListenerProvider;

    private p4(m4 m4Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.park.deeplink.s> jVar2, jm0.j<ProfileNavigationListener> jVar3) {
        this.module = m4Var;
        this.contextProvider = jVar;
        this.deepLinkDispatcherProvider = jVar2;
        this.profileNavigationListenerProvider = jVar3;
    }

    public static p4 a(m4 m4Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.park.deeplink.s> jVar2, jm0.j<ProfileNavigationListener> jVar3) {
        return new p4(m4Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.aligator.c.b c(m4 m4Var, Context context, com.disney.wdpro.park.deeplink.s sVar, ProfileNavigationListener profileNavigationListener) {
        return (com.disney.wdpro.aligator.c.b) jm0.i.e(m4Var.d(context, sVar, profileNavigationListener));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.aligator.c.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.park.deeplink.s) this.deepLinkDispatcherProvider.get(), (ProfileNavigationListener) this.profileNavigationListenerProvider.get());
    }
}
