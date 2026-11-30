package com.disney.wdpro.support.acp.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ZootopiaShareSetting;", "Ljava/io/Serializable;", "miniprogramID", "", "thumb", "miniThumb", "webpageUrl", "miniprogramType", "shareErrorContent", "zootopiaZTVWechatTitle", "zootopiaZTVWechatImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMiniprogramID", "()Ljava/lang/String;", "getThumb", "getMiniThumb", "getWebpageUrl", "getMiniprogramType", "getShareErrorContent", "getZootopiaZTVWechatTitle", "getZootopiaZTVWechatImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaShareSetting implements Serializable {
    private final String miniThumb;
    private final String miniprogramID;
    private final String miniprogramType;
    private final String shareErrorContent;
    private final String thumb;
    private final String webpageUrl;
    private final String zootopiaZTVWechatImage;
    private final String zootopiaZTVWechatTitle;

    public ZootopiaShareSetting(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.miniprogramID = str;
        this.thumb = str2;
        this.miniThumb = str3;
        this.webpageUrl = str4;
        this.miniprogramType = str5;
        this.shareErrorContent = str6;
        this.zootopiaZTVWechatTitle = str7;
        this.zootopiaZTVWechatImage = str8;
    }

    public static /* synthetic */ ZootopiaShareSetting copy$default(ZootopiaShareSetting zootopiaShareSetting, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaShareSetting.miniprogramID;
        }
        if ((i & 2) != 0) {
            str2 = zootopiaShareSetting.thumb;
        }
        if ((i & 4) != 0) {
            str3 = zootopiaShareSetting.miniThumb;
        }
        if ((i & 8) != 0) {
            str4 = zootopiaShareSetting.webpageUrl;
        }
        if ((i & 16) != 0) {
            str5 = zootopiaShareSetting.miniprogramType;
        }
        if ((i & 32) != 0) {
            str6 = zootopiaShareSetting.shareErrorContent;
        }
        if ((i & 64) != 0) {
            str7 = zootopiaShareSetting.zootopiaZTVWechatTitle;
        }
        if ((i & 128) != 0) {
            str8 = zootopiaShareSetting.zootopiaZTVWechatImage;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return zootopiaShareSetting.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMiniprogramID() {
        return this.miniprogramID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThumb() {
        return this.thumb;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMiniThumb() {
        return this.miniThumb;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWebpageUrl() {
        return this.webpageUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMiniprogramType() {
        return this.miniprogramType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShareErrorContent() {
        return this.shareErrorContent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getZootopiaZTVWechatTitle() {
        return this.zootopiaZTVWechatTitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getZootopiaZTVWechatImage() {
        return this.zootopiaZTVWechatImage;
    }

    public final ZootopiaShareSetting copy(String miniprogramID, String thumb, String miniThumb, String webpageUrl, String miniprogramType, String shareErrorContent, String zootopiaZTVWechatTitle, String zootopiaZTVWechatImage) {
        return new ZootopiaShareSetting(miniprogramID, thumb, miniThumb, webpageUrl, miniprogramType, shareErrorContent, zootopiaZTVWechatTitle, zootopiaZTVWechatImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaShareSetting)) {
            return false;
        }
        ZootopiaShareSetting zootopiaShareSetting = (ZootopiaShareSetting) other;
        return Intrinsics.areEqual(this.miniprogramID, zootopiaShareSetting.miniprogramID) && Intrinsics.areEqual(this.thumb, zootopiaShareSetting.thumb) && Intrinsics.areEqual(this.miniThumb, zootopiaShareSetting.miniThumb) && Intrinsics.areEqual(this.webpageUrl, zootopiaShareSetting.webpageUrl) && Intrinsics.areEqual(this.miniprogramType, zootopiaShareSetting.miniprogramType) && Intrinsics.areEqual(this.shareErrorContent, zootopiaShareSetting.shareErrorContent) && Intrinsics.areEqual(this.zootopiaZTVWechatTitle, zootopiaShareSetting.zootopiaZTVWechatTitle) && Intrinsics.areEqual(this.zootopiaZTVWechatImage, zootopiaShareSetting.zootopiaZTVWechatImage);
    }

    public final String getMiniThumb() {
        return this.miniThumb;
    }

    public final String getMiniprogramID() {
        return this.miniprogramID;
    }

    public final String getMiniprogramType() {
        return this.miniprogramType;
    }

    public final String getShareErrorContent() {
        return this.shareErrorContent;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getWebpageUrl() {
        return this.webpageUrl;
    }

    public final String getZootopiaZTVWechatImage() {
        return this.zootopiaZTVWechatImage;
    }

    public final String getZootopiaZTVWechatTitle() {
        return this.zootopiaZTVWechatTitle;
    }

    public int hashCode() {
        String str = this.miniprogramID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.thumb;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.miniThumb;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.webpageUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.miniprogramType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.shareErrorContent;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.zootopiaZTVWechatTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.zootopiaZTVWechatImage;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "ZootopiaShareSetting(miniprogramID=" + this.miniprogramID + ", thumb=" + this.thumb + ", miniThumb=" + this.miniThumb + ", webpageUrl=" + this.webpageUrl + ", miniprogramType=" + this.miniprogramType + ", shareErrorContent=" + this.shareErrorContent + ", zootopiaZTVWechatTitle=" + this.zootopiaZTVWechatTitle + ", zootopiaZTVWechatImage=" + this.zootopiaZTVWechatImage + ")";
    }
}
