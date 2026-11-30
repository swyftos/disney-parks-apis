package com.disney.wdpro.ticketsandpasses.hybrid;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.support.anim.f;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.utils.StringUtils;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class APHybridBlockoutDeepLinkNavigationHelper {
    public static final String AP_BLOCKOUT_HYBRID_DEEP_LINK = "annualpasses/apblockouthybrid";
    private CommerceHybridEnvironment commerceHybridEnvironment;
    private Context context;
    private CouchbaseResourceManager couchbaseResourceManager;
    private TicketsAndPassesConfiguration ticketsAndPassesConfiguration;

    @Inject
    public APHybridBlockoutDeepLinkNavigationHelper(Context context, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, CommerceHybridEnvironment commerceHybridEnvironment, CouchbaseResourceManager couchbaseResourceManager) {
        this.context = context;
        this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
        this.commerceHybridEnvironment = commerceHybridEnvironment;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    public IntentNavigationEntry getNavigationEntry() {
        Intent intentCreateIntent;
        if (this.ticketsAndPassesConfiguration.getThemePark() == DisneyThemePark.WDW) {
            intentCreateIntent = CommerceCalendarHybridActivity.createIntent(this.context, "admissionCalendar", StringUtils.formatUrlForEnvironment(this.commerceHybridEnvironment.getHybridAdmissionCalendarUrl(), this.couchbaseResourceManager.getCalendarPath("default"), "passes/"));
        } else {
            intentCreateIntent = CommerceCalendarHybridActivity.createIntent(this.context, "admissionCalendar", (String) null);
        }
        return new IntentNavigationEntry.b(intentCreateIntent).w(d.STACK).withAnimations(new f()).m();
    }
}
