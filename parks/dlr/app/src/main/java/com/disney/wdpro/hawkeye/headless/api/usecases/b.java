package com.disney.wdpro.hawkeye.headless.api.usecases;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/b;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "deviceStateDao", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/c;", "removeInvalidDeviceStatesUseCase", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/device_db/b;Lcom/disney/wdpro/hawkeye/headless/api/usecases/c;)V", "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/c;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.device_db.b deviceStateDao;

    @NotNull
    private final c removeInvalidDeviceStatesUseCase;

    public b(@NotNull com.disney.wdpro.hawkeye.headless.device_db.b bVar, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(bVar, "deviceStateDao");
        Intrinsics.checkNotNullParameter(cVar, "removeInvalidDeviceStatesUseCase");
        this.deviceStateDao = bVar;
        this.removeInvalidDeviceStatesUseCase = cVar;
    }
}
