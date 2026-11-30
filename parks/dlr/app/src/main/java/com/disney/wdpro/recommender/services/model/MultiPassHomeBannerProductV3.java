package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/MultiPassHomeBannerProductV3;", "", "startDate", "", "endDate", "guests", "", "Lcom/disney/wdpro/recommender/services/model/GuestIdentifier;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getStartDate", "()Ljava/lang/String;", "getEndDate", "getGuests", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class MultiPassHomeBannerProductV3 {

    @NotNull
    private final String endDate;

    @NotNull
    private final List<GuestIdentifier> guests;

    @NotNull
    private final String startDate;

    public MultiPassHomeBannerProductV3(@NotNull String str, @NotNull String str2, @NotNull List<GuestIdentifier> list) {
        Intrinsics.checkNotNullParameter(str, "startDate");
        Intrinsics.checkNotNullParameter(str2, "endDate");
        Intrinsics.checkNotNullParameter(list, "guests");
        this.startDate = str;
        this.endDate = str2;
        this.guests = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiPassHomeBannerProductV3 copy$default(MultiPassHomeBannerProductV3 multiPassHomeBannerProductV3, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = multiPassHomeBannerProductV3.startDate;
        }
        if ((i & 2) != 0) {
            str2 = multiPassHomeBannerProductV3.endDate;
        }
        if ((i & 4) != 0) {
            list = multiPassHomeBannerProductV3.guests;
        }
        return multiPassHomeBannerProductV3.copy(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final List<GuestIdentifier> component3() {
        return this.guests;
    }

    @NotNull
    public final MultiPassHomeBannerProductV3 copy(@NotNull String startDate, @NotNull String endDate, @NotNull List<GuestIdentifier> guests) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new MultiPassHomeBannerProductV3(startDate, endDate, guests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPassHomeBannerProductV3)) {
            return false;
        }
        MultiPassHomeBannerProductV3 multiPassHomeBannerProductV3 = (MultiPassHomeBannerProductV3) other;
        return Intrinsics.areEqual(this.startDate, multiPassHomeBannerProductV3.startDate) && Intrinsics.areEqual(this.endDate, multiPassHomeBannerProductV3.endDate) && Intrinsics.areEqual(this.guests, multiPassHomeBannerProductV3.guests);
    }

    @NotNull
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final List<GuestIdentifier> getGuests() {
        return this.guests;
    }

    @NotNull
    public final String getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return (((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + this.guests.hashCode();
    }

    @NotNull
    public String toString() {
        return "MultiPassHomeBannerProductV3(startDate=" + this.startDate + ", endDate=" + this.endDate + ", guests=" + this.guests + ")";
    }
}
