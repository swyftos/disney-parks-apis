package com.disney.wdpro.zootopia_ui_lib.share.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/share/model/ZootopiaShareImageModel;", "Ljava/io/Serializable;", "type", "", "imgData", "imgWidth", "", "imgHeight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getType", "()Ljava/lang/String;", "getImgData", "getImgWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImgHeight", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/zootopia_ui_lib/share/model/ZootopiaShareImageModel;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaShareImageModel implements Serializable {
    private final String imgData;
    private final Integer imgHeight;
    private final Integer imgWidth;
    private final String type;

    public ZootopiaShareImageModel(String str, String str2, Integer num, Integer num2) {
        this.type = str;
        this.imgData = str2;
        this.imgWidth = num;
        this.imgHeight = num2;
    }

    public static /* synthetic */ ZootopiaShareImageModel copy$default(ZootopiaShareImageModel zootopiaShareImageModel, String str, String str2, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaShareImageModel.type;
        }
        if ((i & 2) != 0) {
            str2 = zootopiaShareImageModel.imgData;
        }
        if ((i & 4) != 0) {
            num = zootopiaShareImageModel.imgWidth;
        }
        if ((i & 8) != 0) {
            num2 = zootopiaShareImageModel.imgHeight;
        }
        return zootopiaShareImageModel.copy(str, str2, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImgData() {
        return this.imgData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getImgWidth() {
        return this.imgWidth;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getImgHeight() {
        return this.imgHeight;
    }

    public final ZootopiaShareImageModel copy(String type, String imgData, Integer imgWidth, Integer imgHeight) {
        return new ZootopiaShareImageModel(type, imgData, imgWidth, imgHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaShareImageModel)) {
            return false;
        }
        ZootopiaShareImageModel zootopiaShareImageModel = (ZootopiaShareImageModel) other;
        return Intrinsics.areEqual(this.type, zootopiaShareImageModel.type) && Intrinsics.areEqual(this.imgData, zootopiaShareImageModel.imgData) && Intrinsics.areEqual(this.imgWidth, zootopiaShareImageModel.imgWidth) && Intrinsics.areEqual(this.imgHeight, zootopiaShareImageModel.imgHeight);
    }

    public final String getImgData() {
        return this.imgData;
    }

    public final Integer getImgHeight() {
        return this.imgHeight;
    }

    public final Integer getImgWidth() {
        return this.imgWidth;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imgData;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.imgWidth;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.imgHeight;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "ZootopiaShareImageModel(type=" + this.type + ", imgData=" + this.imgData + ", imgWidth=" + this.imgWidth + ", imgHeight=" + this.imgHeight + ")";
    }
}
