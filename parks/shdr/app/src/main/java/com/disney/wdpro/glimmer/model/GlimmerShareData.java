package com.disney.wdpro.glimmer.model;

import android.content.Context;
import androidx.annotation.Keep;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u0018J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006)"}, d2 = {"Lcom/disney/wdpro/glimmer/model/GlimmerShareData;", "", "scene", "", "type", "imageTypeThumbnails", "imageTypeThumbnailsEn", "imageTypeTitle1Cn", "imageTypeTitle1En", "imageTypeTitle2Cn", "imageTypeTitle2En", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScene", "()Ljava/lang/String;", "getType", "getImageTypeThumbnails", "getImageTypeThumbnailsEn", "getImageTypeTitle1Cn", "getImageTypeTitle1En", "getImageTypeTitle2Cn", "getImageTypeTitle2En", "getImageTypeTitle1", "context", "Landroid/content/Context;", "getImageTypeTitle2", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GlimmerShareData {
    private final String imageTypeThumbnails;
    private final String imageTypeThumbnailsEn;
    private final String imageTypeTitle1Cn;
    private final String imageTypeTitle1En;
    private final String imageTypeTitle2Cn;
    private final String imageTypeTitle2En;
    private final String scene;
    private final String type;

    public GlimmerShareData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.scene = str;
        this.type = str2;
        this.imageTypeThumbnails = str3;
        this.imageTypeThumbnailsEn = str4;
        this.imageTypeTitle1Cn = str5;
        this.imageTypeTitle1En = str6;
        this.imageTypeTitle2Cn = str7;
        this.imageTypeTitle2En = str8;
    }

    public static /* synthetic */ GlimmerShareData copy$default(GlimmerShareData glimmerShareData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = glimmerShareData.scene;
        }
        if ((i & 2) != 0) {
            str2 = glimmerShareData.type;
        }
        if ((i & 4) != 0) {
            str3 = glimmerShareData.imageTypeThumbnails;
        }
        if ((i & 8) != 0) {
            str4 = glimmerShareData.imageTypeThumbnailsEn;
        }
        if ((i & 16) != 0) {
            str5 = glimmerShareData.imageTypeTitle1Cn;
        }
        if ((i & 32) != 0) {
            str6 = glimmerShareData.imageTypeTitle1En;
        }
        if ((i & 64) != 0) {
            str7 = glimmerShareData.imageTypeTitle2Cn;
        }
        if ((i & 128) != 0) {
            str8 = glimmerShareData.imageTypeTitle2En;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return glimmerShareData.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScene() {
        return this.scene;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageTypeThumbnails() {
        return this.imageTypeThumbnails;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageTypeThumbnailsEn() {
        return this.imageTypeThumbnailsEn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImageTypeTitle1Cn() {
        return this.imageTypeTitle1Cn;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImageTypeTitle1En() {
        return this.imageTypeTitle1En;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImageTypeTitle2Cn() {
        return this.imageTypeTitle2Cn;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getImageTypeTitle2En() {
        return this.imageTypeTitle2En;
    }

    public final GlimmerShareData copy(String scene, String type, String imageTypeThumbnails, String imageTypeThumbnailsEn, String imageTypeTitle1Cn, String imageTypeTitle1En, String imageTypeTitle2Cn, String imageTypeTitle2En) {
        return new GlimmerShareData(scene, type, imageTypeThumbnails, imageTypeThumbnailsEn, imageTypeTitle1Cn, imageTypeTitle1En, imageTypeTitle2Cn, imageTypeTitle2En);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlimmerShareData)) {
            return false;
        }
        GlimmerShareData glimmerShareData = (GlimmerShareData) other;
        return Intrinsics.areEqual(this.scene, glimmerShareData.scene) && Intrinsics.areEqual(this.type, glimmerShareData.type) && Intrinsics.areEqual(this.imageTypeThumbnails, glimmerShareData.imageTypeThumbnails) && Intrinsics.areEqual(this.imageTypeThumbnailsEn, glimmerShareData.imageTypeThumbnailsEn) && Intrinsics.areEqual(this.imageTypeTitle1Cn, glimmerShareData.imageTypeTitle1Cn) && Intrinsics.areEqual(this.imageTypeTitle1En, glimmerShareData.imageTypeTitle1En) && Intrinsics.areEqual(this.imageTypeTitle2Cn, glimmerShareData.imageTypeTitle2Cn) && Intrinsics.areEqual(this.imageTypeTitle2En, glimmerShareData.imageTypeTitle2En);
    }

    public final String getImageTypeThumbnails() {
        return this.imageTypeThumbnails;
    }

    public final String getImageTypeThumbnails(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LanguageChangeManager.INSTANCE.isSimpleChinese(context) ? this.imageTypeThumbnails : this.imageTypeThumbnailsEn;
    }

    public final String getImageTypeThumbnailsEn() {
        return this.imageTypeThumbnailsEn;
    }

    public final String getImageTypeTitle1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LanguageChangeManager.INSTANCE.isSimpleChinese(context) ? this.imageTypeTitle1Cn : this.imageTypeTitle1En;
    }

    public final String getImageTypeTitle1Cn() {
        return this.imageTypeTitle1Cn;
    }

    public final String getImageTypeTitle1En() {
        return this.imageTypeTitle1En;
    }

    public final String getImageTypeTitle2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LanguageChangeManager.INSTANCE.isSimpleChinese(context) ? this.imageTypeTitle2Cn : this.imageTypeTitle2En;
    }

    public final String getImageTypeTitle2Cn() {
        return this.imageTypeTitle2Cn;
    }

    public final String getImageTypeTitle2En() {
        return this.imageTypeTitle2En;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.scene;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageTypeThumbnails;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageTypeThumbnailsEn;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.imageTypeTitle1Cn;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.imageTypeTitle1En;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.imageTypeTitle2Cn;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.imageTypeTitle2En;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "GlimmerShareData(scene=" + this.scene + ", type=" + this.type + ", imageTypeThumbnails=" + this.imageTypeThumbnails + ", imageTypeThumbnailsEn=" + this.imageTypeThumbnailsEn + ", imageTypeTitle1Cn=" + this.imageTypeTitle1Cn + ", imageTypeTitle1En=" + this.imageTypeTitle1En + ", imageTypeTitle2Cn=" + this.imageTypeTitle2Cn + ", imageTypeTitle2En=" + this.imageTypeTitle2En + ")";
    }
}
