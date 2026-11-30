package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class LegacyMessageMatcherExists extends LegacyMessageMatcher {
    LegacyMessageMatcherExists() {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0025 A[RETURN] */
    @Override // com.adobe.marketing.mobile.LegacyMessageMatcher
    protected boolean matchesInMaps(Map<String, Object>... mapArr) {
        Object obj;
        if (mapArr != null && mapArr.length > 0) {
            for (Map<String, Object> map : mapArr) {
                if (map != null && map.containsKey(this.key)) {
                    obj = map.get(this.key);
                    if (obj != null) {
                        return true;
                    }
                }
            }
            obj = null;
            if (obj != null) {
                return true;
            }
        }
        return false;
    }
}
