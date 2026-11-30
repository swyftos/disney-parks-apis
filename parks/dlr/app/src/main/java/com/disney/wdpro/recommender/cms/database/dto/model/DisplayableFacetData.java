package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/DisplayableFacetData;", "", "<init>", "()V", "facetId", "", "getFacetId", "()Ljava/lang/String;", "setFacetId", "(Ljava/lang/String;)V", "priority", "", "getPriority", "()I", "setPriority", "(I)V", "analyticsTag", "getAnalyticsTag", "setAnalyticsTag", "iconKey", "getIconKey", "setIconKey", "titleKey", "getTitleKey", "setTitleKey", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class DisplayableFacetData {

    @NotNull
    public static final String KEY = "displayableFacets";

    @Nullable
    private String analyticsTag;

    @NotNull
    private String facetId = "";

    @Nullable
    private String iconKey;
    private int priority;

    @Nullable
    private String titleKey;

    @Nullable
    public final String getAnalyticsTag() {
        return this.analyticsTag;
    }

    @NotNull
    public final String getFacetId() {
        return this.facetId;
    }

    @Nullable
    public final String getIconKey() {
        return this.iconKey;
    }

    public final int getPriority() {
        return this.priority;
    }

    @Nullable
    public final String getTitleKey() {
        return this.titleKey;
    }

    public final void setAnalyticsTag(@Nullable String str) {
        this.analyticsTag = str;
    }

    public final void setFacetId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.facetId = str;
    }

    public final void setIconKey(@Nullable String str) {
        this.iconKey = str;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setTitleKey(@Nullable String str) {
        this.titleKey = str;
    }
}
