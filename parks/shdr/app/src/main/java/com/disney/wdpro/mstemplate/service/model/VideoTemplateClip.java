package com.disney.wdpro.mstemplate.service.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClip;", "", "fileOriginName", "", "fileMimeType", "fileData", "order", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getFileOriginName", "()Ljava/lang/String;", "setFileOriginName", "(Ljava/lang/String;)V", "getFileMimeType", "setFileMimeType", "getFileData", "setFileData", "getOrder", "()I", "setOrder", "(I)V", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VideoTemplateClip {
    private String fileData;
    private String fileMimeType;
    private String fileOriginName;
    private int order;

    public VideoTemplateClip(String fileOriginName, String fileMimeType, String fileData, int i) {
        Intrinsics.checkNotNullParameter(fileOriginName, "fileOriginName");
        Intrinsics.checkNotNullParameter(fileMimeType, "fileMimeType");
        Intrinsics.checkNotNullParameter(fileData, "fileData");
        this.fileOriginName = fileOriginName;
        this.fileMimeType = fileMimeType;
        this.fileData = fileData;
        this.order = i;
    }

    public static /* synthetic */ VideoTemplateClip copy$default(VideoTemplateClip videoTemplateClip, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = videoTemplateClip.fileOriginName;
        }
        if ((i2 & 2) != 0) {
            str2 = videoTemplateClip.fileMimeType;
        }
        if ((i2 & 4) != 0) {
            str3 = videoTemplateClip.fileData;
        }
        if ((i2 & 8) != 0) {
            i = videoTemplateClip.order;
        }
        return videoTemplateClip.copy(str, str2, str3, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileOriginName() {
        return this.fileOriginName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFileMimeType() {
        return this.fileMimeType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileData() {
        return this.fileData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    public final VideoTemplateClip copy(String fileOriginName, String fileMimeType, String fileData, int order) {
        Intrinsics.checkNotNullParameter(fileOriginName, "fileOriginName");
        Intrinsics.checkNotNullParameter(fileMimeType, "fileMimeType");
        Intrinsics.checkNotNullParameter(fileData, "fileData");
        return new VideoTemplateClip(fileOriginName, fileMimeType, fileData, order);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoTemplateClip)) {
            return false;
        }
        VideoTemplateClip videoTemplateClip = (VideoTemplateClip) other;
        return Intrinsics.areEqual(this.fileOriginName, videoTemplateClip.fileOriginName) && Intrinsics.areEqual(this.fileMimeType, videoTemplateClip.fileMimeType) && Intrinsics.areEqual(this.fileData, videoTemplateClip.fileData) && this.order == videoTemplateClip.order;
    }

    public final String getFileData() {
        return this.fileData;
    }

    public final String getFileMimeType() {
        return this.fileMimeType;
    }

    public final String getFileOriginName() {
        return this.fileOriginName;
    }

    public final int getOrder() {
        return this.order;
    }

    public int hashCode() {
        return (((((this.fileOriginName.hashCode() * 31) + this.fileMimeType.hashCode()) * 31) + this.fileData.hashCode()) * 31) + Integer.hashCode(this.order);
    }

    public final void setFileData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileData = str;
    }

    public final void setFileMimeType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileMimeType = str;
    }

    public final void setFileOriginName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileOriginName = str;
    }

    public final void setOrder(int i) {
        this.order = i;
    }

    public String toString() {
        return "VideoTemplateClip(fileOriginName=" + this.fileOriginName + ", fileMimeType=" + this.fileMimeType + ", fileData=" + this.fileData + ", order=" + this.order + ")";
    }
}
