package com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/ProgressData;", "", "<init>", "()V", "animUrl", "", "getAnimUrl", "()Ljava/lang/String;", "setAnimUrl", "(Ljava/lang/String;)V", "barAccessibility", "getBarAccessibility", "setBarAccessibility", "barAnimUrl", "getBarAnimUrl", "setBarAnimUrl", "imageUrl", "getImageUrl", "setImageUrl", "loopAnimUrl", "getLoopAnimUrl", "setLoopAnimUrl", RecommenderThemerConstants.DESCRIPTION, "getDescription", "setDescription", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ProgressData {

    @NotNull
    public static final String KEY = "progress";

    @Nullable
    private String animUrl;

    @Nullable
    private String barAccessibility;

    @Nullable
    private String barAnimUrl;

    @Nullable
    private String description;

    @Nullable
    private String imageUrl;

    @Nullable
    private String loopAnimUrl;

    @Nullable
    public final String getAnimUrl() {
        return this.animUrl;
    }

    @Nullable
    public final String getBarAccessibility() {
        return this.barAccessibility;
    }

    @Nullable
    public final String getBarAnimUrl() {
        return this.barAnimUrl;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final String getLoopAnimUrl() {
        return this.loopAnimUrl;
    }

    public final void setAnimUrl(@Nullable String str) {
        this.animUrl = str;
    }

    public final void setBarAccessibility(@Nullable String str) {
        this.barAccessibility = str;
    }

    public final void setBarAnimUrl(@Nullable String str) {
        this.barAnimUrl = str;
    }

    public final void setDescription(@Nullable String str) {
        this.description = str;
    }

    public final void setImageUrl(@Nullable String str) {
        this.imageUrl = str;
    }

    public final void setLoopAnimUrl(@Nullable String str) {
        this.loopAnimUrl = str;
    }
}
