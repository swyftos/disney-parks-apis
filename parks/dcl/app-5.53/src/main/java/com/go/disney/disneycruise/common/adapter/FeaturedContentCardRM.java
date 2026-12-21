package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FeaturedContentCardRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001:\u0001$B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "categoryLabel", "title", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/common/model/ActionEvent;", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM$CardType;", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/Media;Lcom/go/disney/disneycruise/common/model/ActionEvent;Lcom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM$CardType;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCategoryLabel", "getTitle", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "getMedia", "()Lcom/go/disney/disneycruise/common/model/sdui/Media;", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getAction", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "Lcom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM$CardType;", "getType", "()Lcom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM$CardType;", "CardType", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FeaturedContentCardRM implements RecyclerViewType {
    private final ActionEvent action;
    private final String categoryLabel;
    private final Media media;
    private final String title;
    private final CardType type;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeaturedContentCardRM)) {
            return false;
        }
        FeaturedContentCardRM featuredContentCardRM = (FeaturedContentCardRM) other;
        return Intrinsics.areEqual(this.categoryLabel, featuredContentCardRM.categoryLabel) && Intrinsics.areEqual(this.title, featuredContentCardRM.title) && Intrinsics.areEqual(this.media, featuredContentCardRM.media) && Intrinsics.areEqual(this.action, featuredContentCardRM.action) && this.type == featuredContentCardRM.type;
    }

    public int getViewType() {
        return 163;
    }

    public int hashCode() {
        String str = this.categoryLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Media media = this.media;
        int iHashCode3 = (iHashCode2 + (media == null ? 0 : media.hashCode())) * 31;
        ActionEvent actionEvent = this.action;
        int iHashCode4 = (iHashCode3 + (actionEvent == null ? 0 : actionEvent.hashCode())) * 31;
        CardType cardType = this.type;
        return iHashCode4 + (cardType != null ? cardType.hashCode() : 0);
    }

    public String toString() {
        return "FeaturedContentCardRM(categoryLabel=" + this.categoryLabel + ", title=" + this.title + ", media=" + this.media + ", action=" + this.action + ", type=" + this.type + ')';
    }

    public FeaturedContentCardRM(String str, String str2, Media media, ActionEvent actionEvent, CardType cardType) {
        this.categoryLabel = str;
        this.title = str2;
        this.media = media;
        this.action = actionEvent;
        this.type = cardType;
    }

    public final String getCategoryLabel() {
        return this.categoryLabel;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final ActionEvent getAction() {
        return this.action;
    }

    public final CardType getType() {
        return this.type;
    }

    /* JADX INFO: compiled from: FeaturedContentCardRM.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM$CardType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "LARGE", "MEDIUM", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum CardType {
        LARGE("large"),
        MEDIUM("medium");

        private final String type;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        CardType(String str) {
            this.type = str;
        }

        public final String getType() {
            return this.type;
        }

        /* JADX INFO: compiled from: FeaturedContentCardRM.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM$CardType$Companion;", "", "<init>", "()V", "getType", "Lcom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM$CardType;", "type", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @SourceDebugExtension({"SMAP\nFeaturedContentCardRM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeaturedContentCardRM.kt\ncom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM$CardType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,33:1\n1310#2,2:34\n*S KotlinDebug\n*F\n+ 1 FeaturedContentCardRM.kt\ncom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM$CardType$Companion\n*L\n28#1:34,2\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final CardType getType(String type) {
                for (CardType cardType : CardType.values()) {
                    if (Intrinsics.areEqual(cardType.getType(), type)) {
                        return cardType;
                    }
                }
                return null;
            }
        }
    }
}
