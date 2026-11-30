package com.disney.wdpro.hawkeye.ui.di.deeplink;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class f implements tk0.e<a0> {
    private final j<ay.a> alternateNavigationProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<Context> contextProvider;
    private final j<vu.a> isEnabledUseCaseProvider;
    private final e module;

    private f(e eVar, j<Context> jVar, j<vu.a> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<ay.a> jVar4) {
        this.module = eVar;
        this.contextProvider = jVar;
        this.isEnabledUseCaseProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.alternateNavigationProvider = jVar4;
    }

    public static f a(e eVar, j<Context> jVar, j<vu.a> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<ay.a> jVar4) {
        return new f(eVar, jVar, jVar2, jVar3, jVar4);
    }

    public static a0 c(e eVar, Context context, vu.a aVar, com.disney.wdpro.httpclient.authentication.f fVar, ay.a aVar2) {
        return (a0) i.e(eVar.i(context, aVar, fVar, aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        return c(this.module, (Context) this.contextProvider.get(), (vu.a) this.isEnabledUseCaseProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ay.a) this.alternateNavigationProvider.get());
    }
}
