package com.disney.wdpro.dine.mvvm.restaurant;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.ReaderJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b(\u0018\u0000 M2\u00020\u0001:\u0001MBÿ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0019\u0012\u001c\b\u0002\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000e¢\u0006\u0004\b \u0010!B\u0011\b\u0016\u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b \u0010$J\u001f\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b,\u0010+R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u00102R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u00105R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b7\u00108R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b9\u0010/R+\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0012\u0010:\u001a\u0004\b;\u0010<R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\u0014\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010-\u001a\u0004\b@\u0010/R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0015\u00103\u001a\u0004\bA\u00105R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010-\u001a\u0004\bB\u0010/R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010C\u001a\u0004\bD\u0010ER$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010F\u001a\u0004\b\u001a\u0010G\"\u0004\bH\u0010IR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010-\u001a\u0004\bJ\u0010/R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001c\u0010F\u001a\u0004\bK\u0010GR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001d\u0010F\u001a\u0004\b\u001d\u0010GR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001e\u0010F\u001a\u0004\b\u001e\u0010GR+\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010:\u001a\u0004\bL\u0010<¨\u0006N"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "Lro/x;", "finderItem", "childFinderItem", "", "adultPrice", "", "partySize", "Ljava/util/Calendar;", "selectedCalendar", "Lcom/disney/wdpro/dine/model/DineTime;", "selectedSearchTime", "farthestReservationId", "", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "searchResultTimeMap", "searchResultList", "selectedSearchPeriod", "originalReservationDateTime", "originalConfirmationNumber", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "walkUpSearchResult", "", "isPrepaymentRequired", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "showViewAvailableOptionsCTA", "isSignLanguageRequested", "isWheelchairRequested", "categoryMap", "<init>", "(Lro/x;Lro/x;Ljava/lang/String;ILjava/util/Calendar;Lcom/disney/wdpro/dine/model/DineTime;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;Ljava/util/Calendar;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lro/x;", "getFinderItem", "()Lro/x;", "getChildFinderItem", "Ljava/lang/String;", "getAdultPrice", "()Ljava/lang/String;", "I", "getPartySize", "()I", "Ljava/util/Calendar;", "getSelectedCalendar", "()Ljava/util/Calendar;", "Lcom/disney/wdpro/dine/model/DineTime;", "getSelectedSearchTime", "()Lcom/disney/wdpro/dine/model/DineTime;", "getFarthestReservationId", "Ljava/util/Map;", "getSearchResultTimeMap", "()Ljava/util/Map;", "Ljava/util/List;", "getSearchResultList", "()Ljava/util/List;", "getSelectedSearchPeriod", "getOriginalReservationDateTime", "getOriginalConfirmationNumber", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "getWalkUpSearchResult", "()Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setPrepaymentRequired", "(Ljava/lang/Boolean;)V", "getCompletionDeepLink", "getShowViewAvailableOptionsCTA", "getCategoryMap", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRestaurantDetailModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestaurantDetailModel.kt\ncom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel\n+ 2 ParcelableExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelableExtensionsKt\n*L\n1#1,90:1\n12#2,4:91\n*S KotlinDebug\n*F\n+ 1 RestaurantDetailModel.kt\ncom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel\n*L\n87#1:91,4\n*E\n"})
public final class RestaurantDetailModel implements KParcelable {

    @Nullable
    private final String adultPrice;

    @Nullable
    private final Map<String, List<SearchResultTimeModel>> categoryMap;

    @Nullable
    private final x childFinderItem;

    @Nullable
    private final String completionDeepLink;

    @Nullable
    private final String farthestReservationId;

    @NotNull
    private final x finderItem;

    @Nullable
    private Boolean isPrepaymentRequired;

    @Nullable
    private final Boolean isSignLanguageRequested;

    @Nullable
    private final Boolean isWheelchairRequested;

    @Nullable
    private final String originalConfirmationNumber;

    @Nullable
    private final Calendar originalReservationDateTime;
    private final int partySize;

    @Nullable
    private final List<SearchResultTimeModel> searchResultList;

    @Nullable
    private final Map<ExplorerDiningProduct, List<SearchResultTimeModel>> searchResultTimeMap;

    @NotNull
    private final Calendar selectedCalendar;

    @NotNull
    private final String selectedSearchPeriod;

    @NotNull
    private final DineTime selectedSearchTime;

    @Nullable
    private final Boolean showViewAvailableOptionsCTA;

    @Nullable
    private final WalkUpSearchResultDA.Model walkUpSearchResult;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<RestaurantDetailModel> CREATOR = new Parcelable.Creator<RestaurantDetailModel>() { // from class: com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailModel$special$$inlined$parcelableCreator$1
        @Override // android.os.Parcelable.Creator
        public RestaurantDetailModel createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new RestaurantDetailModel(source);
        }

        @Override // android.os.Parcelable.Creator
        public RestaurantDetailModel[] newArray(int size) {
            return new RestaurantDetailModel[size];
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantDetailModel(@NotNull x xVar, @Nullable x xVar2, @Nullable String str, int i, @NotNull Calendar calendar, @NotNull DineTime dineTime, @Nullable String str2, @Nullable Map<ExplorerDiningProduct, ? extends List<SearchResultTimeModel>> map, @Nullable List<SearchResultTimeModel> list, @NotNull String str3, @Nullable Calendar calendar2, @Nullable String str4, @Nullable WalkUpSearchResultDA.Model model, @Nullable Boolean bool, @Nullable String str5, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Map<String, ? extends List<SearchResultTimeModel>> map2) {
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        Intrinsics.checkNotNullParameter(calendar, "selectedCalendar");
        Intrinsics.checkNotNullParameter(dineTime, "selectedSearchTime");
        Intrinsics.checkNotNullParameter(str3, "selectedSearchPeriod");
        this.finderItem = xVar;
        this.childFinderItem = xVar2;
        this.adultPrice = str;
        this.partySize = i;
        this.selectedCalendar = calendar;
        this.selectedSearchTime = dineTime;
        this.farthestReservationId = str2;
        this.searchResultTimeMap = map;
        this.searchResultList = list;
        this.selectedSearchPeriod = str3;
        this.originalReservationDateTime = calendar2;
        this.originalConfirmationNumber = str4;
        this.walkUpSearchResult = model;
        this.isPrepaymentRequired = bool;
        this.completionDeepLink = str5;
        this.showViewAvailableOptionsCTA = bool2;
        this.isSignLanguageRequested = bool3;
        this.isWheelchairRequested = bool4;
        this.categoryMap = map2;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    @Nullable
    public final String getAdultPrice() {
        return this.adultPrice;
    }

    @Nullable
    public final Map<String, List<SearchResultTimeModel>> getCategoryMap() {
        return this.categoryMap;
    }

    @Nullable
    public final x getChildFinderItem() {
        return this.childFinderItem;
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @Nullable
    public final String getFarthestReservationId() {
        return this.farthestReservationId;
    }

    @NotNull
    public final x getFinderItem() {
        return this.finderItem;
    }

    @Nullable
    public final String getOriginalConfirmationNumber() {
        return this.originalConfirmationNumber;
    }

    @Nullable
    public final Calendar getOriginalReservationDateTime() {
        return this.originalReservationDateTime;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @Nullable
    public final List<SearchResultTimeModel> getSearchResultList() {
        return this.searchResultList;
    }

    @Nullable
    public final Map<ExplorerDiningProduct, List<SearchResultTimeModel>> getSearchResultTimeMap() {
        return this.searchResultTimeMap;
    }

    @NotNull
    public final Calendar getSelectedCalendar() {
        return this.selectedCalendar;
    }

    @NotNull
    public final String getSelectedSearchPeriod() {
        return this.selectedSearchPeriod;
    }

    @NotNull
    public final DineTime getSelectedSearchTime() {
        return this.selectedSearchTime;
    }

    @Nullable
    public final Boolean getShowViewAvailableOptionsCTA() {
        return this.showViewAvailableOptionsCTA;
    }

    @Nullable
    public final WalkUpSearchResultDA.Model getWalkUpSearchResult() {
        return this.walkUpSearchResult;
    }

    @Nullable
    /* JADX INFO: renamed from: isPrepaymentRequired, reason: from getter */
    public final Boolean getIsPrepaymentRequired() {
        return this.isPrepaymentRequired;
    }

    @Nullable
    /* JADX INFO: renamed from: isSignLanguageRequested, reason: from getter */
    public final Boolean getIsSignLanguageRequested() {
        return this.isSignLanguageRequested;
    }

    @Nullable
    /* JADX INFO: renamed from: isWheelchairRequested, reason: from getter */
    public final Boolean getIsWheelchairRequested() {
        return this.isWheelchairRequested;
    }

    public final void setPrepaymentRequired(@Nullable Boolean bool) {
        this.isPrepaymentRequired = bool;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.finderItem);
        parcel.writeSerializable(this.childFinderItem);
        parcel.writeString(this.adultPrice);
        parcel.writeInt(this.partySize);
        parcel.writeSerializable(this.selectedCalendar);
        parcel.writeSerializable(this.selectedSearchTime);
        parcel.writeString(this.farthestReservationId);
        parcel.writeValue(this.searchResultTimeMap);
        parcel.writeTypedList(this.searchResultList);
        parcel.writeString(this.selectedSearchPeriod);
        parcel.writeString(this.originalConfirmationNumber);
        parcel.writeSerializable(this.originalReservationDateTime);
        parcel.writeParcelable(this.walkUpSearchResult, flags);
        Boolean bool = this.isPrepaymentRequired;
        Boolean bool2 = Boolean.TRUE;
        parcel.writeByte(Intrinsics.areEqual(bool, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeString(this.completionDeepLink);
        parcel.writeByte(Intrinsics.areEqual(this.showViewAvailableOptionsCTA, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeByte(Intrinsics.areEqual(this.isSignLanguageRequested, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeByte(Intrinsics.areEqual(this.isWheelchairRequested, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.categoryMap);
    }

    public /* synthetic */ RestaurantDetailModel(x xVar, x xVar2, String str, int i, Calendar calendar, DineTime dineTime, String str2, Map map, List list, String str3, Calendar calendar2, String str4, WalkUpSearchResultDA.Model model, Boolean bool, String str5, Boolean bool2, Boolean bool3, Boolean bool4, Map map2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, (i2 & 2) != 0 ? null : xVar2, (i2 & 4) != 0 ? null : str, i, calendar, dineTime, str2, (i2 & Uuid.SIZE_BITS) != 0 ? null : map, (i2 & 256) != 0 ? null : list, str3, (i2 & 1024) != 0 ? null : calendar2, (i2 & 2048) != 0 ? null : str4, (i2 & 4096) != 0 ? null : model, (i2 & 8192) != 0 ? Boolean.FALSE : bool, (i2 & ReaderJsonLexerKt.BATCH_SIZE) != 0 ? null : str5, (32768 & i2) != 0 ? Boolean.FALSE : bool2, (65536 & i2) != 0 ? Boolean.FALSE : bool3, (131072 & i2) != 0 ? Boolean.FALSE : bool4, (i2 & 262144) != 0 ? null : map2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RestaurantDetailModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        x serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FinderItem");
        x xVar = serializable;
        x serializable2 = parcel.readSerializable();
        x xVar2 = serializable2 instanceof x ? serializable2 : null;
        String string = parcel.readString();
        int i = parcel.readInt();
        Serializable serializable3 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) serializable3;
        Serializable serializable4 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable4, "null cannot be cast to non-null type com.disney.wdpro.dine.model.DineTime");
        DineTime dineTime = (DineTime) serializable4;
        String string2 = parcel.readString();
        Object value = parcel.readValue(SearchResultTimeModel.class.getClassLoader());
        Map map = value instanceof Map ? (Map) value : null;
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(SearchResultTimeModel.CREATOR);
        String string3 = parcel.readString();
        String str = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        Serializable serializable5 = parcel.readSerializable();
        Calendar calendar2 = serializable5 instanceof Calendar ? (Calendar) serializable5 : null;
        WalkUpSearchResultDA.Model parcelable = parcel.readParcelable(WalkUpSearchResultDA.Model.class.getClassLoader());
        boolean z = parcel.readByte() == 1;
        String string5 = parcel.readString();
        boolean z2 = parcel.readByte() == 1;
        boolean z3 = parcel.readByte() == 1;
        boolean z4 = parcel.readByte() == 1;
        Object value2 = parcel.readValue(SearchResultTimeModel.class.getClassLoader());
        this(xVar, xVar2, string, i, calendar, dineTime, string2, map, arrayListCreateTypedArrayList, str, calendar2, string4, parcelable, Boolean.valueOf(z), string5, Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), value2 instanceof Map ? (Map) value2 : null);
    }
}
