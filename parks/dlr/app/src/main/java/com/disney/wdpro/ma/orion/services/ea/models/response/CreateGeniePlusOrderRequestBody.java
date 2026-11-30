package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/CreateGeniePlusOrderRequestBody;", "", "userId", "", "guestIds", "", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/time/LocalDate;)V", "getUserId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateGeniePlusOrderRequestBody {

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final String userId;

    public CreateGeniePlusOrderRequestBody(@Nullable String str, @Nullable List<String> list, @Nullable LocalDate localDate) {
        this.userId = str;
        this.guestIds = list;
        this.date = localDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateGeniePlusOrderRequestBody copy$default(CreateGeniePlusOrderRequestBody createGeniePlusOrderRequestBody, String str, List list, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createGeniePlusOrderRequestBody.userId;
        }
        if ((i & 2) != 0) {
            list = createGeniePlusOrderRequestBody.guestIds;
        }
        if ((i & 4) != 0) {
            localDate = createGeniePlusOrderRequestBody.date;
        }
        return createGeniePlusOrderRequestBody.copy(str, list, localDate);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @Nullable
    public final List<String> component2() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final CreateGeniePlusOrderRequestBody copy(@Nullable String userId, @Nullable List<String> guestIds, @Nullable LocalDate date) {
        return new CreateGeniePlusOrderRequestBody(userId, guestIds, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateGeniePlusOrderRequestBody)) {
            return false;
        }
        CreateGeniePlusOrderRequestBody createGeniePlusOrderRequestBody = (CreateGeniePlusOrderRequestBody) other;
        return Intrinsics.areEqual(this.userId, createGeniePlusOrderRequestBody.userId) && Intrinsics.areEqual(this.guestIds, createGeniePlusOrderRequestBody.guestIds) && Intrinsics.areEqual(this.date, createGeniePlusOrderRequestBody.date);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.guestIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LocalDate localDate = this.date;
        return iHashCode2 + (localDate != null ? localDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateGeniePlusOrderRequestBody(userId=" + this.userId + ", guestIds=" + this.guestIds + ", date=" + this.date + ")";
    }
}
