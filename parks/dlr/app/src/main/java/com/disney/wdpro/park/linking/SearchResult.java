package com.disney.wdpro.park.linking;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.linking.k0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/linking/k0;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", com.disney.wdpro.park.r.DLR_ENTITY_TYPE_KEY, "Ljava/lang/String;", "a", "Lcom/disney/wdpro/park/linking/b;", "xbandEntitlement", "Lcom/disney/wdpro/park/linking/b;", "b", "()Lcom/disney/wdpro/park/linking/b;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SearchResult {
    public static final int $stable = 0;

    @NotNull
    private final String type;

    @Nullable
    private final Entitlement xbandEntitlement;

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Entitlement getXbandEntitlement() {
        return this.xbandEntitlement;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResult)) {
            return false;
        }
        SearchResult searchResult = (SearchResult) other;
        return Intrinsics.areEqual(this.type, searchResult.type) && Intrinsics.areEqual(this.xbandEntitlement, searchResult.xbandEntitlement);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Entitlement entitlement = this.xbandEntitlement;
        return iHashCode + (entitlement == null ? 0 : entitlement.hashCode());
    }

    @NotNull
    public String toString() {
        return "SearchResult(type=" + this.type + ", xbandEntitlement=" + this.xbandEntitlement + ")";
    }
}
