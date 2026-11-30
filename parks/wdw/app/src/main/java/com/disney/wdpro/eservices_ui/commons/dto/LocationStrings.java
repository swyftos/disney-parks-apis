package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/LocationStrings;", "", ResortConfigurationModel.ENABLE_LOCATION_BUTTON_KEY, "", ResortConfigurationModel.ENABLE_LOCATION_BUTTON_ACCESSIBILITY_KEY, ResortConfigurationModel.ENABLE_LOCATION_DESCRIPTION_KEY, ResortConfigurationModel.ENABLE_LOCATION_STATUS_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnableLocationButton", "()Ljava/lang/String;", "getEnableLocationButtonAccessibility", "getEnableLocationDescription", "getEnableLocationStatus", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class LocationStrings {

    @Nullable
    private final String enableLocationButton;

    @Nullable
    private final String enableLocationButtonAccessibility;

    @Nullable
    private final String enableLocationDescription;

    @Nullable
    private final String enableLocationStatus;

    public LocationStrings(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.enableLocationButton = str;
        this.enableLocationButtonAccessibility = str2;
        this.enableLocationDescription = str3;
        this.enableLocationStatus = str4;
    }

    @Nullable
    public String getEnableLocationButton() {
        return this.enableLocationButton;
    }

    @Nullable
    public String getEnableLocationButtonAccessibility() {
        return this.enableLocationButtonAccessibility;
    }

    @Nullable
    public String getEnableLocationDescription() {
        return this.enableLocationDescription;
    }

    @Nullable
    public String getEnableLocationStatus() {
        return this.enableLocationStatus;
    }
}
