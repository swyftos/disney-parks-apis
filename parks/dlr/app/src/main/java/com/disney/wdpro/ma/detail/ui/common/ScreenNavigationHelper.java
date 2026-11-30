package com.disney.wdpro.ma.detail.ui.common;

import android.app.Activity;
import com.disney.wdpro.aligator.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "", "resultCode", "", "setResultAndFinishContainingActivity", "(I)V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public interface ScreenNavigationHelper {

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void setResultAndFinishContainingActivity(@NotNull ScreenNavigationHelper screenNavigationHelper, int i) {
            ScreenNavigationHelper.super.setResultAndFinishContainingActivity(i);
        }
    }

    @Nullable
    c getNavigator();

    default void setResultAndFinishContainingActivity(int resultCode) {
        c navigator = getNavigator();
        Activity activityH = navigator != null ? navigator.h() : null;
        if (activityH != null) {
            activityH.setResult(resultCode);
            activityH.finish();
        }
    }
}
