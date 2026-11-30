package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.facilityui.fragments.detail.config.e2;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/di/MobileOrderFinderConfigImpl;", "Lcom/disney/wdpro/facilityui/fragments/detail/config/e2;", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "mobileOrderLiveConfigurations", "<init>", "(Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;)V", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "", "isMobileOrderArrivalTimeWindowsEnabled", "()Z", "isMobileOrderDinePlanEnabled", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderFinderConfigImpl implements e2 {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;

    public MobileOrderFinderConfigImpl(@NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
    }

    public boolean isMobileOrderArrivalTimeWindowsEnabled() {
        return this.mobileOrderLiveConfigurations.isMobileOrderArrivalTimeWindowsEnabled();
    }

    public boolean isMobileOrderDinePlanEnabled() {
        return this.mobileOrderLiveConfigurations.isMobileOrderDinePlanEnabled();
    }
}
