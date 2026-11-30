package com.disney.wdpro.commons.config;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u000e2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0014¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u0019\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0018*\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u000bJ7\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001a\"\b\b\u0000\u0010\u0018*\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001dR \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/commons/config/DebugRemoteConfiguration;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "delegate", "<init>", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "", "value", "Ljava/lang/Class;", "clazz", "", "convertStringToType", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "", "enable", "", "enableDebugConfigs", "(Z)V", "key", "setDebugConfig", "(Ljava/lang/String;Ljava/lang/String;)V", "", "configs", "setDebugConfigs", "(Ljava/util/Map;)V", "T", "getAsType", "Lzm0/i;", "getAsTypeFlow", "(Ljava/lang/String;Ljava/lang/Class;)Lzm0/i;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "", "debugConfigs", "Ljava/util/Map;", "useDebugConfigs", "Z", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DebugRemoteConfiguration implements RemoteConfiguration {

    @NotNull
    private final Map<String, String> debugConfigs;

    @NotNull
    private final RemoteConfiguration delegate;
    private boolean useDebugConfigs;

    @Inject
    public DebugRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "delegate");
        this.delegate = remoteConfiguration;
        this.debugConfigs = new LinkedHashMap();
    }

    private final Object convertStringToType(String value, Class<?> clazz) {
        if (Intrinsics.areEqual(clazz, Boolean.class)) {
            return Boolean.valueOf(StringsKt.equals(value, "true", true));
        }
        if (Intrinsics.areEqual(clazz, Integer.class)) {
            return StringsKt.toIntOrNull(value);
        }
        if (Intrinsics.areEqual(clazz, Long.class)) {
            return StringsKt.toLongOrNull(value);
        }
        if (Intrinsics.areEqual(clazz, Float.class)) {
            return StringsKt.toFloatOrNull(value);
        }
        if (Intrinsics.areEqual(clazz, Double.class)) {
            return StringsKt.toDoubleOrNull(value);
        }
        Intrinsics.areEqual(clazz, String.class);
        return value;
    }

    public final void enableDebugConfigs(boolean enable) {
        this.useDebugConfigs = enable;
    }

    @Override // com.disney.wdpro.commons.config.RemoteConfiguration
    @Nullable
    public <T> T getAsType(@NotNull String key, @NotNull Class<T> clazz) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!this.useDebugConfigs || (str = this.debugConfigs.get(key)) == null) {
            return (T) this.delegate.getAsType(key, clazz);
        }
        T t = (T) convertStringToType(str, clazz);
        if (!clazz.isInstance(t)) {
            return null;
        }
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.disney.wdpro.commons.config.DebugRemoteConfiguration.getAsType");
        return t;
    }

    @Override // com.disney.wdpro.commons.config.RemoteConfiguration
    @NotNull
    public <T> zm0.i<T> getAsTypeFlow(@NotNull String key, @NotNull Class<T> clazz) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!this.useDebugConfigs || (str = this.debugConfigs.get(key)) == null) {
            return this.delegate.getAsTypeFlow(key, clazz);
        }
        Object objConvertStringToType = convertStringToType(str, clazz);
        if (!clazz.isInstance(objConvertStringToType)) {
            return zm0.k.M(null);
        }
        Intrinsics.checkNotNull(objConvertStringToType, "null cannot be cast to non-null type T of com.disney.wdpro.commons.config.DebugRemoteConfiguration.getAsTypeFlow");
        return zm0.k.M(objConvertStringToType);
    }

    public final void setDebugConfig(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.debugConfigs.put(key, value);
    }

    public final void setDebugConfigs(@NotNull Map<String, String> configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        this.debugConfigs.clear();
        this.debugConfigs.putAll(configs);
    }
}
