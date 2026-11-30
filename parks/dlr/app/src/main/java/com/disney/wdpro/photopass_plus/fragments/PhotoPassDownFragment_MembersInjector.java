package com.disney.wdpro.photopass_plus.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.commons.utils.l;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PhotoPassDownFragment_MembersInjector implements sk0.b<PhotoPassDownFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.commons.repository.b> glueTextProvider;
    private final j<l> glueTextUtilProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private PhotoPassDownFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<l> jVar9, j<com.disney.wdpro.commons.repository.b> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.glueTextUtilProvider = jVar9;
        this.glueTextProvider = jVar10;
    }

    public static sk0.b<PhotoPassDownFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<l> jVar9, j<com.disney.wdpro.commons.repository.b> jVar10) {
        return new PhotoPassDownFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectGlueTextProvider(PhotoPassDownFragment photoPassDownFragment, com.disney.wdpro.commons.repository.b bVar) {
        photoPassDownFragment.glueTextProvider = bVar;
    }

    public static void injectGlueTextUtil(PhotoPassDownFragment photoPassDownFragment, l lVar) {
        photoPassDownFragment.glueTextUtil = lVar;
    }

    public void injectMembers(PhotoPassDownFragment photoPassDownFragment) {
        g.d(photoPassDownFragment, (StickyEventBus) this.busProvider.get());
        g.a(photoPassDownFragment, (k) this.analyticsHelperProvider.get());
        g.c(photoPassDownFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(photoPassDownFragment, (o) this.crashHelperProvider.get());
        g.f(photoPassDownFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(photoPassDownFragment, (Optional) this.screenReporterProvider.get());
        g.h(photoPassDownFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(photoPassDownFragment, (f) this.androidInjectorProvider.get());
        injectGlueTextUtil(photoPassDownFragment, (l) this.glueTextUtilProvider.get());
        injectGlueTextProvider(photoPassDownFragment, (com.disney.wdpro.commons.repository.b) this.glueTextProvider.get());
    }
}
