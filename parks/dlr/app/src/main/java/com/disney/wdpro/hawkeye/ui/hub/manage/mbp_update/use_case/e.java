package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case;

import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yv.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J:\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/e;", "", "Los/d;", "otaUpdateReporter", "<init>", "(Los/d;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "updateConfiguration", "Lyv/a;", "batteryLevelInfo", "Lyv/j;", "initialProblemType", "Lkotlin/Function0;", "Los/d$a;", "reporterUpdateInformationProvider", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;Lyv/a;Lyv/j;Lkotlin/jvm/functions/Function0;)Lyv/j;", "Los/d;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final int $stable = 8;

    @NotNull
    private final os.d otaUpdateReporter;

    @Inject
    public e(@NotNull os.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "otaUpdateReporter");
        this.otaUpdateReporter = dVar;
    }

    @Nullable
    public final j a(@NotNull HawkeyeOtaUpdateScreenConfig updateConfiguration, @NotNull yv.a batteryLevelInfo, @Nullable j initialProblemType, @NotNull Function0<os.d.a> reporterUpdateInformationProvider) {
        Intrinsics.checkNotNullParameter(updateConfiguration, "updateConfiguration");
        Intrinsics.checkNotNullParameter(batteryLevelInfo, "batteryLevelInfo");
        Intrinsics.checkNotNullParameter(reporterUpdateInformationProvider, "reporterUpdateInformationProvider");
        j jVar = j.CONNECTION_ERROR;
        if (initialProblemType == jVar) {
            this.otaUpdateReporter.c(initialProblemType.name(), updateConfiguration.getGuestId(), updateConfiguration.getVid().b(), (ct.f) null, (os.d.a) reporterUpdateInformationProvider.invoke());
            return initialProblemType;
        }
        if (batteryLevelInfo == yv.a.UNKNOWN) {
            this.otaUpdateReporter.c("CONNECTION_ERROR", updateConfiguration.getGuestId(), updateConfiguration.getVid().b(), (ct.f) null, (os.d.a) reporterUpdateInformationProvider.invoke());
            return jVar;
        }
        if (batteryLevelInfo == yv.a.BATTERY_LOW) {
            this.otaUpdateReporter.c("BATTERY_LOW", updateConfiguration.getGuestId(), updateConfiguration.getVid().b(), (ct.f) null, (os.d.a) reporterUpdateInformationProvider.invoke());
            return j.BATTERY_LOW;
        }
        if (batteryLevelInfo != yv.a.ENOUGH_BATTERY || initialProblemType == null) {
            return null;
        }
        this.otaUpdateReporter.c(initialProblemType.name(), updateConfiguration.getGuestId(), updateConfiguration.getVid().b(), (ct.f) null, (os.d.a) reporterUpdateInformationProvider.invoke());
        return initialProblemType;
    }
}
