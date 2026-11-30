package com.disney.wdpro.park.dashboard.module.dashsecure;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardDto;", "", "<init>", "()V", "module", "Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardModuleDto;", "getModule", "()Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardModuleDto;", "setModule", "(Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardModuleDto;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class DashSecureCardDto {
    public static final int $stable = 8;
    private DashSecureCardModuleDto module;

    public final DashSecureCardModuleDto getModule() {
        return this.module;
    }

    public final void setModule(DashSecureCardModuleDto dashSecureCardModuleDto) {
        this.module = dashSecureCardModuleDto;
    }
}
