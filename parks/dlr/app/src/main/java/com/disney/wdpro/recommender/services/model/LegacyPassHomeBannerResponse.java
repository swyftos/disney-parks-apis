package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/LegacyPassHomeBannerResponse;", "", "state", "", "productContentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getState", "()Ljava/lang/String;", "getProductContentId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class LegacyPassHomeBannerResponse {

    @Nullable
    private final String productContentId;

    @Nullable
    private final String state;

    /* JADX WARN: Illegal instructions before constructor call */
    public LegacyPassHomeBannerResponse() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ LegacyPassHomeBannerResponse copy$default(LegacyPassHomeBannerResponse legacyPassHomeBannerResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = legacyPassHomeBannerResponse.state;
        }
        if ((i & 2) != 0) {
            str2 = legacyPassHomeBannerResponse.productContentId;
        }
        return legacyPassHomeBannerResponse.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final LegacyPassHomeBannerResponse copy(@Nullable String state, @Nullable String productContentId) {
        return new LegacyPassHomeBannerResponse(state, productContentId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegacyPassHomeBannerResponse)) {
            return false;
        }
        LegacyPassHomeBannerResponse legacyPassHomeBannerResponse = (LegacyPassHomeBannerResponse) other;
        return Intrinsics.areEqual(this.state, legacyPassHomeBannerResponse.state) && Intrinsics.areEqual(this.productContentId, legacyPassHomeBannerResponse.productContentId);
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        String str = this.state;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productContentId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LegacyPassHomeBannerResponse(state=" + this.state + ", productContentId=" + this.productContentId + ")";
    }

    public LegacyPassHomeBannerResponse(@Nullable String str, @Nullable String str2) {
        this.state = str;
        this.productContentId = str2;
    }

    public /* synthetic */ LegacyPassHomeBannerResponse(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
