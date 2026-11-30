package com.disney.wdpro.park.adobe;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes22.dex */
public final class v implements jm0.e<u> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;

    private v(jm0.j<Context> jVar, jm0.j<AuthenticationManager> jVar2) {
        this.contextProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static v a(jm0.j<Context> jVar, jm0.j<AuthenticationManager> jVar2) {
        return new v(jVar, jVar2);
    }

    public static u c(Context context, AuthenticationManager authenticationManager) {
        return new u(context, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((Context) this.contextProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
