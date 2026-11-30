package com.disney.wdpro.ticketcommerce.util;

import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class TicketModsUpgradesStringFormatterHelper {
    public static final String DAYS_KEY = "[days]";
    public static final String FROM_KEY = "[from]";
    public static final String TO_KEY = "[to]";
    private CouchbaseResourceManager couchbaseResourceManager;
    private boolean isTicketUpgradable;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    @Inject
    public TicketModsUpgradesStringFormatterHelper(CouchbaseResourceManager couchbaseResourceManager, TicketModsUpgradesDataManager ticketModsUpgradesDataManager) {
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
    }

    private String getValidityDates(boolean z, int i) {
        String validityDatesString = z ? this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES_FLEX, this.isTicketUpgradable) : this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES, this.isTicketUpgradable);
        return (i == 5 && z) ? validityDatesString.replace("[from]", "%2$s").replace("[to]", "%1$s").replace("[days]", "%3$s") : validityDatesString.replace("[from]", "%1$s").replace("[to]", "%2$s").replace("[days]", "%3$s");
    }

    private String getValidityDates1Day(boolean z, int i) {
        String validityDatesString = z ? this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES_1_DAY_FLEX, this.isTicketUpgradable) : this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES_1_DAY, this.isTicketUpgradable);
        return (i == 5 && z) ? validityDatesString.replace("[from]", "%2$s").replace("[to]", "%1$s").replace("[days]", "%3$s") : validityDatesString.replace("[from]", "%1$s").replace("[to]", "%2$s").replace("[days]", "%3$s");
    }

    private String getValidityDates1DayWithBuffer(boolean z, int i) {
        String validityDatesString = z ? this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES_1_DAY_WITH_BUFFER_FLEX, this.isTicketUpgradable) : this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES_1_DAY_WITH_BUFFER, this.isTicketUpgradable);
        return (i == 5 && z) ? validityDatesString.replace("[from]", "%2$s").replace("[to]", "%1$s").replace("[days]", "%3$s") : validityDatesString.replace("[from]", "%1$s").replace("[to]", "%2$s").replace("[days]", "%3$s");
    }

    public String buildDaysRemainingStickyBarText(String str, String str2) {
        return str + " " + str2;
    }

    public String buildProductValidityDates(boolean z, String str, String str2, int i, int i2, boolean z2) {
        if (i != 1) {
            return String.format(getValidityDates(z, i2), str, str2, Integer.valueOf(i));
        }
        if (z2 || !(z || str.equals(str2))) {
            return String.format(getValidityDates1DayWithBuffer(z, i2), str, str2);
        }
        return z ? String.format(getValidityDates1Day(true, i2), str, str2) : String.format(getValidityDates1Day(false, i2), str2);
    }

    public String buildStickyBarDaysRemainingMultiDayFormatter() {
        return this.couchbaseResourceManager.getDaysRemainingString(CouchbaseResourceConstants.MULTI_DAY).replace("[days]", "%d");
    }

    public String buildTicketValidDateFormatterForCheckout(EligibleProduct eligibleProduct) {
        if (eligibleProduct.getNumberOfDays() == 1) {
            return eligibleProduct.getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER_PLUS) ? getValidityDates1DayWithBuffer(eligibleProduct.isFlex(), 5) : getValidityDates1Day(eligibleProduct.isFlex(), 5);
        }
        return getValidityDates(eligibleProduct.isFlex(), 5);
    }

    public void init() {
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
    }
}
