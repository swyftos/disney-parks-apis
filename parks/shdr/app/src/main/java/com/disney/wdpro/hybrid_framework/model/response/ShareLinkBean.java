package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/ShareLinkBean;", "", "thumbImage", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getThumbImage", "()Ljava/lang/String;", "getUrl", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShareLinkBean {
    private final String thumbImage;
    private final String url;

    public ShareLinkBean(String str, String str2) {
        this.thumbImage = str;
        this.url = str2;
    }

    public static /* synthetic */ ShareLinkBean copy$default(ShareLinkBean shareLinkBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shareLinkBean.thumbImage;
        }
        if ((i & 2) != 0) {
            str2 = shareLinkBean.url;
        }
        return shareLinkBean.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getThumbImage() {
        return this.thumbImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final ShareLinkBean copy(String thumbImage, String url) {
        return new ShareLinkBean(thumbImage, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareLinkBean)) {
            return false;
        }
        ShareLinkBean shareLinkBean = (ShareLinkBean) other;
        return Intrinsics.areEqual(this.thumbImage, shareLinkBean.thumbImage) && Intrinsics.areEqual(this.url, shareLinkBean.url);
    }

    public final String getThumbImage() {
        return this.thumbImage;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.thumbImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ShareLinkBean(thumbImage=" + this.thumbImage + ", url=" + this.url + ")";
    }
}
