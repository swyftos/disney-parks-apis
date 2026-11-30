package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "resortConfigurationHelper", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "Lcom/disney/wdpro/commons/utils/a;", "", "isCheckOutEnabled", "()Z", "isDKEnabled", "isDTREnabled", "isOlciEnabled", "isResortDiningPlanHistoryEnabled", "isMagicBandOptOutEnabled", "isServiceYourWayEnabled", "isNextBusSchedulesCTAEnabled", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResortConfigurationChecker {

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final ResortConfigurationHelper resortConfigurationHelper;

    @Inject
    public ResortConfigurationChecker(@NotNull ResortConfigurationHelper resortConfigurationHelper, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(resortConfigurationHelper, "resortConfigurationHelper");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.resortConfigurationHelper = resortConfigurationHelper;
        this.appVersionUtils = aVar;
    }

    public boolean isCheckOutEnabled() {
        String minAppVersionForCheckoutCTA;
        ResortConfigurationModel.CheckoutToggles checkoutToggles = this.resortConfigurationHelper.getCheckoutToggles();
        if (checkoutToggles == null || (minAppVersionForCheckoutCTA = checkoutToggles.getMinAppVersionForCheckoutCTA()) == null) {
            return false;
        }
        return this.appVersionUtils.b(minAppVersionForCheckoutCTA, false);
    }

    public boolean isDKEnabled() {
        String minAppVersionForDigitalKey;
        ResortConfigurationModel.DigitalKeyToggles digitalKeyToggles = this.resortConfigurationHelper.getDigitalKeyToggles();
        if (digitalKeyToggles == null || (minAppVersionForDigitalKey = digitalKeyToggles.getMinAppVersionForDigitalKey()) == null) {
            return false;
        }
        return this.appVersionUtils.b(minAppVersionForDigitalKey, false);
    }

    public boolean isDTREnabled() {
        String minAppVersionForDTRHub;
        ResortConfigurationModel.DTRToggles dtrToggles = this.resortConfigurationHelper.getDtrToggles();
        if (dtrToggles == null || (minAppVersionForDTRHub = dtrToggles.getMinAppVersionForDTRHub()) == null) {
            return false;
        }
        return this.appVersionUtils.b(minAppVersionForDTRHub, false);
    }

    public boolean isMagicBandOptOutEnabled() {
        String minAppVersionForMBOptOut;
        ResortConfigurationModel.MagicBandsToggles magicBandToggles = this.resortConfigurationHelper.getMagicBandToggles();
        if (magicBandToggles == null || (minAppVersionForMBOptOut = magicBandToggles.getMinAppVersionForMBOptOut()) == null) {
            return false;
        }
        return this.appVersionUtils.b(minAppVersionForMBOptOut, false);
    }

    public boolean isNextBusSchedulesCTAEnabled() {
        String minAppVersionForNextBusSchedules;
        ResortConfigurationModel.ResortUIToggles resortUIToggles = this.resortConfigurationHelper.getResortUIToggles();
        if (resortUIToggles == null || (minAppVersionForNextBusSchedules = resortUIToggles.getMinAppVersionForNextBusSchedules()) == null) {
            return false;
        }
        return this.appVersionUtils.b(minAppVersionForNextBusSchedules, false);
    }

    public boolean isOlciEnabled() {
        String resortOlciGate;
        ResortConfigurationModel.OlciToggles olciToggles = this.resortConfigurationHelper.getOlciToggles();
        return (olciToggles == null || (resortOlciGate = olciToggles.getResortOlciGate()) == null || StringsKt.isBlank(resortOlciGate) || !Boolean.parseBoolean(olciToggles.getEnableResortOLCI())) ? false : true;
    }

    public boolean isResortDiningPlanHistoryEnabled() {
        String minAppVersionForResortDiningPlanHistory;
        ResortConfigurationModel.DineToggles dineToggles = this.resortConfigurationHelper.getDineToggles();
        if (dineToggles == null || (minAppVersionForResortDiningPlanHistory = dineToggles.getMinAppVersionForResortDiningPlanHistory()) == null) {
            return false;
        }
        return this.appVersionUtils.b(minAppVersionForResortDiningPlanHistory, false);
    }

    public boolean isServiceYourWayEnabled() {
        String minAppVersionForSYW;
        ResortConfigurationModel.OlciToggles olciToggles = this.resortConfigurationHelper.getOlciToggles();
        if (olciToggles == null || (minAppVersionForSYW = olciToggles.getMinAppVersionForSYW()) == null) {
            return false;
        }
        return this.appVersionUtils.b(minAppVersionForSYW, false);
    }
}
