package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyMessageMatcherNotEquals extends LegacyMessageMatcherEquals {
    LegacyMessageMatcherNotEquals() {
    }

    @Override // com.adobe.marketing.mobile.LegacyMessageMatcherEquals, com.adobe.marketing.mobile.LegacyMessageMatcher
    protected boolean matches(Object obj) {
        return !super.matches(obj);
    }
}
