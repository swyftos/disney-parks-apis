package com.disney.wdpro.glimmer.action.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b*\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0014HÆ\u0003Jµ\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u0010:\u001a\u00020\u00142\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\rHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006>"}, d2 = {"Lcom/disney/wdpro/glimmer/action/model/TemplateModel;", "", "id", "", "templateCode", "name", "desc", "descList", "tag", "tempFile", "coverFile", "giftFile", "bindStatus", "", "videoLength", "", "packageName", "packageImage", "endTime", "unlocked", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getTemplateCode", "getName", "getDesc", "getDescList", "getTag", "getTempFile", "getCoverFile", "getGiftFile", "getBindStatus", "()I", "getVideoLength", "()J", "getPackageName", "getPackageImage", "getEndTime", "getUnlocked", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TemplateModel {
    private final int bindStatus;
    private final String coverFile;
    private final String desc;
    private final String descList;
    private final String endTime;
    private final String giftFile;
    private final String id;
    private final String name;
    private final String packageImage;
    private final String packageName;
    private final String tag;
    private final String tempFile;
    private final String templateCode;
    private final boolean unlocked;
    private final long videoLength;

    public TemplateModel(String id, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, long j, String str9, String str10, String str11, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.templateCode = str;
        this.name = str2;
        this.desc = str3;
        this.descList = str4;
        this.tag = str5;
        this.tempFile = str6;
        this.coverFile = str7;
        this.giftFile = str8;
        this.bindStatus = i;
        this.videoLength = j;
        this.packageName = str9;
        this.packageImage = str10;
        this.endTime = str11;
        this.unlocked = z;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getBindStatus() {
        return this.bindStatus;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getVideoLength() {
        return this.videoLength;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPackageImage() {
        return this.packageImage;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getUnlocked() {
        return this.unlocked;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTemplateCode() {
        return this.templateCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescList() {
        return this.descList;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTempFile() {
        return this.tempFile;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCoverFile() {
        return this.coverFile;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getGiftFile() {
        return this.giftFile;
    }

    public final TemplateModel copy(String id, String templateCode, String name, String desc, String descList, String tag, String tempFile, String coverFile, String giftFile, int bindStatus, long videoLength, String packageName, String packageImage, String endTime, boolean unlocked) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new TemplateModel(id, templateCode, name, desc, descList, tag, tempFile, coverFile, giftFile, bindStatus, videoLength, packageName, packageImage, endTime, unlocked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateModel)) {
            return false;
        }
        TemplateModel templateModel = (TemplateModel) other;
        return Intrinsics.areEqual(this.id, templateModel.id) && Intrinsics.areEqual(this.templateCode, templateModel.templateCode) && Intrinsics.areEqual(this.name, templateModel.name) && Intrinsics.areEqual(this.desc, templateModel.desc) && Intrinsics.areEqual(this.descList, templateModel.descList) && Intrinsics.areEqual(this.tag, templateModel.tag) && Intrinsics.areEqual(this.tempFile, templateModel.tempFile) && Intrinsics.areEqual(this.coverFile, templateModel.coverFile) && Intrinsics.areEqual(this.giftFile, templateModel.giftFile) && this.bindStatus == templateModel.bindStatus && this.videoLength == templateModel.videoLength && Intrinsics.areEqual(this.packageName, templateModel.packageName) && Intrinsics.areEqual(this.packageImage, templateModel.packageImage) && Intrinsics.areEqual(this.endTime, templateModel.endTime) && this.unlocked == templateModel.unlocked;
    }

    public final int getBindStatus() {
        return this.bindStatus;
    }

    public final String getCoverFile() {
        return this.coverFile;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDescList() {
        return this.descList;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getGiftFile() {
        return this.giftFile;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPackageImage() {
        return this.packageImage;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTempFile() {
        return this.tempFile;
    }

    public final String getTemplateCode() {
        return this.templateCode;
    }

    public final boolean getUnlocked() {
        return this.unlocked;
    }

    public final long getVideoLength() {
        return this.videoLength;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.templateCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.descList;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tag;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tempFile;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.coverFile;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.giftFile;
        int iHashCode9 = (((((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + Integer.hashCode(this.bindStatus)) * 31) + Long.hashCode(this.videoLength)) * 31;
        String str9 = this.packageName;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.packageImage;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.endTime;
        return ((iHashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31) + Boolean.hashCode(this.unlocked);
    }

    public String toString() {
        return "TemplateModel(id=" + this.id + ", templateCode=" + this.templateCode + ", name=" + this.name + ", desc=" + this.desc + ", descList=" + this.descList + ", tag=" + this.tag + ", tempFile=" + this.tempFile + ", coverFile=" + this.coverFile + ", giftFile=" + this.giftFile + ", bindStatus=" + this.bindStatus + ", videoLength=" + this.videoLength + ", packageName=" + this.packageName + ", packageImage=" + this.packageImage + ", endTime=" + this.endTime + ", unlocked=" + this.unlocked + ")";
    }
}
