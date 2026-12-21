package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrepaidGratuities.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Deprecated(message = "PrepaidGratuities is deprecated. This class should be replaced with Content.", replaceWith = @ReplaceWith(expression = "Content", imports = {"com.go.disney.disneycruise.athome.model.reservation.Content"}))
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/reservation/PrepaidGratuities;", "Ljava/io/Serializable;", "dashboardCard", "Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;", "acknowledgedCard", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;)V", "getDashboardCard", "()Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;", "getAcknowledgedCard", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PrepaidGratuities implements Serializable {
    public static final int $stable = 8;
    private final ContentCardDetail acknowledgedCard;
    private final ContentCardDetail dashboardCard;

    public static /* synthetic */ PrepaidGratuities copy$default(PrepaidGratuities prepaidGratuities, ContentCardDetail contentCardDetail, ContentCardDetail contentCardDetail2, int i, Object obj) {
        if ((i & 1) != 0) {
            contentCardDetail = prepaidGratuities.dashboardCard;
        }
        if ((i & 2) != 0) {
            contentCardDetail2 = prepaidGratuities.acknowledgedCard;
        }
        return prepaidGratuities.copy(contentCardDetail, contentCardDetail2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentCardDetail getDashboardCard() {
        return this.dashboardCard;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentCardDetail getAcknowledgedCard() {
        return this.acknowledgedCard;
    }

    public final PrepaidGratuities copy(ContentCardDetail dashboardCard, ContentCardDetail acknowledgedCard) {
        return new PrepaidGratuities(dashboardCard, acknowledgedCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepaidGratuities)) {
            return false;
        }
        PrepaidGratuities prepaidGratuities = (PrepaidGratuities) other;
        return Intrinsics.areEqual(this.dashboardCard, prepaidGratuities.dashboardCard) && Intrinsics.areEqual(this.acknowledgedCard, prepaidGratuities.acknowledgedCard);
    }

    public int hashCode() {
        ContentCardDetail contentCardDetail = this.dashboardCard;
        int iHashCode = (contentCardDetail == null ? 0 : contentCardDetail.hashCode()) * 31;
        ContentCardDetail contentCardDetail2 = this.acknowledgedCard;
        return iHashCode + (contentCardDetail2 != null ? contentCardDetail2.hashCode() : 0);
    }

    public String toString() {
        return "PrepaidGratuities(dashboardCard=" + this.dashboardCard + ", acknowledgedCard=" + this.acknowledgedCard + ")";
    }

    public PrepaidGratuities(ContentCardDetail contentCardDetail, ContentCardDetail contentCardDetail2) {
        this.dashboardCard = contentCardDetail;
        this.acknowledgedCard = contentCardDetail2;
    }

    public final ContentCardDetail getDashboardCard() {
        return this.dashboardCard;
    }

    public final ContentCardDetail getAcknowledgedCard() {
        return this.acknowledgedCard;
    }
}
