package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyMessageMatcherNotContains extends LegacyMessageMatcherContains {
    LegacyMessageMatcherNotContains() {
    }

    @Override // com.adobe.marketing.mobile.LegacyMessageMatcherContains, com.adobe.marketing.mobile.LegacyMessageMatcher
    protected boolean matches(Object obj) {
        return !super.matches(obj);
    }
}
