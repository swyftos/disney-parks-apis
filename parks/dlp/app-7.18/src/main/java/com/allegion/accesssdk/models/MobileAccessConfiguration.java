package com.allegion.accesssdk.models;

import android.app.Application;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/allegion/accesssdk/models/MobileAccessConfiguration;", "", "subscriptionKey", "Ljava/util/UUID;", "pinSet", "Ljava/util/HashMap;", "", "applicationContext", "Landroid/app/Application;", "removeLegacyData", "", "environment", "(Ljava/util/UUID;Ljava/util/HashMap;Landroid/app/Application;ZLjava/lang/String;)V", "getApplicationContext", "()Landroid/app/Application;", "getEnvironment", "()Ljava/lang/String;", "getPinSet", "()Ljava/util/HashMap;", "getRemoveLegacyData", "()Z", "getSubscriptionKey", "()Ljava/util/UUID;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MobileAccessConfiguration {

    @NotNull
    private final Application applicationContext;

    @NotNull
    private final String environment;

    @NotNull
    private final HashMap<String, String> pinSet;
    private final boolean removeLegacyData;

    @NotNull
    private final UUID subscriptionKey;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileAccessConfiguration copy$default(MobileAccessConfiguration mobileAccessConfiguration, UUID uuid, HashMap map, Application application, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            uuid = mobileAccessConfiguration.subscriptionKey;
        }
        if ((i & 2) != 0) {
            map = mobileAccessConfiguration.pinSet;
        }
        HashMap map2 = map;
        if ((i & 4) != 0) {
            application = mobileAccessConfiguration.applicationContext;
        }
        Application application2 = application;
        if ((i & 8) != 0) {
            z = mobileAccessConfiguration.removeLegacyData;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str = mobileAccessConfiguration.environment;
        }
        return mobileAccessConfiguration.copy(uuid, map2, application2, z2, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getSubscriptionKey() {
        return this.subscriptionKey;
    }

    @NotNull
    public final HashMap<String, String> component2() {
        return this.pinSet;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Application getApplicationContext() {
        return this.applicationContext;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRemoveLegacyData() {
        return this.removeLegacyData;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final MobileAccessConfiguration copy(@NotNull UUID subscriptionKey, @NotNull HashMap<String, String> pinSet, @NotNull Application applicationContext, boolean removeLegacyData, @NotNull String environment) {
        Intrinsics.checkNotNullParameter(subscriptionKey, "subscriptionKey");
        Intrinsics.checkNotNullParameter(pinSet, "pinSet");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(environment, "environment");
        return new MobileAccessConfiguration(subscriptionKey, pinSet, applicationContext, removeLegacyData, environment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileAccessConfiguration)) {
            return false;
        }
        MobileAccessConfiguration mobileAccessConfiguration = (MobileAccessConfiguration) other;
        return Intrinsics.areEqual(this.subscriptionKey, mobileAccessConfiguration.subscriptionKey) && Intrinsics.areEqual(this.pinSet, mobileAccessConfiguration.pinSet) && Intrinsics.areEqual(this.applicationContext, mobileAccessConfiguration.applicationContext) && this.removeLegacyData == mobileAccessConfiguration.removeLegacyData && Intrinsics.areEqual(this.environment, mobileAccessConfiguration.environment);
    }

    public int hashCode() {
        return (((((((this.subscriptionKey.hashCode() * 31) + this.pinSet.hashCode()) * 31) + this.applicationContext.hashCode()) * 31) + Boolean.hashCode(this.removeLegacyData)) * 31) + this.environment.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileAccessConfiguration(subscriptionKey=" + this.subscriptionKey + ", pinSet=" + this.pinSet + ", applicationContext=" + this.applicationContext + ", removeLegacyData=" + this.removeLegacyData + ", environment=" + this.environment + ")";
    }

    public MobileAccessConfiguration(@NotNull UUID uuid, @NotNull HashMap<String, String> map, @NotNull Application application, boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(uuid, "subscriptionKey");
        Intrinsics.checkNotNullParameter(map, "pinSet");
        Intrinsics.checkNotNullParameter(application, "applicationContext");
        Intrinsics.checkNotNullParameter(str, "environment");
        this.subscriptionKey = uuid;
        this.pinSet = map;
        this.applicationContext = application;
        this.removeLegacyData = z;
        this.environment = str;
    }

    @NotNull
    public final UUID getSubscriptionKey() {
        return this.subscriptionKey;
    }

    public /* synthetic */ MobileAccessConfiguration(UUID uuid, HashMap map, Application application, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, (i & 2) != 0 ? new HashMap() : map, application, (i & 8) != 0 ? true : z, (i & 16) != 0 ? "production" : str);
    }

    @NotNull
    public final HashMap<String, String> getPinSet() {
        return this.pinSet;
    }

    @NotNull
    public final Application getApplicationContext() {
        return this.applicationContext;
    }

    public final boolean getRemoveLegacyData() {
        return this.removeLegacyData;
    }

    @NotNull
    public final String getEnvironment() {
        return this.environment;
    }
}
