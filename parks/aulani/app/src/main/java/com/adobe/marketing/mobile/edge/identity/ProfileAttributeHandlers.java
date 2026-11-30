package com.adobe.marketing.mobile.edge.identity;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class ProfileAttributeHandlers {
    private ProfileAttributeHandlers() {
    }

    static List<ProfileAttributeHandler> all(ProfileAttributeStore profileAttributeStore) {
        return List.of(new TimeZoneAttributeHandler(profileAttributeStore));
    }
}
