package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R\u001a\u0010,\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0007\"\u0004\b.\u0010\t¨\u00060"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;", "Ljava/io/Serializable;", "<init>", "()V", "endGradientColor", "", "getEndGradientColor", "()Ljava/lang/String;", "setEndGradientColor", "(Ljava/lang/String;)V", "facilityId", "getFacilityId", "setFacilityId", "headerIcon", "getHeaderIcon", "setHeaderIcon", "hoursColor", "getHoursColor", "setHoursColor", "locationIcon", "getLocationIcon", "setLocationIcon", "parkName", "getParkName", "setParkName", "priority", "", "getPriority", "()I", "setPriority", "(I)V", "startGradientColor", "getStartGradientColor", "setStartGradientColor", "thumbnailUrl", "getThumbnailUrl", "setThumbnailUrl", "isVQEnabled", "", "()Z", "setVQEnabled", "(Z)V", "isEAEnabled", "setEAEnabled", "cmeParkPassId", "getCmeParkPassId", "setCmeParkPassId", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ParkHeaderData implements Serializable {

    @NotNull
    public static final String KEY = "parkHeader";
    private boolean isEAEnabled;
    private boolean isVQEnabled;

    @NotNull
    private String endGradientColor = "";

    @NotNull
    private String facilityId = "";

    @NotNull
    private String headerIcon = "";

    @NotNull
    private String hoursColor = "";

    @NotNull
    private String locationIcon = "";

    @NotNull
    private String parkName = "";
    private int priority = -1;

    @NotNull
    private String startGradientColor = "";

    @NotNull
    private String thumbnailUrl = "";

    @NotNull
    private String cmeParkPassId = "";

    @NotNull
    public final String getCmeParkPassId() {
        return this.cmeParkPassId;
    }

    @NotNull
    public final String getEndGradientColor() {
        return this.endGradientColor;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    public final String getHoursColor() {
        return this.hoursColor;
    }

    @NotNull
    public final String getLocationIcon() {
        return this.locationIcon;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    public final int getPriority() {
        return this.priority;
    }

    @NotNull
    public final String getStartGradientColor() {
        return this.startGradientColor;
    }

    @NotNull
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: isEAEnabled, reason: from getter */
    public final boolean getIsEAEnabled() {
        return this.isEAEnabled;
    }

    /* JADX INFO: renamed from: isVQEnabled, reason: from getter */
    public final boolean getIsVQEnabled() {
        return this.isVQEnabled;
    }

    public final void setCmeParkPassId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cmeParkPassId = str;
    }

    public final void setEAEnabled(boolean z) {
        this.isEAEnabled = z;
    }

    public final void setEndGradientColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endGradientColor = str;
    }

    public final void setFacilityId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.facilityId = str;
    }

    public final void setHeaderIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerIcon = str;
    }

    public final void setHoursColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hoursColor = str;
    }

    public final void setLocationIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.locationIcon = str;
    }

    public final void setParkName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkName = str;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setStartGradientColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.startGradientColor = str;
    }

    public final void setThumbnailUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.thumbnailUrl = str;
    }

    public final void setVQEnabled(boolean z) {
        this.isVQEnabled = z;
    }
}
