package com.disney.wdpro.support.acp.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ZootopiaARGameSetting;", "Ljava/io/Serializable;", "arGuideUrl", "", "<init>", "(Ljava/lang/String;)V", "getArGuideUrl", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaARGameSetting implements Serializable {
    private final String arGuideUrl;

    public ZootopiaARGameSetting(String str) {
        this.arGuideUrl = str;
    }

    public static /* synthetic */ ZootopiaARGameSetting copy$default(ZootopiaARGameSetting zootopiaARGameSetting, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaARGameSetting.arGuideUrl;
        }
        return zootopiaARGameSetting.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getArGuideUrl() {
        return this.arGuideUrl;
    }

    public final ZootopiaARGameSetting copy(String arGuideUrl) {
        return new ZootopiaARGameSetting(arGuideUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ZootopiaARGameSetting) && Intrinsics.areEqual(this.arGuideUrl, ((ZootopiaARGameSetting) other).arGuideUrl);
    }

    public final String getArGuideUrl() {
        return this.arGuideUrl;
    }

    public int hashCode() {
        String str = this.arGuideUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "ZootopiaARGameSetting(arGuideUrl=" + this.arGuideUrl + ")";
    }
}
