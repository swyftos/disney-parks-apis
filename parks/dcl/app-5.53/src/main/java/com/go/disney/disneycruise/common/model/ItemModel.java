package com.go.disney.disneycruise.common.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/common/model/ItemModel;", "", "content", "Lcom/go/disney/disneycruise/common/model/ContentModel;", "contentAccessibility", "tapAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "<init>", "(Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getContent", "()Lcom/go/disney/disneycruise/common/model/ContentModel;", "getContentAccessibility", "getTapAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ItemModel {
    public static final int $stable = 8;
    private final ContentModel content;
    private final ContentModel contentAccessibility;
    private final Analytics tapAnalytics;

    public ItemModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ItemModel copy$default(ItemModel itemModel, ContentModel contentModel, ContentModel contentModel2, Analytics analytics, int i, Object obj) {
        if ((i & 1) != 0) {
            contentModel = itemModel.content;
        }
        if ((i & 2) != 0) {
            contentModel2 = itemModel.contentAccessibility;
        }
        if ((i & 4) != 0) {
            analytics = itemModel.tapAnalytics;
        }
        return itemModel.copy(contentModel, contentModel2, analytics);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentModel getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Analytics getTapAnalytics() {
        return this.tapAnalytics;
    }

    public final ItemModel copy(ContentModel content, ContentModel contentAccessibility, Analytics tapAnalytics) {
        return new ItemModel(content, contentAccessibility, tapAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemModel)) {
            return false;
        }
        ItemModel itemModel = (ItemModel) other;
        return Intrinsics.areEqual(this.content, itemModel.content) && Intrinsics.areEqual(this.contentAccessibility, itemModel.contentAccessibility) && Intrinsics.areEqual(this.tapAnalytics, itemModel.tapAnalytics);
    }

    public int hashCode() {
        ContentModel contentModel = this.content;
        int iHashCode = (contentModel == null ? 0 : contentModel.hashCode()) * 31;
        ContentModel contentModel2 = this.contentAccessibility;
        int iHashCode2 = (iHashCode + (contentModel2 == null ? 0 : contentModel2.hashCode())) * 31;
        Analytics analytics = this.tapAnalytics;
        return iHashCode2 + (analytics != null ? analytics.hashCode() : 0);
    }

    public String toString() {
        return "ItemModel(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", tapAnalytics=" + this.tapAnalytics + ')';
    }

    public ItemModel(ContentModel contentModel, ContentModel contentModel2, Analytics analytics) {
        this.content = contentModel;
        this.contentAccessibility = contentModel2;
        this.tapAnalytics = analytics;
    }

    public /* synthetic */ ItemModel(ContentModel contentModel, ContentModel contentModel2, Analytics analytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentModel, (i & 2) != 0 ? null : contentModel2, (i & 4) != 0 ? null : analytics);
    }

    public final ContentModel getContent() {
        return this.content;
    }

    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final Analytics getTapAnalytics() {
        return this.tapAnalytics;
    }
}
