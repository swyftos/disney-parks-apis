package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerResponse;", "", "multiPassBanner", "Lcom/disney/wdpro/recommender/services/model/MultiPassHomeBannerResponse;", "legacyBanner", "Lcom/disney/wdpro/recommender/services/model/LegacyPassHomeBannerResponse;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/MultiPassHomeBannerResponse;Lcom/disney/wdpro/recommender/services/model/LegacyPassHomeBannerResponse;)V", "getMultiPassBanner", "()Lcom/disney/wdpro/recommender/services/model/MultiPassHomeBannerResponse;", "getLegacyBanner", "()Lcom/disney/wdpro/recommender/services/model/LegacyPassHomeBannerResponse;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetMultiPassHomeBannerResponse {

    @Nullable
    private final LegacyPassHomeBannerResponse legacyBanner;

    @Nullable
    private final MultiPassHomeBannerResponse multiPassBanner;

    /* JADX WARN: Multi-variable type inference failed */
    public GetMultiPassHomeBannerResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GetMultiPassHomeBannerResponse copy$default(GetMultiPassHomeBannerResponse getMultiPassHomeBannerResponse, MultiPassHomeBannerResponse multiPassHomeBannerResponse, LegacyPassHomeBannerResponse legacyPassHomeBannerResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            multiPassHomeBannerResponse = getMultiPassHomeBannerResponse.multiPassBanner;
        }
        if ((i & 2) != 0) {
            legacyPassHomeBannerResponse = getMultiPassHomeBannerResponse.legacyBanner;
        }
        return getMultiPassHomeBannerResponse.copy(multiPassHomeBannerResponse, legacyPassHomeBannerResponse);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MultiPassHomeBannerResponse getMultiPassBanner() {
        return this.multiPassBanner;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LegacyPassHomeBannerResponse getLegacyBanner() {
        return this.legacyBanner;
    }

    @NotNull
    public final GetMultiPassHomeBannerResponse copy(@Nullable MultiPassHomeBannerResponse multiPassBanner, @Nullable LegacyPassHomeBannerResponse legacyBanner) {
        return new GetMultiPassHomeBannerResponse(multiPassBanner, legacyBanner);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetMultiPassHomeBannerResponse)) {
            return false;
        }
        GetMultiPassHomeBannerResponse getMultiPassHomeBannerResponse = (GetMultiPassHomeBannerResponse) other;
        return Intrinsics.areEqual(this.multiPassBanner, getMultiPassHomeBannerResponse.multiPassBanner) && Intrinsics.areEqual(this.legacyBanner, getMultiPassHomeBannerResponse.legacyBanner);
    }

    @Nullable
    public final LegacyPassHomeBannerResponse getLegacyBanner() {
        return this.legacyBanner;
    }

    @Nullable
    public final MultiPassHomeBannerResponse getMultiPassBanner() {
        return this.multiPassBanner;
    }

    public int hashCode() {
        MultiPassHomeBannerResponse multiPassHomeBannerResponse = this.multiPassBanner;
        int iHashCode = (multiPassHomeBannerResponse == null ? 0 : multiPassHomeBannerResponse.hashCode()) * 31;
        LegacyPassHomeBannerResponse legacyPassHomeBannerResponse = this.legacyBanner;
        return iHashCode + (legacyPassHomeBannerResponse != null ? legacyPassHomeBannerResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GetMultiPassHomeBannerResponse(multiPassBanner=" + this.multiPassBanner + ", legacyBanner=" + this.legacyBanner + ")";
    }

    public GetMultiPassHomeBannerResponse(@Nullable MultiPassHomeBannerResponse multiPassHomeBannerResponse, @Nullable LegacyPassHomeBannerResponse legacyPassHomeBannerResponse) {
        this.multiPassBanner = multiPassHomeBannerResponse;
        this.legacyBanner = legacyPassHomeBannerResponse;
    }

    public /* synthetic */ GetMultiPassHomeBannerResponse(MultiPassHomeBannerResponse multiPassHomeBannerResponse, LegacyPassHomeBannerResponse legacyPassHomeBannerResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : multiPassHomeBannerResponse, (i & 2) != 0 ? null : legacyPassHomeBannerResponse);
    }
}
