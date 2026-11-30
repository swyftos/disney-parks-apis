package com.disney.wdpro.support.acp.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\r\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ZootopiaMailBoxSetting;", "Ljava/io/Serializable;", "mailBoxBackground", "", "", "mailBoxSpeciesClaw", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getMailBoxBackground", "()Ljava/util/Map;", "getMailBoxSpeciesClaw", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaMailBoxSetting implements Serializable {
    private final Map<String, String> mailBoxBackground;
    private final Map<String, String> mailBoxSpeciesClaw;

    public ZootopiaMailBoxSetting(Map<String, String> map, Map<String, String> map2) {
        this.mailBoxBackground = map;
        this.mailBoxSpeciesClaw = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZootopiaMailBoxSetting copy$default(ZootopiaMailBoxSetting zootopiaMailBoxSetting, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = zootopiaMailBoxSetting.mailBoxBackground;
        }
        if ((i & 2) != 0) {
            map2 = zootopiaMailBoxSetting.mailBoxSpeciesClaw;
        }
        return zootopiaMailBoxSetting.copy(map, map2);
    }

    public final Map<String, String> component1() {
        return this.mailBoxBackground;
    }

    public final Map<String, String> component2() {
        return this.mailBoxSpeciesClaw;
    }

    public final ZootopiaMailBoxSetting copy(Map<String, String> mailBoxBackground, Map<String, String> mailBoxSpeciesClaw) {
        return new ZootopiaMailBoxSetting(mailBoxBackground, mailBoxSpeciesClaw);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaMailBoxSetting)) {
            return false;
        }
        ZootopiaMailBoxSetting zootopiaMailBoxSetting = (ZootopiaMailBoxSetting) other;
        return Intrinsics.areEqual(this.mailBoxBackground, zootopiaMailBoxSetting.mailBoxBackground) && Intrinsics.areEqual(this.mailBoxSpeciesClaw, zootopiaMailBoxSetting.mailBoxSpeciesClaw);
    }

    public final Map<String, String> getMailBoxBackground() {
        return this.mailBoxBackground;
    }

    public final Map<String, String> getMailBoxSpeciesClaw() {
        return this.mailBoxSpeciesClaw;
    }

    public int hashCode() {
        Map<String, String> map = this.mailBoxBackground;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, String> map2 = this.mailBoxSpeciesClaw;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "ZootopiaMailBoxSetting(mailBoxBackground=" + this.mailBoxBackground + ", mailBoxSpeciesClaw=" + this.mailBoxSpeciesClaw + ")";
    }
}
