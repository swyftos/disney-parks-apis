package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;", "", "<init>", "()V", "analytics", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData$Analytics;", "getAnalytics", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData$Analytics;", "deeplink", "", "getDeeplink", "()Ljava/lang/String;", "icon", "getIcon", RecommenderConstants.ID, "getId", "minAppVersion", "getMinAppVersion", "setMinAppVersion", "(Ljava/lang/String;)V", "title", "getTitle", "titleAccessibility", "getTitleAccessibility", "Analytics", "FeatureId", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeniePlusFeaturePeekViewData {

    @Nullable
    private final Analytics analytics;

    @Nullable
    private final String id;

    @Nullable
    private String minAppVersion;

    @NotNull
    private final String deeplink = "";

    @NotNull
    private final String icon = "";

    @NotNull
    private final String title = "";

    @NotNull
    private final String titleAccessibility = "";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData$Analytics;", "", "<init>", "()V", "action", "", "getAction", "()Ljava/lang/String;", "setAction", "(Ljava/lang/String;)V", "contentId", "getContentId", "setContentId", RecommenderThemerConstants.TYPE, "getType", "setType", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Analytics {

        @NotNull
        private String action = "";

        @NotNull
        private String contentId = "";

        @NotNull
        private String type = "";

        @NotNull
        public final String getAction() {
            return this.action;
        }

        @NotNull
        public final String getContentId() {
            return this.contentId;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public final void setAction(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.action = str;
        }

        public final void setContentId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.contentId = str;
        }

        public final void setType(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.type = str;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData$FeatureId;", "", "<init>", "(Ljava/lang/String;I)V", "AUDIO_TOURS", "AUGMENTED_REALITY", "PHOTO_ACCESS", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FeatureId {
        AUDIO_TOURS,
        AUGMENTED_REALITY,
        PHOTO_ACCESS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<FeatureId> getEntries() {
            return $ENTRIES;
        }
    }

    @Nullable
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public final void setMinAppVersion(@Nullable String str) {
        this.minAppVersion = str;
    }
}
