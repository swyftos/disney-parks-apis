package com.disney.wdpro.zootopia_ui_lib.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/SpeciesUniqueInfo;", "Ljava/io/Serializable;", "speciesImageUrl", "", "speciesType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSpeciesImageUrl", "()Ljava/lang/String;", "getSpeciesType", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SpeciesUniqueInfo implements Serializable {
    private final String speciesImageUrl;
    private final String speciesType;

    public SpeciesUniqueInfo(String str, String str2) {
        this.speciesImageUrl = str;
        this.speciesType = str2;
    }

    public static /* synthetic */ SpeciesUniqueInfo copy$default(SpeciesUniqueInfo speciesUniqueInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = speciesUniqueInfo.speciesImageUrl;
        }
        if ((i & 2) != 0) {
            str2 = speciesUniqueInfo.speciesType;
        }
        return speciesUniqueInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSpeciesImageUrl() {
        return this.speciesImageUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSpeciesType() {
        return this.speciesType;
    }

    public final SpeciesUniqueInfo copy(String speciesImageUrl, String speciesType) {
        return new SpeciesUniqueInfo(speciesImageUrl, speciesType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeciesUniqueInfo)) {
            return false;
        }
        SpeciesUniqueInfo speciesUniqueInfo = (SpeciesUniqueInfo) other;
        return Intrinsics.areEqual(this.speciesImageUrl, speciesUniqueInfo.speciesImageUrl) && Intrinsics.areEqual(this.speciesType, speciesUniqueInfo.speciesType);
    }

    public final String getSpeciesImageUrl() {
        return this.speciesImageUrl;
    }

    public final String getSpeciesType() {
        return this.speciesType;
    }

    public int hashCode() {
        String str = this.speciesImageUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.speciesType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SpeciesUniqueInfo(speciesImageUrl=" + this.speciesImageUrl + ", speciesType=" + this.speciesType + ")";
    }
}
