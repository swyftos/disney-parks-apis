package com.disney.wdpro.dine.service.manager.order;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.ReaderJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;
import ro.q;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b%\u0018\u0000 G2\u00020\u0001:\u0001GBÓ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eB\u0011\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\u001d\u0010!J\u001f\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b+\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010'R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u00103R+\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000f\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0010\u00107\u001a\u0004\b:\u00109R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\b;\u00100R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0014\u00107\u001a\u0004\b?\u00109R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010@\u001a\u0004\b\u0016\u0010AR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0017\u00107\u001a\u0004\bB\u00109R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0018\u0010@\u001a\u0004\b\u0018\u0010AR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0019\u0010@\u001a\u0004\b\u0019\u0010AR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010C\u001a\u0004\bD\u0010ER\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010C\u001a\u0004\bF\u0010E¨\u0006H"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "Lro/x;", "finderItem", "childFinderItem", "", "partySize", "Ljava/util/Calendar;", "selectedDateTime", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "resultTimeModel", "", "", "", "categoryMap", "conflictingReservationNumber", "farthestResortReservationId", "originalReservationDateTime", "Lro/q;", "selectedFilter", "originalConfirmationNumber", "", "isPrepaymentRequired", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "isSignLanguageRequested", "isWheelchairRequested", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "product", "modsOriginalProduct", "<init>", "(Lro/x;Lro/x;ILjava/util/Calendar;Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;Lro/q;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Lro/x;", "getFinderItem", "()Lro/x;", "getChildFinderItem", "I", "getPartySize", "Ljava/util/Calendar;", "getSelectedDateTime", "()Ljava/util/Calendar;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "getResultTimeModel", "()Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "Ljava/util/Map;", "getCategoryMap", "()Ljava/util/Map;", "Ljava/lang/String;", "getConflictingReservationNumber", "()Ljava/lang/String;", "getFarthestResortReservationId", "getOriginalReservationDateTime", "Lro/q;", "getSelectedFilter", "()Lro/q;", "getOriginalConfirmationNumber", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getCompletionDeepLink", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "getProduct", "()Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "getModsOriginalProduct", "CREATOR", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CreateDineOrderModel implements KParcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Map<String, List<SearchResultTimeModel>> categoryMap;

    @Nullable
    private final x childFinderItem;

    @Nullable
    private final String completionDeepLink;

    @Nullable
    private final String conflictingReservationNumber;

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

    @Nullable
    private final ExplorerDiningProduct modsOriginalProduct;

    @Nullable
    private final String originalConfirmationNumber;

    @Nullable
    private final Calendar originalReservationDateTime;
    private final int partySize;

    @Nullable
    private final ExplorerDiningProduct product;

    @NotNull
    private final SearchResultTimeModel resultTimeModel;

    @NotNull
    private final Calendar selectedDateTime;

    @Nullable
    private final q selectedFilter;

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<CreateDineOrderModel> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public CreateDineOrderModel createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreateDineOrderModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public CreateDineOrderModel[] newArray(int size) {
            return new CreateDineOrderModel[size];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CreateDineOrderModel(@NotNull x xVar, @Nullable x xVar2, int i, @NotNull Calendar calendar, @NotNull SearchResultTimeModel searchResultTimeModel, @Nullable Map<String, ? extends List<SearchResultTimeModel>> map, @Nullable String str, @Nullable String str2, @Nullable Calendar calendar2, @Nullable q qVar, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable ExplorerDiningProduct explorerDiningProduct, @Nullable ExplorerDiningProduct explorerDiningProduct2) {
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        Intrinsics.checkNotNullParameter(calendar, "selectedDateTime");
        Intrinsics.checkNotNullParameter(searchResultTimeModel, "resultTimeModel");
        this.finderItem = xVar;
        this.childFinderItem = xVar2;
        this.partySize = i;
        this.selectedDateTime = calendar;
        this.resultTimeModel = searchResultTimeModel;
        this.categoryMap = map;
        this.conflictingReservationNumber = str;
        this.farthestResortReservationId = str2;
        this.originalReservationDateTime = calendar2;
        this.selectedFilter = qVar;
        this.originalConfirmationNumber = str3;
        this.isPrepaymentRequired = bool;
        this.completionDeepLink = str4;
        this.isSignLanguageRequested = bool2;
        this.isWheelchairRequested = bool3;
        this.product = explorerDiningProduct;
        this.modsOriginalProduct = explorerDiningProduct2;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public int describeContents() {
        return 0;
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
    public final String getConflictingReservationNumber() {
        return this.conflictingReservationNumber;
    }

    @Nullable
    public final String getFarthestResortReservationId() {
        return this.farthestResortReservationId;
    }

    @NotNull
    public final x getFinderItem() {
        return this.finderItem;
    }

    @Nullable
    public final ExplorerDiningProduct getModsOriginalProduct() {
        return this.modsOriginalProduct;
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
    public final ExplorerDiningProduct getProduct() {
        return this.product;
    }

    @NotNull
    public final SearchResultTimeModel getResultTimeModel() {
        return this.resultTimeModel;
    }

    @NotNull
    public final Calendar getSelectedDateTime() {
        return this.selectedDateTime;
    }

    @Nullable
    public final q getSelectedFilter() {
        return this.selectedFilter;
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
        parcel.writeInt(this.partySize);
        parcel.writeSerializable(this.selectedDateTime);
        parcel.writeSerializable(this.product);
        parcel.writeParcelable(this.resultTimeModel, flags);
        parcel.writeString(this.conflictingReservationNumber);
        parcel.writeString(this.farthestResortReservationId);
        parcel.writeSerializable(this.originalReservationDateTime);
        parcel.writeSerializable(this.selectedFilter);
        parcel.writeString(this.originalConfirmationNumber);
        Boolean bool = this.isPrepaymentRequired;
        Boolean bool2 = Boolean.TRUE;
        parcel.writeByte(Intrinsics.areEqual(bool, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeString(this.completionDeepLink);
        parcel.writeByte(Intrinsics.areEqual(this.isSignLanguageRequested, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeByte(Intrinsics.areEqual(this.isWheelchairRequested, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.categoryMap);
        parcel.writeSerializable(this.modsOriginalProduct);
    }

    public /* synthetic */ CreateDineOrderModel(x xVar, x xVar2, int i, Calendar calendar, SearchResultTimeModel searchResultTimeModel, Map map, String str, String str2, Calendar calendar2, q qVar, String str3, Boolean bool, String str4, Boolean bool2, Boolean bool3, ExplorerDiningProduct explorerDiningProduct, ExplorerDiningProduct explorerDiningProduct2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, xVar2, i, calendar, searchResultTimeModel, (i2 & 32) != 0 ? null : map, (i2 & 64) != 0 ? null : str, (i2 & Uuid.SIZE_BITS) != 0 ? null : str2, (i2 & 256) != 0 ? null : calendar2, (i2 & 512) != 0 ? null : qVar, (i2 & 1024) != 0 ? null : str3, (i2 & 2048) != 0 ? Boolean.FALSE : bool, (i2 & 4096) != 0 ? null : str4, (i2 & 8192) != 0 ? Boolean.FALSE : bool2, (i2 & ReaderJsonLexerKt.BATCH_SIZE) != 0 ? Boolean.FALSE : bool3, (32768 & i2) != 0 ? null : explorerDiningProduct, (i2 & 65536) != 0 ? null : explorerDiningProduct2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CreateDineOrderModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        x serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FinderItem");
        x xVar = serializable;
        x serializable2 = parcel.readSerializable();
        x xVar2 = serializable2 instanceof x ? serializable2 : null;
        int i = parcel.readInt();
        Serializable serializable3 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) serializable3;
        ExplorerDiningProduct serializable4 = parcel.readSerializable();
        ExplorerDiningProduct explorerDiningProduct = serializable4 instanceof ExplorerDiningProduct ? serializable4 : null;
        Parcelable parcelable = parcel.readParcelable(SearchResultTimeModel.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        SearchResultTimeModel searchResultTimeModel = (SearchResultTimeModel) parcelable;
        String string = parcel.readString();
        String string2 = parcel.readString();
        Serializable serializable5 = parcel.readSerializable();
        Calendar calendar2 = serializable5 instanceof Calendar ? (Calendar) serializable5 : null;
        q serializable6 = parcel.readSerializable();
        q qVar = serializable6 instanceof q ? serializable6 : null;
        String string3 = parcel.readString();
        boolean z = parcel.readByte() == 1;
        String string4 = parcel.readString();
        boolean z2 = parcel.readByte() == 1;
        boolean z3 = parcel.readByte() == 1;
        Object value = parcel.readValue(SearchResultTimeModel.class.getClassLoader());
        Map map = value instanceof Map ? (Map) value : null;
        ExplorerDiningProduct serializable7 = parcel.readSerializable();
        this(xVar, xVar2, i, calendar, searchResultTimeModel, map, string, string2, calendar2, qVar, string3, Boolean.valueOf(z), string4, Boolean.valueOf(z2), Boolean.valueOf(z3), explorerDiningProduct, serializable7 instanceof ExplorerDiningProduct ? serializable7 : null);
    }
}
