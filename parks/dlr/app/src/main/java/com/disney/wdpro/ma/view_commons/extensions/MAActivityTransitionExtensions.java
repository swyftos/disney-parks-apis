package com.disney.wdpro.ma.view_commons.extensions;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0016¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/extensions/MAActivityTransitionExtensions;", "", "finishWithoutTransitions", "", "Landroid/app/Activity;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAActivityTransitionExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void finishWithoutTransitions(@NotNull MAActivityTransitionExtensions mAActivityTransitionExtensions, @NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "$receiver");
            MAActivityTransitionExtensions.super.finishWithoutTransitions(activity);
        }
    }

    default void finishWithoutTransitions(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        activity.finish();
        activity.overridePendingTransition(0, 0);
    }
}
