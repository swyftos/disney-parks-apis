package com.disney.wdpro.dine.mvvm.specialrequests.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.DietaryRequestsHeaderDescriptionDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SpecialRequestsModule_ProvideDietaryRequestsHeaderDescriptionDAFactory implements e<c<?, ?>> {
    private final j<DietaryRequestsHeaderDescriptionDA> dietaryRequestsHeaderDescriptionDAProvider;
    private final SpecialRequestsModule module;

    private SpecialRequestsModule_ProvideDietaryRequestsHeaderDescriptionDAFactory(SpecialRequestsModule specialRequestsModule, j<DietaryRequestsHeaderDescriptionDA> jVar) {
        this.module = specialRequestsModule;
        this.dietaryRequestsHeaderDescriptionDAProvider = jVar;
    }

    public static SpecialRequestsModule_ProvideDietaryRequestsHeaderDescriptionDAFactory create(SpecialRequestsModule specialRequestsModule, j<DietaryRequestsHeaderDescriptionDA> jVar) {
        return new SpecialRequestsModule_ProvideDietaryRequestsHeaderDescriptionDAFactory(specialRequestsModule, jVar);
    }

    public static c<?, ?> provideDietaryRequestsHeaderDescriptionDA(SpecialRequestsModule specialRequestsModule, DietaryRequestsHeaderDescriptionDA dietaryRequestsHeaderDescriptionDA) {
        return (c) i.e(specialRequestsModule.provideDietaryRequestsHeaderDescriptionDA(dietaryRequestsHeaderDescriptionDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m459get() {
        return provideDietaryRequestsHeaderDescriptionDA(this.module, (DietaryRequestsHeaderDescriptionDA) this.dietaryRequestsHeaderDescriptionDAProvider.get());
    }
}
