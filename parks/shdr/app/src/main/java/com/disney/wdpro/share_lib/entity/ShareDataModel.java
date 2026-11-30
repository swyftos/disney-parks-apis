package com.disney.wdpro.share_lib.entity;

import android.graphics.Bitmap;
import android.view.View;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.share_lib.response.ChannelMethods;
import com.disney.wdpro.share_lib.track.TrackingBean;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\b\u0002\u0010\t\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u000f\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\"\b\u0002\u0010\t\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR1\u0010\t\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010\u0010R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010,R$\u0010-\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010)\u001a\u0004\b.\u0010\u0014\"\u0004\b/\u0010,R$\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010)\u001a\u0004\b8\u0010\u0014\"\u0004\b9\u0010,R$\u0010:\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010)\u001a\u0004\b;\u0010\u0014\"\u0004\b<\u0010,R$\u0010=\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010)\u001a\u0004\b>\u0010\u0014\"\u0004\b?\u0010,R$\u0010@\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010)\u001a\u0004\bA\u0010\u0014\"\u0004\bB\u0010,R$\u0010C\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010)\u001a\u0004\bD\u0010\u0014\"\u0004\bE\u0010,R$\u0010F\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010)\u001a\u0004\bG\u0010\u0014\"\u0004\bH\u0010,R$\u0010I\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010)\u001a\u0004\bJ\u0010\u0014\"\u0004\bK\u0010,R$\u0010M\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010U\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\\\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010c\u001a\u0004\u0018\u00010b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR$\u0010j\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR*\u0010q\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR0\u0010w\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010\u001f\u001a\u0004\bx\u0010\u0010\"\u0004\by\u0010zR*\u0010{\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010r\u001a\u0004\b|\u0010t\"\u0004\b}\u0010v¨\u0006~"}, d2 = {"Lcom/disney/wdpro/share_lib/entity/ShareDataModel;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/share_lib/entity/ShareDataType;", "shareType", "Lkotlin/Function1;", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "", "onShareFailure", "<init>", "(Lcom/disney/wdpro/share_lib/entity/ShareDataType;Lkotlin/jvm/functions/Function1;)V", "(Lcom/disney/wdpro/share_lib/entity/ShareDataType;)V", "component1", "()Lcom/disney/wdpro/share_lib/entity/ShareDataType;", "component2", "()Lkotlin/jvm/functions/Function1;", UIProperty.action_type_copy, "(Lcom/disney/wdpro/share_lib/entity/ShareDataType;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/share_lib/entity/ShareDataModel;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/share_lib/entity/ShareDataType;", "getShareType", "Lkotlin/jvm/functions/Function1;", "getOnShareFailure", "Landroid/graphics/Bitmap;", "imageBitmap", "Landroid/graphics/Bitmap;", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "imageUrl", "Ljava/lang/String;", "getImageUrl", "setImageUrl", "(Ljava/lang/String;)V", "webLink", "getWebLink", "setWebLink", "Landroid/view/View;", "layoutView", "Landroid/view/View;", "getLayoutView", "()Landroid/view/View;", "setLayoutView", "(Landroid/view/View;)V", "linkTitle", "getLinkTitle", "setLinkTitle", "shareMenuTitle", "getShareMenuTitle", "setShareMenuTitle", "planId", "getPlanId", "setPlanId", "planSource", "getPlanSource", "setPlanSource", "description", "getDescription", "setDescription", "deepLink", "getDeepLink", "setDeepLink", "routerCodeValue", "getRouterCodeValue", "setRouterCodeValue", "Lcom/disney/wdpro/share_lib/entity/WXMiniProgram;", "wxMiniProgram", "Lcom/disney/wdpro/share_lib/entity/WXMiniProgram;", "getWxMiniProgram", "()Lcom/disney/wdpro/share_lib/entity/WXMiniProgram;", "setWxMiniProgram", "(Lcom/disney/wdpro/share_lib/entity/WXMiniProgram;)V", "", "Lcom/disney/wdpro/share_lib/response/ChannelMethods;", "channelMethods", "Ljava/util/List;", "getChannelMethods", "()Ljava/util/List;", "setChannelMethods", "(Ljava/util/List;)V", "Lcom/disney/wdpro/share_lib/entity/FacilityPosterInfo;", "facilityPosterInfo", "Lcom/disney/wdpro/share_lib/entity/FacilityPosterInfo;", "getFacilityPosterInfo", "()Lcom/disney/wdpro/share_lib/entity/FacilityPosterInfo;", "setFacilityPosterInfo", "(Lcom/disney/wdpro/share_lib/entity/FacilityPosterInfo;)V", "Lcom/disney/wdpro/share_lib/track/TrackingBean;", "trackingBean", "Lcom/disney/wdpro/share_lib/track/TrackingBean;", "getTrackingBean", "()Lcom/disney/wdpro/share_lib/track/TrackingBean;", "setTrackingBean", "(Lcom/disney/wdpro/share_lib/track/TrackingBean;)V", "Lcom/disney/wdpro/share_lib/entity/ShareResourceType;", "shareResourceType", "Lcom/disney/wdpro/share_lib/entity/ShareResourceType;", "getShareResourceType", "()Lcom/disney/wdpro/share_lib/entity/ShareResourceType;", "setShareResourceType", "(Lcom/disney/wdpro/share_lib/entity/ShareResourceType;)V", "Lkotlin/Function0;", "onShareSuccess", "Lkotlin/jvm/functions/Function0;", "getOnShareSuccess", "()Lkotlin/jvm/functions/Function0;", "setOnShareSuccess", "(Lkotlin/jvm/functions/Function0;)V", "onShareItemClick", "getOnShareItemClick", "setOnShareItemClick", "(Lkotlin/jvm/functions/Function1;)V", "onSavePictureSuccess", "getOnSavePictureSuccess", "setOnSavePictureSuccess", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShareDataModel implements Serializable {
    private List<ChannelMethods> channelMethods;
    private String deepLink;
    private String description;
    private FacilityPosterInfo facilityPosterInfo;
    private Bitmap imageBitmap;
    private String imageUrl;
    private View layoutView;
    private String linkTitle;
    private Function0 onSavePictureSuccess;
    private final Function1 onShareFailure;
    private Function1 onShareItemClick;
    private Function0 onShareSuccess;
    private String planId;
    private String planSource;
    private String routerCodeValue;
    private String shareMenuTitle;
    private ShareResourceType shareResourceType;
    private final ShareDataType shareType;
    private TrackingBean trackingBean;
    private String webLink;
    private WXMiniProgram wxMiniProgram;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareDataModel(ShareDataType shareType) {
        this(shareType, null);
        Intrinsics.checkNotNullParameter(shareType, "shareType");
    }

    public ShareDataModel(ShareDataType shareType, Function1 function1) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        this.shareType = shareType;
        this.onShareFailure = function1;
    }

    public /* synthetic */ ShareDataModel(ShareDataType shareDataType, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(shareDataType, (i & 2) != 0 ? null : function1);
    }

    public static /* synthetic */ ShareDataModel copy$default(ShareDataModel shareDataModel, ShareDataType shareDataType, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            shareDataType = shareDataModel.shareType;
        }
        if ((i & 2) != 0) {
            function1 = shareDataModel.onShareFailure;
        }
        return shareDataModel.copy(shareDataType, function1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ShareDataType getShareType() {
        return this.shareType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Function1 getOnShareFailure() {
        return this.onShareFailure;
    }

    public final ShareDataModel copy(ShareDataType shareType, Function1 onShareFailure) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        return new ShareDataModel(shareType, onShareFailure);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareDataModel)) {
            return false;
        }
        ShareDataModel shareDataModel = (ShareDataModel) other;
        return this.shareType == shareDataModel.shareType && Intrinsics.areEqual(this.onShareFailure, shareDataModel.onShareFailure);
    }

    public final List<ChannelMethods> getChannelMethods() {
        return this.channelMethods;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getDescription() {
        return this.description;
    }

    public final FacilityPosterInfo getFacilityPosterInfo() {
        return this.facilityPosterInfo;
    }

    public final Bitmap getImageBitmap() {
        return this.imageBitmap;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final View getLayoutView() {
        return this.layoutView;
    }

    public final String getLinkTitle() {
        return this.linkTitle;
    }

    public final Function0 getOnSavePictureSuccess() {
        return this.onSavePictureSuccess;
    }

    public final Function1 getOnShareFailure() {
        return this.onShareFailure;
    }

    public final Function1 getOnShareItemClick() {
        return this.onShareItemClick;
    }

    public final Function0 getOnShareSuccess() {
        return this.onShareSuccess;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final String getPlanSource() {
        return this.planSource;
    }

    public final String getRouterCodeValue() {
        return this.routerCodeValue;
    }

    public final String getShareMenuTitle() {
        return this.shareMenuTitle;
    }

    public final ShareResourceType getShareResourceType() {
        return this.shareResourceType;
    }

    public final ShareDataType getShareType() {
        return this.shareType;
    }

    public final TrackingBean getTrackingBean() {
        return this.trackingBean;
    }

    public final String getWebLink() {
        return this.webLink;
    }

    public final WXMiniProgram getWxMiniProgram() {
        return this.wxMiniProgram;
    }

    public int hashCode() {
        int iHashCode = this.shareType.hashCode() * 31;
        Function1 function1 = this.onShareFailure;
        return iHashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public final void setChannelMethods(List<ChannelMethods> list) {
        this.channelMethods = list;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setFacilityPosterInfo(FacilityPosterInfo facilityPosterInfo) {
        this.facilityPosterInfo = facilityPosterInfo;
    }

    public final void setImageBitmap(Bitmap bitmap) {
        this.imageBitmap = bitmap;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setLayoutView(View view) {
        this.layoutView = view;
    }

    public final void setLinkTitle(String str) {
        this.linkTitle = str;
    }

    public final void setOnSavePictureSuccess(Function0 function0) {
        this.onSavePictureSuccess = function0;
    }

    public final void setOnShareItemClick(Function1 function1) {
        this.onShareItemClick = function1;
    }

    public final void setOnShareSuccess(Function0 function0) {
        this.onShareSuccess = function0;
    }

    public final void setPlanId(String str) {
        this.planId = str;
    }

    public final void setPlanSource(String str) {
        this.planSource = str;
    }

    public final void setRouterCodeValue(String str) {
        this.routerCodeValue = str;
    }

    public final void setShareMenuTitle(String str) {
        this.shareMenuTitle = str;
    }

    public final void setShareResourceType(ShareResourceType shareResourceType) {
        this.shareResourceType = shareResourceType;
    }

    public final void setTrackingBean(TrackingBean trackingBean) {
        this.trackingBean = trackingBean;
    }

    public final void setWebLink(String str) {
        this.webLink = str;
    }

    public final void setWxMiniProgram(WXMiniProgram wXMiniProgram) {
        this.wxMiniProgram = wXMiniProgram;
    }

    public String toString() {
        return "ShareDataModel(shareType=" + this.shareType + ", onShareFailure=" + this.onShareFailure + ")";
    }
}
