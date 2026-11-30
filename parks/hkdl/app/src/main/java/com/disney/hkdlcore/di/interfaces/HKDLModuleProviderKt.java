package com.disney.hkdlcore.di.interfaces;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"didInjectCoreComponentIntoApplication", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreComponentProvider;", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLModuleProviderKt {
    public static final void didInjectCoreComponentIntoApplication(HKDLCoreComponentProvider hKDLCoreComponentProvider) {
        Intrinsics.checkNotNullParameter(hKDLCoreComponentProvider, "<this>");
        hKDLCoreComponentProvider.getHKDLCoreComponent().manager();
    }
}
