package com.disney.wdpro.zootopia_ui_lib.model.mailbox;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003Js\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010+\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00061"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxMessageModel;", "Ljava/io/Serializable;", "id", "", "isRead", "", "title", "content", "createTime", "imageUrl", "appDirectUrl", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/AppDirectUrl;", "speciesClaw", "extraData", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ExtraData;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/AppDirectUrl;Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ExtraData;)V", "getId", "()Ljava/lang/String;", "()Z", "setRead", "(Z)V", "getTitle", "getContent", "getCreateTime", "getImageUrl", "getAppDirectUrl", "()Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/AppDirectUrl;", "getSpeciesClaw", "setSpeciesClaw", "(Ljava/lang/String;)V", "getExtraData", "()Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ExtraData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaMailboxMessageModel implements Serializable {
    private final AppDirectUrl appDirectUrl;
    private final String content;
    private final String createTime;
    private final ExtraData extraData;
    private final String id;
    private final String imageUrl;
    private boolean isRead;
    private String speciesClaw;
    private final String title;

    public ZootopiaMailboxMessageModel(String str, boolean z, String str2, String str3, String str4, String str5, AppDirectUrl appDirectUrl, String str6, ExtraData extraData) {
        this.id = str;
        this.isRead = z;
        this.title = str2;
        this.content = str3;
        this.createTime = str4;
        this.imageUrl = str5;
        this.appDirectUrl = appDirectUrl;
        this.speciesClaw = str6;
        this.extraData = extraData;
    }

    public /* synthetic */ ZootopiaMailboxMessageModel(String str, boolean z, String str2, String str3, String str4, String str5, AppDirectUrl appDirectUrl, String str6, ExtraData extraData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, str3, str4, str5, appDirectUrl, (i & 128) != 0 ? "" : str6, extraData);
    }

    public static /* synthetic */ ZootopiaMailboxMessageModel copy$default(ZootopiaMailboxMessageModel zootopiaMailboxMessageModel, String str, boolean z, String str2, String str3, String str4, String str5, AppDirectUrl appDirectUrl, String str6, ExtraData extraData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaMailboxMessageModel.id;
        }
        if ((i & 2) != 0) {
            z = zootopiaMailboxMessageModel.isRead;
        }
        if ((i & 4) != 0) {
            str2 = zootopiaMailboxMessageModel.title;
        }
        if ((i & 8) != 0) {
            str3 = zootopiaMailboxMessageModel.content;
        }
        if ((i & 16) != 0) {
            str4 = zootopiaMailboxMessageModel.createTime;
        }
        if ((i & 32) != 0) {
            str5 = zootopiaMailboxMessageModel.imageUrl;
        }
        if ((i & 64) != 0) {
            appDirectUrl = zootopiaMailboxMessageModel.appDirectUrl;
        }
        if ((i & 128) != 0) {
            str6 = zootopiaMailboxMessageModel.speciesClaw;
        }
        if ((i & 256) != 0) {
            extraData = zootopiaMailboxMessageModel.extraData;
        }
        String str7 = str6;
        ExtraData extraData2 = extraData;
        String str8 = str5;
        AppDirectUrl appDirectUrl2 = appDirectUrl;
        String str9 = str4;
        String str10 = str2;
        return zootopiaMailboxMessageModel.copy(str, z, str10, str3, str9, str8, appDirectUrl2, str7, extraData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRead() {
        return this.isRead;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AppDirectUrl getAppDirectUrl() {
        return this.appDirectUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSpeciesClaw() {
        return this.speciesClaw;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ExtraData getExtraData() {
        return this.extraData;
    }

    public final ZootopiaMailboxMessageModel copy(String id, boolean isRead, String title, String content, String createTime, String imageUrl, AppDirectUrl appDirectUrl, String speciesClaw, ExtraData extraData) {
        return new ZootopiaMailboxMessageModel(id, isRead, title, content, createTime, imageUrl, appDirectUrl, speciesClaw, extraData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaMailboxMessageModel)) {
            return false;
        }
        ZootopiaMailboxMessageModel zootopiaMailboxMessageModel = (ZootopiaMailboxMessageModel) other;
        return Intrinsics.areEqual(this.id, zootopiaMailboxMessageModel.id) && this.isRead == zootopiaMailboxMessageModel.isRead && Intrinsics.areEqual(this.title, zootopiaMailboxMessageModel.title) && Intrinsics.areEqual(this.content, zootopiaMailboxMessageModel.content) && Intrinsics.areEqual(this.createTime, zootopiaMailboxMessageModel.createTime) && Intrinsics.areEqual(this.imageUrl, zootopiaMailboxMessageModel.imageUrl) && Intrinsics.areEqual(this.appDirectUrl, zootopiaMailboxMessageModel.appDirectUrl) && Intrinsics.areEqual(this.speciesClaw, zootopiaMailboxMessageModel.speciesClaw) && Intrinsics.areEqual(this.extraData, zootopiaMailboxMessageModel.extraData);
    }

    public final AppDirectUrl getAppDirectUrl() {
        return this.appDirectUrl;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final ExtraData getExtraData() {
        return this.extraData;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSpeciesClaw() {
        return this.speciesClaw;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isRead)) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.content;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.createTime;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.imageUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        AppDirectUrl appDirectUrl = this.appDirectUrl;
        int iHashCode6 = (iHashCode5 + (appDirectUrl == null ? 0 : appDirectUrl.hashCode())) * 31;
        String str6 = this.speciesClaw;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ExtraData extraData = this.extraData;
        return iHashCode7 + (extraData != null ? extraData.hashCode() : 0);
    }

    public final boolean isRead() {
        return this.isRead;
    }

    public final void setRead(boolean z) {
        this.isRead = z;
    }

    public final void setSpeciesClaw(String str) {
        this.speciesClaw = str;
    }

    public String toString() {
        return "ZootopiaMailboxMessageModel(id=" + this.id + ", isRead=" + this.isRead + ", title=" + this.title + ", content=" + this.content + ", createTime=" + this.createTime + ", imageUrl=" + this.imageUrl + ", appDirectUrl=" + this.appDirectUrl + ", speciesClaw=" + this.speciesClaw + ", extraData=" + this.extraData + ")";
    }
}
