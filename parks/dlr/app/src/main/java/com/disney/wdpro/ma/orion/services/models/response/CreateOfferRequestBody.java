package com.disney.wdpro.ma.orion.services.models.response;

import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JK\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/CreateOfferRequestBody;", "", "activeGuestId", "", "guestIds", "", "productId", "parkId", "availabilityTime", "Ljava/time/LocalTime;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;)V", "getActiveGuestId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getProductId", "getParkId", "getAvailabilityTime", "()Ljava/time/LocalTime;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateOfferRequestBody {

    @Nullable
    private final String activeGuestId;

    @Nullable
    private final LocalTime availabilityTime;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String parkId;

    @Nullable
    private final String productId;

    public CreateOfferRequestBody(@Nullable String str, @Nullable List<String> list, @Nullable String str2, @Nullable String str3, @Nullable LocalTime localTime) {
        this.activeGuestId = str;
        this.guestIds = list;
        this.productId = str2;
        this.parkId = str3;
        this.availabilityTime = localTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateOfferRequestBody copy$default(CreateOfferRequestBody createOfferRequestBody, String str, List list, String str2, String str3, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createOfferRequestBody.activeGuestId;
        }
        if ((i & 2) != 0) {
            list = createOfferRequestBody.guestIds;
        }
        if ((i & 4) != 0) {
            str2 = createOfferRequestBody.productId;
        }
        if ((i & 8) != 0) {
            str3 = createOfferRequestBody.parkId;
        }
        if ((i & 16) != 0) {
            localTime = createOfferRequestBody.availabilityTime;
        }
        LocalTime localTime2 = localTime;
        String str4 = str2;
        return createOfferRequestBody.copy(str, list, str4, str3, localTime2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActiveGuestId() {
        return this.activeGuestId;
    }

    @Nullable
    public final List<String> component2() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getAvailabilityTime() {
        return this.availabilityTime;
    }

    @NotNull
    public final CreateOfferRequestBody copy(@Nullable String activeGuestId, @Nullable List<String> guestIds, @Nullable String productId, @Nullable String parkId, @Nullable LocalTime availabilityTime) {
        return new CreateOfferRequestBody(activeGuestId, guestIds, productId, parkId, availabilityTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateOfferRequestBody)) {
            return false;
        }
        CreateOfferRequestBody createOfferRequestBody = (CreateOfferRequestBody) other;
        return Intrinsics.areEqual(this.activeGuestId, createOfferRequestBody.activeGuestId) && Intrinsics.areEqual(this.guestIds, createOfferRequestBody.guestIds) && Intrinsics.areEqual(this.productId, createOfferRequestBody.productId) && Intrinsics.areEqual(this.parkId, createOfferRequestBody.parkId) && Intrinsics.areEqual(this.availabilityTime, createOfferRequestBody.availabilityTime);
    }

    @Nullable
    public final String getActiveGuestId() {
        return this.activeGuestId;
    }

    @Nullable
    public final LocalTime getAvailabilityTime() {
        return this.availabilityTime;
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
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        String str = this.activeGuestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.guestIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.productId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.parkId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LocalTime localTime = this.availabilityTime;
        return iHashCode4 + (localTime != null ? localTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateOfferRequestBody(activeGuestId=" + this.activeGuestId + ", guestIds=" + this.guestIds + ", productId=" + this.productId + ", parkId=" + this.parkId + ", availabilityTime=" + this.availabilityTime + ")";
    }
}
