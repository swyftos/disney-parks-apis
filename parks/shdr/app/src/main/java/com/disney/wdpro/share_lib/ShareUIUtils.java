package com.disney.wdpro.share_lib;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.share_lib.entity.FacilityPosterInfo;
import com.disney.wdpro.share_lib.entity.ShareCategoriesCode;
import com.disney.wdpro.share_lib.entity.ShareChannelCode;
import com.disney.wdpro.share_lib.entity.ShareDataModel;
import com.disney.wdpro.share_lib.entity.ShareDataType;
import com.disney.wdpro.share_lib.entity.ShareResourceType;
import com.disney.wdpro.share_lib.fragment.ShareDialogFragment;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import com.disney.wdpro.share_lib.response.Category;
import com.disney.wdpro.share_lib.response.ChannelMethods;
import com.disney.wdpro.share_lib.response.ShareConfigs;
import com.disney.wdpro.share_lib.response.ShareRouterCodeResponse;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.dialog.TncDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.disney.wdpro.tangram.config.model.RemoteStructureBean;
import com.disney.wdpro.tangram.config.model.RemoteStructureResponse;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.collect.Maps;
import com.google.common.net.HttpHeaders;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003UVWB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\rH\u0007J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0018\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\rH\u0007J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\rH\u0007J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u001a\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\rH\u0007J\"\u0010&\u001a\u00020'2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\rH\u0007J\"\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\b\u0010.\u001a\u0004\u0018\u00010/H\u0007J8\u00100\u001a\u00020*2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0007J(\u0010=\u001a\u00020*2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010;\u001a\u00020<H\u0007J(\u0010>\u001a\u00020*2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0002J.\u0010?\u001a\u00020*2\u0006\u00101\u001a\u0002022\u0006\u00105\u001a\u0002062\u0006\u0010;\u001a\u00020<2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020*0AH\u0002J2\u0010B\u001a\u00020*2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\b\b\u0002\u0010C\u001a\u00020\rH\u0002J(\u0010D\u001a\u00020*2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0002J\u0018\u0010E\u001a\u00020*2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0002J\u0010\u0010F\u001a\u00020*2\b\u0010G\u001a\u0004\u0018\u00010HJ\u000e\u0010I\u001a\u00020\u00152\u0006\u00103\u001a\u000204J\u000e\u0010J\u001a\u00020\u00152\u0006\u00103\u001a\u000204J\u000e\u0010K\u001a\u00020\u00152\u0006\u00103\u001a\u000204J\u0010\u0010L\u001a\u00020*2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010M\u001a\u00020*H\u0002J\u0010\u0010N\u001a\u00020*2\u0006\u00101\u001a\u000202H\u0002J \u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020:2\u0006\u00107\u001a\u0002082\u0006\u0010C\u001a\u00020\rH\u0002J \u0010R\u001a\u00020S2\u0006\u0010Q\u001a\u00020:2\u0006\u00107\u001a\u0002082\u0006\u0010T\u001a\u00020\rH\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/disney/wdpro/share_lib/ShareUIUtils;", "", "<init>", "()V", "sharePosterData", "Lcom/disney/wdpro/share_lib/entity/FacilityPosterInfo;", "getSharePosterData", "()Lcom/disney/wdpro/share_lib/entity/FacilityPosterInfo;", "setSharePosterData", "(Lcom/disney/wdpro/share_lib/entity/FacilityPosterInfo;)V", "intervalInMillis", "", "finderDetailPageCategory", "", "shareRouteCodeApi", "sharePosterApi", "shareMenuToastTag", "lastShownTime", "pageLoadingDialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "isShareToggleOn", "", "context", "Landroid/content/Context;", "isCategoryShareEnabled", HybridConstant.SBP_CATEGORY_CODE, "isFinderDetailsShareToggleOn", "isDynamicPageShareToggleOn", "isHybridPageShareToggleOn", "getShareConfigInfo", "Lcom/disney/wdpro/share_lib/response/ShareConfigs;", "getChannelMethodsForCodeStr", "", "Lcom/disney/wdpro/share_lib/response/ChannelMethods;", "categoriesCode", "getShareChannelMethods", "getShareCategories", "Lcom/disney/wdpro/share_lib/response/Category;", "getShareWebLinkConfigs", "Lcom/disney/wdpro/share_lib/ShareUIUtils$ShareWebLinkConfigs;", "webLinkUrl", "onActivityResult", "", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "", com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "showShareDialogFragment", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "shareDataModel", "Lcom/disney/wdpro/share_lib/entity/ShareDataModel;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "httpApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "shareEnvironment", "Lcom/disney/wdpro/share_lib/ShareEnvironment;", "callbacks", "Lcom/disney/wdpro/share_lib/ShareUIUtils$ShareUICallbackInterface;", "showShareBitmapDialogFragment", "showShareDialog", "showTncPopupDialog", "approveTncCallback", "Lkotlin/Function0;", "handlePosterCallAndShowShareDialogFragment", "pageCategory", "handleDeepLinkCallAndShowShareDialogFragment", "navigationToShareDialogFragment", "updateImageBitmap", "bitmap", "Landroid/graphics/Bitmap;", "isPosterShare", "isBitmapShare", "isGlimmerShare", "showLoadingDialog", "dismissLoadingDialog", "showErrorToast", "callSharePosterTangramStructureService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareTangramStructureEvent;", "environment", "callShareDeepLinkService", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareDeepLinkResponseEvent;", "deepLink", "ShareUICallbackInterface", "OnShareItemListener", "ShareWebLinkConfigs", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShareUIUtils {
    private static final String finderDetailPageCategory = "FinderDetailPoster";
    private static final long intervalInMillis = 1000;
    private static long lastShownTime = 0;
    private static MulanLoadingDialog pageLoadingDialog = null;
    private static final String sharePosterApi = "/unified-share-service/api/client/page/v1";
    private static FacilityPosterInfo sharePosterData = null;
    private static final String shareRouteCodeApi = "/unified-share-service/api/client/route";
    public static final ShareUIUtils INSTANCE = new ShareUIUtils();
    private static final String shareMenuToastTag = ShareUIUtils.class.getName() + "-SHARE_MENU_FRAGMENT_TOAST_TAG";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/share_lib/ShareUIUtils$OnShareItemListener;", "", "onShareItem", "", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnShareItemListener {
        void onShareItem();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/share_lib/ShareUIUtils$ShareUICallbackInterface;", "", "onLinkClick", "", "linkUrl", "", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ShareUICallbackInterface {
        void onLinkClick(String linkUrl);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/share_lib/ShareUIUtils$ShareWebLinkConfigs;", "", "webLink", "", "linkTitle", "linkDescription", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getWebLink", "()Ljava/lang/String;", "getLinkTitle", "getLinkDescription", "getImageUrl", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShareWebLinkConfigs {
        private final String imageUrl;
        private final String linkDescription;
        private final String linkTitle;
        private final String webLink;

        public ShareWebLinkConfigs() {
            this(null, null, null, null, 15, null);
        }

        public ShareWebLinkConfigs(String str, String str2, String str3, String str4) {
            this.webLink = str;
            this.linkTitle = str2;
            this.linkDescription = str3;
            this.imageUrl = str4;
        }

        public /* synthetic */ ShareWebLinkConfigs(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
        }

        public static /* synthetic */ ShareWebLinkConfigs copy$default(ShareWebLinkConfigs shareWebLinkConfigs, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shareWebLinkConfigs.webLink;
            }
            if ((i & 2) != 0) {
                str2 = shareWebLinkConfigs.linkTitle;
            }
            if ((i & 4) != 0) {
                str3 = shareWebLinkConfigs.linkDescription;
            }
            if ((i & 8) != 0) {
                str4 = shareWebLinkConfigs.imageUrl;
            }
            return shareWebLinkConfigs.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWebLink() {
            return this.webLink;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLinkTitle() {
            return this.linkTitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLinkDescription() {
            return this.linkDescription;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final ShareWebLinkConfigs copy(String webLink, String linkTitle, String linkDescription, String imageUrl) {
            return new ShareWebLinkConfigs(webLink, linkTitle, linkDescription, imageUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShareWebLinkConfigs)) {
                return false;
            }
            ShareWebLinkConfigs shareWebLinkConfigs = (ShareWebLinkConfigs) other;
            return Intrinsics.areEqual(this.webLink, shareWebLinkConfigs.webLink) && Intrinsics.areEqual(this.linkTitle, shareWebLinkConfigs.linkTitle) && Intrinsics.areEqual(this.linkDescription, shareWebLinkConfigs.linkDescription) && Intrinsics.areEqual(this.imageUrl, shareWebLinkConfigs.imageUrl);
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getLinkDescription() {
            return this.linkDescription;
        }

        public final String getLinkTitle() {
            return this.linkTitle;
        }

        public final String getWebLink() {
            return this.webLink;
        }

        public int hashCode() {
            String str = this.webLink;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.linkTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.linkDescription;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.imageUrl;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "ShareWebLinkConfigs(webLink=" + this.webLink + ", linkTitle=" + this.linkTitle + ", linkDescription=" + this.linkDescription + ", imageUrl=" + this.imageUrl + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.share_lib.ShareUIUtils$handleDeepLinkCallAndShowShareDialogFragment$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.share_lib.ShareUIUtils$handleDeepLinkCallAndShowShareDialogFragment$1", f = "ShareUIUtils.kt", l = {275}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $fragmentActivity;
        final /* synthetic */ OAuthApiClient $httpApiClient;
        final /* synthetic */ ShareDataModel $shareDataModel;
        final /* synthetic */ ShareEnvironment $shareEnvironment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ShareDataModel shareDataModel, FragmentActivity fragmentActivity, ShareEnvironment shareEnvironment, OAuthApiClient oAuthApiClient, Continuation continuation) {
            super(2, continuation);
            this.$shareDataModel = shareDataModel;
            this.$fragmentActivity = fragmentActivity;
            this.$shareEnvironment = shareEnvironment;
            this.$httpApiClient = oAuthApiClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$shareDataModel, this.$fragmentActivity, this.$shareEnvironment, this.$httpApiClient, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    ShareUIUtils$handleDeepLinkCallAndShowShareDialogFragment$1$routerResult$1 shareUIUtils$handleDeepLinkCallAndShowShareDialogFragment$1$routerResult$1 = new ShareUIUtils$handleDeepLinkCallAndShowShareDialogFragment$1$routerResult$1(this.$shareEnvironment, this.$httpApiClient, this.$shareDataModel, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io2, shareUIUtils$handleDeepLinkCallAndShowShareDialogFragment$1$routerResult$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ShareServiceManager.ShareDeepLinkResponseEvent shareDeepLinkResponseEvent = (ShareServiceManager.ShareDeepLinkResponseEvent) obj;
                ShareUIUtils shareUIUtils = ShareUIUtils.INSTANCE;
                shareUIUtils.dismissLoadingDialog();
                String data = shareDeepLinkResponseEvent.getPayload().getData();
                if (!shareDeepLinkResponseEvent.isSuccess() || TextUtils.isEmpty(data)) {
                    shareUIUtils.showErrorToast(this.$fragmentActivity);
                } else {
                    this.$shareDataModel.setRouterCodeValue(data);
                    shareUIUtils.navigationToShareDialogFragment(this.$fragmentActivity, this.$shareDataModel);
                }
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
                ShareUIUtils shareUIUtils2 = ShareUIUtils.INSTANCE;
                shareUIUtils2.dismissLoadingDialog();
                shareUIUtils2.showErrorToast(this.$fragmentActivity);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.share_lib.ShareUIUtils$handlePosterCallAndShowShareDialogFragment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.share_lib.ShareUIUtils$handlePosterCallAndShowShareDialogFragment$1", f = "ShareUIUtils.kt", l = {230, 233}, m = "invokeSuspend")
    static final class C04311 extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $fragmentActivity;
        final /* synthetic */ OAuthApiClient $httpApiClient;
        final /* synthetic */ String $pageCategory;
        final /* synthetic */ ShareDataModel $shareDataModel;
        final /* synthetic */ ShareEnvironment $shareEnvironment;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04311(ShareDataModel shareDataModel, ShareEnvironment shareEnvironment, String str, FragmentActivity fragmentActivity, OAuthApiClient oAuthApiClient, Continuation continuation) {
            super(2, continuation);
            this.$shareDataModel = shareDataModel;
            this.$shareEnvironment = shareEnvironment;
            this.$pageCategory = str;
            this.$fragmentActivity = fragmentActivity;
            this.$httpApiClient = oAuthApiClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04311(this.$shareDataModel, this.$shareEnvironment, this.$pageCategory, this.$fragmentActivity, this.$httpApiClient, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00d2 A[Catch: Exception -> 0x0017, TRY_LEAVE, TryCatch #0 {Exception -> 0x0017, blocks: (B:7:0x0013, B:23:0x0060, B:26:0x0083, B:28:0x0089, B:30:0x008f, B:32:0x0097, B:33:0x00b2, B:35:0x00ba, B:36:0x00bd, B:38:0x00c5, B:39:0x00ca, B:40:0x00d2, B:13:0x0023, B:19:0x0042, B:16:0x002a), top: B:45:0x0009 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ShareServiceManager.ShareTangramStructureEvent shareTangramStructureEvent;
            ShareUIUtils shareUIUtils;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    ShareUIUtils$handlePosterCallAndShowShareDialogFragment$1$posterResult$1 shareUIUtils$handlePosterCallAndShowShareDialogFragment$1$posterResult$1 = new ShareUIUtils$handlePosterCallAndShowShareDialogFragment$1$posterResult$1(this.$shareEnvironment, this.$httpApiClient, this.$pageCategory, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io2, shareUIUtils$handlePosterCallAndShowShareDialogFragment$1$posterResult$1, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    shareTangramStructureEvent = (ShareServiceManager.ShareTangramStructureEvent) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                ShareServiceManager.ShareDeepLinkResponseEvent shareDeepLinkResponseEvent = (ShareServiceManager.ShareDeepLinkResponseEvent) obj;
                shareUIUtils = ShareUIUtils.INSTANCE;
                shareUIUtils.dismissLoadingDialog();
                RemoteStructureBean data = shareTangramStructureEvent.getPayload().getData();
                String data2 = shareDeepLinkResponseEvent.getPayload().getData();
                if (shareTangramStructureEvent.isSuccess() || data == null || !shareDeepLinkResponseEvent.isSuccess() || TextUtils.isEmpty(data2)) {
                    shareUIUtils.showErrorToast(this.$fragmentActivity);
                } else {
                    FacilityPosterInfo facilityPosterInfo = this.$shareDataModel.getFacilityPosterInfo();
                    if (facilityPosterInfo != null) {
                        facilityPosterInfo.setLinkQRCode(Utils.INSTANCE.getShareRouterCodeUrl(this.$shareEnvironment.getStaticBaseUrl(), data2, ShareChannelCode.Save.getTrackCtaValue(), this.$shareDataModel.getTrackingBean()));
                    }
                    FacilityPosterInfo facilityPosterInfo2 = this.$shareDataModel.getFacilityPosterInfo();
                    if (facilityPosterInfo2 != null) {
                        facilityPosterInfo2.setRemoteStructureBean(data);
                    }
                    FacilityPosterInfo facilityPosterInfo3 = this.$shareDataModel.getFacilityPosterInfo();
                    if (facilityPosterInfo3 != null) {
                        facilityPosterInfo3.setPageCategory(this.$pageCategory);
                    }
                    shareUIUtils.navigationToShareDialogFragment(this.$fragmentActivity, this.$shareDataModel);
                }
                return Unit.INSTANCE;
                ShareServiceManager.ShareTangramStructureEvent shareTangramStructureEvent2 = (ShareServiceManager.ShareTangramStructureEvent) obj;
                CoroutineDispatcher io3 = Dispatchers.getIO();
                ShareUIUtils$handlePosterCallAndShowShareDialogFragment$1$routerResult$1 shareUIUtils$handlePosterCallAndShowShareDialogFragment$1$routerResult$1 = new ShareUIUtils$handlePosterCallAndShowShareDialogFragment$1$routerResult$1(this.$shareEnvironment, this.$httpApiClient, this.$shareDataModel, null);
                this.L$0 = shareTangramStructureEvent2;
                this.label = 2;
                Object objWithContext = BuildersKt.withContext(io3, shareUIUtils$handlePosterCallAndShowShareDialogFragment$1$routerResult$1, this);
                if (objWithContext != coroutine_suspended) {
                    shareTangramStructureEvent = shareTangramStructureEvent2;
                    obj = objWithContext;
                    ShareServiceManager.ShareDeepLinkResponseEvent shareDeepLinkResponseEvent2 = (ShareServiceManager.ShareDeepLinkResponseEvent) obj;
                    shareUIUtils = ShareUIUtils.INSTANCE;
                    shareUIUtils.dismissLoadingDialog();
                    RemoteStructureBean data3 = shareTangramStructureEvent.getPayload().getData();
                    String data4 = shareDeepLinkResponseEvent2.getPayload().getData();
                    if (shareTangramStructureEvent.isSuccess()) {
                        shareUIUtils.showErrorToast(this.$fragmentActivity);
                    } else {
                        shareUIUtils.showErrorToast(this.$fragmentActivity);
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
                ShareUIUtils shareUIUtils2 = ShareUIUtils.INSTANCE;
                shareUIUtils2.dismissLoadingDialog();
                shareUIUtils2.showErrorToast(this.$fragmentActivity);
            }
        }
    }

    private ShareUIUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShareServiceManager.ShareDeepLinkResponseEvent callShareDeepLinkService(ShareEnvironment environment, OAuthApiClient httpApiClient, String deepLink) {
        String str = environment.getServiceBaseUrl() + shareRouteCodeApi;
        ShareServiceManager.ShareDeepLinkResponseEvent shareDeepLinkResponseEvent = new ShareServiceManager.ShareDeepLinkResponseEvent();
        HashMap mapNewHashMap = Maps.newHashMap();
        Intrinsics.checkNotNullExpressionValue(mapNewHashMap, "newHashMap(...)");
        mapNewHashMap.put("deepLink", deepLink);
        try {
            shareDeepLinkResponseEvent.setResult(httpApiClient.post(str, ShareRouterCodeResponse.class).withPublicAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).withBody(mapNewHashMap).acceptsJson().setJsonContentType().execute());
            return shareDeepLinkResponseEvent;
        } catch (Exception e) {
            shareDeepLinkResponseEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return shareDeepLinkResponseEvent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShareServiceManager.ShareTangramStructureEvent callSharePosterTangramStructureService(ShareEnvironment environment, OAuthApiClient httpApiClient, String pageCategory) {
        ShareServiceManager.ShareTangramStructureEvent shareTangramStructureEvent = new ShareServiceManager.ShareTangramStructureEvent();
        try {
            shareTangramStructureEvent.setResult(httpApiClient.get(environment.getServiceBaseUrl() + sharePosterApi, RemoteStructureResponse.class).withPublicAuthentication().withHeader(HttpHeaders.CACHE_CONTROL, "no-cache").withResponseDecoder(new Decoder.GsonDecoder(TangramUtils.INSTANCE.getGsonBuilder())).appendPath(pageCategory).acceptsJson().setJsonContentType().execute());
            return shareTangramStructureEvent;
        } catch (IOException e) {
            shareTangramStructureEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return shareTangramStructureEvent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissLoadingDialog() {
        MulanLoadingDialog mulanLoadingDialog = pageLoadingDialog;
        if (mulanLoadingDialog != null) {
            Intrinsics.checkNotNull(mulanLoadingDialog);
            if (mulanLoadingDialog.isShowing()) {
                MulanLoadingDialog mulanLoadingDialog2 = pageLoadingDialog;
                Intrinsics.checkNotNull(mulanLoadingDialog2);
                mulanLoadingDialog2.dismiss();
            }
        }
    }

    public static final List<ChannelMethods> getChannelMethodsForCodeStr(Context context, String categoriesCode) {
        List<String> listEmptyList;
        List<ChannelMethods> listEmptyList2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoriesCode, "categoriesCode");
        Category shareCategories = getShareCategories(context, categoriesCode);
        if (shareCategories == null || (listEmptyList = shareCategories.getMethods()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ShareConfigs shareConfigInfo = getShareConfigInfo(context);
        if (shareConfigInfo == null || (listEmptyList2 = shareConfigInfo.getChannelMethods()) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList2) {
            ChannelMethods channelMethods = (ChannelMethods) obj;
            if (channelMethods.getEnabled() && listEmptyList.contains(channelMethods.getCode())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final Category getShareCategories(Context context, String categoriesCode) {
        List<Category> categories;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoriesCode, "categoriesCode");
        ShareConfigs shareConfigInfo = getShareConfigInfo(context);
        Object obj = null;
        if (shareConfigInfo == null || (categories = shareConfigInfo.getCategories()) == null) {
            return null;
        }
        for (Object obj2 : categories) {
            if (Intrinsics.areEqual(((Category) obj2).getCode(), categoriesCode)) {
                obj = obj2;
                break;
            }
        }
        return (Category) obj;
    }

    public static final List<ChannelMethods> getShareChannelMethods(Context context) {
        List<ChannelMethods> channelMethods;
        Intrinsics.checkNotNullParameter(context, "context");
        ShareConfigs shareConfigInfo = getShareConfigInfo(context);
        return (shareConfigInfo == null || (channelMethods = shareConfigInfo.getChannelMethods()) == null) ? CollectionsKt.emptyList() : channelMethods;
    }

    public static final ShareConfigs getShareConfigInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (ShareConfigs) SharedPreferenceUtility.getObject(context, ShareConstants.SHARE_SERVICE_CONFIG_KEY, null, ShareConfigs.class);
    }

    public static final ShareWebLinkConfigs getShareWebLinkConfigs(Context context, String categoriesCode, String webLinkUrl) {
        Category category;
        List<Category> categories;
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoriesCode, "categoriesCode");
        ShareConfigs shareConfigInfo = getShareConfigInfo(context);
        String iconUrl = null;
        Category generalSettings = shareConfigInfo != null ? shareConfigInfo.getGeneralSettings() : null;
        if (shareConfigInfo == null || (categories = shareConfigInfo.getCategories()) == null) {
            category = null;
        } else {
            Iterator<T> it = categories.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Category) next).getCode(), categoriesCode));
            category = (Category) next;
        }
        String title = category != null ? category.getTitle() : null;
        String description = category != null ? category.getDescription() : null;
        String iconUrl2 = category != null ? category.getIconUrl() : null;
        if (TextUtils.isEmpty(title)) {
            title = generalSettings != null ? generalSettings.getTitle() : null;
        }
        if (TextUtils.isEmpty(description)) {
            description = generalSettings != null ? generalSettings.getDescription() : null;
        }
        if (!TextUtils.isEmpty(iconUrl2)) {
            iconUrl = iconUrl2;
        } else if (generalSettings != null) {
            iconUrl = generalSettings.getIconUrl();
        }
        return new ShareWebLinkConfigs(webLinkUrl, title, description, iconUrl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleDeepLinkCallAndShowShareDialogFragment(FragmentActivity fragmentActivity, ShareDataModel shareDataModel, OAuthApiClient httpApiClient, ShareEnvironment shareEnvironment) {
        if (TextUtils.isEmpty(shareDataModel.getDeepLink())) {
            navigationToShareDialogFragment(fragmentActivity, shareDataModel);
        } else {
            showLoadingDialog(fragmentActivity);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragmentActivity), null, null, new AnonymousClass1(shareDataModel, fragmentActivity, shareEnvironment, httpApiClient, null), 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handlePosterCallAndShowShareDialogFragment(FragmentActivity fragmentActivity, ShareDataModel shareDataModel, OAuthApiClient httpApiClient, ShareEnvironment shareEnvironment, String pageCategory) {
        showLoadingDialog(fragmentActivity);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragmentActivity), null, null, new C04311(shareDataModel, shareEnvironment, pageCategory, fragmentActivity, httpApiClient, null), 3, null);
    }

    static /* synthetic */ void handlePosterCallAndShowShareDialogFragment$default(ShareUIUtils shareUIUtils, FragmentActivity fragmentActivity, ShareDataModel shareDataModel, OAuthApiClient oAuthApiClient, ShareEnvironment shareEnvironment, String str, int i, Object obj) {
        if ((i & 16) != 0) {
            str = finderDetailPageCategory;
        }
        shareUIUtils.handlePosterCallAndShowShareDialogFragment(fragmentActivity, shareDataModel, oAuthApiClient, shareEnvironment, str);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004c A[EDGE_INSN: B:19:0x004c->B:20:0x004d BREAK  A[LOOP:0: B:12:0x002e->B:30:0x002e]] */
    public static final boolean isCategoryShareEnabled(Context context, String categoryCode) {
        boolean z;
        List<Category> categories;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        ShareConfigs shareConfigInfo = getShareConfigInfo(context);
        if (shareConfigInfo != null && (categories = shareConfigInfo.getCategories()) != null) {
            List<Category> list = categories;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Category category = (Category) it.next();
                    if (Intrinsics.areEqual(category.getCode(), categoryCode) && category.getEnabled()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        return isShareToggleOn(context) && z && !getChannelMethodsForCodeStr(context, categoryCode).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004c A[EDGE_INSN: B:19:0x004c->B:20:0x004d BREAK  A[LOOP:0: B:12:0x0028->B:30:0x0028]] */
    public static final boolean isDynamicPageShareToggleOn(Context context) {
        boolean z;
        List<Category> categories;
        Intrinsics.checkNotNullParameter(context, "context");
        ShareConfigs shareConfigInfo = getShareConfigInfo(context);
        if (shareConfigInfo != null && (categories = shareConfigInfo.getCategories()) != null) {
            List<Category> list = categories;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Category category = (Category) it.next();
                    if (Intrinsics.areEqual(category.getCode(), ShareCategoriesCode.CampaignLandingPage.getCode()) && category.getEnabled()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        return isShareToggleOn(context) && z && !getChannelMethodsForCodeStr(context, ShareCategoriesCode.CampaignLandingPage.getCode()).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004c A[EDGE_INSN: B:19:0x004c->B:20:0x004d BREAK  A[LOOP:0: B:12:0x0028->B:30:0x0028]] */
    public static final boolean isFinderDetailsShareToggleOn(Context context) {
        boolean z;
        List<Category> categories;
        Intrinsics.checkNotNullParameter(context, "context");
        ShareConfigs shareConfigInfo = getShareConfigInfo(context);
        if (shareConfigInfo != null && (categories = shareConfigInfo.getCategories()) != null) {
            List<Category> list = categories;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Category category = (Category) it.next();
                    if (Intrinsics.areEqual(category.getCode(), ShareCategoriesCode.FinderDetails.getCode()) && category.getEnabled()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        return isShareToggleOn(context) && z && !getChannelMethodsForCodeStr(context, ShareCategoriesCode.FinderDetails.getCode()).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004c A[EDGE_INSN: B:19:0x004c->B:20:0x004d BREAK  A[LOOP:0: B:12:0x002e->B:30:0x002e]] */
    public static final boolean isHybridPageShareToggleOn(Context context, String categoryCode) {
        boolean z;
        List<Category> categories;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        ShareConfigs shareConfigInfo = getShareConfigInfo(context);
        if (shareConfigInfo != null && (categories = shareConfigInfo.getCategories()) != null) {
            List<Category> list = categories;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Category category = (Category) it.next();
                    if (Intrinsics.areEqual(category.getCode(), categoryCode) && category.getEnabled()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        return isShareToggleOn(context) && z && !getChannelMethodsForCodeStr(context, categoryCode).isEmpty();
    }

    public static final boolean isShareToggleOn(Context context) {
        Category generalSettings;
        Intrinsics.checkNotNullParameter(context, "context");
        ShareConfigs shareConfigInfo = getShareConfigInfo(context);
        return (shareConfigInfo == null || (generalSettings = shareConfigInfo.getGeneralSettings()) == null || !generalSettings.getEnabled() || shareConfigInfo.getCategories().isEmpty() || shareConfigInfo.getChannelMethods().isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigationToShareDialogFragment(FragmentActivity fragmentActivity, ShareDataModel shareDataModel) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastShownTime > 1000) {
            lastShownTime = jCurrentTimeMillis;
            ShareDialogFragment.INSTANCE.getInstance(shareDataModel).show(fragmentActivity.getSupportFragmentManager(), ShareDialogFragment.class.getName());
        }
    }

    public static final void onActivityResult(int requestCode, int resultCode, Intent data) {
        WeiboShareUtils.INSTANCE.getInstance().onActivityResult(data);
        QQShareUtils.INSTANCE.getInstance().onActivityResult(requestCode, resultCode, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showErrorToast(FragmentActivity fragmentActivity) {
        String string = fragmentActivity.getString(com.disney.wdpro.support.R.string.message_notification_change_failed);
        String str = shareMenuToastTag;
        MulanBanner.from(string, str, fragmentActivity).setBannerType(MulanBanner.BannerType.ERROR).setAutoCancelTime(3000).cancelable().build().showAllowingStateLoss(fragmentActivity.getSupportFragmentManager(), str);
    }

    private final void showLoadingDialog(Context context) {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(context, com.disney.wdpro.support.R.style.MulanLoadingDialog);
        pageLoadingDialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
        MulanLoadingDialog mulanLoadingDialog2 = pageLoadingDialog;
        if (mulanLoadingDialog2 != null) {
            mulanLoadingDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.share_lib.ShareUIUtils$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ShareUIUtils.showLoadingDialog$lambda$9(dialogInterface);
                }
            });
        }
        LoadingAnimationUtil loadingAnimationUtil = LoadingAnimationUtil.INSTANCE;
        MulanLoadingDialog mulanLoadingDialog3 = pageLoadingDialog;
        Intrinsics.checkNotNull(mulanLoadingDialog3);
        loadingAnimationUtil.showLoadingPage(mulanLoadingDialog3);
        MulanLoadingDialog mulanLoadingDialog4 = pageLoadingDialog;
        Intrinsics.checkNotNull(mulanLoadingDialog4);
        if (mulanLoadingDialog4.isShowing()) {
            return;
        }
        MulanLoadingDialog mulanLoadingDialog5 = pageLoadingDialog;
        Intrinsics.checkNotNull(mulanLoadingDialog5);
        mulanLoadingDialog5.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLoadingDialog$lambda$9(DialogInterface dialogInterface) {
        INSTANCE.dismissLoadingDialog();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void showShareBitmapDialogFragment(final FragmentActivity fragmentActivity, final ShareDataModel shareDataModel, ACPUtils acpUtils, ShareUICallbackInterface callbacks) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(shareDataModel, "shareDataModel");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        if (SharedPreferenceUtility.getBoolean(fragmentActivity, com.disney.wdpro.support.util.Utils.PRIVACY_POLICY, false)) {
            INSTANCE.navigationToShareDialogFragment(fragmentActivity, shareDataModel);
        } else {
            INSTANCE.showTncPopupDialog(fragmentActivity, acpUtils, callbacks, new Function0() { // from class: com.disney.wdpro.share_lib.ShareUIUtils$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return ShareUIUtils.showShareBitmapDialogFragment$lambda$8(fragmentActivity, shareDataModel);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showShareBitmapDialogFragment$lambda$8(FragmentActivity fragmentActivity, ShareDataModel shareDataModel) {
        INSTANCE.navigationToShareDialogFragment(fragmentActivity, shareDataModel);
        return Unit.INSTANCE;
    }

    private final void showShareDialog(FragmentActivity fragmentActivity, ShareDataModel shareDataModel, OAuthApiClient httpApiClient, ShareEnvironment shareEnvironment) {
        if (isPosterShare(shareDataModel)) {
            handlePosterCallAndShowShareDialogFragment$default(this, fragmentActivity, shareDataModel, httpApiClient, shareEnvironment, null, 16, null);
        } else {
            handleDeepLinkCallAndShowShareDialogFragment(fragmentActivity, shareDataModel, httpApiClient, shareEnvironment);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void showShareDialogFragment(final FragmentActivity fragmentActivity, final ShareDataModel shareDataModel, ACPUtils acpUtils, final OAuthApiClient httpApiClient, final ShareEnvironment shareEnvironment, ShareUICallbackInterface callbacks) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(shareDataModel, "shareDataModel");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(shareEnvironment, "shareEnvironment");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        if (SharedPreferenceUtility.getBoolean(fragmentActivity, com.disney.wdpro.support.util.Utils.PRIVACY_POLICY, false)) {
            INSTANCE.showShareDialog(fragmentActivity, shareDataModel, httpApiClient, shareEnvironment);
        } else {
            INSTANCE.showTncPopupDialog(fragmentActivity, acpUtils, callbacks, new Function0() { // from class: com.disney.wdpro.share_lib.ShareUIUtils$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return ShareUIUtils.showShareDialogFragment$lambda$7(fragmentActivity, shareDataModel, httpApiClient, shareEnvironment);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showShareDialogFragment$lambda$7(FragmentActivity fragmentActivity, ShareDataModel shareDataModel, OAuthApiClient oAuthApiClient, ShareEnvironment shareEnvironment) {
        INSTANCE.showShareDialog(fragmentActivity, shareDataModel, oAuthApiClient, shareEnvironment);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showTncPopupDialog(final FragmentActivity fragmentActivity, ACPUtils acpUtils, final ShareUICallbackInterface callbacks, final Function0 approveTncCallback) {
        TncDialog.showTncPopupDialogUtil$default(fragmentActivity, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.share_lib.ShareUIUtils.showTncPopupDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                SharedPreferenceUtility.putBoolean(fragmentActivity, com.disney.wdpro.support.util.Utils.PRIVACY_POLICY, true);
                SharedPreferenceUtility.putInt(fragmentActivity, com.disney.wdpro.support.util.Utils.PRIVATE_POLICY_ACP_VERSION, 33);
                approveTncCallback.mo3339invoke();
            }
        }, new MulanStyleDialog.ClickLinkListener() { // from class: com.disney.wdpro.share_lib.ShareUIUtils.showTncPopupDialog.2
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickLinkListener
            public void onLinkClick(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                callbacks.onLinkClick(url);
            }
        }, null, TncDialog.getAcpTncVersion(acpUtils), null, 32, null);
    }

    public final FacilityPosterInfo getSharePosterData() {
        return sharePosterData;
    }

    public final boolean isBitmapShare(ShareDataModel shareDataModel) {
        Intrinsics.checkNotNullParameter(shareDataModel, "shareDataModel");
        return shareDataModel.getShareType() == ShareDataType.BITMAP;
    }

    public final boolean isGlimmerShare(ShareDataModel shareDataModel) {
        Intrinsics.checkNotNullParameter(shareDataModel, "shareDataModel");
        return shareDataModel.getShareResourceType() == ShareResourceType.GLIMMER;
    }

    public final boolean isPosterShare(ShareDataModel shareDataModel) {
        Intrinsics.checkNotNullParameter(shareDataModel, "shareDataModel");
        if (shareDataModel.getShareType() != ShareDataType.POSTER || shareDataModel.getFacilityPosterInfo() == null) {
            return false;
        }
        FacilityPosterInfo facilityPosterInfo = shareDataModel.getFacilityPosterInfo();
        Intrinsics.checkNotNull(facilityPosterInfo);
        return !TextUtils.isEmpty(facilityPosterInfo.getDeepLinkQRCode());
    }

    public final void setSharePosterData(FacilityPosterInfo facilityPosterInfo) {
        sharePosterData = facilityPosterInfo;
    }

    public final void updateImageBitmap(Bitmap bitmap) {
        ShareDialogFragment.INSTANCE.getShareDialogFragment().updateImageBitmap(bitmap);
    }
}
