package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningPaymentReference;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.ReaderJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u00104\u001a\u0004\b\u0019\u00103¨\u00065"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/SubmitDineOrderModel;", "", "diningOrder", "Lcom/disney/wdpro/service/model/dining/DiningOrder;", "paymentReference", "Lcom/disney/wdpro/service/model/dining/DiningPaymentReference;", "guest", "Lcom/disney/wdpro/service/model/itinerary/Guest;", DineConstants.PARTICIPANTS, "", "ownerSwid", "", "orderItemType", "orderDateTime", "Ljava/util/Date;", "facilityId", "facilityName", "facilityParkName", "facilityLandArea", "facilityImageUrl", "mealPeriodMealType", "partySize", "", "selectedAddOns", "Lcom/disney/wdpro/service/model/dining/AddOnProduct;", "isPrepaymentRequired", "", "<init>", "(Lcom/disney/wdpro/service/model/dining/DiningOrder;Lcom/disney/wdpro/service/model/dining/DiningPaymentReference;Lcom/disney/wdpro/service/model/itinerary/Guest;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/Boolean;)V", "getDiningOrder", "()Lcom/disney/wdpro/service/model/dining/DiningOrder;", "getPaymentReference", "()Lcom/disney/wdpro/service/model/dining/DiningPaymentReference;", "getGuest", "()Lcom/disney/wdpro/service/model/itinerary/Guest;", "getParticipants", "()Ljava/util/List;", "getOwnerSwid", "()Ljava/lang/String;", "getOrderItemType", "getOrderDateTime", "()Ljava/util/Date;", "getFacilityId", "getFacilityName", "getFacilityParkName", "getFacilityLandArea", "getFacilityImageUrl", "getMealPeriodMealType", "getPartySize", "()I", "getSelectedAddOns", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SubmitDineOrderModel {

    @NotNull
    private final DiningOrder diningOrder;

    @NotNull
    private final String facilityId;

    @Nullable
    private final String facilityImageUrl;

    @Nullable
    private final String facilityLandArea;

    @NotNull
    private final String facilityName;

    @Nullable
    private final String facilityParkName;

    @NotNull
    private final Guest guest;

    @Nullable
    private final Boolean isPrepaymentRequired;

    @NotNull
    private final String mealPeriodMealType;

    @NotNull
    private final Date orderDateTime;

    @NotNull
    private final String orderItemType;

    @NotNull
    private final String ownerSwid;

    @NotNull
    private final List<Guest> participants;
    private final int partySize;

    @Nullable
    private final DiningPaymentReference paymentReference;

    @Nullable
    private final List<AddOnProduct> selectedAddOns;

    public SubmitDineOrderModel(@NotNull DiningOrder diningOrder, @Nullable DiningPaymentReference diningPaymentReference, @NotNull Guest guest, @NotNull List<? extends Guest> list, @NotNull String str, @NotNull String str2, @NotNull Date date, @NotNull String str3, @NotNull String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @NotNull String str8, int i, @Nullable List<? extends AddOnProduct> list2, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(diningOrder, "diningOrder");
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(list, DineConstants.PARTICIPANTS);
        Intrinsics.checkNotNullParameter(str, "ownerSwid");
        Intrinsics.checkNotNullParameter(str2, "orderItemType");
        Intrinsics.checkNotNullParameter(date, "orderDateTime");
        Intrinsics.checkNotNullParameter(str3, "facilityId");
        Intrinsics.checkNotNullParameter(str4, "facilityName");
        Intrinsics.checkNotNullParameter(str8, "mealPeriodMealType");
        this.diningOrder = diningOrder;
        this.paymentReference = diningPaymentReference;
        this.guest = guest;
        this.participants = list;
        this.ownerSwid = str;
        this.orderItemType = str2;
        this.orderDateTime = date;
        this.facilityId = str3;
        this.facilityName = str4;
        this.facilityParkName = str5;
        this.facilityLandArea = str6;
        this.facilityImageUrl = str7;
        this.mealPeriodMealType = str8;
        this.partySize = i;
        this.selectedAddOns = list2;
        this.isPrepaymentRequired = bool;
    }

    @NotNull
    public final DiningOrder getDiningOrder() {
        return this.diningOrder;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getFacilityImageUrl() {
        return this.facilityImageUrl;
    }

    @Nullable
    public final String getFacilityLandArea() {
        return this.facilityLandArea;
    }

    @NotNull
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final String getFacilityParkName() {
        return this.facilityParkName;
    }

    @NotNull
    public final Guest getGuest() {
        return this.guest;
    }

    @NotNull
    public final String getMealPeriodMealType() {
        return this.mealPeriodMealType;
    }

    @NotNull
    public final Date getOrderDateTime() {
        return this.orderDateTime;
    }

    @NotNull
    public final String getOrderItemType() {
        return this.orderItemType;
    }

    @NotNull
    public final String getOwnerSwid() {
        return this.ownerSwid;
    }

    @NotNull
    public final List<Guest> getParticipants() {
        return this.participants;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @Nullable
    public final DiningPaymentReference getPaymentReference() {
        return this.paymentReference;
    }

    @Nullable
    public final List<AddOnProduct> getSelectedAddOns() {
        return this.selectedAddOns;
    }

    @Nullable
    /* JADX INFO: renamed from: isPrepaymentRequired, reason: from getter */
    public final Boolean getIsPrepaymentRequired() {
        return this.isPrepaymentRequired;
    }

    public /* synthetic */ SubmitDineOrderModel(DiningOrder diningOrder, DiningPaymentReference diningPaymentReference, Guest guest, List list, String str, String str2, Date date, String str3, String str4, String str5, String str6, String str7, String str8, int i, List list2, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(diningOrder, (i2 & 2) != 0 ? null : diningPaymentReference, guest, list, str, str2, date, str3, str4, str5, str6, str7, str8, i, (i2 & ReaderJsonLexerKt.BATCH_SIZE) != 0 ? null : list2, (i2 & 32768) != 0 ? null : bool);
    }
}
