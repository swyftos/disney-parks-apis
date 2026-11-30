package com.disney.wdpro.dine.mvvm.specialrequests.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.LearnMoreAccessibilityDA;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.LearnMoreDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class SpecialRequestsModule_ProvideLearnMoreDAFactory implements e<c<?, ?>> {
    private final j<LearnMoreAccessibilityDA> learnMoreAccessibilityDAProvider;
    private final j<LearnMoreDA> learnMoreDAProvider;
    private final SpecialRequestsModule module;

    private SpecialRequestsModule_ProvideLearnMoreDAFactory(SpecialRequestsModule specialRequestsModule, j<LearnMoreDA> jVar, j<LearnMoreAccessibilityDA> jVar2) {
        this.module = specialRequestsModule;
        this.learnMoreDAProvider = jVar;
        this.learnMoreAccessibilityDAProvider = jVar2;
    }

    public static SpecialRequestsModule_ProvideLearnMoreDAFactory create(SpecialRequestsModule specialRequestsModule, j<LearnMoreDA> jVar, j<LearnMoreAccessibilityDA> jVar2) {
        return new SpecialRequestsModule_ProvideLearnMoreDAFactory(specialRequestsModule, jVar, jVar2);
    }

    public static c<?, ?> provideLearnMoreDA(SpecialRequestsModule specialRequestsModule, LearnMoreDA learnMoreDA, LearnMoreAccessibilityDA learnMoreAccessibilityDA) {
        return (c) i.e(specialRequestsModule.provideLearnMoreDA(learnMoreDA, learnMoreAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m541get() {
        return provideLearnMoreDA(this.module, (LearnMoreDA) this.learnMoreDAProvider.get(), (LearnMoreAccessibilityDA) this.learnMoreAccessibilityDAProvider.get());
    }
}
