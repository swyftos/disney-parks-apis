package com.go.disney.disneycruise.onboard.folio.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.model.ContentCTA;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.onboard.model.folio.recent.transactions.Content;
import com.go.disney.disneycruise.onboard.model.folio.recent.transactions.ContentAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioHomeScreenData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003JI\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006/"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioHomeScreenData;", "", AnalyticsConstants.EVENT_ID, "", "content", "Lcom/go/disney/disneycruise/onboard/model/folio/recent/transactions/Content;", "contentAccessibility", "Lcom/go/disney/disneycruise/onboard/model/folio/recent/transactions/ContentAccessibility;", "orders", "", "Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "ctaButton", "Lcom/go/disney/disneycruise/common/model/ContentCTA;", "<init>", "(ILcom/go/disney/disneycruise/onboard/model/folio/recent/transactions/Content;Lcom/go/disney/disneycruise/onboard/model/folio/recent/transactions/ContentAccessibility;Ljava/util/List;Lcom/go/disney/disneycruise/common/model/ContentCTA;)V", "getId", "()I", "setId", "(I)V", "getContent", "()Lcom/go/disney/disneycruise/onboard/model/folio/recent/transactions/Content;", "setContent", "(Lcom/go/disney/disneycruise/onboard/model/folio/recent/transactions/Content;)V", "getContentAccessibility", "()Lcom/go/disney/disneycruise/onboard/model/folio/recent/transactions/ContentAccessibility;", "setContentAccessibility", "(Lcom/go/disney/disneycruise/onboard/model/folio/recent/transactions/ContentAccessibility;)V", "getOrders", "()Ljava/util/List;", "setOrders", "(Ljava/util/List;)V", "getCtaButton", "()Lcom/go/disney/disneycruise/common/model/ContentCTA;", "setCtaButton", "(Lcom/go/disney/disneycruise/common/model/ContentCTA;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FolioHomeScreenData {
    private Content content;
    private ContentAccessibility contentAccessibility;
    private ContentCTA ctaButton;
    private int id;
    private List<Order> orders;

    public FolioHomeScreenData() {
        this(0, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FolioHomeScreenData copy$default(FolioHomeScreenData folioHomeScreenData, int i, Content content, ContentAccessibility contentAccessibility, List list, ContentCTA contentCTA, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = folioHomeScreenData.id;
        }
        if ((i2 & 2) != 0) {
            content = folioHomeScreenData.content;
        }
        if ((i2 & 4) != 0) {
            contentAccessibility = folioHomeScreenData.contentAccessibility;
        }
        if ((i2 & 8) != 0) {
            list = folioHomeScreenData.orders;
        }
        if ((i2 & 16) != 0) {
            contentCTA = folioHomeScreenData.ctaButton;
        }
        ContentCTA contentCTA2 = contentCTA;
        ContentAccessibility contentAccessibility2 = contentAccessibility;
        return folioHomeScreenData.copy(i, content, contentAccessibility2, list, contentCTA2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContentAccessibility getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final List<Order> component4() {
        return this.orders;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ContentCTA getCtaButton() {
        return this.ctaButton;
    }

    public final FolioHomeScreenData copy(int id, Content content, ContentAccessibility contentAccessibility, List<Order> orders, ContentCTA ctaButton) {
        return new FolioHomeScreenData(id, content, contentAccessibility, orders, ctaButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolioHomeScreenData)) {
            return false;
        }
        FolioHomeScreenData folioHomeScreenData = (FolioHomeScreenData) other;
        return this.id == folioHomeScreenData.id && Intrinsics.areEqual(this.content, folioHomeScreenData.content) && Intrinsics.areEqual(this.contentAccessibility, folioHomeScreenData.contentAccessibility) && Intrinsics.areEqual(this.orders, folioHomeScreenData.orders) && Intrinsics.areEqual(this.ctaButton, folioHomeScreenData.ctaButton);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        Content content = this.content;
        int iHashCode2 = (iHashCode + (content == null ? 0 : content.hashCode())) * 31;
        ContentAccessibility contentAccessibility = this.contentAccessibility;
        int iHashCode3 = (iHashCode2 + (contentAccessibility == null ? 0 : contentAccessibility.hashCode())) * 31;
        List<Order> list = this.orders;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        ContentCTA contentCTA = this.ctaButton;
        return iHashCode4 + (contentCTA != null ? contentCTA.hashCode() : 0);
    }

    public String toString() {
        return "FolioHomeScreenData(id=" + this.id + ", content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", orders=" + this.orders + ", ctaButton=" + this.ctaButton + ")";
    }

    public FolioHomeScreenData(int i, Content content, ContentAccessibility contentAccessibility, List<Order> list, ContentCTA contentCTA) {
        this.id = i;
        this.content = content;
        this.contentAccessibility = contentAccessibility;
        this.orders = list;
        this.ctaButton = contentCTA;
    }

    public /* synthetic */ FolioHomeScreenData(int i, Content content, ContentAccessibility contentAccessibility, List list, ContentCTA contentCTA, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : content, (i2 & 4) != 0 ? null : contentAccessibility, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? null : contentCTA);
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final Content getContent() {
        return this.content;
    }

    public final void setContent(Content content) {
        this.content = content;
    }

    public final ContentAccessibility getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final void setContentAccessibility(ContentAccessibility contentAccessibility) {
        this.contentAccessibility = contentAccessibility;
    }

    public final List<Order> getOrders() {
        return this.orders;
    }

    public final void setOrders(List<Order> list) {
        this.orders = list;
    }

    public final ContentCTA getCtaButton() {
        return this.ctaButton;
    }

    public final void setCtaButton(ContentCTA contentCTA) {
        this.ctaButton = contentCTA;
    }
}
