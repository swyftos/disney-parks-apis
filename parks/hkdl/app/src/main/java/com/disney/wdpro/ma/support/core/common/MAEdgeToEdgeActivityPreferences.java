package com.disney.wdpro.ma.support.core.common;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/MAEdgeToEdgeActivityPreferences;", MMEConstants.EMPTY, "shouldSkipTopPadding", MMEConstants.EMPTY, "shouldSkipBottomPadding", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public interface MAEdgeToEdgeActivityPreferences {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean shouldSkipBottomPadding(MAEdgeToEdgeActivityPreferences mAEdgeToEdgeActivityPreferences) {
            return MAEdgeToEdgeActivityPreferences.super.shouldSkipBottomPadding();
        }
    }

    default boolean shouldSkipBottomPadding() {
        return false;
    }

    boolean shouldSkipTopPadding();
}
