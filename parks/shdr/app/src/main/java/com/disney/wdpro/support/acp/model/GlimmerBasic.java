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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/acp/model/GlimmerBasic;", "Ljava/io/Serializable;", "loadingText", "", "loadingImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLoadingText", "()Ljava/lang/String;", "getLoadingImage", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GlimmerBasic implements Serializable {

    @SerializedName("glimmerLoadingImage")
    private final String loadingImage;

    @SerializedName("glimmerLoadingText")
    private final String loadingText;

    /* JADX WARN: Multi-variable type inference failed */
    public GlimmerBasic() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public GlimmerBasic(String str, String str2) {
        this.loadingText = str;
        this.loadingImage = str2;
    }

    public /* synthetic */ GlimmerBasic(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ GlimmerBasic copy$default(GlimmerBasic glimmerBasic, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = glimmerBasic.loadingText;
        }
        if ((i & 2) != 0) {
            str2 = glimmerBasic.loadingImage;
        }
        return glimmerBasic.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLoadingText() {
        return this.loadingText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLoadingImage() {
        return this.loadingImage;
    }

    public final GlimmerBasic copy(String loadingText, String loadingImage) {
        return new GlimmerBasic(loadingText, loadingImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlimmerBasic)) {
            return false;
        }
        GlimmerBasic glimmerBasic = (GlimmerBasic) other;
        return Intrinsics.areEqual(this.loadingText, glimmerBasic.loadingText) && Intrinsics.areEqual(this.loadingImage, glimmerBasic.loadingImage);
    }

    public final String getLoadingImage() {
        return this.loadingImage;
    }

    public final String getLoadingText() {
        return this.loadingText;
    }

    public int hashCode() {
        String str = this.loadingText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.loadingImage;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GlimmerBasic(loadingText=" + this.loadingText + ", loadingImage=" + this.loadingImage + ")";
    }
}
