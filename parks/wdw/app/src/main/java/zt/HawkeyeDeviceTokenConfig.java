package zt;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: zt.e, reason: from toString */
/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lzt/e;", "", "", "", "tokens", "", "expirationTimestampMillis", "<init>", "(Ljava/util/List;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "J", "a", "()J", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeDeviceTokenConfig {
    private final long expirationTimestampMillis;

    @NotNull
    private final List<String> tokens;

    public HawkeyeDeviceTokenConfig(@NotNull List<String> list, long j) {
        Intrinsics.checkNotNullParameter(list, "tokens");
        this.tokens = list;
        this.expirationTimestampMillis = j;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getExpirationTimestampMillis() {
        return this.expirationTimestampMillis;
    }

    @NotNull
    public final List<String> b() {
        return this.tokens;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeDeviceTokenConfig)) {
            return false;
        }
        HawkeyeDeviceTokenConfig hawkeyeDeviceTokenConfig = (HawkeyeDeviceTokenConfig) other;
        return Intrinsics.areEqual(this.tokens, hawkeyeDeviceTokenConfig.tokens) && this.expirationTimestampMillis == hawkeyeDeviceTokenConfig.expirationTimestampMillis;
    }

    public int hashCode() {
        return (this.tokens.hashCode() * 31) + Long.hashCode(this.expirationTimestampMillis);
    }

    @NotNull
    public String toString() {
        return "HawkeyeDeviceTokenConfig(tokens=" + this.tokens + ", expirationTimestampMillis=" + this.expirationTimestampMillis + ")";
    }
}
