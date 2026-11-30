package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class LegacyMessageMatcherEquals extends LegacyMessageMatcher {
    LegacyMessageMatcherEquals() {
    }

    @Override // com.adobe.marketing.mobile.LegacyMessageMatcher
    protected boolean matches(Object obj) {
        for (Object obj2 : this.values) {
            boolean z = obj2 instanceof String;
            if (z && (obj instanceof String)) {
                if (obj2.toString().compareToIgnoreCase(obj.toString()) == 0) {
                    return true;
                }
            } else {
                boolean z2 = obj2 instanceof Number;
                if (z2 && (obj instanceof Number)) {
                    if (((Number) obj2).doubleValue() == ((Number) obj).doubleValue()) {
                        return true;
                    }
                } else if (z2 && (obj instanceof String)) {
                    if (tryParseDouble(obj) != null && ((Number) obj2).doubleValue() == tryParseDouble(obj).doubleValue()) {
                        return true;
                    }
                } else if (z && (obj instanceof Number) && obj2.toString().compareToIgnoreCase(obj.toString()) == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
