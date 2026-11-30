package com.disney.wdpro.recommender.cms.virtual_queue_content;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueStatusContent;", "", "message", "", "icon", "placeholder", "Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueStatusContent$RecommenderPlaceholder;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueStatusContent$RecommenderPlaceholder;)V", "getMessage", "()Ljava/lang/String;", "getIcon", "getPlaceholder", "()Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueStatusContent$RecommenderPlaceholder;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RecommenderPlaceholder", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderVirtualQueueStatusContent {

    @Nullable
    private final String icon;

    @Nullable
    private final String message;

    @Nullable
    private final RecommenderPlaceholder placeholder;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/virtual_queue_content/RecommenderVirtualQueueStatusContent$RecommenderPlaceholder;", "", RecommenderThemerConstants.TEXT, "", "deeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getDeeplink", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RecommenderPlaceholder {

        @NotNull
        private final String deeplink;

        @NotNull
        private final String text;

        public RecommenderPlaceholder(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, RecommenderThemerConstants.TEXT);
            Intrinsics.checkNotNullParameter(str2, "deeplink");
            this.text = str;
            this.deeplink = str2;
        }

        public static /* synthetic */ RecommenderPlaceholder copy$default(RecommenderPlaceholder recommenderPlaceholder, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recommenderPlaceholder.text;
            }
            if ((i & 2) != 0) {
                str2 = recommenderPlaceholder.deeplink;
            }
            return recommenderPlaceholder.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        public final RecommenderPlaceholder copy(@NotNull String text, @NotNull String deeplink) {
            Intrinsics.checkNotNullParameter(text, RecommenderThemerConstants.TEXT);
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            return new RecommenderPlaceholder(text, deeplink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommenderPlaceholder)) {
                return false;
            }
            RecommenderPlaceholder recommenderPlaceholder = (RecommenderPlaceholder) other;
            return Intrinsics.areEqual(this.text, recommenderPlaceholder.text) && Intrinsics.areEqual(this.deeplink, recommenderPlaceholder.deeplink);
        }

        @NotNull
        public final String getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.deeplink.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommenderPlaceholder(text=" + this.text + ", deeplink=" + this.deeplink + ")";
        }
    }

    public RecommenderVirtualQueueStatusContent(@Nullable String str, @Nullable String str2, @Nullable RecommenderPlaceholder recommenderPlaceholder) {
        this.message = str;
        this.icon = str2;
        this.placeholder = recommenderPlaceholder;
    }

    public static /* synthetic */ RecommenderVirtualQueueStatusContent copy$default(RecommenderVirtualQueueStatusContent recommenderVirtualQueueStatusContent, String str, String str2, RecommenderPlaceholder recommenderPlaceholder, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderVirtualQueueStatusContent.message;
        }
        if ((i & 2) != 0) {
            str2 = recommenderVirtualQueueStatusContent.icon;
        }
        if ((i & 4) != 0) {
            recommenderPlaceholder = recommenderVirtualQueueStatusContent.placeholder;
        }
        return recommenderVirtualQueueStatusContent.copy(str, str2, recommenderPlaceholder);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RecommenderPlaceholder getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    public final RecommenderVirtualQueueStatusContent copy(@Nullable String message, @Nullable String icon, @Nullable RecommenderPlaceholder placeholder) {
        return new RecommenderVirtualQueueStatusContent(message, icon, placeholder);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderVirtualQueueStatusContent)) {
            return false;
        }
        RecommenderVirtualQueueStatusContent recommenderVirtualQueueStatusContent = (RecommenderVirtualQueueStatusContent) other;
        return Intrinsics.areEqual(this.message, recommenderVirtualQueueStatusContent.message) && Intrinsics.areEqual(this.icon, recommenderVirtualQueueStatusContent.icon) && Intrinsics.areEqual(this.placeholder, recommenderVirtualQueueStatusContent.placeholder);
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final RecommenderPlaceholder getPlaceholder() {
        return this.placeholder;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RecommenderPlaceholder recommenderPlaceholder = this.placeholder;
        return iHashCode2 + (recommenderPlaceholder != null ? recommenderPlaceholder.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderVirtualQueueStatusContent(message=" + this.message + ", icon=" + this.icon + ", placeholder=" + this.placeholder + ")";
    }

    public /* synthetic */ RecommenderVirtualQueueStatusContent(String str, String str2, RecommenderPlaceholder recommenderPlaceholder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : recommenderPlaceholder);
    }
}
