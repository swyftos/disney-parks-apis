package com.disney.wdpro.glimmer.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/glimmer/model/IntroVideoData;", "", "videoCnUrl", "", "videoEnUrl", "imageCnUrl", "imageEnUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVideoCnUrl", "()Ljava/lang/String;", "getVideoEnUrl", "getImageCnUrl", "getImageEnUrl", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IntroVideoData {
    private final String imageCnUrl;
    private final String imageEnUrl;
    private final String videoCnUrl;
    private final String videoEnUrl;

    public IntroVideoData(String str, String str2, String str3, String str4) {
        this.videoCnUrl = str;
        this.videoEnUrl = str2;
        this.imageCnUrl = str3;
        this.imageEnUrl = str4;
    }

    public static /* synthetic */ IntroVideoData copy$default(IntroVideoData introVideoData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = introVideoData.videoCnUrl;
        }
        if ((i & 2) != 0) {
            str2 = introVideoData.videoEnUrl;
        }
        if ((i & 4) != 0) {
            str3 = introVideoData.imageCnUrl;
        }
        if ((i & 8) != 0) {
            str4 = introVideoData.imageEnUrl;
        }
        return introVideoData.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVideoCnUrl() {
        return this.videoCnUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVideoEnUrl() {
        return this.videoEnUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageCnUrl() {
        return this.imageCnUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageEnUrl() {
        return this.imageEnUrl;
    }

    public final IntroVideoData copy(String videoCnUrl, String videoEnUrl, String imageCnUrl, String imageEnUrl) {
        return new IntroVideoData(videoCnUrl, videoEnUrl, imageCnUrl, imageEnUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntroVideoData)) {
            return false;
        }
        IntroVideoData introVideoData = (IntroVideoData) other;
        return Intrinsics.areEqual(this.videoCnUrl, introVideoData.videoCnUrl) && Intrinsics.areEqual(this.videoEnUrl, introVideoData.videoEnUrl) && Intrinsics.areEqual(this.imageCnUrl, introVideoData.imageCnUrl) && Intrinsics.areEqual(this.imageEnUrl, introVideoData.imageEnUrl);
    }

    public final String getImageCnUrl() {
        return this.imageCnUrl;
    }

    public final String getImageEnUrl() {
        return this.imageEnUrl;
    }

    public final String getVideoCnUrl() {
        return this.videoCnUrl;
    }

    public final String getVideoEnUrl() {
        return this.videoEnUrl;
    }

    public int hashCode() {
        String str = this.videoCnUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.videoEnUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageCnUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageEnUrl;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "IntroVideoData(videoCnUrl=" + this.videoCnUrl + ", videoEnUrl=" + this.videoEnUrl + ", imageCnUrl=" + this.imageCnUrl + ", imageEnUrl=" + this.imageEnUrl + ")";
    }
}
