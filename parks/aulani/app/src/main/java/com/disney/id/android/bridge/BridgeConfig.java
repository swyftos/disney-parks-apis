package com.disney.id.android.bridge;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BridgeConfig.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u001e\u001a\u00020\u001bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/id/android/bridge/BridgeConfig;", "", "context", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID, "", "sdk_install_id", "sdk_swid", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "device_id", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getConversation_id", "()Ljava/lang/String;", "getSdk_install_id", "getSdk_swid", "getIdentityOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "getDevice_id", "platform", "getPlatform", OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION, "getSdk_version", "openUrlAvailable", "", "getOpenUrlAvailable", "()Z", "isOpenUrlAvailable", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class BridgeConfig {
    public static final int $stable = 8;
    private final transient Context context;
    private final String conversation_id;
    private final String device_id;
    private final IdentityOptions identityOptions;
    private final boolean openUrlAvailable;
    private final String platform;
    private final String sdk_install_id;
    private final String sdk_swid;
    private final String sdk_version;

    public BridgeConfig(Context context, String str, String str2, String str3, IdentityOptions identityOptions, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.conversation_id = str;
        this.sdk_install_id = str2;
        this.sdk_swid = str3;
        this.identityOptions = identityOptions;
        this.device_id = str4;
        this.platform = "android";
        this.sdk_version = "5.0.1";
        this.openUrlAvailable = isOpenUrlAvailable();
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getConversation_id() {
        return this.conversation_id;
    }

    public final String getSdk_install_id() {
        return this.sdk_install_id;
    }

    public final String getSdk_swid() {
        return this.sdk_swid;
    }

    public final IdentityOptions getIdentityOptions() {
        return this.identityOptions;
    }

    public final String getDevice_id() {
        return this.device_id;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getSdk_version() {
        return this.sdk_version;
    }

    public final boolean getOpenUrlAvailable() {
        return this.openUrlAvailable;
    }

    private final boolean isOpenUrlAvailable() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://example.com"));
        PackageManager packageManager = this.context.getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            PackageManager.ResolveInfoFlags resolveInfoFlagsOf = PackageManager.ResolveInfoFlags.of(65536L);
            Intrinsics.checkNotNullExpressionValue(resolveInfoFlagsOf, "of(...)");
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, resolveInfoFlagsOf);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            return !listQueryIntentActivities.isEmpty();
        }
        List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intent, ArrayPool.STANDARD_BUFFER_SIZE_BYTES);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities2, "queryIntentActivities(...)");
        return !listQueryIntentActivities2.isEmpty();
    }
}
