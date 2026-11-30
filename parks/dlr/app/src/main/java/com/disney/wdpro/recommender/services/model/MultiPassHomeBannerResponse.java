package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/MultiPassHomeBannerResponse;", "", "bookingState", "", "productContentId", "dateType", "dates", "", "routeTo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getBookingState", "()Ljava/lang/String;", "getProductContentId", "getDateType", "getDates", "()Ljava/util/List;", "getRouteTo", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class MultiPassHomeBannerResponse {

    @Nullable
    private final String bookingState;

    @Nullable
    private final String dateType;

    @Nullable
    private final List<String> dates;

    @Nullable
    private final String productContentId;

    @Nullable
    private final String routeTo;

    public MultiPassHomeBannerResponse() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiPassHomeBannerResponse copy$default(MultiPassHomeBannerResponse multiPassHomeBannerResponse, String str, String str2, String str3, List list, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = multiPassHomeBannerResponse.bookingState;
        }
        if ((i & 2) != 0) {
            str2 = multiPassHomeBannerResponse.productContentId;
        }
        if ((i & 4) != 0) {
            str3 = multiPassHomeBannerResponse.dateType;
        }
        if ((i & 8) != 0) {
            list = multiPassHomeBannerResponse.dates;
        }
        if ((i & 16) != 0) {
            str4 = multiPassHomeBannerResponse.routeTo;
        }
        String str5 = str4;
        String str6 = str3;
        return multiPassHomeBannerResponse.copy(str, str2, str6, list, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingState() {
        return this.bookingState;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDateType() {
        return this.dateType;
    }

    @Nullable
    public final List<String> component4() {
        return this.dates;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRouteTo() {
        return this.routeTo;
    }

    @NotNull
    public final MultiPassHomeBannerResponse copy(@Nullable String bookingState, @Nullable String productContentId, @Nullable String dateType, @Nullable List<String> dates, @Nullable String routeTo) {
        return new MultiPassHomeBannerResponse(bookingState, productContentId, dateType, dates, routeTo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPassHomeBannerResponse)) {
            return false;
        }
        MultiPassHomeBannerResponse multiPassHomeBannerResponse = (MultiPassHomeBannerResponse) other;
        return Intrinsics.areEqual(this.bookingState, multiPassHomeBannerResponse.bookingState) && Intrinsics.areEqual(this.productContentId, multiPassHomeBannerResponse.productContentId) && Intrinsics.areEqual(this.dateType, multiPassHomeBannerResponse.dateType) && Intrinsics.areEqual(this.dates, multiPassHomeBannerResponse.dates) && Intrinsics.areEqual(this.routeTo, multiPassHomeBannerResponse.routeTo);
    }

    @Nullable
    public final String getBookingState() {
        return this.bookingState;
    }

    @Nullable
    public final String getDateType() {
        return this.dateType;
    }

    @Nullable
    public final List<String> getDates() {
        return this.dates;
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final String getRouteTo() {
        return this.routeTo;
    }

    public int hashCode() {
        String str = this.bookingState;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productContentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dateType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.dates;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.routeTo;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MultiPassHomeBannerResponse(bookingState=" + this.bookingState + ", productContentId=" + this.productContentId + ", dateType=" + this.dateType + ", dates=" + this.dates + ", routeTo=" + this.routeTo + ")";
    }

    public MultiPassHomeBannerResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list, @Nullable String str4) {
        this.bookingState = str;
        this.productContentId = str2;
        this.dateType = str3;
        this.dates = list;
        this.routeTo = str4;
    }

    public /* synthetic */ MultiPassHomeBannerResponse(String str, String str2, String str3, List list, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : str4);
    }
}
