package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GratuityAddResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/GratuityAddResponse;", "", "order", "Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "content", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/folio/Order;Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;)V", "getOrder", "()Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "getContent", "()Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GratuityAddResponse {
    private final FolioContent content;
    private final Order order;

    public static /* synthetic */ GratuityAddResponse copy$default(GratuityAddResponse gratuityAddResponse, Order order, FolioContent folioContent, int i, Object obj) {
        if ((i & 1) != 0) {
            order = gratuityAddResponse.order;
        }
        if ((i & 2) != 0) {
            folioContent = gratuityAddResponse.content;
        }
        return gratuityAddResponse.copy(order, folioContent);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Order getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FolioContent getContent() {
        return this.content;
    }

    public final GratuityAddResponse copy(Order order, FolioContent content) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(content, "content");
        return new GratuityAddResponse(order, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GratuityAddResponse)) {
            return false;
        }
        GratuityAddResponse gratuityAddResponse = (GratuityAddResponse) other;
        return Intrinsics.areEqual(this.order, gratuityAddResponse.order) && Intrinsics.areEqual(this.content, gratuityAddResponse.content);
    }

    public int hashCode() {
        return (this.order.hashCode() * 31) + this.content.hashCode();
    }

    public String toString() {
        return "GratuityAddResponse(order=" + this.order + ", content=" + this.content + ")";
    }

    public GratuityAddResponse(Order order, FolioContent folioContent) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(folioContent, "content");
        this.order = order;
        this.content = folioContent;
    }

    public final Order getOrder() {
        return this.order;
    }

    public final FolioContent getContent() {
        return this.content;
    }
}
