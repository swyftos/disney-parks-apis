package com.disney.wdpro.support.acp.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/acp/model/GlimmerH5Links;", "Ljava/io/Serializable;", "knowMoreAbout10thCelebration", "", "<init>", "(Ljava/lang/String;)V", "getKnowMoreAbout10thCelebration", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GlimmerH5Links implements Serializable {

    @SerializedName("glimmerKnowMoreAbout10thCelebration")
    private final String knowMoreAbout10thCelebration;

    /* JADX WARN: Multi-variable type inference failed */
    public GlimmerH5Links() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public GlimmerH5Links(String str) {
        this.knowMoreAbout10thCelebration = str;
    }

    public /* synthetic */ GlimmerH5Links(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ GlimmerH5Links copy$default(GlimmerH5Links glimmerH5Links, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = glimmerH5Links.knowMoreAbout10thCelebration;
        }
        return glimmerH5Links.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKnowMoreAbout10thCelebration() {
        return this.knowMoreAbout10thCelebration;
    }

    public final GlimmerH5Links copy(String knowMoreAbout10thCelebration) {
        return new GlimmerH5Links(knowMoreAbout10thCelebration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GlimmerH5Links) && Intrinsics.areEqual(this.knowMoreAbout10thCelebration, ((GlimmerH5Links) other).knowMoreAbout10thCelebration);
    }

    public final String getKnowMoreAbout10thCelebration() {
        return this.knowMoreAbout10thCelebration;
    }

    public int hashCode() {
        String str = this.knowMoreAbout10thCelebration;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "GlimmerH5Links(knowMoreAbout10thCelebration=" + this.knowMoreAbout10thCelebration + ")";
    }
}
