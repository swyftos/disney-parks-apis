package com.disney.wdpro.dine.di;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfileManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineBookingModule_ProvideSynchronousProfileManagerFactory implements e<ProfileManager> {
    private final j<ProfileManagerImpl> implProvider;
    private final DineBookingModule module;

    private DineBookingModule_ProvideSynchronousProfileManagerFactory(DineBookingModule dineBookingModule, j<ProfileManagerImpl> jVar) {
        this.module = dineBookingModule;
        this.implProvider = jVar;
    }

    public static DineBookingModule_ProvideSynchronousProfileManagerFactory create(DineBookingModule dineBookingModule, j<ProfileManagerImpl> jVar) {
        return new DineBookingModule_ProvideSynchronousProfileManagerFactory(dineBookingModule, jVar);
    }

    public static ProfileManager provideSynchronousProfileManager(DineBookingModule dineBookingModule, ProfileManagerImpl profileManagerImpl) {
        return (ProfileManager) i.e(dineBookingModule.provideSynchronousProfileManager(profileManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileManager m121get() {
        return provideSynchronousProfileManager(this.module, (ProfileManagerImpl) this.implProvider.get());
    }
}
