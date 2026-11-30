package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/UpsertOrderRequestBody;", "", "orderId", "", "generalProductId", "guestIds", "", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/time/LocalDate;)V", "getOrderId", "()Ljava/lang/String;", "getGeneralProductId", "getGuestIds", "()Ljava/util/List;", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpsertOrderRequestBody {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final String generalProductId;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String orderId;

    public UpsertOrderRequestBody(@Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable LocalDate localDate) {
        this.orderId = str;
        this.generalProductId = str2;
        this.guestIds = list;
        this.date = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpsertOrderRequestBody copy$default(UpsertOrderRequestBody upsertOrderRequestBody, String str, String str2, List list, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            str = upsertOrderRequestBody.orderId;
        }
        if ((i & 2) != 0) {
            str2 = upsertOrderRequestBody.generalProductId;
        }
        if ((i & 4) != 0) {
            list = upsertOrderRequestBody.guestIds;
        }
        if ((i & 8) != 0) {
            localDate = upsertOrderRequestBody.date;
        }
        return upsertOrderRequestBody.copy(str, str2, list, localDate);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGeneralProductId() {
        return this.generalProductId;
    }

    @Nullable
    public final List<String> component3() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final UpsertOrderRequestBody copy(@Nullable String orderId, @Nullable String generalProductId, @Nullable List<String> guestIds, @Nullable LocalDate date) {
        return new UpsertOrderRequestBody(orderId, generalProductId, guestIds, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpsertOrderRequestBody)) {
            return false;
        }
        UpsertOrderRequestBody upsertOrderRequestBody = (UpsertOrderRequestBody) other;
        return Intrinsics.areEqual(this.orderId, upsertOrderRequestBody.orderId) && Intrinsics.areEqual(this.generalProductId, upsertOrderRequestBody.generalProductId) && Intrinsics.areEqual(this.guestIds, upsertOrderRequestBody.guestIds) && Intrinsics.areEqual(this.date, upsertOrderRequestBody.date);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final String getGeneralProductId() {
        return this.generalProductId;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.generalProductId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.guestIds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        LocalDate localDate = this.date;
        return iHashCode3 + (localDate != null ? localDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UpsertOrderRequestBody(orderId=" + this.orderId + ", generalProductId=" + this.generalProductId + ", guestIds=" + this.guestIds + ", date=" + this.date + ")";
    }
}
