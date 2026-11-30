package com.disney.wdpro.android.mdx.business;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes32.dex */
public class c implements b {
    private final AvatarApiClient avatarApiClient;

    @Inject
    public c(AvatarApiClient avatarApiClient) {
        this.avatarApiClient = avatarApiClient;
    }

    @Override // com.disney.wdpro.android.mdx.business.b
    public b.a a(String str, Avatar.AvatarMedia avatarMedia) {
        b.a aVar = new b.a();
        try {
            aVar.setResult(b(str, avatarMedia));
            return aVar;
        } catch (Exception e) {
            aVar.setException(e);
            return aVar;
        }
    }

    public Avatar b(String str, Avatar.AvatarMedia avatarMedia) {
        try {
            return this.avatarApiClient.retrieveAvatarByIdAndMediaKeySync(str, avatarMedia);
        } catch (Exception unused) {
            return null;
        }
    }
}
