package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class LegacyMessageMatcherNotExists extends LegacyMessageMatcherExists {
    LegacyMessageMatcherNotExists() {
    }

    @Override // com.adobe.marketing.mobile.LegacyMessageMatcherExists, com.adobe.marketing.mobile.LegacyMessageMatcher
    protected boolean matchesInMaps(Map<String, Object>... mapArr) {
        return !super.matchesInMaps(mapArr);
    }
}
