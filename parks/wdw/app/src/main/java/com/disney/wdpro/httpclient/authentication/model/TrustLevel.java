package com.disney.wdpro.httpclient.authentication.model;

import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u000b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u000f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "", "<init>", "(Ljava/lang/String;I)V", "Anonymous", "Low", "Medium", "High", "isAnonymous", "", "()Z", "isLow", "isLowOrHigher", "isMedium", "isMediumOrHigher", "isHigh", "isNotHigh", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum TrustLevel {
    Anonymous,
    Low,
    Medium,
    High;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<TrustLevel> getEntries() {
        return $ENTRIES;
    }

    public final boolean isAnonymous() {
        return this == Anonymous;
    }

    public final boolean isHigh() {
        return this == High;
    }

    public final boolean isLow() {
        return this == Low;
    }

    public final boolean isLowOrHigher() {
        return SetsKt.setOf(new TrustLevel[]{Low, Medium, High}).contains(this);
    }

    public final boolean isMedium() {
        return this == Medium;
    }

    public final boolean isMediumOrHigher() {
        return SetsKt.setOf(new TrustLevel[]{Medium, High}).contains(this);
    }

    public final boolean isNotHigh() {
        return this != High;
    }
}
