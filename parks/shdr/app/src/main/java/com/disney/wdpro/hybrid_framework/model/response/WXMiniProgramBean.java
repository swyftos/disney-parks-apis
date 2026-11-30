package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/WXMiniProgramBean;", "", "id", "", "thumbImage", "subPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getThumbImage", "getSubPath", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WXMiniProgramBean {
    private final String id;
    private final String subPath;
    private final String thumbImage;

    public WXMiniProgramBean(String str, String str2, String str3) {
        this.id = str;
        this.thumbImage = str2;
        this.subPath = str3;
    }

    public static /* synthetic */ WXMiniProgramBean copy$default(WXMiniProgramBean wXMiniProgramBean, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wXMiniProgramBean.id;
        }
        if ((i & 2) != 0) {
            str2 = wXMiniProgramBean.thumbImage;
        }
        if ((i & 4) != 0) {
            str3 = wXMiniProgramBean.subPath;
        }
        return wXMiniProgramBean.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThumbImage() {
        return this.thumbImage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubPath() {
        return this.subPath;
    }

    public final WXMiniProgramBean copy(String id, String thumbImage, String subPath) {
        return new WXMiniProgramBean(id, thumbImage, subPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WXMiniProgramBean)) {
            return false;
        }
        WXMiniProgramBean wXMiniProgramBean = (WXMiniProgramBean) other;
        return Intrinsics.areEqual(this.id, wXMiniProgramBean.id) && Intrinsics.areEqual(this.thumbImage, wXMiniProgramBean.thumbImage) && Intrinsics.areEqual(this.subPath, wXMiniProgramBean.subPath);
    }

    public final String getId() {
        return this.id;
    }

    public final String getSubPath() {
        return this.subPath;
    }

    public final String getThumbImage() {
        return this.thumbImage;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.thumbImage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subPath;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "WXMiniProgramBean(id=" + this.id + ", thumbImage=" + this.thumbImage + ", subPath=" + this.subPath + ")";
    }
}
