package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyMessageMatcherGreaterThanOrEqual extends LegacyMessageMatcher {
    LegacyMessageMatcherGreaterThanOrEqual() {
    }

    @Override // com.adobe.marketing.mobile.LegacyMessageMatcher
    protected boolean matches(Object obj) {
        Double dTryParseDouble = tryParseDouble(obj);
        if (dTryParseDouble == null) {
            return false;
        }
        for (Object obj2 : this.values) {
            if ((obj2 instanceof Number) && dTryParseDouble.doubleValue() >= ((Number) obj2).doubleValue()) {
                return true;
            }
        }
        return false;
    }
}
