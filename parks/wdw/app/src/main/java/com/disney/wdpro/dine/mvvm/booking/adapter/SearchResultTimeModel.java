package com.disney.wdpro.dine.mvvm.booking.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dinecheckin.services.checkin.model.ParcelExtKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.TimeExtensionsUtil;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 12\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u00011BS\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u000f\u0010\u0013J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0004H\u0016J\u0011\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0000H\u0096\u0002J\t\u0010$\u001a\u00020\u0004HÆ\u0003J\t\u0010%\u001a\u00020\u0004HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\nHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003J_\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010#\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\u0004HÖ\u0001J\t\u00100\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00062"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "", "hours", "", "minutes", "offerLink", "", "formattedTime", "unavailableAddOnIds", "", "pricing", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/OfferPriceModel;", "product", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getHours", "()I", "getMinutes", "getOfferLink", "()Ljava/lang/String;", "getFormattedTime", "getUnavailableAddOnIds", "()Ljava/util/List;", "getPricing", "getProduct", "()Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "writeToParcel", "", "flags", "compareTo", "other", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "", "hashCode", "toString", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchResultTimeModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultTimeModel.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel\n+ 2 ParcelableExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelableExtensionsKt\n*L\n1#1,66:1\n12#2,4:67\n*S KotlinDebug\n*F\n+ 1 SearchResultTimeModel.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel\n*L\n45#1:67,4\n*E\n"})
public final /* data */ class SearchResultTimeModel implements KParcelable, Comparable<SearchResultTimeModel> {

    @NotNull
    private final String formattedTime;
    private final int hours;
    private final int minutes;

    @NotNull
    private final String offerLink;

    @Nullable
    private final List<OfferPriceModel> pricing;

    @Nullable
    private final ExplorerDiningProduct product;

    @NotNull
    private final List<String> unavailableAddOnIds;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<SearchResultTimeModel> CREATOR = new Parcelable.Creator<SearchResultTimeModel>() { // from class: com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel$special$$inlined$parcelableCreator$1
        @Override // android.os.Parcelable.Creator
        public SearchResultTimeModel createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new SearchResultTimeModel(source);
        }

        @Override // android.os.Parcelable.Creator
        public SearchResultTimeModel[] newArray(int size) {
            return new SearchResultTimeModel[size];
        }
    };

    public SearchResultTimeModel(int i, int i2, @NotNull String str, @NotNull String str2, @NotNull List<String> list, @Nullable List<OfferPriceModel> list2, @Nullable ExplorerDiningProduct explorerDiningProduct) {
        Intrinsics.checkNotNullParameter(str, "offerLink");
        Intrinsics.checkNotNullParameter(str2, "formattedTime");
        Intrinsics.checkNotNullParameter(list, "unavailableAddOnIds");
        this.hours = i;
        this.minutes = i2;
        this.offerLink = str;
        this.formattedTime = str2;
        this.unavailableAddOnIds = list;
        this.pricing = list2;
        this.product = explorerDiningProduct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchResultTimeModel copy$default(SearchResultTimeModel searchResultTimeModel, int i, int i2, String str, String str2, List list, List list2, ExplorerDiningProduct explorerDiningProduct, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = searchResultTimeModel.hours;
        }
        if ((i3 & 2) != 0) {
            i2 = searchResultTimeModel.minutes;
        }
        if ((i3 & 4) != 0) {
            str = searchResultTimeModel.offerLink;
        }
        if ((i3 & 8) != 0) {
            str2 = searchResultTimeModel.formattedTime;
        }
        if ((i3 & 16) != 0) {
            list = searchResultTimeModel.unavailableAddOnIds;
        }
        if ((i3 & 32) != 0) {
            list2 = searchResultTimeModel.pricing;
        }
        if ((i3 & 64) != 0) {
            explorerDiningProduct = searchResultTimeModel.product;
        }
        List list3 = list2;
        ExplorerDiningProduct explorerDiningProduct2 = explorerDiningProduct;
        List list4 = list;
        String str3 = str;
        return searchResultTimeModel.copy(i, i2, str3, str2, list4, list3, explorerDiningProduct2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMinutes() {
        return this.minutes;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfferLink() {
        return this.offerLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFormattedTime() {
        return this.formattedTime;
    }

    @NotNull
    public final List<String> component5() {
        return this.unavailableAddOnIds;
    }

    @Nullable
    public final List<OfferPriceModel> component6() {
        return this.pricing;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ExplorerDiningProduct getProduct() {
        return this.product;
    }

    @NotNull
    public final SearchResultTimeModel copy(int hours, int minutes, @NotNull String offerLink, @NotNull String formattedTime, @NotNull List<String> unavailableAddOnIds, @Nullable List<OfferPriceModel> pricing, @Nullable ExplorerDiningProduct product) {
        Intrinsics.checkNotNullParameter(offerLink, "offerLink");
        Intrinsics.checkNotNullParameter(formattedTime, "formattedTime");
        Intrinsics.checkNotNullParameter(unavailableAddOnIds, "unavailableAddOnIds");
        return new SearchResultTimeModel(hours, minutes, offerLink, formattedTime, unavailableAddOnIds, pricing, product);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultTimeModel)) {
            return false;
        }
        SearchResultTimeModel searchResultTimeModel = (SearchResultTimeModel) other;
        return this.hours == searchResultTimeModel.hours && this.minutes == searchResultTimeModel.minutes && Intrinsics.areEqual(this.offerLink, searchResultTimeModel.offerLink) && Intrinsics.areEqual(this.formattedTime, searchResultTimeModel.formattedTime) && Intrinsics.areEqual(this.unavailableAddOnIds, searchResultTimeModel.unavailableAddOnIds) && Intrinsics.areEqual(this.pricing, searchResultTimeModel.pricing) && Intrinsics.areEqual(this.product, searchResultTimeModel.product);
    }

    @NotNull
    public final String getFormattedTime() {
        return this.formattedTime;
    }

    public final int getHours() {
        return this.hours;
    }

    public final int getMinutes() {
        return this.minutes;
    }

    @NotNull
    public final String getOfferLink() {
        return this.offerLink;
    }

    @Nullable
    public final List<OfferPriceModel> getPricing() {
        return this.pricing;
    }

    @Nullable
    public final ExplorerDiningProduct getProduct() {
        return this.product;
    }

    @NotNull
    public final List<String> getUnavailableAddOnIds() {
        return this.unavailableAddOnIds;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.hours) * 31) + Integer.hashCode(this.minutes)) * 31) + this.offerLink.hashCode()) * 31) + this.formattedTime.hashCode()) * 31) + this.unavailableAddOnIds.hashCode()) * 31;
        List<OfferPriceModel> list = this.pricing;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ExplorerDiningProduct explorerDiningProduct = this.product;
        return iHashCode2 + (explorerDiningProduct != null ? explorerDiningProduct.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchResultTimeModel(hours=" + this.hours + ", minutes=" + this.minutes + ", offerLink=" + this.offerLink + ", formattedTime=" + this.formattedTime + ", unavailableAddOnIds=" + this.unavailableAddOnIds + ", pricing=" + this.pricing + ", product=" + this.product + ")";
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.hours);
        parcel.writeInt(this.minutes);
        parcel.writeString(this.offerLink);
        parcel.writeString(this.formattedTime);
        parcel.writeStringList(this.unavailableAddOnIds);
        parcel.writeTypedList(this.pricing);
        parcel.writeSerializable(this.product);
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull SearchResultTimeModel other) throws ParseException {
        String str;
        Date date;
        Date date2;
        Intrinsics.checkNotNullParameter(other, "other");
        String str2 = this.formattedTime;
        if (str2 == null || str2.length() == 0 || (str = other.formattedTime) == null || str.length() == 0) {
            return 0;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("h:mm a", Locale.getDefault());
            date = simpleDateFormat.parse(this.formattedTime);
            Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
            date2 = simpleDateFormat.parse(other.formattedTime);
            Intrinsics.checkNotNullExpressionValue(date2, "parse(...)");
        } catch (ParseException e) {
            e.printStackTrace();
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(TimeExtensionsUtil.TWENTY_FOUR_HOURS_FORMAT, Locale.getDefault());
            date = simpleDateFormat2.parse(this.formattedTime);
            Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
            date2 = simpleDateFormat2.parse(other.formattedTime);
            Intrinsics.checkNotNullExpressionValue(date2, "parse(...)");
        }
        return date.compareTo(date2);
    }

    public /* synthetic */ SearchResultTimeModel(int i, int i2, String str, String str2, List list, List list2, ExplorerDiningProduct explorerDiningProduct, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, str2, list, (i3 & 32) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 64) != 0 ? null : explorerDiningProduct);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchResultTimeModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i = parcel.readInt();
        int i2 = parcel.readInt();
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        List<String> stringList = ParcelExtKt.readStringList(parcel);
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(OfferPriceModel.CREATOR);
        ExplorerDiningProduct serializable = parcel.readSerializable();
        this(i, i2, str, str2, stringList, arrayListCreateTypedArrayList, serializable instanceof ExplorerDiningProduct ? serializable : null);
    }
}
