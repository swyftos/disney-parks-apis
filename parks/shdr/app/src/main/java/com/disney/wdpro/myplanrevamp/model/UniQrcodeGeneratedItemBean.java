package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/UniQrcodeGeneratedItemBean;", "Ljava/io/Serializable;", "businessId", "", "qrCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBusinessId", "()Ljava/lang/String;", "setBusinessId", "(Ljava/lang/String;)V", "getQrCode", "setQrCode", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UniQrcodeGeneratedItemBean implements Serializable {
    private String businessId;
    private String qrCode;

    public UniQrcodeGeneratedItemBean(String str, String str2) {
        this.businessId = str;
        this.qrCode = str2;
    }

    public static /* synthetic */ UniQrcodeGeneratedItemBean copy$default(UniQrcodeGeneratedItemBean uniQrcodeGeneratedItemBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uniQrcodeGeneratedItemBean.businessId;
        }
        if ((i & 2) != 0) {
            str2 = uniQrcodeGeneratedItemBean.qrCode;
        }
        return uniQrcodeGeneratedItemBean.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBusinessId() {
        return this.businessId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQrCode() {
        return this.qrCode;
    }

    public final UniQrcodeGeneratedItemBean copy(String businessId, String qrCode) {
        return new UniQrcodeGeneratedItemBean(businessId, qrCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniQrcodeGeneratedItemBean)) {
            return false;
        }
        UniQrcodeGeneratedItemBean uniQrcodeGeneratedItemBean = (UniQrcodeGeneratedItemBean) other;
        return Intrinsics.areEqual(this.businessId, uniQrcodeGeneratedItemBean.businessId) && Intrinsics.areEqual(this.qrCode, uniQrcodeGeneratedItemBean.qrCode);
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final String getQrCode() {
        return this.qrCode;
    }

    public int hashCode() {
        String str = this.businessId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.qrCode;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setBusinessId(String str) {
        this.businessId = str;
    }

    public final void setQrCode(String str) {
        this.qrCode = str;
    }

    public String toString() {
        return "UniQrcodeGeneratedItemBean(businessId=" + this.businessId + ", qrCode=" + this.qrCode + ")";
    }
}
