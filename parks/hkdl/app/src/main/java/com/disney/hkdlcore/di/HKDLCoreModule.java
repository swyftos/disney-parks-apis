package com.disney.hkdlcore.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import com.disney.hkdlcore.services.CommonResourceService;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/hkdlcore/di/HKDLCoreModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "provideConfig", "Lcom/disney/hkdlcore/di/HKDLCoreConfig;", "provideCommonResourceService", "Lcom/disney/hkdlcore/services/CommonResourceService;", "retrofit", "Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLCoreModule {
    public static final int $stable = 0;

    @Singleton
    public final CommonResourceService provideCommonResourceService(HKDLRetrofitManager retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = HKDLRetrofitManager.commonResource$default(retrofit, null, 1, null).create(CommonResourceService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CommonResourceService) objCreate;
    }

    @Singleton
    public final HKDLCoreConfig provideConfig() {
        return new HKDLCoreConfig(null, null, null, null, 15, null);
    }
}
