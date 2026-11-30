package com.disney.wdpro.park.dashboard.module.dashsecure;

import com.disney.wdpro.dash.dash_secure.a0;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureChannelHelper;", "Lcom/disney/wdpro/dash/dash_secure/a0;", "Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardDto;", "<init>", "()V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class DashSecureChannelHelper implements a0<DashSecureCardDto> {
    public static final int $stable = 0;

    public /* bridge */ void isValidDTO(boolean z) {
        super.isValidDTO(z);
    }

    public /* bridge */ void logUpdate(a0.b bVar, DashSecureCardDto dashSecureCardDto) {
        super.logUpdate(bVar, dashSecureCardDto);
    }

    public /* bridge */ void recordReplicatorFailed() {
        super.recordReplicatorFailed();
    }

    public /* bridge */ void setChannel(String str) {
        super.setChannel(str);
    }

    public /* bridge */ void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public /* bridge */ void setReplicatorStatus(a0.b bVar, String str) {
        super.setReplicatorStatus(bVar, str);
    }
}
