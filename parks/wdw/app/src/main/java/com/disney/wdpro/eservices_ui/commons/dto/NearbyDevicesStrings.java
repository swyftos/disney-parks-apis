package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/NearbyDevicesStrings;", "", ResortConfigurationModel.ENABLE_NEARBY_DEVICES_BUTTON_KEY, "", ResortConfigurationModel.ENABLE_NEARBY_DEVICES_BUTTON_ACCESSIBILITY_KEY, ResortConfigurationModel.ENABLE_NEARBY_DEVICES_DESCRIPTION_KEY, ResortConfigurationModel.ENABLE_NEARBY_DEVICES_STATUS_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnableNearbyDevicesButton", "()Ljava/lang/String;", "getEnableNearbyDevicesButtonAccessibility", "getEnableNearbyDevicesDescription", "getEnableNearbyDevicesStatus", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class NearbyDevicesStrings {

    @Nullable
    private final String enableNearbyDevicesButton;

    @Nullable
    private final String enableNearbyDevicesButtonAccessibility;

    @Nullable
    private final String enableNearbyDevicesDescription;

    @Nullable
    private final String enableNearbyDevicesStatus;

    public NearbyDevicesStrings(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.enableNearbyDevicesButton = str;
        this.enableNearbyDevicesButtonAccessibility = str2;
        this.enableNearbyDevicesDescription = str3;
        this.enableNearbyDevicesStatus = str4;
    }

    @Nullable
    public String getEnableNearbyDevicesButton() {
        return this.enableNearbyDevicesButton;
    }

    @Nullable
    public String getEnableNearbyDevicesButtonAccessibility() {
        return this.enableNearbyDevicesButtonAccessibility;
    }

    @Nullable
    public String getEnableNearbyDevicesDescription() {
        return this.enableNearbyDevicesDescription;
    }

    @Nullable
    public String getEnableNearbyDevicesStatus() {
        return this.enableNearbyDevicesStatus;
    }
}
