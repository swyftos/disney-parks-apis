package com.disney.commerce.hkdlcommercelib.domain;

import androidx.lifecycle.q;
import androidx.lifecycle.q1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.di.managers.CommonResourceStatus;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ln0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R%\u0010\t\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ResourceStateUseCase;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "<init>", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;)V", "Lln0/i;", "Lcom/disney/hkdlcore/di/managers/CommonResourceStatus;", "kotlin.jvm.PlatformType", "isResourceUpdated", "Lln0/i;", "()Lln0/i;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ResourceStateUseCase {
    public static final int $stable = 8;
    private final i<CommonResourceStatus> isResourceUpdated;

    @Inject
    public ResourceStateUseCase(HKDLCommonResourceManager hKDLCommonResourceManager) {
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        this.isResourceUpdated = q.a(q1.e(hKDLCommonResourceManager.isResourceUpdated()));
    }

    public final i<CommonResourceStatus> isResourceUpdated() {
        return this.isResourceUpdated;
    }
}
