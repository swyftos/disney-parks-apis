package com.disney.wdpro.hawkeye.ui.di.deeplink;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class f implements jm0.e<c0> {
    private final j<oy.a> alternateNavigationProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<Context> contextProvider;
    private final j<iv.a> isEnabledUseCaseProvider;
    private final e module;

    private f(e eVar, j<Context> jVar, j<iv.a> jVar2, j<AuthenticationManager> jVar3, j<oy.a> jVar4) {
        this.module = eVar;
        this.contextProvider = jVar;
        this.isEnabledUseCaseProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.alternateNavigationProvider = jVar4;
    }

    public static f a(e eVar, j<Context> jVar, j<iv.a> jVar2, j<AuthenticationManager> jVar3, j<oy.a> jVar4) {
        return new f(eVar, jVar, jVar2, jVar3, jVar4);
    }

    public static c0 c(e eVar, Context context, iv.a aVar, AuthenticationManager authenticationManager, oy.a aVar2) {
        return (c0) i.e(eVar.i(context, aVar, authenticationManager, aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (iv.a) this.isEnabledUseCaseProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (oy.a) this.alternateNavigationProvider.get());
    }
}
