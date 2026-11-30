package com.disney.wdpro.dine.mvvm.specialrequests.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.DietaryRequestsDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class SpecialRequestsModule_ProvideDietaryRequestsDAFactory implements e<c<?, ?>> {
    private final j<DietaryRequestsDA> dietaryRequestsDAProvider;
    private final SpecialRequestsModule module;

    private SpecialRequestsModule_ProvideDietaryRequestsDAFactory(SpecialRequestsModule specialRequestsModule, j<DietaryRequestsDA> jVar) {
        this.module = specialRequestsModule;
        this.dietaryRequestsDAProvider = jVar;
    }

    public static SpecialRequestsModule_ProvideDietaryRequestsDAFactory create(SpecialRequestsModule specialRequestsModule, j<DietaryRequestsDA> jVar) {
        return new SpecialRequestsModule_ProvideDietaryRequestsDAFactory(specialRequestsModule, jVar);
    }

    public static c<?, ?> provideDietaryRequestsDA(SpecialRequestsModule specialRequestsModule, DietaryRequestsDA dietaryRequestsDA) {
        return (c) i.e(specialRequestsModule.provideDietaryRequestsDA(dietaryRequestsDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m538get() {
        return provideDietaryRequestsDA(this.module, (DietaryRequestsDA) this.dietaryRequestsDAProvider.get());
    }
}
