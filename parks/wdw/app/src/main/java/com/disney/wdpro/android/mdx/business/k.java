package com.disney.wdpro.android.mdx.business;

import android.text.TextUtils;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.GuestAffiliations;
import java.io.IOException;
import java.util.Iterator;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes32.dex */
public class k implements j {
    private static final String SITE = "wdw";
    private final AuthenticationManager authenticationManager;
    private final FriendApiClient friendApiClient;
    private final UserApiClient newUserApiClient;

    @Inject
    public k(AuthenticationManager authenticationManager, UserApiClient userApiClient, FriendApiClient friendApiClient) {
        this.authenticationManager = authenticationManager;
        this.newUserApiClient = userApiClient;
        this.friendApiClient = friendApiClient;
    }

    @Override // com.disney.wdpro.android.mdx.business.j
    public j.a j(String str) {
        j.a aVar = new j.a();
        try {
            Iterator it = this.newUserApiClient.getGuestAffiliations(str, "wdw").getGuestAffiliations().iterator();
            String pernr = null;
            while (it.hasNext()) {
                pernr = ((GuestAffiliations.GuestAffiliation) it.next()).getPernr();
                if (!TextUtils.isEmpty(pernr)) {
                    break;
                }
            }
            aVar.setResult(pernr);
            return aVar;
        } catch (IOException e) {
            aVar.setException(e);
            return aVar;
        }
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public j noCache() {
        return null;
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public j preload() {
        return null;
    }
}
