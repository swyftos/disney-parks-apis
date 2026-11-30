package com.disney.wdpro.dine.mvvm.specialrequests.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AboutSpecialRequestAccessibilityDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.AboutSpecialRequestsDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class SpecialRequestsModule_ProvideAboutSpecialRequestsDAFactory implements e<c<?, ?>> {
    private final j<AboutSpecialRequestsDA> aboutSpecialRequestsDAProvider;
    private final j<AboutSpecialRequestAccessibilityDA> accessibilityDAProvider;
    private final SpecialRequestsModule module;

    private SpecialRequestsModule_ProvideAboutSpecialRequestsDAFactory(SpecialRequestsModule specialRequestsModule, j<AboutSpecialRequestsDA> jVar, j<AboutSpecialRequestAccessibilityDA> jVar2) {
        this.module = specialRequestsModule;
        this.aboutSpecialRequestsDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static SpecialRequestsModule_ProvideAboutSpecialRequestsDAFactory create(SpecialRequestsModule specialRequestsModule, j<AboutSpecialRequestsDA> jVar, j<AboutSpecialRequestAccessibilityDA> jVar2) {
        return new SpecialRequestsModule_ProvideAboutSpecialRequestsDAFactory(specialRequestsModule, jVar, jVar2);
    }

    public static c<?, ?> provideAboutSpecialRequestsDA(SpecialRequestsModule specialRequestsModule, AboutSpecialRequestsDA aboutSpecialRequestsDA, AboutSpecialRequestAccessibilityDA aboutSpecialRequestAccessibilityDA) {
        return (c) i.e(specialRequestsModule.provideAboutSpecialRequestsDA(aboutSpecialRequestsDA, aboutSpecialRequestAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m535get() {
        return provideAboutSpecialRequestsDA(this.module, (AboutSpecialRequestsDA) this.aboutSpecialRequestsDAProvider.get(), (AboutSpecialRequestAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
