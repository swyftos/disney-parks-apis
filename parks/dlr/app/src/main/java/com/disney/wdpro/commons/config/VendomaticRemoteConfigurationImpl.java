package com.disney.wdpro.commons.config;

import com.disney.wdpro.commons.config.api.RemoteConfigProvider;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.ExtensionsKt;
import java.util.Map;
import java.util.Objects;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u000bJ9\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0018\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR,\u0010!\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030 \u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/commons/config/VendomaticRemoteConfigurationImpl;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/config/Vendomatic;", "vendomatic", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/api/RemoteConfigProvider;", "remoteConfigProvider", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "<init>", "(Lcom/disney/wdpro/commons/config/Vendomatic;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/config/api/RemoteConfigProvider;Lcom/fasterxml/jackson/databind/ObjectMapper;)V", "(Lcom/disney/wdpro/commons/config/Vendomatic;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/config/api/RemoteConfigProvider;)V", "", "T", "Lcom/disney/wdpro/commons/config/model/RemoteConfig$Values;", "values", "", "key", "Ljava/lang/Class;", "clazz", "extractValue", "(Lcom/disney/wdpro/commons/config/model/RemoteConfig$Values;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "getAsType", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "Lzm0/i;", "getAsTypeFlow", "(Ljava/lang/String;Ljava/lang/Class;)Lzm0/i;", "Lcom/disney/wdpro/commons/config/Vendomatic;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/config/api/RemoteConfigProvider;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "Lkotlin/Pair;", "", "cache", "Lkotlin/Pair;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VendomaticRemoteConfigurationImpl implements RemoteConfiguration {

    @Nullable
    private Pair<RemoteConfig.Values, ? extends Map<?, ?>> cache;

    @NotNull
    private final ObjectMapper objectMapper;

    @NotNull
    private final RemoteConfigProvider remoteConfigProvider;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final Vendomatic vendomatic;

    public VendomaticRemoteConfigurationImpl(@NotNull Vendomatic vendomatic, @NotNull RemoteConfiguration remoteConfiguration, @NotNull RemoteConfigProvider remoteConfigProvider, @NotNull ObjectMapper objectMapper) {
        Intrinsics.checkNotNullParameter(vendomatic, "vendomatic");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(remoteConfigProvider, "remoteConfigProvider");
        Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
        this.vendomatic = vendomatic;
        this.remoteConfiguration = remoteConfiguration;
        this.remoteConfigProvider = remoteConfigProvider;
        this.objectMapper = objectMapper;
    }

    private final <T> T extractValue(RemoteConfig.Values values, String key, Class<T> clazz) {
        Map map;
        try {
            Pair<RemoteConfig.Values, ? extends Map<?, ?>> pair = this.cache;
            if (Intrinsics.areEqual(pair != null ? (RemoteConfig.Values) pair.getFirst() : null, values)) {
                map = (Map) pair.getSecond();
            } else {
                Map map2 = (Map) this.objectMapper.convertValue(values, Map.class);
                this.cache = TuplesKt.to(values, map2);
                map = map2;
            }
            Intrinsics.checkNotNull(map);
            Object obj = map.get(key);
            if (obj == null) {
                return null;
            }
            T t = (T) this.objectMapper.convertValue(obj, clazz);
            Objects.toString(t);
            return t;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.disney.wdpro.commons.config.RemoteConfiguration
    @Nullable
    public <T> T getAsType(@NotNull String key, @NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.remoteConfigProvider.useCouchbaseConfig()) {
            return (T) this.remoteConfiguration.getAsType(key, clazz);
        }
        RemoteConfig.Values values = this.vendomatic.values;
        Intrinsics.checkNotNullExpressionValue(values, "values");
        return (T) extractValue(values, key, clazz);
    }

    @Override // com.disney.wdpro.commons.config.RemoteConfiguration
    @NotNull
    public <T> zm0.i<T> getAsTypeFlow(@NotNull String key, @NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.remoteConfigProvider.useCouchbaseConfig() ? this.remoteConfiguration.getAsTypeFlow(key, clazz) : zm0.k.M(getAsType(key, clazz));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VendomaticRemoteConfigurationImpl(@NotNull Vendomatic vendomatic, @NotNull RemoteConfiguration remoteConfiguration, @NotNull RemoteConfigProvider remoteConfigProvider) {
        this(vendomatic, remoteConfiguration, remoteConfigProvider, ExtensionsKt.jacksonObjectMapper());
        Intrinsics.checkNotNullParameter(vendomatic, "vendomatic");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(remoteConfigProvider, "remoteConfigProvider");
    }
}
