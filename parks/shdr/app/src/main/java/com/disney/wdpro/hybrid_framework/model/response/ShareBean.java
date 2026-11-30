package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/ShareBean;", "", "category", "", "title", "description", "url", "Lcom/disney/wdpro/hybrid_framework/model/response/ShareLinkBean;", "wxMiniProgram", "Lcom/disney/wdpro/hybrid_framework/model/response/WXMiniProgramBean;", "tracking", "Lcom/disney/wdpro/hybrid_framework/model/response/Tracking;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hybrid_framework/model/response/ShareLinkBean;Lcom/disney/wdpro/hybrid_framework/model/response/WXMiniProgramBean;Lcom/disney/wdpro/hybrid_framework/model/response/Tracking;)V", "getCategory", "()Ljava/lang/String;", "getTitle", "getDescription", "getUrl", "()Lcom/disney/wdpro/hybrid_framework/model/response/ShareLinkBean;", "getWxMiniProgram", "()Lcom/disney/wdpro/hybrid_framework/model/response/WXMiniProgramBean;", "getTracking", "()Lcom/disney/wdpro/hybrid_framework/model/response/Tracking;", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShareBean {
    private final String category;
    private final String description;
    private final String title;
    private final Tracking tracking;
    private final ShareLinkBean url;
    private final WXMiniProgramBean wxMiniProgram;

    public ShareBean(String str, String str2, String str3, ShareLinkBean shareLinkBean, WXMiniProgramBean wXMiniProgramBean, Tracking tracking) {
        this.category = str;
        this.title = str2;
        this.description = str3;
        this.url = shareLinkBean;
        this.wxMiniProgram = wXMiniProgramBean;
        this.tracking = tracking;
    }

    public static /* synthetic */ ShareBean copy$default(ShareBean shareBean, String str, String str2, String str3, ShareLinkBean shareLinkBean, WXMiniProgramBean wXMiniProgramBean, Tracking tracking, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shareBean.category;
        }
        if ((i & 2) != 0) {
            str2 = shareBean.title;
        }
        if ((i & 4) != 0) {
            str3 = shareBean.description;
        }
        if ((i & 8) != 0) {
            shareLinkBean = shareBean.url;
        }
        if ((i & 16) != 0) {
            wXMiniProgramBean = shareBean.wxMiniProgram;
        }
        if ((i & 32) != 0) {
            tracking = shareBean.tracking;
        }
        WXMiniProgramBean wXMiniProgramBean2 = wXMiniProgramBean;
        Tracking tracking2 = tracking;
        return shareBean.copy(str, str2, str3, shareLinkBean, wXMiniProgramBean2, tracking2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ShareLinkBean getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WXMiniProgramBean getWxMiniProgram() {
        return this.wxMiniProgram;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Tracking getTracking() {
        return this.tracking;
    }

    public final ShareBean copy(String category, String title, String description, ShareLinkBean url, WXMiniProgramBean wxMiniProgram, Tracking tracking) {
        return new ShareBean(category, title, description, url, wxMiniProgram, tracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareBean)) {
            return false;
        }
        ShareBean shareBean = (ShareBean) other;
        return Intrinsics.areEqual(this.category, shareBean.category) && Intrinsics.areEqual(this.title, shareBean.title) && Intrinsics.areEqual(this.description, shareBean.description) && Intrinsics.areEqual(this.url, shareBean.url) && Intrinsics.areEqual(this.wxMiniProgram, shareBean.wxMiniProgram) && Intrinsics.areEqual(this.tracking, shareBean.tracking);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Tracking getTracking() {
        return this.tracking;
    }

    public final ShareLinkBean getUrl() {
        return this.url;
    }

    public final WXMiniProgramBean getWxMiniProgram() {
        return this.wxMiniProgram;
    }

    public int hashCode() {
        String str = this.category;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ShareLinkBean shareLinkBean = this.url;
        int iHashCode4 = (iHashCode3 + (shareLinkBean == null ? 0 : shareLinkBean.hashCode())) * 31;
        WXMiniProgramBean wXMiniProgramBean = this.wxMiniProgram;
        int iHashCode5 = (iHashCode4 + (wXMiniProgramBean == null ? 0 : wXMiniProgramBean.hashCode())) * 31;
        Tracking tracking = this.tracking;
        return iHashCode5 + (tracking != null ? tracking.hashCode() : 0);
    }

    public String toString() {
        return "ShareBean(category=" + this.category + ", title=" + this.title + ", description=" + this.description + ", url=" + this.url + ", wxMiniProgram=" + this.wxMiniProgram + ", tracking=" + this.tracking + ")";
    }
}
