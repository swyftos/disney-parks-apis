package com.disney.id.android.network.interceptors;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/network/interceptors/SessionProviderHeaderOverride;", C4Constants.LogDomain.DEFAULT, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/Map;)V", "getHeaders", "()Ljava/util/Map;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class SessionProviderHeaderOverride {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, String> headers;

    public SessionProviderHeaderOverride(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS);
        this.headers = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SessionProviderHeaderOverride copy$default(SessionProviderHeaderOverride sessionProviderHeaderOverride, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = sessionProviderHeaderOverride.headers;
        }
        return sessionProviderHeaderOverride.copy(map);
    }

    @NotNull
    public final Map<String, String> component1() {
        return this.headers;
    }

    @NotNull
    public final SessionProviderHeaderOverride copy(@NotNull Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(headers, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS);
        return new SessionProviderHeaderOverride(headers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SessionProviderHeaderOverride) && Intrinsics.areEqual(this.headers, ((SessionProviderHeaderOverride) other).headers);
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public int hashCode() {
        return this.headers.hashCode();
    }

    @NotNull
    public String toString() {
        return "SessionProviderHeaderOverride(headers=" + this.headers + ")";
    }
}
