package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.service.model.Profile;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public interface OppProfileManager {

    public static class JWTEvent extends t<String> {
    }

    public static class ProfileEvent extends t<Profile> {
    }

    @UIEvent
    JWTEvent fetchJWT(String str);

    @UIEvent
    ProfileEvent fetchProfile();
}
