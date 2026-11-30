package com.disney.wdpro.smed_ui.service.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;", "Ljava/io/Serializable;", "iconCode", "", "enableDynamicCode", "", "<init>", "(Ljava/lang/String;Z)V", "getIconCode", "()Ljava/lang/String;", "getEnableDynamicCode", "()Z", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SmedQrcodeConfig implements Serializable {
    private final boolean enableDynamicCode;
    private final String iconCode;

    public SmedQrcodeConfig(String str, boolean z) {
        this.iconCode = str;
        this.enableDynamicCode = z;
    }

    public /* synthetic */ SmedQrcodeConfig(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, z);
    }

    public static /* synthetic */ SmedQrcodeConfig copy$default(SmedQrcodeConfig smedQrcodeConfig, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = smedQrcodeConfig.iconCode;
        }
        if ((i & 2) != 0) {
            z = smedQrcodeConfig.enableDynamicCode;
        }
        return smedQrcodeConfig.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIconCode() {
        return this.iconCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnableDynamicCode() {
        return this.enableDynamicCode;
    }

    public final SmedQrcodeConfig copy(String iconCode, boolean enableDynamicCode) {
        return new SmedQrcodeConfig(iconCode, enableDynamicCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmedQrcodeConfig)) {
            return false;
        }
        SmedQrcodeConfig smedQrcodeConfig = (SmedQrcodeConfig) other;
        return Intrinsics.areEqual(this.iconCode, smedQrcodeConfig.iconCode) && this.enableDynamicCode == smedQrcodeConfig.enableDynamicCode;
    }

    public final boolean getEnableDynamicCode() {
        return this.enableDynamicCode;
    }

    public final String getIconCode() {
        return this.iconCode;
    }

    public int hashCode() {
        String str = this.iconCode;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.enableDynamicCode);
    }

    public String toString() {
        return "SmedQrcodeConfig(iconCode=" + this.iconCode + ", enableDynamicCode=" + this.enableDynamicCode + ")";
    }
}
