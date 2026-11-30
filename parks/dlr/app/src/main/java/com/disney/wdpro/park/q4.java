package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class q4 implements tk0.e<com.disney.wdpro.aligator.c.b> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.park.deeplink.s> deepLinkDispatcherProvider;
    private final n4 module;
    private final tk0.j<ProfileNavigationListener> profileNavigationListenerProvider;

    private q4(n4 n4Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.deeplink.s> jVar2, tk0.j<ProfileNavigationListener> jVar3) {
        this.module = n4Var;
        this.contextProvider = jVar;
        this.deepLinkDispatcherProvider = jVar2;
        this.profileNavigationListenerProvider = jVar3;
    }

    public static q4 a(n4 n4Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.deeplink.s> jVar2, tk0.j<ProfileNavigationListener> jVar3) {
        return new q4(n4Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.aligator.c.b c(n4 n4Var, Context context, com.disney.wdpro.park.deeplink.s sVar, ProfileNavigationListener profileNavigationListener) {
        return (com.disney.wdpro.aligator.c.b) tk0.i.e(n4Var.d(context, sVar, profileNavigationListener));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.aligator.c.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.park.deeplink.s) this.deepLinkDispatcherProvider.get(), (ProfileNavigationListener) this.profileNavigationListenerProvider.get());
    }
}
