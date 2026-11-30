package com.go.disney.disneycruise.athome.model.reservation;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyOnlineCheckIn.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/reservation/MyOnlineCheckIn;", "Ljava/io/Serializable;", "dashboardCard", "Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;)V", "getDashboardCard", "()Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;", "setDashboardCard", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MyOnlineCheckIn implements Serializable {
    public static final int $stable = 8;
    private ContentCardDetail dashboardCard;

    /* JADX WARN: Multi-variable type inference failed */
    public MyOnlineCheckIn() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ MyOnlineCheckIn copy$default(MyOnlineCheckIn myOnlineCheckIn, ContentCardDetail contentCardDetail, int i, Object obj) {
        if ((i & 1) != 0) {
            contentCardDetail = myOnlineCheckIn.dashboardCard;
        }
        return myOnlineCheckIn.copy(contentCardDetail);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentCardDetail getDashboardCard() {
        return this.dashboardCard;
    }

    public final MyOnlineCheckIn copy(ContentCardDetail dashboardCard) {
        return new MyOnlineCheckIn(dashboardCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MyOnlineCheckIn) && Intrinsics.areEqual(this.dashboardCard, ((MyOnlineCheckIn) other).dashboardCard);
    }

    public int hashCode() {
        ContentCardDetail contentCardDetail = this.dashboardCard;
        if (contentCardDetail == null) {
            return 0;
        }
        return contentCardDetail.hashCode();
    }

    public String toString() {
        return "MyOnlineCheckIn(dashboardCard=" + this.dashboardCard + ")";
    }

    public MyOnlineCheckIn(ContentCardDetail contentCardDetail) {
        this.dashboardCard = contentCardDetail;
    }

    public /* synthetic */ MyOnlineCheckIn(ContentCardDetail contentCardDetail, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentCardDetail);
    }

    public final ContentCardDetail getDashboardCard() {
        return this.dashboardCard;
    }

    public final void setDashboardCard(ContentCardDetail contentCardDetail) {
        this.dashboardCard = contentCardDetail;
    }
}
