package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000fR\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\t¨\u00068"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperienceCategoryData;", "", "<init>", "()V", "analyticsTag", "", "getAnalyticsTag", "()Ljava/lang/String;", "setAnalyticsTag", "(Ljava/lang/String;)V", "containsSelections", "", "getContainsSelections", "()Z", "setContainsSelections", "(Z)V", "entityType", "getEntityType", "setEntityType", "entityTypes", "", "getEntityTypes", "()Ljava/util/List;", "setEntityTypes", "(Ljava/util/List;)V", "facetId", "getFacetId", "setFacetId", "includeVirtualQueue", "getIncludeVirtualQueue", "setIncludeVirtualQueue", "icon", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "getIcon", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "setIcon", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;)V", "onlyVirtualQueue", "getOnlyVirtualQueue", "setOnlyVirtualQueue", "priority", "", "getPriority", "()I", "setPriority", "(I)V", "tabTitle", "getTabTitle", "setTabTitle", "selectionLimit", "getSelectionLimit", "setSelectionLimit", "title", "getTitle", "setTitle", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ExperienceCategoryData {

    @NotNull
    public static final String KEY = "categories";
    private boolean containsSelections;

    @Nullable
    private String entityType;

    @Nullable
    private List<String> entityTypes;

    @Nullable
    private String facetId;
    private boolean includeVirtualQueue;
    private boolean onlyVirtualQueue;
    private int priority;

    @NotNull
    private String analyticsTag = "";

    @NotNull
    private MediaFileData icon = new MediaFileData();

    @NotNull
    private String tabTitle = "";
    private int selectionLimit = 8;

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

    @Nullable
    public final List<String> getEntityTypes() {
        return this.entityTypes;
    }

    @Nullable
    public final String getFacetId() {
        return this.facetId;
    }

    @NotNull
    public final MediaFileData getIcon() {
        return this.icon;
    }

    public final boolean getIncludeVirtualQueue() {
        return this.includeVirtualQueue;
    }

    public final boolean getOnlyVirtualQueue() {
        return this.onlyVirtualQueue;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getSelectionLimit() {
        return this.selectionLimit;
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

    public final void setEntityTypes(@Nullable List<String> list) {
        this.entityTypes = list;
    }

    public final void setFacetId(@Nullable String str) {
        this.facetId = str;
    }

    public final void setIcon(@NotNull MediaFileData mediaFileData) {
        Intrinsics.checkNotNullParameter(mediaFileData, "<set-?>");
        this.icon = mediaFileData;
    }

    public final void setIncludeVirtualQueue(boolean z) {
        this.includeVirtualQueue = z;
    }

    public final void setOnlyVirtualQueue(boolean z) {
        this.onlyVirtualQueue = z;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setSelectionLimit(int i) {
        this.selectionLimit = i;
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
