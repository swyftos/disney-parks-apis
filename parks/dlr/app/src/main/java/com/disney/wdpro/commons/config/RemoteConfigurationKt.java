package com.disney.wdpro.commons.config;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a(\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b¢\u0006\u0002\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\t\u001a\u0019\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\f\u001a\u0019\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0012\u001a\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u0014*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0015\u001a\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0005*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0017"}, d2 = {"getAsType", "T", "", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "key", "", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Ljava/lang/String;)Ljava/lang/Object;", "getAsBoolean", "", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Ljava/lang/String;)Ljava/lang/Boolean;", "getAsInt", "", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Ljava/lang/String;)Ljava/lang/Integer;", "getAsLong", "", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Ljava/lang/String;)Ljava/lang/Long;", "getAsDouble", "", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Ljava/lang/String;)Ljava/lang/Double;", "getAsFloat", "", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Ljava/lang/String;)Ljava/lang/Float;", "getAsString", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteConfiguration.kt\ncom/disney/wdpro/commons/config/RemoteConfigurationKt\n*L\n1#1,44:1\n25#1:45\n25#1:46\n25#1:47\n25#1:48\n25#1:49\n25#1:50\n*S KotlinDebug\n*F\n+ 1 RemoteConfiguration.kt\ncom/disney/wdpro/commons/config/RemoteConfigurationKt\n*L\n28#1:45\n31#1:46\n34#1:47\n37#1:48\n40#1:49\n43#1:50\n*E\n"})
public final class RemoteConfigurationKt {
    @Nullable
    public static final Boolean getAsBoolean(@NotNull RemoteConfiguration remoteConfiguration, @NotNull String str) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return (Boolean) remoteConfiguration.getAsType(str, Boolean.class);
    }

    @Nullable
    public static final Double getAsDouble(@NotNull RemoteConfiguration remoteConfiguration, @NotNull String str) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return (Double) remoteConfiguration.getAsType(str, Double.class);
    }

    @Nullable
    public static final Float getAsFloat(@NotNull RemoteConfiguration remoteConfiguration, @NotNull String str) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return (Float) remoteConfiguration.getAsType(str, Float.class);
    }

    @Nullable
    public static final Integer getAsInt(@NotNull RemoteConfiguration remoteConfiguration, @NotNull String str) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return (Integer) remoteConfiguration.getAsType(str, Integer.class);
    }

    @Nullable
    public static final Long getAsLong(@NotNull RemoteConfiguration remoteConfiguration, @NotNull String str) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return (Long) remoteConfiguration.getAsType(str, Long.class);
    }

    @Nullable
    public static final String getAsString(@NotNull RemoteConfiguration remoteConfiguration, @NotNull String str) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return (String) remoteConfiguration.getAsType(str, String.class);
    }

    public static final /* synthetic */ <T> T getAsType(RemoteConfiguration remoteConfiguration, String str) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) remoteConfiguration.getAsType(str, Object.class);
    }
}
