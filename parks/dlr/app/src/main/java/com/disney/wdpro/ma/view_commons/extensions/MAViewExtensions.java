package com.disney.wdpro.ma.view_commons.extensions;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.view.ViewGroup;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/extensions/MAViewExtensions;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATypedArrayExtensions;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAViewExtensions extends MATypedArrayExtensions, MAViewGroupExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void applyContainerConfig(@NotNull MAViewExtensions mAViewExtensions, @NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            Intrinsics.checkNotNullParameter(viewGroup, "$receiver");
            Intrinsics.checkNotNullParameter(mAContainerConfig, "config");
            MAViewExtensions.super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        @Deprecated
        @Nullable
        public static Typeface getTypeface(@NotNull MAViewExtensions mAViewExtensions, @NotNull TypedArray typedArray, @NotNull Context context, int i, int i2) {
            Intrinsics.checkNotNullParameter(typedArray, "$receiver");
            Intrinsics.checkNotNullParameter(context, "context");
            return MAViewExtensions.super.getTypeface(typedArray, context, i, i2);
        }

        @Deprecated
        public static void runWithSafeRecycle(@NotNull MAViewExtensions mAViewExtensions, @NotNull TypedArray typedArray, @NotNull Function1<? super TypedArray, Unit> function1) {
            Intrinsics.checkNotNullParameter(typedArray, "$receiver");
            Intrinsics.checkNotNullParameter(function1, "task");
            MAViewExtensions.super.runWithSafeRecycle(typedArray, function1);
        }
    }
}
