package com.disney.wdpro.hawkeye.domain.products.usecase;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.products.usecase.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/products/usecase/c;", StringUtils.EMPTY, StringUtils.EMPTY, "guestId", "xbandId", "vid", "Lis/a;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lis/a;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "d", "c", "Lis/a;", "a", "()Lis/a;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeUpdateProductStateUseCaseRequestData {

    @NotNull
    private final is.a action;

    @NotNull
    private final String guestId;

    @Nullable
    private final String vid;

    @NotNull
    private final String xbandId;

    public HawkeyeUpdateProductStateUseCaseRequestData(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull is.a aVar) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(str2, "xbandId");
        Intrinsics.checkNotNullParameter(aVar, "action");
        this.guestId = str;
        this.xbandId = str2;
        this.vid = str3;
        this.action = aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final is.a getAction() {
        return this.action;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getXbandId() {
        return this.xbandId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeUpdateProductStateUseCaseRequestData)) {
            return false;
        }
        HawkeyeUpdateProductStateUseCaseRequestData hawkeyeUpdateProductStateUseCaseRequestData = (HawkeyeUpdateProductStateUseCaseRequestData) other;
        return Intrinsics.areEqual(this.guestId, hawkeyeUpdateProductStateUseCaseRequestData.guestId) && Intrinsics.areEqual(this.xbandId, hawkeyeUpdateProductStateUseCaseRequestData.xbandId) && Intrinsics.areEqual(this.vid, hawkeyeUpdateProductStateUseCaseRequestData.vid) && this.action == hawkeyeUpdateProductStateUseCaseRequestData.action;
    }

    public int hashCode() {
        int iHashCode = ((this.guestId.hashCode() * 31) + this.xbandId.hashCode()) * 31;
        String str = this.vid;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeUpdateProductStateUseCaseRequestData(guestId=" + this.guestId + ", xbandId=" + this.xbandId + ", vid=" + this.vid + ", action=" + this.action + ")";
    }

    public /* synthetic */ HawkeyeUpdateProductStateUseCaseRequestData(String str, String str2, String str3, is.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, aVar);
    }
}
