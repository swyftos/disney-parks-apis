package com.go.disney.disneycruise.athome.model.reservation;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Content.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/reservation/Content;", "Ljava/io/Serializable;", "dashboardCard", "Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;", "acknowledgedCard", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;)V", "getDashboardCard", "()Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;", "setDashboardCard", "(Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;)V", "getAcknowledgedCard", "setAcknowledgedCard", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class Content implements Serializable {
    public static final int $stable = 8;
    private ContentCardDetail acknowledgedCard;
    private ContentCardDetail dashboardCard;

    /* JADX WARN: Multi-variable type inference failed */
    public Content() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public Content(ContentCardDetail contentCardDetail, ContentCardDetail contentCardDetail2) {
        this.dashboardCard = contentCardDetail;
        this.acknowledgedCard = contentCardDetail2;
    }

    public /* synthetic */ Content(ContentCardDetail contentCardDetail, ContentCardDetail contentCardDetail2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentCardDetail, (i & 2) != 0 ? null : contentCardDetail2);
    }

    public ContentCardDetail getDashboardCard() {
        return this.dashboardCard;
    }

    public void setDashboardCard(ContentCardDetail contentCardDetail) {
        this.dashboardCard = contentCardDetail;
    }

    public ContentCardDetail getAcknowledgedCard() {
        return this.acknowledgedCard;
    }

    public void setAcknowledgedCard(ContentCardDetail contentCardDetail) {
        this.acknowledgedCard = contentCardDetail;
    }
}
