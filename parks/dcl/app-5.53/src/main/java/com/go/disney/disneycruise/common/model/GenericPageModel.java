package com.go.disney.disneycruise.common.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenericPageModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0017\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bHÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0017\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f\u0018\u00010\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0087\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001e¨\u00060"}, d2 = {"Lcom/go/disney/disneycruise/common/model/GenericPageModel;", "", "content", "Lcom/go/disney/disneycruise/common/model/ContentModel;", "contentAccessibility", OnBoardMetricsAnalyticsConstants.HEADER, "Lcom/go/disney/disneycruise/common/model/MediaModel;", "feedback", "", "", "Lcom/go/disney/disneycruise/common/model/ListItemModel;", OnBoardMetricsAnalyticsConstants.ITEMS, "", "Lcom/go/disney/disneycruise/common/model/ItemModel;", "dismissAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "functionalAnalytics", "stateAnalytics", "<init>", "(Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/MediaModel;Ljava/util/Map;Ljava/util/List;Lcom/go/disney/disneycruise/common/model/Analytics;Ljava/util/Map;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getContent", "()Lcom/go/disney/disneycruise/common/model/ContentModel;", "getContentAccessibility", "getHeader", "()Lcom/go/disney/disneycruise/common/model/MediaModel;", "getFeedback", "()Ljava/util/Map;", "getItems", "()Ljava/util/List;", "getDismissAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getFunctionalAnalytics", "getStateAnalytics", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GenericPageModel {
    public static final int $stable = 8;
    private final ContentModel content;
    private final ContentModel contentAccessibility;
    private final Analytics dismissAnalytics;
    private final Map<String, ListItemModel> feedback;
    private final Map<String, Analytics> functionalAnalytics;
    private final MediaModel header;
    private final List<ItemModel> items;
    private final Analytics stateAnalytics;

    public GenericPageModel() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenericPageModel copy$default(GenericPageModel genericPageModel, ContentModel contentModel, ContentModel contentModel2, MediaModel mediaModel, Map map, List list, Analytics analytics, Map map2, Analytics analytics2, int i, Object obj) {
        if ((i & 1) != 0) {
            contentModel = genericPageModel.content;
        }
        if ((i & 2) != 0) {
            contentModel2 = genericPageModel.contentAccessibility;
        }
        if ((i & 4) != 0) {
            mediaModel = genericPageModel.header;
        }
        if ((i & 8) != 0) {
            map = genericPageModel.feedback;
        }
        if ((i & 16) != 0) {
            list = genericPageModel.items;
        }
        if ((i & 32) != 0) {
            analytics = genericPageModel.dismissAnalytics;
        }
        if ((i & 64) != 0) {
            map2 = genericPageModel.functionalAnalytics;
        }
        if ((i & 128) != 0) {
            analytics2 = genericPageModel.stateAnalytics;
        }
        Map map3 = map2;
        Analytics analytics3 = analytics2;
        List list2 = list;
        Analytics analytics4 = analytics;
        return genericPageModel.copy(contentModel, contentModel2, mediaModel, map, list2, analytics4, map3, analytics3);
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
    public final MediaModel getHeader() {
        return this.header;
    }

    public final Map<String, ListItemModel> component4() {
        return this.feedback;
    }

    public final List<ItemModel> component5() {
        return this.items;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Analytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final Map<String, Analytics> component7() {
        return this.functionalAnalytics;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Analytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    public final GenericPageModel copy(ContentModel content, ContentModel contentAccessibility, MediaModel header, Map<String, ListItemModel> feedback, List<ItemModel> items, Analytics dismissAnalytics, Map<String, Analytics> functionalAnalytics, Analytics stateAnalytics) {
        return new GenericPageModel(content, contentAccessibility, header, feedback, items, dismissAnalytics, functionalAnalytics, stateAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenericPageModel)) {
            return false;
        }
        GenericPageModel genericPageModel = (GenericPageModel) other;
        return Intrinsics.areEqual(this.content, genericPageModel.content) && Intrinsics.areEqual(this.contentAccessibility, genericPageModel.contentAccessibility) && Intrinsics.areEqual(this.header, genericPageModel.header) && Intrinsics.areEqual(this.feedback, genericPageModel.feedback) && Intrinsics.areEqual(this.items, genericPageModel.items) && Intrinsics.areEqual(this.dismissAnalytics, genericPageModel.dismissAnalytics) && Intrinsics.areEqual(this.functionalAnalytics, genericPageModel.functionalAnalytics) && Intrinsics.areEqual(this.stateAnalytics, genericPageModel.stateAnalytics);
    }

    public int hashCode() {
        ContentModel contentModel = this.content;
        int iHashCode = (contentModel == null ? 0 : contentModel.hashCode()) * 31;
        ContentModel contentModel2 = this.contentAccessibility;
        int iHashCode2 = (iHashCode + (contentModel2 == null ? 0 : contentModel2.hashCode())) * 31;
        MediaModel mediaModel = this.header;
        int iHashCode3 = (iHashCode2 + (mediaModel == null ? 0 : mediaModel.hashCode())) * 31;
        Map<String, ListItemModel> map = this.feedback;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        List<ItemModel> list = this.items;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Analytics analytics = this.dismissAnalytics;
        int iHashCode6 = (iHashCode5 + (analytics == null ? 0 : analytics.hashCode())) * 31;
        Map<String, Analytics> map2 = this.functionalAnalytics;
        int iHashCode7 = (iHashCode6 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Analytics analytics2 = this.stateAnalytics;
        return iHashCode7 + (analytics2 != null ? analytics2.hashCode() : 0);
    }

    public String toString() {
        return "GenericPageModel(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", header=" + this.header + ", feedback=" + this.feedback + ", items=" + this.items + ", dismissAnalytics=" + this.dismissAnalytics + ", functionalAnalytics=" + this.functionalAnalytics + ", stateAnalytics=" + this.stateAnalytics + ')';
    }

    public GenericPageModel(ContentModel contentModel, ContentModel contentModel2, MediaModel mediaModel, Map<String, ListItemModel> map, List<ItemModel> list, Analytics analytics, Map<String, Analytics> map2, Analytics analytics2) {
        this.content = contentModel;
        this.contentAccessibility = contentModel2;
        this.header = mediaModel;
        this.feedback = map;
        this.items = list;
        this.dismissAnalytics = analytics;
        this.functionalAnalytics = map2;
        this.stateAnalytics = analytics2;
    }

    public /* synthetic */ GenericPageModel(ContentModel contentModel, ContentModel contentModel2, MediaModel mediaModel, Map map, List list, Analytics analytics, Map map2, Analytics analytics2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentModel, (i & 2) != 0 ? null : contentModel2, (i & 4) != 0 ? null : mediaModel, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : analytics, (i & 64) != 0 ? null : map2, (i & 128) != 0 ? null : analytics2);
    }

    public final ContentModel getContent() {
        return this.content;
    }

    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final MediaModel getHeader() {
        return this.header;
    }

    public final Map<String, ListItemModel> getFeedback() {
        return this.feedback;
    }

    public final List<ItemModel> getItems() {
        return this.items;
    }

    public final Analytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final Map<String, Analytics> getFunctionalAnalytics() {
        return this.functionalAnalytics;
    }

    public final Analytics getStateAnalytics() {
        return this.stateAnalytics;
    }
}
