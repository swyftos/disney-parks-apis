package com.disney.wdpro.park.dashboard.utils;

import com.disney.wdpro.dash.dash_secure.d0;
import com.disney.wdpro.facility.dto.DashboardDTO;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/park/dashboard/utils/c;", "Lcom/disney/wdpro/dash/dash_secure/d0;", "Lcom/disney/wdpro/facility/dto/DashboardDTO;", "<init>", "()V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements d0<DashboardDTO> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public /* bridge */ void logUpdate(@NotNull d0.b bVar, @Nullable DashboardDTO dashboardDTO) {
        super.logUpdate(bVar, dashboardDTO);
    }

    public /* bridge */ void recordReplicatorFailed() {
        super.recordReplicatorFailed();
    }

    public /* bridge */ void setChannel(@NotNull String str) {
        super.setChannel(str);
    }

    public /* bridge */ void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public /* bridge */ void setReplicatorStatus(@NotNull d0.b bVar, @NotNull String str) {
        super.setReplicatorStatus(bVar, str);
    }
}
