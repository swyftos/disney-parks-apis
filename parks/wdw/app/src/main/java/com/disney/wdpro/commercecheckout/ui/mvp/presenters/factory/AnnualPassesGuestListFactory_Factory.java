package com.disney.wdpro.commercecheckout.ui.mvp.presenters.factory;

import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class AnnualPassesGuestListFactory_Factory implements e<AnnualPassesGuestListFactory> {
    private final j<ProfileEnvironment> profileEnvironmentProvider;

    private AnnualPassesGuestListFactory_Factory(j<ProfileEnvironment> jVar) {
        this.profileEnvironmentProvider = jVar;
    }

    public static AnnualPassesGuestListFactory_Factory create(j<ProfileEnvironment> jVar) {
        return new AnnualPassesGuestListFactory_Factory(jVar);
    }

    public static AnnualPassesGuestListFactory newInstance(ProfileEnvironment profileEnvironment) {
        return new AnnualPassesGuestListFactory(profileEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnnualPassesGuestListFactory m89get() {
        return newInstance((ProfileEnvironment) this.profileEnvironmentProvider.get());
    }
}
