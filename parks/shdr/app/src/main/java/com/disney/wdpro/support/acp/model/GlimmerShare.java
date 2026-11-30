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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/acp/model/GlimmerShare;", "Ljava/io/Serializable;", "shareFailureText", "", "shareSuccessText", "shareMagicCardText", "shareConstellationCardText", "shareToText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getShareFailureText", "()Ljava/lang/String;", "getShareSuccessText", "getShareMagicCardText", "getShareConstellationCardText", "getShareToText", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GlimmerShare implements Serializable {

    @SerializedName("glimmerShareConstellationCardText")
    private final String shareConstellationCardText;

    @SerializedName("glimmerShareFailureText")
    private final String shareFailureText;

    @SerializedName("glimmerShareMagicCardText")
    private final String shareMagicCardText;

    @SerializedName("glimmerShareSuccessText")
    private final String shareSuccessText;

    @SerializedName("glimmerShareToText")
    private final String shareToText;

    public GlimmerShare() {
        this(null, null, null, null, null, 31, null);
    }

    public GlimmerShare(String str, String str2, String str3, String str4, String str5) {
        this.shareFailureText = str;
        this.shareSuccessText = str2;
        this.shareMagicCardText = str3;
        this.shareConstellationCardText = str4;
        this.shareToText = str5;
    }

    public /* synthetic */ GlimmerShare(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ GlimmerShare copy$default(GlimmerShare glimmerShare, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = glimmerShare.shareFailureText;
        }
        if ((i & 2) != 0) {
            str2 = glimmerShare.shareSuccessText;
        }
        if ((i & 4) != 0) {
            str3 = glimmerShare.shareMagicCardText;
        }
        if ((i & 8) != 0) {
            str4 = glimmerShare.shareConstellationCardText;
        }
        if ((i & 16) != 0) {
            str5 = glimmerShare.shareToText;
        }
        String str6 = str5;
        String str7 = str3;
        return glimmerShare.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShareFailureText() {
        return this.shareFailureText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShareSuccessText() {
        return this.shareSuccessText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShareMagicCardText() {
        return this.shareMagicCardText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShareConstellationCardText() {
        return this.shareConstellationCardText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShareToText() {
        return this.shareToText;
    }

    public final GlimmerShare copy(String shareFailureText, String shareSuccessText, String shareMagicCardText, String shareConstellationCardText, String shareToText) {
        return new GlimmerShare(shareFailureText, shareSuccessText, shareMagicCardText, shareConstellationCardText, shareToText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlimmerShare)) {
            return false;
        }
        GlimmerShare glimmerShare = (GlimmerShare) other;
        return Intrinsics.areEqual(this.shareFailureText, glimmerShare.shareFailureText) && Intrinsics.areEqual(this.shareSuccessText, glimmerShare.shareSuccessText) && Intrinsics.areEqual(this.shareMagicCardText, glimmerShare.shareMagicCardText) && Intrinsics.areEqual(this.shareConstellationCardText, glimmerShare.shareConstellationCardText) && Intrinsics.areEqual(this.shareToText, glimmerShare.shareToText);
    }

    public final String getShareConstellationCardText() {
        return this.shareConstellationCardText;
    }

    public final String getShareFailureText() {
        return this.shareFailureText;
    }

    public final String getShareMagicCardText() {
        return this.shareMagicCardText;
    }

    public final String getShareSuccessText() {
        return this.shareSuccessText;
    }

    public final String getShareToText() {
        return this.shareToText;
    }

    public int hashCode() {
        String str = this.shareFailureText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shareSuccessText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shareMagicCardText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shareConstellationCardText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.shareToText;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "GlimmerShare(shareFailureText=" + this.shareFailureText + ", shareSuccessText=" + this.shareSuccessText + ", shareMagicCardText=" + this.shareMagicCardText + ", shareConstellationCardText=" + this.shareConstellationCardText + ", shareToText=" + this.shareToText + ")";
    }
}
