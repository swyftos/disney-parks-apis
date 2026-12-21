package com.allegion.accesssdk.interfaces;

import com.amplitude.android.migration.DatabaseConstants;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J-\u0010\b\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\fH&¢\u0006\u0002\u0010\rJ'\u0010\u000e\u001a\u00020\u0007\"\b\b\u0000\u0010\t*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u0002H\tH&¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/allegion/accesssdk/interfaces/IStorageProvidable;", "", "contains", "", "key", "", "remove", "", "retrieve", "T", "Ljava/io/Serializable;", LiveUpdateRequest.TYPE, "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;", DatabaseConstants.STORE_TABLE_NAME, "data", "(Ljava/lang/String;Ljava/io/Serializable;)V", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IStorageProvidable {
    boolean contains(@NotNull String key);

    void remove(@NotNull String key);

    @NotNull
    <T extends Serializable> T retrieve(@NotNull String key, @NotNull Class<T> type);

    <T extends Serializable> void store(@NotNull String key, @NotNull T data);
}
