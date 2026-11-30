package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR*\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011j\u0002`\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011j\u0002`\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\tR\u001a\u0010\u001e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0007\"\u0004\b \u0010\tR\u001a\u0010!\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0007\"\u0004\b#\u0010\tR\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\tR\u001a\u0010-\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u0010\tR\u001a\u00100\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0007\"\u0004\b2\u0010\tR\u001a\u00103\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00105\"\u0004\b9\u00107R\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001a\u0010@\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\t¨\u0006D"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryParkHeaderData;", "", "<init>", "()V", "endGradientColor", "", "getEndGradientColor", "()Ljava/lang/String;", "setEndGradientColor", "(Ljava/lang/String;)V", "facilityId", "getFacilityId", "setFacilityId", "headerIcon", "getHeaderIcon", "setHeaderIcon", "headerGraphic", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "getHeaderGraphic", "()Ljava/util/Map;", "setHeaderGraphic", "(Ljava/util/Map;)V", "headerImage", "getHeaderImage", "setHeaderImage", "hoursColor", "getHoursColor", "setHoursColor", "locationIcon", "getLocationIcon", "setLocationIcon", "parkName", "getParkName", "setParkName", "priority", "", "getPriority", "()I", "setPriority", "(I)V", "ppDashboardImageUrl", "getPpDashboardImageUrl", "setPpDashboardImageUrl", "startGradientColor", "getStartGradientColor", "setStartGradientColor", "thumbnailUrl", "getThumbnailUrl", "setThumbnailUrl", "isVQEnabled", "", "()Z", "setVQEnabled", "(Z)V", "isEAEnabled", "setEAEnabled", "cmeParkPassId", "getCmeParkPassId", "setCmeParkPassId", "bgStartGradientColor", "getBgStartGradientColor", "setBgStartGradientColor", "bgEndGradientColor", "getBgEndGradientColor", "setBgEndGradientColor", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ItineraryParkHeaderData {

    @NotNull
    public static final String KEY = "parkHeader";
    private boolean isEAEnabled;
    private boolean isVQEnabled;
    private int priority;

    @NotNull
    private String endGradientColor = "";

    @NotNull
    private String facilityId = "";

    @NotNull
    private String headerIcon = "";

    @NotNull
    private Map<String, MediaFileData> headerGraphic = MapsKt.emptyMap();

    @NotNull
    private Map<String, MediaFileData> headerImage = MapsKt.emptyMap();

    @NotNull
    private String hoursColor = "";

    @NotNull
    private String locationIcon = "";

    @NotNull
    private String parkName = "";

    @NotNull
    private String ppDashboardImageUrl = "";

    @NotNull
    private String startGradientColor = "";

    @NotNull
    private String thumbnailUrl = "";

    @NotNull
    private String cmeParkPassId = "";

    @NotNull
    private String bgStartGradientColor = "";

    @NotNull
    private String bgEndGradientColor = "";

    @NotNull
    public final String getBgEndGradientColor() {
        return this.bgEndGradientColor;
    }

    @NotNull
    public final String getBgStartGradientColor() {
        return this.bgStartGradientColor;
    }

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
    public final Map<String, MediaFileData> getHeaderGraphic() {
        return this.headerGraphic;
    }

    @NotNull
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    public final Map<String, MediaFileData> getHeaderImage() {
        return this.headerImage;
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

    @NotNull
    public final String getPpDashboardImageUrl() {
        return this.ppDashboardImageUrl;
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

    public final void setBgEndGradientColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bgEndGradientColor = str;
    }

    public final void setBgStartGradientColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bgStartGradientColor = str;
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

    public final void setHeaderGraphic(@NotNull Map<String, MediaFileData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.headerGraphic = map;
    }

    public final void setHeaderIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerIcon = str;
    }

    public final void setHeaderImage(@NotNull Map<String, MediaFileData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.headerImage = map;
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

    public final void setPpDashboardImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ppDashboardImageUrl = str;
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
