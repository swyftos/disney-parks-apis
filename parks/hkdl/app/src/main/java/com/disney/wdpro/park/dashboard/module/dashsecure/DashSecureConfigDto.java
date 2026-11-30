package com.disney.wdpro.park.dashboard.module.dashsecure;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureConfigDto;", "", "<init>", "()V", "config", "", "Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureConfigEntryDto;", "getConfig", "()Ljava/util/List;", "setConfig", "(Ljava/util/List;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class DashSecureConfigDto {
    public static final int $stable = 8;
    private List<DashSecureConfigEntryDto> config;

    public final List<DashSecureConfigEntryDto> getConfig() {
        return this.config;
    }

    public final void setConfig(List<DashSecureConfigEntryDto> list) {
        this.config = list;
    }
}
