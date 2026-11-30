package com.disney.wdpro.dine.mvvm.conflict;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.model.DineConflictReservationItem;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import java.io.Serializable;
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
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\"\u0018\u0000 B2\u00020\u0001:\u0001BB¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0013\u0012\u001c\b\u0002\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0019\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cB\u0011\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001b\u0010\u001fJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b'\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b1\u0010*R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b8\u0010*R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010<\u001a\u0004\b\u0014\u0010=R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\b>\u0010*R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010<\u001a\u0004\b\u0016\u0010=R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0017\u0010<\u001a\u0004\b\u0017\u0010=R+\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0019\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010?\u001a\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "Lro/x;", "finderItem", "childFinderItem", "", "mealType", "", "partySize", "Lcom/disney/wdpro/dine/model/DineConflictReservationItem;", "dineConflictReservationItem", "farthestResortReservationId", "Ljava/util/Calendar;", "selectedDateCalendar", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "product", "assistancePhoneNumber", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "resultTimeModel", "", "isPrepaymentRequired", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "isSignLanguageRequested", "isWheelchairRequested", "", "", "categoryMap", "<init>", "(Lro/x;Lro/x;Ljava/lang/String;ILcom/disney/wdpro/dine/model/DineConflictReservationItem;Ljava/lang/String;Ljava/util/Calendar;Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;Ljava/lang/String;Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lro/x;", "getFinderItem", "()Lro/x;", "getChildFinderItem", "Ljava/lang/String;", "getMealType", "()Ljava/lang/String;", "I", "getPartySize", "()I", "Lcom/disney/wdpro/dine/model/DineConflictReservationItem;", "getDineConflictReservationItem", "()Lcom/disney/wdpro/dine/model/DineConflictReservationItem;", "getFarthestResortReservationId", "Ljava/util/Calendar;", "getSelectedDateCalendar", "()Ljava/util/Calendar;", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "getProduct", "()Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "getAssistancePhoneNumber", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "getResultTimeModel", "()Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getCompletionDeepLink", "Ljava/util/Map;", "getCategoryMap", "()Ljava/util/Map;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflictResolutionModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflictResolutionModel.kt\ncom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel\n+ 2 ParcelableExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelableExtensionsKt\n*L\n1#1,78:1\n12#2,4:79\n*S KotlinDebug\n*F\n+ 1 ConflictResolutionModel.kt\ncom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel\n*L\n75#1:79,4\n*E\n"})
public final class ConflictResolutionModel implements KParcelable {

    @NotNull
    private final String assistancePhoneNumber;

    @Nullable
    private final Map<String, List<SearchResultTimeModel>> categoryMap;

    @Nullable
    private final x childFinderItem;

    @Nullable
    private final String completionDeepLink;

    @NotNull
    private final DineConflictReservationItem dineConflictReservationItem;

    @Nullable
    private final String farthestResortReservationId;

    @NotNull
    private final x finderItem;

    @Nullable
    private final Boolean isPrepaymentRequired;

    @Nullable
    private final Boolean isSignLanguageRequested;

    @Nullable
    private final Boolean isWheelchairRequested;

    @NotNull
    private final String mealType;
    private final int partySize;

    @Nullable
    private final ExplorerDiningProduct product;

    @NotNull
    private final SearchResultTimeModel resultTimeModel;

    @NotNull
    private final Calendar selectedDateCalendar;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ConflictResolutionModel> CREATOR = new Parcelable.Creator<ConflictResolutionModel>() { // from class: com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel$special$$inlined$parcelableCreator$1
        @Override // android.os.Parcelable.Creator
        public ConflictResolutionModel createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new ConflictResolutionModel(source);
        }

        @Override // android.os.Parcelable.Creator
        public ConflictResolutionModel[] newArray(int size) {
            return new ConflictResolutionModel[size];
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public ConflictResolutionModel(@NotNull x xVar, @Nullable x xVar2, @NotNull String str, int i, @NotNull DineConflictReservationItem dineConflictReservationItem, @Nullable String str2, @NotNull Calendar calendar, @Nullable ExplorerDiningProduct explorerDiningProduct, @NotNull String str3, @NotNull SearchResultTimeModel searchResultTimeModel, @Nullable Boolean bool, @Nullable String str4, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Map<String, ? extends List<SearchResultTimeModel>> map) {
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        Intrinsics.checkNotNullParameter(str, "mealType");
        Intrinsics.checkNotNullParameter(dineConflictReservationItem, "dineConflictReservationItem");
        Intrinsics.checkNotNullParameter(calendar, "selectedDateCalendar");
        Intrinsics.checkNotNullParameter(str3, "assistancePhoneNumber");
        Intrinsics.checkNotNullParameter(searchResultTimeModel, "resultTimeModel");
        this.finderItem = xVar;
        this.childFinderItem = xVar2;
        this.mealType = str;
        this.partySize = i;
        this.dineConflictReservationItem = dineConflictReservationItem;
        this.farthestResortReservationId = str2;
        this.selectedDateCalendar = calendar;
        this.product = explorerDiningProduct;
        this.assistancePhoneNumber = str3;
        this.resultTimeModel = searchResultTimeModel;
        this.isPrepaymentRequired = bool;
        this.completionDeepLink = str4;
        this.isSignLanguageRequested = bool2;
        this.isWheelchairRequested = bool3;
        this.categoryMap = map;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    @NotNull
    public final String getAssistancePhoneNumber() {
        return this.assistancePhoneNumber;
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

    @NotNull
    public final DineConflictReservationItem getDineConflictReservationItem() {
        return this.dineConflictReservationItem;
    }

    @Nullable
    public final String getFarthestResortReservationId() {
        return this.farthestResortReservationId;
    }

    @NotNull
    public final x getFinderItem() {
        return this.finderItem;
    }

    @NotNull
    public final String getMealType() {
        return this.mealType;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @Nullable
    public final ExplorerDiningProduct getProduct() {
        return this.product;
    }

    @NotNull
    public final SearchResultTimeModel getResultTimeModel() {
        return this.resultTimeModel;
    }

    @NotNull
    public final Calendar getSelectedDateCalendar() {
        return this.selectedDateCalendar;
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

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.finderItem);
        parcel.writeSerializable(this.childFinderItem);
        parcel.writeString(this.mealType);
        parcel.writeInt(this.partySize);
        parcel.writeSerializable(this.dineConflictReservationItem);
        parcel.writeString(this.farthestResortReservationId);
        parcel.writeSerializable(this.selectedDateCalendar);
        parcel.writeSerializable(this.product);
        parcel.writeString(this.assistancePhoneNumber);
        parcel.writeParcelable(this.resultTimeModel, flags);
        Boolean bool = this.isPrepaymentRequired;
        Boolean bool2 = Boolean.TRUE;
        parcel.writeByte(Intrinsics.areEqual(bool, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeString(this.completionDeepLink);
        parcel.writeByte(Intrinsics.areEqual(this.isSignLanguageRequested, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeByte(Intrinsics.areEqual(this.isWheelchairRequested, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.categoryMap);
    }

    public /* synthetic */ ConflictResolutionModel(x xVar, x xVar2, String str, int i, DineConflictReservationItem dineConflictReservationItem, String str2, Calendar calendar, ExplorerDiningProduct explorerDiningProduct, String str3, SearchResultTimeModel searchResultTimeModel, Boolean bool, String str4, Boolean bool2, Boolean bool3, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, xVar2, str, i, dineConflictReservationItem, (i2 & 32) != 0 ? null : str2, calendar, (i2 & Uuid.SIZE_BITS) != 0 ? null : explorerDiningProduct, str3, searchResultTimeModel, (i2 & 1024) != 0 ? Boolean.FALSE : bool, (i2 & 2048) != 0 ? null : str4, (i2 & 4096) != 0 ? Boolean.FALSE : bool2, (i2 & 8192) != 0 ? Boolean.FALSE : bool3, (i2 & ReaderJsonLexerKt.BATCH_SIZE) != 0 ? null : map);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ConflictResolutionModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        x serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FinderItem");
        x xVar = serializable;
        x serializable2 = parcel.readSerializable();
        x xVar2 = serializable2 instanceof x ? serializable2 : null;
        String string = parcel.readString();
        String str = string == null ? "" : string;
        int i = parcel.readInt();
        Serializable serializable3 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type com.disney.wdpro.dine.model.DineConflictReservationItem");
        DineConflictReservationItem dineConflictReservationItem = (DineConflictReservationItem) serializable3;
        String string2 = parcel.readString();
        Serializable serializable4 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable4, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) serializable4;
        ExplorerDiningProduct serializable5 = parcel.readSerializable();
        ExplorerDiningProduct explorerDiningProduct = serializable5 instanceof ExplorerDiningProduct ? serializable5 : null;
        String string3 = parcel.readString();
        String str2 = string3 == null ? "" : string3;
        Parcelable parcelable = parcel.readParcelable(SearchResultTimeModel.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        SearchResultTimeModel searchResultTimeModel = (SearchResultTimeModel) parcelable;
        Boolean boolValueOf = Boolean.valueOf(parcel.readByte() == 1);
        String string4 = parcel.readString();
        Boolean boolValueOf2 = Boolean.valueOf(parcel.readByte() == 1);
        Boolean boolValueOf3 = Boolean.valueOf(parcel.readByte() == 1);
        Object value = parcel.readValue(SearchResultTimeModel.class.getClassLoader());
        this(xVar, xVar2, str, i, dineConflictReservationItem, string2, calendar, explorerDiningProduct, str2, searchResultTimeModel, boolValueOf, string4, boolValueOf2, boolValueOf3, value instanceof Map ? (Map) value : null);
    }
}
