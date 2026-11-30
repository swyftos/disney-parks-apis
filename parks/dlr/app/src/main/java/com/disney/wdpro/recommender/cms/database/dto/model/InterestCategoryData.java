package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\t¨\u0006)"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/InterestCategoryData;", "", "<init>", "()V", "analyticsTag", "", "getAnalyticsTag", "()Ljava/lang/String;", "setAnalyticsTag", "(Ljava/lang/String;)V", "containsSelections", "", "getContainsSelections", "()Z", "setContainsSelections", "(Z)V", "entityType", "getEntityType", "setEntityType", RecommenderConstants.ID, "getId", "setId", "icon", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "getIcon", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "setIcon", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;)V", "priority", "", "getPriority", "()I", "setPriority", "(I)V", "tabTitle", "getTabTitle", "setTabTitle", "title", "getTitle", "setTitle", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class InterestCategoryData {

    @NotNull
    public static final String KEY = "interestCategories";
    private boolean containsSelections;

    @Nullable
    private String entityType;
    private int priority;

    @NotNull
    private String analyticsTag = "";

    @NotNull
    private String id = "";

    @NotNull
    private MediaFileData icon = new MediaFileData();

    @NotNull
    private String tabTitle = "";

    @NotNull
    private String title = "";

    @NotNull
    public final String getAnalyticsTag() {
        return this.analyticsTag;
    }

    public final boolean getContainsSelections() {
        return this.containsSelections;
    }

    @Nullable
    public final String getEntityType() {
        return this.entityType;
    }

    @NotNull
    public final MediaFileData getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getPriority() {
        return this.priority;
    }

    @NotNull
    public final String getTabTitle() {
        return this.tabTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setAnalyticsTag(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.analyticsTag = str;
    }

    public final void setContainsSelections(boolean z) {
        this.containsSelections = z;
    }

    public final void setEntityType(@Nullable String str) {
        this.entityType = str;
    }

    public final void setIcon(@NotNull MediaFileData mediaFileData) {
        Intrinsics.checkNotNullParameter(mediaFileData, "<set-?>");
        this.icon = mediaFileData;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setTabTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabTitle = str;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
