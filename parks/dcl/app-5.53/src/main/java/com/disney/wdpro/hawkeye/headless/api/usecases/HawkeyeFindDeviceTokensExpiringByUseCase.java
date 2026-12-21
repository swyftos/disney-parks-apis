package com.disney.wdpro.hawkeye.headless.api.usecases;

import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeFindDeviceTokensExpiringByUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeFindDeviceTokensExpiringByUseCase;", "", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;", "deviceStateDao", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeRemoveInvalidDeviceStatesUseCase;", "removeInvalidDeviceStatesUseCase", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeRemoveInvalidDeviceStatesUseCase;)V", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeRemoveInvalidDeviceStatesUseCase;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeFindDeviceTokensExpiringByUseCase {
    private final HawkeyeDeviceStateDao deviceStateDao;
    private final HawkeyeRemoveInvalidDeviceStatesUseCase removeInvalidDeviceStatesUseCase;

    public HawkeyeFindDeviceTokensExpiringByUseCase(HawkeyeDeviceStateDao deviceStateDao, HawkeyeRemoveInvalidDeviceStatesUseCase removeInvalidDeviceStatesUseCase) {
        Intrinsics.checkNotNullParameter(deviceStateDao, "deviceStateDao");
        Intrinsics.checkNotNullParameter(removeInvalidDeviceStatesUseCase, "removeInvalidDeviceStatesUseCase");
        this.deviceStateDao = deviceStateDao;
        this.removeInvalidDeviceStatesUseCase = removeInvalidDeviceStatesUseCase;
    }
}
