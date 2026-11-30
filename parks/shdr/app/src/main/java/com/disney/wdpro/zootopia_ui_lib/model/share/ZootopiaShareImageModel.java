package com.disney.wdpro.zootopia_ui_lib.model.share;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010%J\u009e\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%¨\u0006;"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/share/ZootopiaShareImageModel;", "Ljava/io/Serializable;", "type", "", "imgData", "imgWidth", "", "imgHeight", "path", "title", "description", "shareImgUrl", "taskId", "subTaskId", "subTaskType", "shareImageToWechat", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getType", "()Ljava/lang/String;", "getImgData", "getImgWidth", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getImgHeight", "getPath", "getTitle", "getDescription", "getShareImgUrl", "getTaskId", "setTaskId", "(Ljava/lang/String;)V", "getSubTaskId", "setSubTaskId", "getSubTaskType", "getShareImageToWechat", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/zootopia_ui_lib/model/share/ZootopiaShareImageModel;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaShareImageModel implements Serializable {
    private final String description;
    private final String imgData;
    private final Float imgHeight;
    private final Float imgWidth;
    private final String path;
    private final Boolean shareImageToWechat;
    private final String shareImgUrl;
    private String subTaskId;
    private final String subTaskType;
    private String taskId;
    private final String title;
    private final String type;

    public ZootopiaShareImageModel(String str, String str2, Float f, Float f2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool) {
        this.type = str;
        this.imgData = str2;
        this.imgWidth = f;
        this.imgHeight = f2;
        this.path = str3;
        this.title = str4;
        this.description = str5;
        this.shareImgUrl = str6;
        this.taskId = str7;
        this.subTaskId = str8;
        this.subTaskType = str9;
        this.shareImageToWechat = bool;
    }

    public static /* synthetic */ ZootopiaShareImageModel copy$default(ZootopiaShareImageModel zootopiaShareImageModel, String str, String str2, Float f, Float f2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaShareImageModel.type;
        }
        if ((i & 2) != 0) {
            str2 = zootopiaShareImageModel.imgData;
        }
        if ((i & 4) != 0) {
            f = zootopiaShareImageModel.imgWidth;
        }
        if ((i & 8) != 0) {
            f2 = zootopiaShareImageModel.imgHeight;
        }
        if ((i & 16) != 0) {
            str3 = zootopiaShareImageModel.path;
        }
        if ((i & 32) != 0) {
            str4 = zootopiaShareImageModel.title;
        }
        if ((i & 64) != 0) {
            str5 = zootopiaShareImageModel.description;
        }
        if ((i & 128) != 0) {
            str6 = zootopiaShareImageModel.shareImgUrl;
        }
        if ((i & 256) != 0) {
            str7 = zootopiaShareImageModel.taskId;
        }
        if ((i & 512) != 0) {
            str8 = zootopiaShareImageModel.subTaskId;
        }
        if ((i & 1024) != 0) {
            str9 = zootopiaShareImageModel.subTaskType;
        }
        if ((i & 2048) != 0) {
            bool = zootopiaShareImageModel.shareImageToWechat;
        }
        String str10 = str9;
        Boolean bool2 = bool;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        String str15 = str3;
        String str16 = str4;
        return zootopiaShareImageModel.copy(str, str2, f, f2, str15, str16, str13, str14, str11, str12, str10, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSubTaskId() {
        return this.subTaskId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSubTaskType() {
        return this.subTaskType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getShareImageToWechat() {
        return this.shareImageToWechat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImgData() {
        return this.imgData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getImgWidth() {
        return this.imgWidth;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getImgHeight() {
        return this.imgHeight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getShareImgUrl() {
        return this.shareImgUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    public final ZootopiaShareImageModel copy(String type, String imgData, Float imgWidth, Float imgHeight, String path, String title, String description, String shareImgUrl, String taskId, String subTaskId, String subTaskType, Boolean shareImageToWechat) {
        return new ZootopiaShareImageModel(type, imgData, imgWidth, imgHeight, path, title, description, shareImgUrl, taskId, subTaskId, subTaskType, shareImageToWechat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaShareImageModel)) {
            return false;
        }
        ZootopiaShareImageModel zootopiaShareImageModel = (ZootopiaShareImageModel) other;
        return Intrinsics.areEqual(this.type, zootopiaShareImageModel.type) && Intrinsics.areEqual(this.imgData, zootopiaShareImageModel.imgData) && Intrinsics.areEqual(this.imgWidth, zootopiaShareImageModel.imgWidth) && Intrinsics.areEqual(this.imgHeight, zootopiaShareImageModel.imgHeight) && Intrinsics.areEqual(this.path, zootopiaShareImageModel.path) && Intrinsics.areEqual(this.title, zootopiaShareImageModel.title) && Intrinsics.areEqual(this.description, zootopiaShareImageModel.description) && Intrinsics.areEqual(this.shareImgUrl, zootopiaShareImageModel.shareImgUrl) && Intrinsics.areEqual(this.taskId, zootopiaShareImageModel.taskId) && Intrinsics.areEqual(this.subTaskId, zootopiaShareImageModel.subTaskId) && Intrinsics.areEqual(this.subTaskType, zootopiaShareImageModel.subTaskType) && Intrinsics.areEqual(this.shareImageToWechat, zootopiaShareImageModel.shareImageToWechat);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getImgData() {
        return this.imgData;
    }

    public final Float getImgHeight() {
        return this.imgHeight;
    }

    public final Float getImgWidth() {
        return this.imgWidth;
    }

    public final String getPath() {
        return this.path;
    }

    public final Boolean getShareImageToWechat() {
        return this.shareImageToWechat;
    }

    public final String getShareImgUrl() {
        return this.shareImgUrl;
    }

    public final String getSubTaskId() {
        return this.subTaskId;
    }

    public final String getSubTaskType() {
        return this.subTaskType;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imgData;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.imgWidth;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.imgHeight;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str3 = this.path;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.shareImgUrl;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.taskId;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.subTaskId;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.subTaskType;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.shareImageToWechat;
        return iHashCode11 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setSubTaskId(String str) {
        this.subTaskId = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public String toString() {
        return "ZootopiaShareImageModel(type=" + this.type + ", imgData=" + this.imgData + ", imgWidth=" + this.imgWidth + ", imgHeight=" + this.imgHeight + ", path=" + this.path + ", title=" + this.title + ", description=" + this.description + ", shareImgUrl=" + this.shareImgUrl + ", taskId=" + this.taskId + ", subTaskId=" + this.subTaskId + ", subTaskType=" + this.subTaskType + ", shareImageToWechat=" + this.shareImageToWechat + ")";
    }
}
