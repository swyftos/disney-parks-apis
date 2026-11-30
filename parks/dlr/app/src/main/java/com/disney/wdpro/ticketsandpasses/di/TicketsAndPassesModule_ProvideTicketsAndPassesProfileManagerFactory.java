package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.TicketsAndPassesProfileManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesModule_ProvideTicketsAndPassesProfileManagerFactory implements tk0.e<TicketsAndPassesProfileManager> {
    private final TicketsAndPassesModule module;
    private final j<ProfileManager> profileManagerProvider;

    private TicketsAndPassesModule_ProvideTicketsAndPassesProfileManagerFactory(TicketsAndPassesModule ticketsAndPassesModule, j<ProfileManager> jVar) {
        this.module = ticketsAndPassesModule;
        this.profileManagerProvider = jVar;
    }

    public static TicketsAndPassesModule_ProvideTicketsAndPassesProfileManagerFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<ProfileManager> jVar) {
        return new TicketsAndPassesModule_ProvideTicketsAndPassesProfileManagerFactory(ticketsAndPassesModule, jVar);
    }

    public static TicketsAndPassesProfileManager provideTicketsAndPassesProfileManager(TicketsAndPassesModule ticketsAndPassesModule, ProfileManager profileManager) {
        return (TicketsAndPassesProfileManager) tk0.i.e(ticketsAndPassesModule.provideTicketsAndPassesProfileManager(profileManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesProfileManager m31get() {
        return provideTicketsAndPassesProfileManager(this.module, (ProfileManager) this.profileManagerProvider.get());
    }
}
