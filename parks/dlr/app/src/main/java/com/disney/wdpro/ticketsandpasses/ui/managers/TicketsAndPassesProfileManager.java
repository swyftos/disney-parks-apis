package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.service.model.Profile;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public interface TicketsAndPassesProfileManager {

    public static class ProfileDataEvent extends t<Profile> {
    }

    ProfileDataEvent fetchProfile();
}
