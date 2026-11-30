package com.disney.wdpro.hawkeye.domain.media.mbp.db;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.media.mbp.db.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/a;", StringUtils.EMPTY, StringUtils.EMPTY, "vid", StringUtils.EMPTY, "tokens", StringUtils.EMPTY, "expirationTimestamp", "<init>", "(Ljava/lang/String;Ljava/util/List;J)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "Ljava/util/List;", "b", "()Ljava/util/List;", "J", "a", "()J", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMagicBandPlusTokens {
    private final long expirationTimestamp;

    @NotNull
    private final List<String> tokens;

    @NotNull
    private final String vid;

    public HawkeyeMagicBandPlusTokens(@NotNull String str, @NotNull List<String> list, long j) {
        Intrinsics.checkNotNullParameter(str, "vid");
        Intrinsics.checkNotNullParameter(list, "tokens");
        this.vid = str;
        this.tokens = list;
        this.expirationTimestamp = j;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getExpirationTimestamp() {
        return this.expirationTimestamp;
    }

    @NotNull
    public final List<String> b() {
        return this.tokens;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMagicBandPlusTokens)) {
            return false;
        }
        HawkeyeMagicBandPlusTokens hawkeyeMagicBandPlusTokens = (HawkeyeMagicBandPlusTokens) other;
        return Intrinsics.areEqual(this.vid, hawkeyeMagicBandPlusTokens.vid) && Intrinsics.areEqual(this.tokens, hawkeyeMagicBandPlusTokens.tokens) && this.expirationTimestamp == hawkeyeMagicBandPlusTokens.expirationTimestamp;
    }

    public int hashCode() {
        return (((this.vid.hashCode() * 31) + this.tokens.hashCode()) * 31) + Long.hashCode(this.expirationTimestamp);
    }

    @NotNull
    public String toString() {
        return "HawkeyeMagicBandPlusTokens(vid=" + this.vid + ", tokens=" + this.tokens + ", expirationTimestamp=" + this.expirationTimestamp + ")";
    }
}
