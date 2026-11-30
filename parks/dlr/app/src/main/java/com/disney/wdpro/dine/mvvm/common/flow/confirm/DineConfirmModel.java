package com.disney.wdpro.dine.mvvm.common.flow.confirm;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.mvvm.common.model.StringExtensionsKt;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningOrderItem;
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
import ro.q;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b+\u0018\u0000 O2\u00020\u0001:\u0001OBÇ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 B\u0011\b\u0016\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b\u001f\u0010#J\u001f\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u00106R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b7\u00100R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b;\u00100R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010?\u001a\u0004\b\u0013\u0010@R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010.\u001a\u0004\bF\u00100R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0017\u0010?\u001a\u0004\b\u0017\u0010@R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0018\u0010?\u001a\u0004\b\u0018\u0010@R+\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001c\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010M\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bM\u0010.\u001a\u0004\bN\u00100¨\u0006P"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "Lcom/disney/wdpro/service/model/dining/DiningOrder;", "diningOrder", "Lro/x;", "finderItem", "", "dineEventFacilityId", "", "partySize", "Ljava/util/Calendar;", "selectedCalendar", "selectedMealType", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmConflictingReservationModel;", "conflictReservation", "farthestResortReservationId", "Lro/q;", "selectedFilter", "", "isPrepaymentRequired", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "diningItemsOrder", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "isSignLanguageRequested", "isWheelchairRequested", "", "", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "categoryMap", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "selectedProduct", "<init>", "(Lcom/disney/wdpro/service/model/dining/DiningOrder;Lro/x;Ljava/lang/String;ILjava/util/Calendar;Ljava/lang/String;Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmConflictingReservationModel;Ljava/lang/String;Lro/q;Ljava/lang/Boolean;Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/disney/wdpro/service/model/dining/DiningOrder;", "getDiningOrder", "()Lcom/disney/wdpro/service/model/dining/DiningOrder;", "Lro/x;", "getFinderItem", "()Lro/x;", "Ljava/lang/String;", "getDineEventFacilityId", "()Ljava/lang/String;", "I", "getPartySize", "()I", "Ljava/util/Calendar;", "getSelectedCalendar", "()Ljava/util/Calendar;", "getSelectedMealType", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmConflictingReservationModel;", "getConflictReservation", "()Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmConflictingReservationModel;", "getFarthestResortReservationId", "Lro/q;", "getSelectedFilter", "()Lro/q;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "getDiningItemsOrder", "()Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "setDiningItemsOrder", "(Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;)V", "getCompletionDeepLink", "Ljava/util/Map;", "getCategoryMap", "()Ljava/util/Map;", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "getSelectedProduct", "()Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", DineCrashHelper.DINE_RESERVATION_RESTAURANT, "getReservationName", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineConfirmModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineConfirmModel.kt\ncom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ParcelableExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelableExtensionsKt\n*L\n1#1,92:1\n1#2:93\n12#3,4:94\n*S KotlinDebug\n*F\n+ 1 DineConfirmModel.kt\ncom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel\n*L\n89#1:94,4\n*E\n"})
public final class DineConfirmModel implements KParcelable {

    @Nullable
    private final Map<String, List<SearchResultTimeModel>> categoryMap;

    @Nullable
    private final String completionDeepLink;

    @Nullable
    private final DineConfirmConflictingReservationModel conflictReservation;

    @Nullable
    private final String dineEventFacilityId;

    @Nullable
    private DiningItemsOrder diningItemsOrder;

    @Nullable
    private final DiningOrder diningOrder;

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
    private final int partySize;

    @NotNull
    private final String reservationName;

    @NotNull
    private final Calendar selectedCalendar;

    @Nullable
    private final q selectedFilter;

    @NotNull
    private final String selectedMealType;

    @Nullable
    private final ExplorerDiningProduct selectedProduct;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<DineConfirmModel> CREATOR = new Parcelable.Creator<DineConfirmModel>() { // from class: com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel$special$$inlined$parcelableCreator$1
        @Override // android.os.Parcelable.Creator
        public DineConfirmModel createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new DineConfirmModel(source);
        }

        @Override // android.os.Parcelable.Creator
        public DineConfirmModel[] newArray(int size) {
            return new DineConfirmModel[size];
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public DineConfirmModel(@Nullable DiningOrder diningOrder, @NotNull x xVar, @Nullable String str, int i, @NotNull Calendar calendar, @NotNull String str2, @Nullable DineConfirmConflictingReservationModel dineConfirmConflictingReservationModel, @Nullable String str3, @Nullable q qVar, @Nullable Boolean bool, @Nullable DiningItemsOrder diningItemsOrder, @Nullable String str4, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Map<String, ? extends List<SearchResultTimeModel>> map, @Nullable ExplorerDiningProduct explorerDiningProduct) {
        DiningOrderItem item;
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        Intrinsics.checkNotNullParameter(calendar, "selectedCalendar");
        Intrinsics.checkNotNullParameter(str2, "selectedMealType");
        this.diningOrder = diningOrder;
        this.finderItem = xVar;
        this.dineEventFacilityId = str;
        this.partySize = i;
        this.selectedCalendar = calendar;
        this.selectedMealType = str2;
        this.conflictReservation = dineConfirmConflictingReservationModel;
        this.farthestResortReservationId = str3;
        this.selectedFilter = qVar;
        this.isPrepaymentRequired = bool;
        this.diningItemsOrder = diningItemsOrder;
        this.completionDeepLink = str4;
        this.isSignLanguageRequested = bool2;
        this.isWheelchairRequested = bool3;
        this.categoryMap = map;
        this.selectedProduct = explorerDiningProduct;
        String strIfNullOrEmptyThen = StringExtensionsKt.ifNullOrEmptyThen((diningOrder == null || (item = diningOrder.getItem()) == null) ? null : item.getItemName(), xVar.getName());
        this.reservationName = strIfNullOrEmptyThen == null ? "" : strIfNullOrEmptyThen;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    @Nullable
    public final Map<String, List<SearchResultTimeModel>> getCategoryMap() {
        return this.categoryMap;
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @Nullable
    public final DineConfirmConflictingReservationModel getConflictReservation() {
        return this.conflictReservation;
    }

    @Nullable
    public final String getDineEventFacilityId() {
        return this.dineEventFacilityId;
    }

    @Nullable
    public final DiningItemsOrder getDiningItemsOrder() {
        return this.diningItemsOrder;
    }

    @Nullable
    public final DiningOrder getDiningOrder() {
        return this.diningOrder;
    }

    @Nullable
    public final String getFarthestResortReservationId() {
        return this.farthestResortReservationId;
    }

    @NotNull
    public final x getFinderItem() {
        return this.finderItem;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getReservationName() {
        return this.reservationName;
    }

    @NotNull
    public final Calendar getSelectedCalendar() {
        return this.selectedCalendar;
    }

    @Nullable
    public final q getSelectedFilter() {
        return this.selectedFilter;
    }

    @NotNull
    public final String getSelectedMealType() {
        return this.selectedMealType;
    }

    @Nullable
    public final ExplorerDiningProduct getSelectedProduct() {
        return this.selectedProduct;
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

    public final void setDiningItemsOrder(@Nullable DiningItemsOrder diningItemsOrder) {
        this.diningItemsOrder = diningItemsOrder;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.diningOrder);
        parcel.writeSerializable(this.finderItem);
        parcel.writeString(this.dineEventFacilityId);
        parcel.writeInt(this.partySize);
        parcel.writeSerializable(this.selectedCalendar);
        parcel.writeString(this.selectedMealType);
        parcel.writeSerializable(this.selectedProduct);
        parcel.writeParcelable(this.conflictReservation, flags);
        parcel.writeString(this.farthestResortReservationId);
        parcel.writeSerializable(this.selectedFilter);
        Boolean bool = this.isPrepaymentRequired;
        Boolean bool2 = Boolean.TRUE;
        parcel.writeByte(Intrinsics.areEqual(bool, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.diningItemsOrder);
        parcel.writeString(this.completionDeepLink);
        parcel.writeByte(Intrinsics.areEqual(this.isSignLanguageRequested, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeByte(Intrinsics.areEqual(this.isWheelchairRequested, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.categoryMap);
    }

    public /* synthetic */ DineConfirmModel(DiningOrder diningOrder, x xVar, String str, int i, Calendar calendar, String str2, DineConfirmConflictingReservationModel dineConfirmConflictingReservationModel, String str3, q qVar, Boolean bool, DiningItemsOrder diningItemsOrder, String str4, Boolean bool2, Boolean bool3, Map map, ExplorerDiningProduct explorerDiningProduct, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : diningOrder, xVar, str, i, calendar, str2, (i2 & 64) != 0 ? null : dineConfirmConflictingReservationModel, (i2 & Uuid.SIZE_BITS) != 0 ? null : str3, (i2 & 256) != 0 ? null : qVar, (i2 & 512) != 0 ? Boolean.FALSE : bool, (i2 & 1024) != 0 ? null : diningItemsOrder, (i2 & 2048) != 0 ? null : str4, (i2 & 4096) != 0 ? Boolean.FALSE : bool2, (i2 & 8192) != 0 ? Boolean.FALSE : bool3, (i2 & ReaderJsonLexerKt.BATCH_SIZE) != 0 ? null : map, (i2 & 32768) != 0 ? null : explorerDiningProduct);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DineConfirmModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        DiningOrder serializable = parcel.readSerializable();
        DiningOrder diningOrder = serializable != null ? serializable : null;
        x serializable2 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FinderItem");
        x xVar = serializable2;
        String string = parcel.readString();
        int i = parcel.readInt();
        Serializable serializable3 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) serializable3;
        String string2 = parcel.readString();
        String str = string2 == null ? "" : string2;
        ExplorerDiningProduct serializable4 = parcel.readSerializable();
        ExplorerDiningProduct explorerDiningProduct = serializable4 instanceof ExplorerDiningProduct ? serializable4 : null;
        DineConfirmConflictingReservationModel dineConfirmConflictingReservationModel = (DineConfirmConflictingReservationModel) parcel.readParcelable(DineConfirmConflictingReservationModel.class.getClassLoader());
        String string3 = parcel.readString();
        q serializable5 = parcel.readSerializable();
        q qVar = serializable5 != null ? serializable5 : null;
        boolean z = parcel.readByte() == 1;
        DiningItemsOrder serializable6 = parcel.readSerializable();
        DiningItemsOrder diningItemsOrder = serializable6 != null ? serializable6 : null;
        String string4 = parcel.readString();
        boolean z2 = parcel.readByte() == 1;
        boolean z3 = parcel.readByte() == 1;
        Object value = parcel.readValue(SearchResultTimeModel.class.getClassLoader());
        this(diningOrder, xVar, string, i, calendar, str, dineConfirmConflictingReservationModel, string3, qVar, Boolean.valueOf(z), diningItemsOrder, string4, Boolean.valueOf(z2), Boolean.valueOf(z3), value instanceof Map ? (Map) value : null, explorerDiningProduct);
    }
}
