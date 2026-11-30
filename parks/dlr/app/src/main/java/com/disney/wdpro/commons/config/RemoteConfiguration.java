package com.disney.wdpro.commons.config;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "", "T", "", "key", "Ljava/lang/Class;", "clazz", "getAsType", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "Lzm0/i;", "getAsTypeFlow", "(Ljava/lang/String;Ljava/lang/Class;)Lzm0/i;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RemoteConfiguration {
    @Nullable
    <T> T getAsType(@NotNull String key, @NotNull Class<T> clazz);

    @NotNull
    <T> zm0.i<T> getAsTypeFlow(@NotNull String key, @NotNull Class<T> clazz);
}
