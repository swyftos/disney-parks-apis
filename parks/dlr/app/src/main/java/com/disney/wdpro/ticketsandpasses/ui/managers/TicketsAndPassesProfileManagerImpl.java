package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class TicketsAndPassesProfileManagerImpl implements TicketsAndPassesProfileManager {
    private final ProfileManager profileManager;

    @Inject
    public TicketsAndPassesProfileManagerImpl(ProfileManager profileManager) {
        this.profileManager = profileManager;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.TicketsAndPassesProfileManager
    public TicketsAndPassesProfileManager.ProfileDataEvent fetchProfile() {
        TicketsAndPassesProfileManager.ProfileDataEvent profileDataEvent = new TicketsAndPassesProfileManager.ProfileDataEvent();
        try {
            Profile profile = this.profileManager.getProfile();
            if (profile == null) {
                return profileDataEvent;
            }
            profileDataEvent.setResult(profile);
            return profileDataEvent;
        } catch (Exception e) {
            e.printStackTrace();
            profileDataEvent.setException(e);
            return profileDataEvent;
        }
    }
}
