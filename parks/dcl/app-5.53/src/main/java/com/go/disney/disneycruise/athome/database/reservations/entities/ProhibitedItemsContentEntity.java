package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.RawJsonSerializer;
import com.google.gson.annotations.JsonAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProhibitedItemsContentEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/ProhibitedItemsContentEntity;", "", "dashboardCard", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestCardEntity;", "acknowledgedCard", "reviewContent", "", "<init>", "(Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestCardEntity;Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestCardEntity;Ljava/lang/String;)V", "getDashboardCard", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestCardEntity;", "getAcknowledgedCard", "getReviewContent", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ProhibitedItemsContentEntity {
    public static final int $stable = 8;
    private final SpecialRequestCardEntity acknowledgedCard;
    private final SpecialRequestCardEntity dashboardCard;

    @JsonAdapter(RawJsonSerializer.class)
    private final String reviewContent;

    public static /* synthetic */ ProhibitedItemsContentEntity copy$default(ProhibitedItemsContentEntity prohibitedItemsContentEntity, SpecialRequestCardEntity specialRequestCardEntity, SpecialRequestCardEntity specialRequestCardEntity2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            specialRequestCardEntity = prohibitedItemsContentEntity.dashboardCard;
        }
        if ((i & 2) != 0) {
            specialRequestCardEntity2 = prohibitedItemsContentEntity.acknowledgedCard;
        }
        if ((i & 4) != 0) {
            str = prohibitedItemsContentEntity.reviewContent;
        }
        return prohibitedItemsContentEntity.copy(specialRequestCardEntity, specialRequestCardEntity2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SpecialRequestCardEntity getDashboardCard() {
        return this.dashboardCard;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SpecialRequestCardEntity getAcknowledgedCard() {
        return this.acknowledgedCard;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReviewContent() {
        return this.reviewContent;
    }

    public final ProhibitedItemsContentEntity copy(SpecialRequestCardEntity dashboardCard, SpecialRequestCardEntity acknowledgedCard, String reviewContent) {
        return new ProhibitedItemsContentEntity(dashboardCard, acknowledgedCard, reviewContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProhibitedItemsContentEntity)) {
            return false;
        }
        ProhibitedItemsContentEntity prohibitedItemsContentEntity = (ProhibitedItemsContentEntity) other;
        return Intrinsics.areEqual(this.dashboardCard, prohibitedItemsContentEntity.dashboardCard) && Intrinsics.areEqual(this.acknowledgedCard, prohibitedItemsContentEntity.acknowledgedCard) && Intrinsics.areEqual(this.reviewContent, prohibitedItemsContentEntity.reviewContent);
    }

    public int hashCode() {
        SpecialRequestCardEntity specialRequestCardEntity = this.dashboardCard;
        int iHashCode = (specialRequestCardEntity == null ? 0 : specialRequestCardEntity.hashCode()) * 31;
        SpecialRequestCardEntity specialRequestCardEntity2 = this.acknowledgedCard;
        int iHashCode2 = (iHashCode + (specialRequestCardEntity2 == null ? 0 : specialRequestCardEntity2.hashCode())) * 31;
        String str = this.reviewContent;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ProhibitedItemsContentEntity(dashboardCard=" + this.dashboardCard + ", acknowledgedCard=" + this.acknowledgedCard + ", reviewContent=" + this.reviewContent + ")";
    }

    public ProhibitedItemsContentEntity(SpecialRequestCardEntity specialRequestCardEntity, SpecialRequestCardEntity specialRequestCardEntity2, String str) {
        this.dashboardCard = specialRequestCardEntity;
        this.acknowledgedCard = specialRequestCardEntity2;
        this.reviewContent = str;
    }

    public /* synthetic */ ProhibitedItemsContentEntity(SpecialRequestCardEntity specialRequestCardEntity, SpecialRequestCardEntity specialRequestCardEntity2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(specialRequestCardEntity, specialRequestCardEntity2, (i & 4) != 0 ? null : str);
    }

    public final SpecialRequestCardEntity getDashboardCard() {
        return this.dashboardCard;
    }

    public final SpecialRequestCardEntity getAcknowledgedCard() {
        return this.acknowledgedCard;
    }

    public final String getReviewContent() {
        return this.reviewContent;
    }
}
