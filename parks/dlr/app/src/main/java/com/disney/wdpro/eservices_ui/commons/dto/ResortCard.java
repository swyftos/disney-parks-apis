package com.disney.wdpro.eservices_ui.commons.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCard;", "Ljava/io/Serializable;", "facilityId", "", "contentDetails", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetail;", "<init>", "(JLjava/util/List;)V", "getFacilityId", "()J", "getContentDetails", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ResortCard implements Serializable {

    @SerializedName("contentDetails")
    @NotNull
    private final List<ContentDetail> contentDetails;
    private final long facilityId;

    @JvmOverloads
    public ResortCard(long j) {
        this(j, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResortCard copy$default(ResortCard resortCard, long j, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            j = resortCard.getFacilityId();
        }
        if ((i & 2) != 0) {
            list = resortCard.getContentDetails();
        }
        return resortCard.copy(j, list);
    }

    public final long component1() {
        return getFacilityId();
    }

    @NotNull
    public final List<ContentDetail> component2() {
        return getContentDetails();
    }

    @NotNull
    public final ResortCard copy(long facilityId, @NotNull List<? extends ContentDetail> contentDetails) {
        Intrinsics.checkNotNullParameter(contentDetails, "contentDetails");
        return new ResortCard(facilityId, contentDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResortCard)) {
            return false;
        }
        ResortCard resortCard = (ResortCard) other;
        return getFacilityId() == resortCard.getFacilityId() && Intrinsics.areEqual(getContentDetails(), resortCard.getContentDetails());
    }

    @NotNull
    public List<ContentDetail> getContentDetails() {
        return this.contentDetails;
    }

    public long getFacilityId() {
        return this.facilityId;
    }

    public int hashCode() {
        return (Long.hashCode(getFacilityId()) * 31) + getContentDetails().hashCode();
    }

    @NotNull
    public String toString() {
        return "ResortCard(facilityId=" + getFacilityId() + ", contentDetails=" + getContentDetails() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ResortCard(long j, @NotNull List<? extends ContentDetail> list) {
        Intrinsics.checkNotNullParameter(list, "contentDetails");
        this.facilityId = j;
        this.contentDetails = list;
    }

    public /* synthetic */ ResortCard(long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
