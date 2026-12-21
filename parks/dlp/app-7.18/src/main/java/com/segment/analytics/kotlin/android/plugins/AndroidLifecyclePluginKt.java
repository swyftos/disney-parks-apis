package com.segment.analytics.kotlin.android.plugins;

import android.app.Activity;
import android.content.pm.PackageInfo;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/content/pm/PackageInfo;", "", "getVersionCode", "(Landroid/content/pm/PackageInfo;)Ljava/lang/Number;", "Landroid/app/Activity;", "activity", "Landroid/net/Uri;", "getReferrer", "(Landroid/app/Activity;)Landroid/net/Uri;", "android_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidLifecyclePluginKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Number getVersionCode(PackageInfo packageInfo) {
        return Long.valueOf(packageInfo.getLongVersionCode());
    }

    @Nullable
    public static final Uri getReferrer(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return activity.getReferrer();
    }
}
