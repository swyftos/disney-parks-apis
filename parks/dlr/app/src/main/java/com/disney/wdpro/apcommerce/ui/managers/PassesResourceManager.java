package com.disney.wdpro.apcommerce.ui.managers;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/apcommerce/ui/managers/PassesResourceManager;", "", "getCalendarPath", "", "key", "getAffiliation", "affiliation", "getRenewalsLanding", "getRenewalsPassDetails", "getSalesLanding", "getSalesPassDetails", "getUpgradesLanding", "getUpgradesPassDetails", "getRenewalHeaderHeroImageUrl", "getSaleHeaderHeroImageUrl", "getUpgradeHeaderHeroImageUrl", "getBrick", "getSalesAddOptions", "getSalesAssignGuests", "getUpdateAge", "getUpgradesAddOptions", "getRenewalsAddOptions", "getUpgradesPassesToUpgrade", "getAddGuests", "getCommon", "ap-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface PassesResourceManager {
    @NotNull
    String getAddGuests(@NotNull String key);

    @NotNull
    String getAffiliation(@NotNull String key);

    @NotNull
    String getAffiliation(@NotNull String affiliation, @NotNull String key);

    @NotNull
    String getBrick(@NotNull String key);

    @NotNull
    String getCalendarPath(@NotNull String key);

    @NotNull
    String getCommon(@NotNull String key);

    @NotNull
    String getRenewalHeaderHeroImageUrl(@NotNull String key);

    @NotNull
    String getRenewalsAddOptions(@NotNull String key);

    @NotNull
    String getRenewalsLanding(@NotNull String key);

    @NotNull
    String getRenewalsPassDetails(@NotNull String key);

    @NotNull
    String getSaleHeaderHeroImageUrl(@NotNull String key);

    @NotNull
    String getSalesAddOptions(@NotNull String key);

    @NotNull
    String getSalesAssignGuests(@NotNull String key);

    @NotNull
    String getSalesLanding(@NotNull String key);

    @NotNull
    String getSalesPassDetails(@NotNull String key);

    @NotNull
    String getUpdateAge(@NotNull String key);

    @NotNull
    String getUpgradeHeaderHeroImageUrl(@NotNull String key);

    @NotNull
    String getUpgradesAddOptions(@NotNull String key);

    @NotNull
    String getUpgradesLanding(@NotNull String key);

    @NotNull
    String getUpgradesPassDetails(@NotNull String key);

    @NotNull
    String getUpgradesPassesToUpgrade(@NotNull String key);
}
