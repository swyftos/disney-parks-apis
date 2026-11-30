package com.disney.wdpro.apcommerce.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class UpdateAgeAnalyticsManager extends AnalyticsManager {
    private AbstractMap.SimpleImmutableEntry<String, String> category;

    public UpdateAgeAnalyticsManager(k kVar, String str, String str2, AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntry) {
        super(kVar, str, str2);
        this.category = simpleImmutableEntry;
    }

    public void trackActionContinue() {
        this.analyticsHelper.e("Continue", new Map.Entry[]{this.category});
    }

    public void trackState() {
        i iVar = new i(false);
        iVar.a(this.analyticsHelper.r());
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }
}
