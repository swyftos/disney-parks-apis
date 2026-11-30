package com.disney.wdpro.ma.orion.ui.booked_experiences;

import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionBookedExperienceModalActivityResultCallback_Factory implements jm0.e<OrionBookedExperienceModalActivityResultCallback> {
    private final jm0.j<OrionExperiencesNavOutputs> orionExperiencesNavOutputsProvider;

    private OrionBookedExperienceModalActivityResultCallback_Factory(jm0.j<OrionExperiencesNavOutputs> jVar) {
        this.orionExperiencesNavOutputsProvider = jVar;
    }

    public static OrionBookedExperienceModalActivityResultCallback_Factory create(jm0.j<OrionExperiencesNavOutputs> jVar) {
        return new OrionBookedExperienceModalActivityResultCallback_Factory(jVar);
    }

    public static OrionBookedExperienceModalActivityResultCallback newInstance(OrionExperiencesNavOutputs orionExperiencesNavOutputs) {
        return new OrionBookedExperienceModalActivityResultCallback(orionExperiencesNavOutputs);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBookedExperienceModalActivityResultCallback m7get() {
        return newInstance((OrionExperiencesNavOutputs) this.orionExperiencesNavOutputsProvider.get());
    }
}
