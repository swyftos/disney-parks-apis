package com.disney.id.android.bridge;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Identity;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0001\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010(\u001a\u00020\u000eH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0016\u0010\u0010\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00058\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0016\u0010$\u001a\u00020\u00058\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u0016\u0010&\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001f¨\u0006)"}, d2 = {"Lcom/disney/id/android/bridge/BridgeConfig;", C4Constants.LogDomain.DEFAULT, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", IdentityBridge.CONVERSATION_ID, C4Constants.LogDomain.DEFAULT, "sdkInstallId", "sdkSwid", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "deviceId", "deviceGrantAssertion", "biometricsAuthType", "biometricsEnabled", C4Constants.LogDomain.DEFAULT, "biometricsInitialized", "biometricsOptOut", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "getContext", "()Landroid/content/Context;", "getConversationId", "()Ljava/lang/String;", "getSdkInstallId", "getSdkSwid", "getIdentityOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "getDeviceId", "getDeviceGrantAssertion", "getBiometricsAuthType", "getBiometricsEnabled", "()Z", "getBiometricsInitialized", "getBiometricsOptOut", "platform", "getPlatform", "sdkVersion", "getSdkVersion", "openUrlAvailable", "getOpenUrlAvailable", "isOpenUrlAvailable", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nBridgeConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeConfig.kt\ncom/disney/id/android/bridge/BridgeConfig\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,73:1\n29#2:74\n*S KotlinDebug\n*F\n+ 1 BridgeConfig.kt\ncom/disney/id/android/bridge/BridgeConfig\n*L\n62#1:74\n*E\n"})
public final class BridgeConfig {
    public static final int $stable = 8;

    @SerializedName("biometricsAuthType")
    @Nullable
    private final String biometricsAuthType;

    @SerializedName("biometricsEnabled")
    private final boolean biometricsEnabled;

    @SerializedName("biometricsInitialized")
    private final boolean biometricsInitialized;

    @SerializedName("biometricsOptOut")
    private final boolean biometricsOptOut;

    @NotNull
    private final transient Context context;

    @SerializedName(IdentityBridge.CONVERSATION_ID)
    @Nullable
    private final String conversationId;

    @SerializedName("deviceGrantAssertion")
    @Nullable
    private final String deviceGrantAssertion;

    @SerializedName("deviceId")
    @Nullable
    private final String deviceId;

    @SerializedName("identityOptions")
    @Nullable
    private final IdentityOptions identityOptions;

    @SerializedName("openUrlAvailable")
    private final boolean openUrlAvailable;

    @SerializedName("platform")
    @NotNull
    private final String platform;

    @SerializedName("sdkInstallId")
    @Nullable
    private final String sdkInstallId;

    @SerializedName("sdkSwid")
    @Nullable
    private final String sdkSwid;

    @SerializedName("sdkVersion")
    @NotNull
    private final String sdkVersion;

    public BridgeConfig(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable IdentityOptions identityOptions, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.context = context;
        this.conversationId = str;
        this.sdkInstallId = str2;
        this.sdkSwid = str3;
        this.identityOptions = identityOptions;
        this.deviceId = str4;
        this.deviceGrantAssertion = str5;
        this.biometricsAuthType = str6;
        this.biometricsEnabled = z;
        this.biometricsInitialized = z2;
        this.biometricsOptOut = z3;
        this.platform = IdentityBridge.BIOMETRICS_AUTH_TYPE;
        this.sdkVersion = Identity.SDK_VERSION;
        this.openUrlAvailable = isOpenUrlAvailable();
    }

    private final boolean isOpenUrlAvailable() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://example.com"));
        PackageManager packageManager = this.context.getPackageManager();
        if (Build.VERSION.SDK_INT < 33) {
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            return !listQueryIntentActivities.isEmpty();
        }
        PackageManager.ResolveInfoFlags resolveInfoFlagsOf = PackageManager.ResolveInfoFlags.of(65536L);
        Intrinsics.checkNotNullExpressionValue(resolveInfoFlagsOf, "of(...)");
        List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intent, resolveInfoFlagsOf);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities2, "queryIntentActivities(...)");
        return !listQueryIntentActivities2.isEmpty();
    }

    @Nullable
    public final String getBiometricsAuthType() {
        return this.biometricsAuthType;
    }

    public final boolean getBiometricsEnabled() {
        return this.biometricsEnabled;
    }

    public final boolean getBiometricsInitialized() {
        return this.biometricsInitialized;
    }

    public final boolean getBiometricsOptOut() {
        return this.biometricsOptOut;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final String getConversationId() {
        return this.conversationId;
    }

    @Nullable
    public final String getDeviceGrantAssertion() {
        return this.deviceGrantAssertion;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final IdentityOptions getIdentityOptions() {
        return this.identityOptions;
    }

    public final boolean getOpenUrlAvailable() {
        return this.openUrlAvailable;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    public final String getSdkInstallId() {
        return this.sdkInstallId;
    }

    @Nullable
    public final String getSdkSwid() {
        return this.sdkSwid;
    }

    @NotNull
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public /* synthetic */ BridgeConfig(Context context, String str, String str2, String str3, IdentityOptions identityOptions, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, str3, identityOptions, str4, str5, (i & 128) != 0 ? IdentityBridge.BIOMETRICS_AUTH_TYPE : str6, (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? true : z, (i & 512) != 0 ? false : z2, (i & 1024) != 0 ? false : z3);
    }
}
