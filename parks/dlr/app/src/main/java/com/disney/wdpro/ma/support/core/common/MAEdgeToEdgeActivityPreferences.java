package com.disney.wdpro.ma.support.core.common;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/MAEdgeToEdgeActivityPreferences;", OppStringUtils.EMPTY_STRING, "shouldSkipTopPadding", OppStringUtils.EMPTY_STRING, "shouldSkipBottomPadding", "ma-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAEdgeToEdgeActivityPreferences {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean shouldSkipBottomPadding(@NotNull MAEdgeToEdgeActivityPreferences mAEdgeToEdgeActivityPreferences) {
            return MAEdgeToEdgeActivityPreferences.super.shouldSkipBottomPadding();
        }
    }

    default boolean shouldSkipBottomPadding() {
        return false;
    }

    boolean shouldSkipTopPadding();
}
