package com.assaabloy.mobilekeys.api.util;

import android.content.Context;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u0086\b\u001a\u001d\u0010\u0004\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0001H\u0086\b¨\u0006\u0007"}, d2 = {"isServiceRunning", "", "T", "Landroid/content/Context;", "toggleComponent", "", "enable", "mobilekeys-android-sdk_release"}, k = 2, mv = {1, 1, OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY})
public final class ContextUtilKtKt {
    public static final /* synthetic */ <T> boolean isServiceRunning(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "$this$isServiceRunning");
        Intrinsics.reifiedOperationMarker(4, "T");
        return AndroidComponentUtil.isServiceRunning(context, Object.class);
    }

    public static final /* synthetic */ <T> void toggleComponent(Context context, boolean z) throws Throwable {
        Intrinsics.checkParameterIsNotNull(context, "$this$toggleComponent");
        Intrinsics.reifiedOperationMarker(4, "T");
        AndroidComponentUtil.toggleComponent(context, Object.class, z);
    }
}
