package com.disney.hkdlcore.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.di.interfaces.HKDLCoreEnvironmentProvider;
import com.disney.hkdlcore.di.managers.HKDLCoreManager;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlcore/di/HKDLCoreComponent;", "Lcom/disney/hkdlcore/di/HKDLModuleInjector;", "config", "Lcom/disney/hkdlcore/di/HKDLCoreConfig;", "manager", "Lcom/disney/hkdlcore/di/managers/HKDLCoreManager;", "hkdlCoreEnvironment", "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface HKDLCoreComponent extends HKDLModuleInjector {
    HKDLCoreConfig config();

    HKDLCoreEnvironmentProvider hkdlCoreEnvironment();

    HKDLCoreManager manager();
}
