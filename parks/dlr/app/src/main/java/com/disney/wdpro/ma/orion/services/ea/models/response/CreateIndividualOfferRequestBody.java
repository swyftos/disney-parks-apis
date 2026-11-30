package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JK\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateIndividualOfferRequestBody;", "", "productId", "", "parkId", "primaryGuestId", "guestIds", "", "selectedTime", "Ljava/time/LocalTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/time/LocalTime;)V", "getProductId", "()Ljava/lang/String;", "getParkId", "getPrimaryGuestId", "getGuestIds", "()Ljava/util/List;", "getSelectedTime", "()Ljava/time/LocalTime;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateIndividualOfferRequestBody {

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String parkId;

    @Nullable
    private final String primaryGuestId;

    @Nullable
    private final String productId;

    @Nullable
    private final LocalTime selectedTime;

    public CreateIndividualOfferRequestBody(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list, @Nullable LocalTime localTime) {
        this.productId = str;
        this.parkId = str2;
        this.primaryGuestId = str3;
        this.guestIds = list;
        this.selectedTime = localTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateIndividualOfferRequestBody copy$default(CreateIndividualOfferRequestBody createIndividualOfferRequestBody, String str, String str2, String str3, List list, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createIndividualOfferRequestBody.productId;
        }
        if ((i & 2) != 0) {
            str2 = createIndividualOfferRequestBody.parkId;
        }
        if ((i & 4) != 0) {
            str3 = createIndividualOfferRequestBody.primaryGuestId;
        }
        if ((i & 8) != 0) {
            list = createIndividualOfferRequestBody.guestIds;
        }
        if ((i & 16) != 0) {
            localTime = createIndividualOfferRequestBody.selectedTime;
        }
        LocalTime localTime2 = localTime;
        String str4 = str3;
        return createIndividualOfferRequestBody.copy(str, str2, str4, list, localTime2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    public final List<String> component4() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getSelectedTime() {
        return this.selectedTime;
    }

    @NotNull
    public final CreateIndividualOfferRequestBody copy(@Nullable String productId, @Nullable String parkId, @Nullable String primaryGuestId, @Nullable List<String> guestIds, @Nullable LocalTime selectedTime) {
        return new CreateIndividualOfferRequestBody(productId, parkId, primaryGuestId, guestIds, selectedTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateIndividualOfferRequestBody)) {
            return false;
        }
        CreateIndividualOfferRequestBody createIndividualOfferRequestBody = (CreateIndividualOfferRequestBody) other;
        return Intrinsics.areEqual(this.productId, createIndividualOfferRequestBody.productId) && Intrinsics.areEqual(this.parkId, createIndividualOfferRequestBody.parkId) && Intrinsics.areEqual(this.primaryGuestId, createIndividualOfferRequestBody.primaryGuestId) && Intrinsics.areEqual(this.guestIds, createIndividualOfferRequestBody.guestIds) && Intrinsics.areEqual(this.selectedTime, createIndividualOfferRequestBody.selectedTime);
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    public final LocalTime getSelectedTime() {
        return this.selectedTime;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.parkId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryGuestId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.guestIds;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        LocalTime localTime = this.selectedTime;
        return iHashCode4 + (localTime != null ? localTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateIndividualOfferRequestBody(productId=" + this.productId + ", parkId=" + this.parkId + ", primaryGuestId=" + this.primaryGuestId + ", guestIds=" + this.guestIds + ", selectedTime=" + this.selectedTime + ")";
    }
}
