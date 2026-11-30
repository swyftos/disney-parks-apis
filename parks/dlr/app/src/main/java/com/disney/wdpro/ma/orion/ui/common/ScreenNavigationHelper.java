package com.disney.wdpro.ma.orion.ui.common;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0007J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "", "finishContainingActivity", "()V", "navigateOneStepBack", "", "urlLink", "openUrlLink", "(Ljava/lang/String;)V", "setResultOkAndFinishContainingActivity", "", "resultCode", "setResultCodeAndFinishContainingActivity", "(I)V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ScreenNavigationHelper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void finishContainingActivity(@NotNull ScreenNavigationHelper screenNavigationHelper) {
            ScreenNavigationHelper.super.finishContainingActivity();
        }

        @Deprecated
        public static void navigateOneStepBack(@NotNull ScreenNavigationHelper screenNavigationHelper) {
            ScreenNavigationHelper.super.navigateOneStepBack();
        }

        @Deprecated
        public static void openUrlLink(@NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "urlLink");
            ScreenNavigationHelper.super.openUrlLink(str);
        }

        @Deprecated
        public static void setResultCodeAndFinishContainingActivity(@NotNull ScreenNavigationHelper screenNavigationHelper, int i) {
            ScreenNavigationHelper.super.setResultCodeAndFinishContainingActivity(i);
        }

        @Deprecated
        public static void setResultOkAndFinishContainingActivity(@NotNull ScreenNavigationHelper screenNavigationHelper) {
            ScreenNavigationHelper.super.setResultOkAndFinishContainingActivity();
        }
    }

    default void finishContainingActivity() {
        Activity activityH;
        c navigator = getNavigator();
        if (navigator == null || (activityH = navigator.h()) == null) {
            return;
        }
        activityH.finish();
    }

    @Nullable
    c getNavigator();

    default void navigateOneStepBack() {
        c navigator = getNavigator();
        if (navigator != null) {
            navigator.j();
        }
    }

    default void openUrlLink(@NotNull String urlLink) {
        Activity activityH;
        Intrinsics.checkNotNullParameter(urlLink, "urlLink");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(urlLink));
        c navigator = getNavigator();
        if (navigator == null || (activityH = navigator.h()) == null || intent.resolveActivity(activityH.getPackageManager()) == null) {
            return;
        }
        activityH.startActivity(intent);
    }

    default void setResultCodeAndFinishContainingActivity(int resultCode) {
        Activity activityH;
        c navigator = getNavigator();
        if (navigator != null && (activityH = navigator.h()) != null) {
            activityH.setResult(resultCode);
        }
        finishContainingActivity();
    }

    default void setResultOkAndFinishContainingActivity() {
        Activity activityH;
        c navigator = getNavigator();
        if (navigator != null && (activityH = navigator.h()) != null) {
            activityH.setResult(-1);
        }
        finishContainingActivity();
    }
}
