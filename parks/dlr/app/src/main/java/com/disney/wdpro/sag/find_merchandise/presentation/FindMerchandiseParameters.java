package com.disney.wdpro.sag.find_merchandise.presentation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseParameters;", "Landroid/os/Parcelable;", ScanAndGoDeepLinks.DEEP_LINK_SEARCH_QUERY_PARAM_KEY, "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getQuery", "()Ljava/lang/String;", "getSku", "buildStartUrl", "baseUrl", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class FindMerchandiseParameters implements Parcelable {

    @NotNull
    public static final String PRODUCT = "/product/";

    @NotNull
    public static final String QUERY_PARAM = "?q=";

    @NotNull
    public static final String SEARCH = "/search";

    @Nullable
    private final String query;

    @Nullable
    private final String sku;

    @NotNull
    public static final Parcelable.Creator<FindMerchandiseParameters> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FindMerchandiseParameters> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FindMerchandiseParameters createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FindMerchandiseParameters(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FindMerchandiseParameters[] newArray(int i) {
            return new FindMerchandiseParameters[i];
        }
    }

    public FindMerchandiseParameters(@Nullable String str, @Nullable String str2) {
        this.query = str;
        this.sku = str2;
    }

    public static /* synthetic */ FindMerchandiseParameters copy$default(FindMerchandiseParameters findMerchandiseParameters, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = findMerchandiseParameters.query;
        }
        if ((i & 2) != 0) {
            str2 = findMerchandiseParameters.sku;
        }
        return findMerchandiseParameters.copy(str, str2);
    }

    @NotNull
    public final String buildStartUrl(@NotNull String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        String str = this.query;
        if (str != null && str.length() != 0) {
            return baseUrl + "/search?q=" + this.query;
        }
        String str2 = this.sku;
        if (str2 == null || str2.length() == 0) {
            return baseUrl + SEARCH;
        }
        return baseUrl + PRODUCT + this.sku;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @NotNull
    public final FindMerchandiseParameters copy(@Nullable String query, @Nullable String sku) {
        return new FindMerchandiseParameters(query, sku);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FindMerchandiseParameters)) {
            return false;
        }
        FindMerchandiseParameters findMerchandiseParameters = (FindMerchandiseParameters) other;
        return Intrinsics.areEqual(this.query, findMerchandiseParameters.query) && Intrinsics.areEqual(this.sku, findMerchandiseParameters.sku);
    }

    @Nullable
    public final String getQuery() {
        return this.query;
    }

    @Nullable
    public final String getSku() {
        return this.sku;
    }

    public int hashCode() {
        String str = this.query;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sku;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FindMerchandiseParameters(query=" + this.query + ", sku=" + this.sku + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.query);
        dest.writeString(this.sku);
    }
}
