package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/AnalyticBannerData;", "", "<init>", "()V", "conflict", "", "getConflict", "()Ljava/lang/String;", "setConflict", "(Ljava/lang/String;)V", "module", "getModule", "setModule", RecommenderThemerConstants.TYPE, "getType", "setType", "title", "getTitle", "setTitle", "contentId", "getContentId", "setContentId", "events", "getEvents", "setEvents", "slist1Template", "getSlist1Template", "setSlist1Template", "productListTemplate", "getProductListTemplate", "setProductListTemplate", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class AnalyticBannerData {

    @Nullable
    private String contentId;

    @Nullable
    private String events;

    @Nullable
    private String productListTemplate;

    @Nullable
    private String slist1Template;

    @Nullable
    private String title;

    @NotNull
    private String conflict = "";

    @NotNull
    private String module = "";

    @NotNull
    private String type = "";

    @NotNull
    public final String getConflict() {
        return this.conflict;
    }

    @Nullable
    public final String getContentId() {
        return this.contentId;
    }

    @Nullable
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final String getModule() {
        return this.module;
    }

    @Nullable
    public final String getProductListTemplate() {
        return this.productListTemplate;
    }

    @Nullable
    public final String getSlist1Template() {
        return this.slist1Template;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setConflict(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflict = str;
    }

    public final void setContentId(@Nullable String str) {
        this.contentId = str;
    }

    public final void setEvents(@Nullable String str) {
        this.events = str;
    }

    public final void setModule(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.module = str;
    }

    public final void setProductListTemplate(@Nullable String str) {
        this.productListTemplate = str;
    }

    public final void setSlist1Template(@Nullable String str) {
        this.slist1Template = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
