package com.disney.wdpro.ma.orion.ui.common.extensions;

import android.os.Build;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/extensions/OrionBundleExtensions;", "", "getParcelableCompat", "T", "Landroid/os/Bundle;", "key", "", "clazz", "Ljava/lang/Class;", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionBundleExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @Nullable
        public static <T> T getParcelableCompat(@NotNull OrionBundleExtensions orionBundleExtensions, @NotNull Bundle bundle, @NotNull String str, @NotNull Class<T> cls) {
            Intrinsics.checkNotNullParameter(bundle, "$receiver");
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(cls, "clazz");
            return (T) OrionBundleExtensions.super.getParcelableCompat(bundle, str, cls);
        }
    }

    @Nullable
    default <T> T getParcelableCompat(@NotNull Bundle bundle, @NotNull String str, @NotNull Class<T> cls) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        return Build.VERSION.SDK_INT >= 33 ? (T) bundle.getParcelable(str, cls) : (T) bundle.getParcelable(str);
    }
}
