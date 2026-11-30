package com.disney.hkdlprofile.hkdlauthentication;

import com.disney.hkdlprofile.model.UserMinimumProfile;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.UserDataProvider;
import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import com.disney.wdpro.httpclient.l;
import com.google.common.base.p;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class HKDLUserMinimumProfileProvider implements UserDataProvider<UserMinimumProfile> {
    private static final String BEARER = "BEARER ";
    private static final String DUMMY_XID = "DUMMYXID-0000-0000-0000-000000000000";
    private DisneyAccountManager accountManager;
    private so.a disneyLocale;
    private l httpClient;

    @Inject
    public HKDLUserMinimumProfileProvider(l lVar, so.a aVar, DisneyAccountManager disneyAccountManager) {
        this.httpClient = (l) p.s(lVar);
        this.disneyLocale = (so.a) p.s(aVar);
        this.accountManager = (DisneyAccountManager) p.s(disneyAccountManager);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.httpclient.authentication.UserDataProvider
    public UserMinimumProfile provideUserData(UserBaseProfile userBaseProfile, String str) throws IOException {
        return null;
    }

    @Override // com.disney.wdpro.httpclient.authentication.UserDataProvider
    public String refreshJwtToken(String str, String str2, String str3) throws IOException {
        return null;
    }
}
