package com.disney.hkdlprofile.utils;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdlprofile/utils/HKDLFeatureFlagDataHandler;", "", "<init>", "()V", "", "featureId", "", "isFeatureEnabled", "(Ljava/lang/String;)Z", "Lqo/a;", "featureFlagDataHandler", "Lqo/a;", "getFeatureFlagDataHandler", "()Lqo/a;", "setFeatureFlagDataHandler", "(Lqo/a;)V", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HKDLFeatureFlagDataHandler {

    @Inject
    public qo.a featureFlagDataHandler;

    public final qo.a getFeatureFlagDataHandler() {
        qo.a aVar = this.featureFlagDataHandler;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureFlagDataHandler");
        return null;
    }

    public final boolean isFeatureEnabled(String featureId) {
        Intrinsics.checkNotNullParameter(featureId, "featureId");
        return getFeatureFlagDataHandler().a(featureId);
    }

    public final void setFeatureFlagDataHandler(qo.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.featureFlagDataHandler = aVar;
    }
}
