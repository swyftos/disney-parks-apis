package com.disney.id.android.storage;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.telemetry.TelemetryEventKey;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J=\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u0001H\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00040\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\fJ;\u0010\r\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u0002H\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00040\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u000fJ?\u0010\u0010\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u0001H\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00040\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u001c\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\u0014\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u0015H&J\b\u0010\u0016\u001a\u00020\u0013H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/storage/LocalStorage;", C4Constants.LogDomain.DEFAULT, "put", C4Constants.LogDomain.DEFAULT, "T", "key", C4Constants.LogDomain.DEFAULT, "value", "type", "Ljava/lang/Class;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "get", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Ljava/lang/Object;", "getOptional", "contains", "remove", C4Constants.LogDomain.DEFAULT, "getAll", C4Constants.LogDomain.DEFAULT, "removeAll", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface LocalStorage {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ boolean contains$default(LocalStorage localStorage, String str, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: contains");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return localStorage.contains(str, telemetryEventKey);
    }

    static /* synthetic */ void remove$default(LocalStorage localStorage, String str, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: remove");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        localStorage.remove(str, telemetryEventKey);
    }

    boolean contains(@NotNull String key, @Nullable TelemetryEventKey telemetryEventKey);

    <T> T get(@NotNull String key, T defaultValue, @NotNull Class<T> type, @Nullable TelemetryEventKey telemetryEventKey);

    @NotNull
    Map<String, ?> getAll();

    @Nullable
    <T> T getOptional(@NotNull String key, @Nullable T defaultValue, @NotNull Class<T> type, @Nullable TelemetryEventKey telemetryEventKey);

    <T> boolean put(@NotNull String key, @Nullable T value, @NotNull Class<T> type, @Nullable TelemetryEventKey telemetryEventKey);

    void remove(@NotNull String key, @Nullable TelemetryEventKey telemetryEventKey);

    void removeAll();
}
