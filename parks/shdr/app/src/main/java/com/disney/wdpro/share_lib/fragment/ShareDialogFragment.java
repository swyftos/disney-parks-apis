package com.disney.wdpro.share_lib.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.share_lib.BaseShare;
import com.disney.wdpro.share_lib.BitmapConvertHelper;
import com.disney.wdpro.share_lib.QQShareUtils;
import com.disney.wdpro.share_lib.R;
import com.disney.wdpro.share_lib.ShareContent;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.share_lib.ShareOperation;
import com.disney.wdpro.share_lib.ShareType;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.Utils;
import com.disney.wdpro.share_lib.WeiboShareUtils;
import com.disney.wdpro.share_lib.adapter.ShareRecyclerViewAdapter;
import com.disney.wdpro.share_lib.databinding.FragmentShareLayoutBinding;
import com.disney.wdpro.share_lib.di.ShareUIComponentProvider;
import com.disney.wdpro.share_lib.entity.FacilityPosterInfo;
import com.disney.wdpro.share_lib.entity.ShareCategoriesCode;
import com.disney.wdpro.share_lib.entity.ShareChannelCode;
import com.disney.wdpro.share_lib.entity.ShareDataModel;
import com.disney.wdpro.share_lib.entity.ShareDataType;
import com.disney.wdpro.share_lib.entity.SharePlanBody;
import com.disney.wdpro.share_lib.entity.WXMiniProgram;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import com.disney.wdpro.share_lib.response.ChannelMethods;
import com.disney.wdpro.share_lib.response.MyPlanShareResponse;
import com.disney.wdpro.share_lib.response.SharePlanInfo;
import com.disney.wdpro.share_lib.shareimpl.ShareImageImpl;
import com.disney.wdpro.share_lib.shareimpl.ShareMiniProgramImpl;
import com.disney.wdpro.share_lib.track.ShareAnalyticsHelper;
import com.disney.wdpro.share_lib.track.TrackingBean;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MyPlanShareConfig;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.util.DensityUtils;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sina.weibo.sdk.common.UiError;
import com.sina.weibo.sdk.share.WbShareCallback;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import com.tencent.tauth.IUiListener;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 w2\u00020\u0001:\u0001wB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J&\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010L2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u001a\u0010M\u001a\u00020D2\u0006\u0010N\u001a\u00020H2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010O\u001a\u00020DH\u0016J\b\u0010P\u001a\u00020DH\u0016J\b\u0010Q\u001a\u00020DH\u0016J\u0010\u0010R\u001a\u00020D2\u0006\u0010S\u001a\u00020TH\u0007J\b\u0010U\u001a\u00020DH\u0002J\b\u0010V\u001a\u00020DH\u0002J\b\u0010W\u001a\u00020DH\u0002J\b\u0010X\u001a\u00020DH\u0002J\b\u0010Y\u001a\u00020DH\u0002J\u0012\u0010Z\u001a\u00020D2\b\u0010[\u001a\u0004\u0018\u00010;H\u0002J\u0010\u0010\\\u001a\u00020D2\u0006\u0010[\u001a\u00020;H\u0002J\u0018\u0010]\u001a\u00020D2\u0006\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020)H\u0002J\u0018\u0010a\u001a\u00020D2\u0006\u0010b\u001a\u00020%2\u0006\u0010c\u001a\u00020)H\u0002J\u0010\u0010d\u001a\u00020D2\u0006\u0010e\u001a\u00020)H\u0002J$\u0010f\u001a\u00020D2\b\u00107\u001a\u0004\u0018\u00010%2\u0010\b\u0002\u0010g\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010hH\u0002J\u0010\u0010i\u001a\u00020)2\u0006\u0010j\u001a\u00020kH\u0002J\n\u0010l\u001a\u0004\u0018\u00010mH\u0002J\u0018\u0010n\u001a\u00020D2\u0006\u0010o\u001a\u00020)2\u0006\u0010p\u001a\u00020qH\u0002J\u0010\u0010v\u001a\u00020D2\b\u0010b\u001a\u0004\u0018\u00010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020)X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020)X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020;0=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010>\u001a\u0004\u0018\u00010)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u000e\u0010A\u001a\u00020BX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020sX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020uX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006x"}, d2 = {"Lcom/disney/wdpro/share_lib/fragment/ShareDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "shareDataModel", "Lcom/disney/wdpro/share_lib/entity/ShareDataModel;", "<init>", "(Lcom/disney/wdpro/share_lib/entity/ShareDataModel;)V", "shareServiceManager", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager;", "getShareServiceManager", "()Lcom/disney/wdpro/share_lib/manager/ShareServiceManager;", "setShareServiceManager", "(Lcom/disney/wdpro/share_lib/manager/ShareServiceManager;)V", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "getEventBus", "()Lcom/squareup/otto/StickyEventBus;", "setEventBus", "(Lcom/squareup/otto/StickyEventBus;)V", "environment", "Lcom/disney/wdpro/share_lib/ShareEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/share_lib/ShareEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/share_lib/ShareEnvironment;)V", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "defaultShareBitmap", "Landroid/graphics/Bitmap;", "shareAnalyticsHelper", "Lcom/disney/wdpro/share_lib/track/ShareAnalyticsHelper;", "myPlanNoPlanShareCode", "", "myPlanShareLimitCode", "bannerAutoCancelLongTime", "", "shareMenuFragmentToastTag", "shareRecyclerViewAdapter", "Lcom/disney/wdpro/share_lib/adapter/ShareRecyclerViewAdapter;", "sharePosterFragment", "Lcom/disney/wdpro/share_lib/fragment/SharePosterFragment;", "shareBitmapFragment", "Lcom/disney/wdpro/share_lib/fragment/ShareBitmapFragment;", "isQQShare", "", "isWechatChannelShare", "posterBitmap", "trackingBean", "Lcom/disney/wdpro/share_lib/track/TrackingBean;", "currentChannelMethods", "Lcom/disney/wdpro/share_lib/response/ChannelMethods;", "menuChannelMethods", "", "routerCodeValue", "getRouterCodeValue", "()Ljava/lang/String;", "mViewBinding", "Lcom/disney/wdpro/share_lib/databinding/FragmentShareLayoutBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onStart", "onStop", "onDestroy", "onSharePlanResponseEvent", "event", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$SharePlanResponseEvent;", "setDialogAttributes", "initView", "initShareListener", "initRecyclerView", "initData", "handelShareMenuClick", "shareChannelMethods", "handleWebDeeLinkShare", "handleMiniProgramShare", "wxMiniProgram", "Lcom/disney/wdpro/share_lib/entity/WXMiniProgram;", "defaultWebPageUrl", "sharePosterChannelMethodsHandle", "bitmap", "shareChannelMethodsCode", "handleBitmapShare", "channelMethodsCode", "handlePosterSaveLocal", "onSavePictureSuccess", "Lkotlin/Function0;", "shareWebLink", "shareChannelCode", "Lcom/disney/wdpro/share_lib/entity/ShareChannelCode;", "getWeiXinShareImageImpl", "Lcom/disney/wdpro/share_lib/shareimpl/ShareImageImpl;", "showToast", "message", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "weiboShareCallback", "Lcom/sina/weibo/sdk/share/WbShareCallback;", "qqShareCallback", "Lcom/tencent/tauth/IUiListener;", "updateImageBitmap", "Companion", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShareDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static ShareDialogFragment shareDialogFragment;

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public AnalyticsHelper analyticsHelper;
    private final int bannerAutoCancelLongTime;
    private ChannelMethods currentChannelMethods;
    private Bitmap defaultShareBitmap;

    @Inject
    public ShareEnvironment environment;

    @Inject
    public StickyEventBus eventBus;
    private boolean isQQShare;
    private boolean isWechatChannelShare;
    private FragmentShareLayoutBinding mViewBinding;
    private final List<ChannelMethods> menuChannelMethods;
    private final String myPlanNoPlanShareCode;
    private final String myPlanShareLimitCode;
    private Bitmap posterBitmap;
    private final IUiListener qqShareCallback;
    private ShareAnalyticsHelper shareAnalyticsHelper;
    private ShareBitmapFragment shareBitmapFragment;
    private ShareDataModel shareDataModel;
    private final String shareMenuFragmentToastTag;
    private SharePosterFragment sharePosterFragment;
    private ShareRecyclerViewAdapter shareRecyclerViewAdapter;

    @Inject
    public ShareServiceManager shareServiceManager;
    private TrackingBean trackingBean;
    private final WbShareCallback weiboShareCallback;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/share_lib/fragment/ShareDialogFragment$Companion;", "", "<init>", "()V", "shareDialogFragment", "Lcom/disney/wdpro/share_lib/fragment/ShareDialogFragment;", "getInstance", "shareDataModel", "Lcom/disney/wdpro/share_lib/entity/ShareDataModel;", "getShareDialogFragment", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final synchronized ShareDialogFragment getInstance(ShareDataModel shareDataModel) {
            ShareDialogFragment shareDialogFragment;
            Intrinsics.checkNotNullParameter(shareDataModel, "shareDataModel");
            shareDialogFragment = null;
            ShareDialogFragment.shareDialogFragment = new ShareDialogFragment(shareDataModel, 0 == true ? 1 : 0);
            ShareDialogFragment shareDialogFragment2 = ShareDialogFragment.shareDialogFragment;
            if (shareDialogFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareDialogFragment");
            } else {
                shareDialogFragment = shareDialogFragment2;
            }
            return shareDialogFragment;
        }

        public final ShareDialogFragment getShareDialogFragment() {
            ShareDialogFragment shareDialogFragment = ShareDialogFragment.shareDialogFragment;
            if (shareDialogFragment != null) {
                return shareDialogFragment;
            }
            Intrinsics.throwUninitializedPropertyAccessException("shareDialogFragment");
            return null;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShareDataType.values().length];
            try {
                iArr[ShareDataType.POSTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShareDataType.BITMAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShareDataType.WEB_LINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ShareDataType.MY_PLAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ShareDialogFragment(ShareDataModel shareDataModel) {
        this.shareDataModel = shareDataModel;
        this.myPlanNoPlanShareCode = "0602B0025";
        this.myPlanShareLimitCode = "0602B0024";
        this.bannerAutoCancelLongTime = 3000;
        this.shareMenuFragmentToastTag = "SHARE_MENU_FRAGMENT_TOAST_TAG";
        this.menuChannelMethods = new ArrayList();
        this.weiboShareCallback = new WbShareCallback() { // from class: com.disney.wdpro.share_lib.fragment.ShareDialogFragment$weiboShareCallback$1
            @Override // com.sina.weibo.sdk.share.WbShareCallback
            public void onCancel() {
                this.this$0.dismissAllowingStateLoss();
            }

            @Override // com.sina.weibo.sdk.share.WbShareCallback
            public void onComplete() {
                this.this$0.dismissAllowingStateLoss();
            }

            @Override // com.sina.weibo.sdk.share.WbShareCallback
            public void onError(UiError error) {
                String str;
                if (this.this$0.isQQShare || error == null || error.errorCode != WeiboShareUtils.INSTANCE.getInstance().getNotInstalledAppErrorCode() || (str = error.errorMessage) == null) {
                    return;
                }
                this.this$0.showToast(str, MulanBanner.BannerType.ERROR);
            }
        };
        this.qqShareCallback = new IUiListener() { // from class: com.disney.wdpro.share_lib.fragment.ShareDialogFragment$qqShareCallback$1
            @Override // com.tencent.tauth.IUiListener
            public void onCancel() {
            }

            @Override // com.tencent.tauth.IUiListener
            public void onComplete(Object o) {
                Intrinsics.checkNotNullParameter(o, "o");
                Function0 onShareSuccess = this.this$0.shareDataModel.getOnShareSuccess();
                if (onShareSuccess != null) {
                    onShareSuccess.mo3339invoke();
                }
            }

            @Override // com.tencent.tauth.IUiListener
            public void onError(com.tencent.tauth.UiError uiError) {
                String str;
                Intrinsics.checkNotNullParameter(uiError, "uiError");
                if (this.this$0.isQQShare && uiError.errorCode == QQShareUtils.INSTANCE.getInstance().getNotInstalledAppErrorCode() && (str = uiError.errorMessage) != null) {
                    this.this$0.showToast(str, MulanBanner.BannerType.ERROR);
                }
            }

            @Override // com.tencent.tauth.IUiListener
            public void onWarning(int code) {
                if (this.this$0.isQQShare && code == -19) {
                    ShareDialogFragment shareDialogFragment2 = this.this$0;
                    String string = shareDialogFragment2.getString(R.string.share_dialog_qq_share_warning_tips);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    shareDialogFragment2.showToast(string, MulanBanner.BannerType.WARNING);
                }
            }
        };
    }

    public /* synthetic */ ShareDialogFragment(ShareDataModel shareDataModel, DefaultConstructorMarker defaultConstructorMarker) {
        this(shareDataModel);
    }

    private final String getRouterCodeValue() {
        return this.shareDataModel.getRouterCodeValue();
    }

    private final ShareImageImpl getWeiXinShareImageImpl() {
        ShareImageImpl shareImageImplWithImage = ShareOperation.withImage(requireContext());
        Intrinsics.checkNotNullExpressionValue(shareImageImplWithImage, "withImage(...)");
        if (shareImageImplWithImage.isWXAppInstalled()) {
            return shareImageImplWithImage;
        }
        String string = getResources().getString(R.string.wx_uninstall_tips);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showToast(string, MulanBanner.BannerType.ERROR);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handelShareMenuClick(ChannelMethods shareChannelMethods) {
        String myPlanChannelType;
        if (shareChannelMethods == null || TextUtils.isEmpty(shareChannelMethods.getCode())) {
            return;
        }
        this.currentChannelMethods = shareChannelMethods;
        int i = WhenMappings.$EnumSwitchMapping$0[this.shareDataModel.getShareType().ordinal()];
        if (i == 1 || i == 2) {
            handleBitmapShare(shareChannelMethods.getCode());
            return;
        }
        if (i == 3) {
            handleWebDeeLinkShare(shareChannelMethods);
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String code = shareChannelMethods.getCode();
        ShareChannelCode shareChannelCode = ShareChannelCode.Wechat;
        if (Intrinsics.areEqual(code, shareChannelCode.getCode())) {
            myPlanChannelType = shareChannelCode.getMyPlanChannelType();
        } else {
            ShareChannelCode shareChannelCode2 = ShareChannelCode.WeChatMoments;
            if (Intrinsics.areEqual(code, shareChannelCode2.getCode())) {
                myPlanChannelType = shareChannelCode2.getMyPlanChannelType();
            } else {
                ShareChannelCode shareChannelCode3 = ShareChannelCode.Weibo;
                if (Intrinsics.areEqual(code, shareChannelCode3.getCode())) {
                    myPlanChannelType = shareChannelCode3.getMyPlanChannelType();
                } else {
                    ShareChannelCode shareChannelCode4 = ShareChannelCode.QQ;
                    if (Intrinsics.areEqual(code, shareChannelCode4.getCode())) {
                        myPlanChannelType = shareChannelCode4.getMyPlanChannelType();
                    } else {
                        ShareChannelCode shareChannelCode5 = ShareChannelCode.QZone;
                        myPlanChannelType = Intrinsics.areEqual(code, shareChannelCode5.getCode()) ? shareChannelCode5.getMyPlanChannelType() : "";
                    }
                }
            }
        }
        getShareServiceManager().callMyPlanShareService(new SharePlanBody(this.shareDataModel.getPlanId(), myPlanChannelType, this.shareDataModel.getPlanSource()));
    }

    private final void handleBitmapShare(final String channelMethodsCode) {
        View layoutView;
        RecyclerView posterRecyclerView;
        if (this.shareDataModel.getImageBitmap() != null) {
            Bitmap imageBitmap = this.shareDataModel.getImageBitmap();
            Intrinsics.checkNotNull(imageBitmap);
            sharePosterChannelMethodsHandle(imageBitmap, channelMethodsCode);
            return;
        }
        Bitmap bitmap = this.posterBitmap;
        if (bitmap != null) {
            Intrinsics.checkNotNull(bitmap);
            sharePosterChannelMethodsHandle(bitmap, channelMethodsCode);
            return;
        }
        SharePosterFragment sharePosterFragment = this.sharePosterFragment;
        if (sharePosterFragment != null && (posterRecyclerView = sharePosterFragment.getPosterRecyclerView()) != null) {
            BitmapConvertHelper.INSTANCE.recycleViewConvert(posterRecyclerView, new BitmapConvertHelper.IBitmapConvertCallBack() { // from class: com.disney.wdpro.share_lib.fragment.ShareDialogFragment$handleBitmapShare$1$1
                @Override // com.disney.wdpro.share_lib.BitmapConvertHelper.IBitmapConvertCallBack
                public void onResult(Bitmap bitmap2) {
                    if (bitmap2 != null) {
                        ShareDialogFragment shareDialogFragment2 = this.this$0;
                        String str = channelMethodsCode;
                        shareDialogFragment2.posterBitmap = bitmap2;
                        Bitmap bitmap3 = shareDialogFragment2.posterBitmap;
                        Intrinsics.checkNotNull(bitmap3);
                        shareDialogFragment2.sharePosterChannelMethodsHandle(bitmap3, str);
                    }
                }
            });
        }
        ShareBitmapFragment shareBitmapFragment = this.shareBitmapFragment;
        if (shareBitmapFragment == null || (layoutView = shareBitmapFragment.getLayoutView()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new ShareDialogFragment$handleBitmapShare$2$1(layoutView, this, channelMethodsCode, null), 2, null);
    }

    private final void handleMiniProgramShare(final WXMiniProgram wxMiniProgram, final String defaultWebPageUrl) {
        final ShareDataModel shareDataModel = this.shareDataModel;
        Utils utils = Utils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        utils.loadThumb(contextRequireContext, wxMiniProgram.getThumbImage(), new Function1() { // from class: com.disney.wdpro.share_lib.fragment.ShareDialogFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShareDialogFragment.handleMiniProgramShare$lambda$12$lambda$11(this.f$0, wxMiniProgram, shareDataModel, defaultWebPageUrl, (Bitmap) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleMiniProgramShare$lambda$12$lambda$11(ShareDialogFragment shareDialogFragment2, WXMiniProgram wXMiniProgram, ShareDataModel shareDataModel, String str, Bitmap bitmap) {
        ShareMiniProgramImpl miniProgramID = ShareOperation.withMiniProgram(shareDialogFragment2.requireContext()).setMiniProgramID(wXMiniProgram.getId());
        String subPath = wXMiniProgram.getSubPath();
        if (subPath == null) {
            subPath = "";
        }
        ShareMiniProgramImpl miniProgramPath = miniProgramID.setMiniProgramPath(subPath);
        String linkTitle = shareDataModel.getLinkTitle();
        if (linkTitle == null) {
            linkTitle = "";
        }
        ShareMiniProgramImpl title = miniProgramPath.setTitle(linkTitle);
        String description = shareDataModel.getDescription();
        ShareMiniProgramImpl description2 = title.setDescription(description != null ? description : "");
        if (bitmap == null && (bitmap = shareDialogFragment2.defaultShareBitmap) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultShareBitmap");
            bitmap = null;
        }
        ShareMiniProgramImpl webpageUrl = description2.setThumbImage(bitmap).setWebpageUrl(str);
        String currentEnvironment = shareDialogFragment2.getEnvironment().getCurrentEnvironment();
        if (StringsKt.equals(currentEnvironment, "production", true) || StringsKt.equals(currentEnvironment, "Ali-SL", true)) {
            webpageUrl.setTypeRelease();
        } else {
            webpageUrl.setTypePreview();
        }
        webpageUrl.shareToSession();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePosterSaveLocal(Bitmap posterBitmap, Function0 onSavePictureSuccess) {
        if (posterBitmap != null) {
            QQShareUtils companion = QQShareUtils.INSTANCE.getInstance();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            boolean zSaveImageToGallery = companion.saveImageToGallery(contextRequireContext, posterBitmap, "", "");
            if (zSaveImageToGallery && onSavePictureSuccess != null) {
                onSavePictureSuccess.mo3339invoke();
            }
            String string = getString(zSaveImageToGallery ? R.string.share_dialog_save_success_tips : R.string.share_dialog_save_fail_tips);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showToast(string, zSaveImageToGallery ? MulanBanner.BannerType.SUCCESS : MulanBanner.BannerType.ERROR);
        }
        dismissAllowingStateLoss();
    }

    static /* synthetic */ void handlePosterSaveLocal$default(ShareDialogFragment shareDialogFragment2, Bitmap bitmap, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        shareDialogFragment2.handlePosterSaveLocal(bitmap, function0);
    }

    private final void handleWebDeeLinkShare(ChannelMethods shareChannelMethods) {
        Bitmap bitmap;
        Bitmap bitmap2;
        ShareDataModel shareDataModel = this.shareDataModel;
        String code = shareChannelMethods.getCode();
        ShareChannelCode shareChannelCode = ShareChannelCode.Wechat;
        Bitmap bitmap3 = null;
        if (Intrinsics.areEqual(code, shareChannelCode.getCode()) || Intrinsics.areEqual(code, ShareChannelCode.WeChatMoments.getCode())) {
            this.isQQShare = false;
            this.isWechatChannelShare = true;
            boolean zAreEqual = Intrinsics.areEqual(shareChannelMethods.getCode(), shareChannelCode.getCode());
            String strShareWebLink = shareWebLink(zAreEqual ? shareChannelCode : ShareChannelCode.WeChatMoments);
            String trackCtaValue = zAreEqual ? shareChannelCode.getTrackCtaValue() : ShareChannelCode.WeChatMoments.getTrackCtaValue();
            if (getWeiXinShareImageImpl() == null || TextUtils.isEmpty(strShareWebLink)) {
                return;
            }
            TrackingBean trackingBean = shareDataModel.getTrackingBean();
            if (trackingBean != null) {
                ShareAnalyticsHelper shareAnalyticsHelper = this.shareAnalyticsHelper;
                if (shareAnalyticsHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareAnalyticsHelper");
                    shareAnalyticsHelper = null;
                }
                shareAnalyticsHelper.shareMenuButtonClickTrack(shareDataModel.getShareType(), trackingBean.getScreenType(), trackingBean.getPageName(), trackCtaValue);
            }
            if (zAreEqual && shareDataModel.getWxMiniProgram() != null) {
                WXMiniProgram wxMiniProgram = shareDataModel.getWxMiniProgram();
                Intrinsics.checkNotNull(wxMiniProgram);
                if (!TextUtils.isEmpty(wxMiniProgram.getId())) {
                    WXMiniProgram wxMiniProgram2 = shareDataModel.getWxMiniProgram();
                    Intrinsics.checkNotNull(wxMiniProgram2);
                    handleMiniProgramShare(wxMiniProgram2, strShareWebLink);
                    return;
                }
            }
            ShareContent.Builder builder = new ShareContent.Builder();
            String linkTitle = shareDataModel.getLinkTitle();
            if (linkTitle == null) {
                linkTitle = "";
            }
            ShareContent.Builder title = builder.setTitle(linkTitle);
            String description = shareDataModel.getDescription();
            ShareContent.Builder description2 = title.setDescription(description != null ? description : "");
            Bitmap imageBitmap = shareDataModel.getImageBitmap();
            if (imageBitmap == null && (imageBitmap = this.defaultShareBitmap) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultShareBitmap");
            } else {
                bitmap3 = imageBitmap;
            }
            ShareContent shareContentBuild = description2.setMiniProgramBackgroundImage(bitmap3).setImageUrl(shareDataModel.getImageUrl()).setWebPageUrl(strShareWebLink).build();
            Intrinsics.checkNotNullExpressionValue(shareContentBuild, "build(...)");
            if (Intrinsics.areEqual(shareChannelMethods.getCode(), shareChannelCode.getCode())) {
                ShareOperation.newInstance(requireContext(), ShareType.WECHAT_SHARE, shareContentBuild).share();
                return;
            }
            ShareOperation shareOperationNewInstance = ShareOperation.newInstance(requireContext(), ShareType.WECHAT_SHARE, shareContentBuild);
            shareOperationNewInstance.setScene(1);
            shareOperationNewInstance.share();
            return;
        }
        ShareChannelCode shareChannelCode2 = ShareChannelCode.Weibo;
        if (Intrinsics.areEqual(code, shareChannelCode2.getCode())) {
            this.isQQShare = false;
            this.isWechatChannelShare = false;
            String strShareWebLink2 = shareWebLink(shareChannelCode2);
            if (TextUtils.isEmpty(strShareWebLink2)) {
                return;
            }
            TrackingBean trackingBean2 = shareDataModel.getTrackingBean();
            if (trackingBean2 != null) {
                ShareAnalyticsHelper shareAnalyticsHelper2 = this.shareAnalyticsHelper;
                if (shareAnalyticsHelper2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareAnalyticsHelper");
                    shareAnalyticsHelper2 = null;
                }
                shareAnalyticsHelper2.shareMenuButtonClickTrack(shareDataModel.getShareType(), trackingBean2.getScreenType(), trackingBean2.getPageName(), shareChannelCode2.getTrackCtaValue());
            }
            WeiboShareUtils.Companion companion = WeiboShareUtils.INSTANCE;
            WeiboShareUtils companion2 = companion.getInstance();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            companion2.initWeiBoSdk(contextRequireContext);
            WeiboShareUtils companion3 = companion.getInstance();
            ComponentActivity componentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(componentActivityRequireActivity, "requireActivity(...)");
            String imageUrl = shareDataModel.getImageUrl();
            String linkTitle2 = shareDataModel.getLinkTitle();
            String description3 = shareDataModel.getDescription();
            Bitmap imageBitmap2 = shareDataModel.getImageBitmap();
            if (imageBitmap2 == null) {
                Bitmap bitmap4 = this.defaultShareBitmap;
                if (bitmap4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("defaultShareBitmap");
                    bitmap2 = null;
                } else {
                    bitmap2 = bitmap4;
                }
            } else {
                bitmap2 = imageBitmap2;
            }
            companion3.shareLinkToWeibo(componentActivityRequireActivity, strShareWebLink2, imageUrl, linkTitle2, description3, bitmap2);
            return;
        }
        ShareChannelCode shareChannelCode3 = ShareChannelCode.QQ;
        if (Intrinsics.areEqual(code, shareChannelCode3.getCode()) || Intrinsics.areEqual(code, ShareChannelCode.QZone.getCode())) {
            this.isQQShare = true;
            this.isWechatChannelShare = false;
            String code2 = shareChannelMethods.getCode();
            ShareChannelCode shareChannelCode4 = ShareChannelCode.QZone;
            boolean zAreEqual2 = Intrinsics.areEqual(code2, shareChannelCode4.getCode());
            String strShareWebLink3 = shareWebLink(zAreEqual2 ? shareChannelCode4 : shareChannelCode3);
            if (TextUtils.isEmpty(strShareWebLink3)) {
                return;
            }
            TrackingBean trackingBean3 = shareDataModel.getTrackingBean();
            if (trackingBean3 != null) {
                String trackCtaValue2 = zAreEqual2 ? shareChannelCode4.getTrackCtaValue() : shareChannelCode3.getTrackCtaValue();
                ShareAnalyticsHelper shareAnalyticsHelper3 = this.shareAnalyticsHelper;
                if (shareAnalyticsHelper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareAnalyticsHelper");
                    shareAnalyticsHelper3 = null;
                }
                shareAnalyticsHelper3.shareMenuButtonClickTrack(shareDataModel.getShareType(), trackingBean3.getScreenType(), trackingBean3.getPageName(), trackCtaValue2);
            }
            QQShareUtils.Companion companion4 = QQShareUtils.INSTANCE;
            QQShareUtils companion5 = companion4.getInstance();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            companion5.initTencentQQSdk(contextRequireContext2);
            QQShareUtils companion6 = companion4.getInstance();
            ComponentActivity componentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(componentActivityRequireActivity2, "requireActivity(...)");
            String imageUrl2 = shareDataModel.getImageUrl();
            Bitmap imageBitmap3 = shareDataModel.getImageBitmap();
            if (imageBitmap3 == null && (imageBitmap3 = this.defaultShareBitmap) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultShareBitmap");
                bitmap = null;
            } else {
                bitmap = imageBitmap3;
            }
            companion6.shareLinkToQQorQZone(componentActivityRequireActivity2, zAreEqual2, imageUrl2, bitmap, shareDataModel.getLinkTitle(), shareDataModel.getDescription(), strShareWebLink3, this.qqShareCallback);
        }
    }

    private final void initData() {
        List listTake;
        List<ChannelMethods> channelMethods = this.shareDataModel.getChannelMethods();
        if (channelMethods == null || (listTake = CollectionsKt.take(channelMethods, 10)) == null) {
            return;
        }
        this.menuChannelMethods.addAll(listTake);
    }

    private final void initRecyclerView() {
        int i = 5;
        if (this.menuChannelMethods.size() > 5) {
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if ((getResources().getDimensionPixelSize(R.dimen.icon_share_item_layout_weight) * 6) + (getResources().getDimensionPixelSize(com.disney.wdpro.support.R.dimen.margin_4) * 5) <= densityUtils.getScreenRealWidth(contextRequireContext) - (getResources().getDimensionPixelSize(com.disney.wdpro.support.R.dimen.margin_12) * 2)) {
                i = 6;
            }
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), i);
        this.shareRecyclerViewAdapter = new ShareRecyclerViewAdapter();
        FragmentShareLayoutBinding fragmentShareLayoutBinding = this.mViewBinding;
        FragmentShareLayoutBinding fragmentShareLayoutBinding2 = null;
        if (fragmentShareLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            fragmentShareLayoutBinding = null;
        }
        fragmentShareLayoutBinding.shareRecyclerView.setLayoutManager(gridLayoutManager);
        FragmentShareLayoutBinding fragmentShareLayoutBinding3 = this.mViewBinding;
        if (fragmentShareLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
        } else {
            fragmentShareLayoutBinding2 = fragmentShareLayoutBinding3;
        }
        fragmentShareLayoutBinding2.shareRecyclerView.setAdapter(this.shareRecyclerViewAdapter);
        ShareRecyclerViewAdapter shareRecyclerViewAdapter = this.shareRecyclerViewAdapter;
        if (shareRecyclerViewAdapter != null) {
            shareRecyclerViewAdapter.setModels(this.menuChannelMethods);
        }
        ShareRecyclerViewAdapter shareRecyclerViewAdapter2 = this.shareRecyclerViewAdapter;
        if (shareRecyclerViewAdapter2 != null) {
            shareRecyclerViewAdapter2.setOnItemClickListener(new ShareRecyclerViewAdapter.OnItemClickListener() { // from class: com.disney.wdpro.share_lib.fragment.ShareDialogFragment.initRecyclerView.1
                @Override // com.disney.wdpro.share_lib.adapter.ShareRecyclerViewAdapter.OnItemClickListener
                public void itemClick(int position, ChannelMethods shareItemModel) {
                    Intrinsics.checkNotNullParameter(shareItemModel, "shareItemModel");
                    ShareDialogFragment.this.handelShareMenuClick(shareItemModel);
                }
            });
        }
    }

    private final void initShareListener() {
        WeiboShareUtils.INSTANCE.getInstance().setWbShareCallback(this.weiboShareCallback);
        QQShareUtils.INSTANCE.getInstance().setShareCallbackIUiListener(this.qqShareCallback);
    }

    private final void initView() {
        FragmentShareLayoutBinding fragmentShareLayoutBinding = this.mViewBinding;
        FragmentShareLayoutBinding fragmentShareLayoutBinding2 = null;
        if (fragmentShareLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            fragmentShareLayoutBinding = null;
        }
        TextView textView = fragmentShareLayoutBinding.shareTitle;
        String shareMenuTitle = this.shareDataModel.getShareMenuTitle();
        textView.setText((shareMenuTitle == null || shareMenuTitle.length() == 0) ? getString(R.string.share_dialog_window_title_text) : this.shareDataModel.getShareMenuTitle());
        this.defaultShareBitmap = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), com.disney.shdr.geo_location.R.drawable.ic_launcher);
        if (ShareUIUtils.INSTANCE.isBitmapShare(this.shareDataModel)) {
            FragmentShareLayoutBinding fragmentShareLayoutBinding3 = this.mViewBinding;
            if (fragmentShareLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
                fragmentShareLayoutBinding3 = null;
            }
            fragmentShareLayoutBinding3.fragmentContainer.setPadding(0, 0, 0, 0);
        }
        this.defaultShareBitmap = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), com.disney.shdr.geo_location.R.drawable.ic_launcher);
        this.trackingBean = this.shareDataModel.getTrackingBean();
        this.shareAnalyticsHelper = new ShareAnalyticsHelper(getAnalyticsHelper());
        initRecyclerView();
        FragmentShareLayoutBinding fragmentShareLayoutBinding4 = this.mViewBinding;
        if (fragmentShareLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
        } else {
            fragmentShareLayoutBinding2 = fragmentShareLayoutBinding4;
        }
        fragmentShareLayoutBinding2.shareClose.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.share_lib.fragment.ShareDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareDialogFragment.initView$lambda$4(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$4(ShareDialogFragment shareDialogFragment2, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        shareDialogFragment2.dismissAllowingStateLoss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setDialogAttributes() {
        Window window;
        Window window2;
        Window window3;
        Window window4;
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = (dialog == null || (window4 = dialog.getWindow()) == null) ? null : window4.getAttributes();
        if (attributes != null) {
            attributes.gravity = 80;
        }
        if (attributes != null) {
            attributes.windowAnimations = R.style.bottomShare_animation;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            window3.setAttributes(attributes);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog4 = getDialog();
        if (dialog4 == null || (window = dialog4.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sharePosterChannelMethodsHandle(final Bitmap bitmap, String shareChannelMethodsCode) {
        ShareImageImpl image;
        ShareImageImpl image2;
        Function1 onShareItemClick = this.shareDataModel.getOnShareItemClick();
        if (onShareItemClick != null) {
            onShareItemClick.invoke(shareChannelMethodsCode);
        }
        ShareChannelCode shareChannelCode = ShareChannelCode.Wechat;
        if (Intrinsics.areEqual(shareChannelMethodsCode, shareChannelCode.getCode())) {
            this.isQQShare = false;
            this.isWechatChannelShare = true;
            TrackingBean trackingBean = this.trackingBean;
            if (trackingBean != null) {
                ShareAnalyticsHelper shareAnalyticsHelper = this.shareAnalyticsHelper;
                if (shareAnalyticsHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareAnalyticsHelper");
                    shareAnalyticsHelper = null;
                }
                shareAnalyticsHelper.shareMenuButtonClickTrack(null, trackingBean.getScreenType(), trackingBean.getPageName(), shareChannelCode.getTrackCtaValue());
            }
            ShareImageImpl weiXinShareImageImpl = getWeiXinShareImageImpl();
            if (weiXinShareImageImpl == null || (image2 = weiXinShareImageImpl.setImage(bitmap)) == null) {
                return;
            }
            image2.shareToSessionWithCallback(this.shareDataModel.getOnShareSuccess());
            return;
        }
        ShareChannelCode shareChannelCode2 = ShareChannelCode.WeChatMoments;
        if (Intrinsics.areEqual(shareChannelMethodsCode, shareChannelCode2.getCode())) {
            this.isQQShare = false;
            this.isWechatChannelShare = true;
            TrackingBean trackingBean2 = this.trackingBean;
            if (trackingBean2 != null) {
                ShareAnalyticsHelper shareAnalyticsHelper2 = this.shareAnalyticsHelper;
                if (shareAnalyticsHelper2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareAnalyticsHelper");
                    shareAnalyticsHelper2 = null;
                }
                shareAnalyticsHelper2.shareMenuButtonClickTrack(null, trackingBean2.getScreenType(), trackingBean2.getPageName(), shareChannelCode2.getTrackCtaValue());
            }
            ShareImageImpl weiXinShareImageImpl2 = getWeiXinShareImageImpl();
            if (weiXinShareImageImpl2 == null || (image = weiXinShareImageImpl2.setImage(bitmap)) == null) {
                return;
            }
            image.shareToTimelineCallback(this.shareDataModel.getOnShareSuccess());
            return;
        }
        ShareChannelCode shareChannelCode3 = ShareChannelCode.Weibo;
        if (Intrinsics.areEqual(shareChannelMethodsCode, shareChannelCode3.getCode())) {
            this.isQQShare = false;
            this.isWechatChannelShare = false;
            TrackingBean trackingBean3 = this.trackingBean;
            if (trackingBean3 != null) {
                ShareAnalyticsHelper shareAnalyticsHelper3 = this.shareAnalyticsHelper;
                if (shareAnalyticsHelper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareAnalyticsHelper");
                    shareAnalyticsHelper3 = null;
                }
                shareAnalyticsHelper3.shareMenuButtonClickTrack(null, trackingBean3.getScreenType(), trackingBean3.getPageName(), shareChannelCode3.getTrackCtaValue());
            }
            WeiboShareUtils.Companion companion = WeiboShareUtils.INSTANCE;
            WeiboShareUtils companion2 = companion.getInstance();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            companion2.initWeiBoSdk(contextRequireContext);
            WeiboShareUtils companion3 = companion.getInstance();
            ComponentActivity componentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(componentActivityRequireActivity, "requireActivity(...)");
            companion3.shareCompressionImagesToWeiboCallback(componentActivityRequireActivity, null, bitmap, this.shareDataModel.getOnShareSuccess());
            return;
        }
        ShareChannelCode shareChannelCode4 = ShareChannelCode.QQ;
        if (Intrinsics.areEqual(shareChannelMethodsCode, shareChannelCode4.getCode())) {
            this.isQQShare = true;
            this.isWechatChannelShare = false;
            TrackingBean trackingBean4 = this.trackingBean;
            if (trackingBean4 != null) {
                ShareAnalyticsHelper shareAnalyticsHelper4 = this.shareAnalyticsHelper;
                if (shareAnalyticsHelper4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareAnalyticsHelper");
                    shareAnalyticsHelper4 = null;
                }
                shareAnalyticsHelper4.shareMenuButtonClickTrack(null, trackingBean4.getScreenType(), trackingBean4.getPageName(), shareChannelCode4.getTrackCtaValue());
            }
            QQShareUtils.Companion companion4 = QQShareUtils.INSTANCE;
            QQShareUtils companion5 = companion4.getInstance();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            companion5.initTencentQQSdk(contextRequireContext2);
            QQShareUtils companion6 = companion4.getInstance();
            ComponentActivity componentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(componentActivityRequireActivity2, "requireActivity(...)");
            companion6.shareImageToQQ((Activity) componentActivityRequireActivity2, bitmap, this.qqShareCallback);
            return;
        }
        ShareChannelCode shareChannelCode5 = ShareChannelCode.QZone;
        if (!Intrinsics.areEqual(shareChannelMethodsCode, shareChannelCode5.getCode())) {
            if (Intrinsics.areEqual(shareChannelMethodsCode, ShareChannelCode.Save.getCode())) {
                this.isQQShare = false;
                this.isWechatChannelShare = false;
                QQShareUtils companion7 = QQShareUtils.INSTANCE.getInstance();
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                companion7.checkPermission(contextRequireContext3, new BaseShare.CheckPermissionCallback() { // from class: com.disney.wdpro.share_lib.fragment.ShareDialogFragment.sharePosterChannelMethodsHandle.6
                    @Override // com.disney.wdpro.share_lib.BaseShare.CheckPermissionCallback
                    public void approved() {
                        TrackingBean trackingBean5 = ShareDialogFragment.this.trackingBean;
                        if (trackingBean5 != null) {
                            ShareAnalyticsHelper shareAnalyticsHelper5 = ShareDialogFragment.this.shareAnalyticsHelper;
                            if (shareAnalyticsHelper5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("shareAnalyticsHelper");
                                shareAnalyticsHelper5 = null;
                            }
                            shareAnalyticsHelper5.shareMenuButtonClickTrack(null, trackingBean5.getScreenType(), trackingBean5.getPageName(), ShareChannelCode.Save.getTrackCtaValue());
                        }
                        ShareDialogFragment shareDialogFragment2 = ShareDialogFragment.this;
                        shareDialogFragment2.handlePosterSaveLocal(bitmap, shareDialogFragment2.shareDataModel.getOnSavePictureSuccess());
                    }
                });
                return;
            }
            return;
        }
        this.isQQShare = true;
        this.isWechatChannelShare = false;
        TrackingBean trackingBean5 = this.trackingBean;
        if (trackingBean5 != null) {
            ShareAnalyticsHelper shareAnalyticsHelper5 = this.shareAnalyticsHelper;
            if (shareAnalyticsHelper5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareAnalyticsHelper");
                shareAnalyticsHelper5 = null;
            }
            shareAnalyticsHelper5.shareMenuButtonClickTrack(null, trackingBean5.getScreenType(), trackingBean5.getPageName(), shareChannelCode5.getTrackCtaValue());
        }
        QQShareUtils.Companion companion8 = QQShareUtils.INSTANCE;
        QQShareUtils companion9 = companion8.getInstance();
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        companion9.initTencentQQSdk(contextRequireContext4);
        QQShareUtils companion10 = companion8.getInstance();
        ComponentActivity componentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(componentActivityRequireActivity3, "requireActivity(...)");
        companion10.shareImageToQZone((Activity) componentActivityRequireActivity3, bitmap, this.qqShareCallback);
    }

    private final String shareWebLink(ShareChannelCode shareChannelCode) {
        String shareUrlFormat;
        if (this.shareDataModel.getShareType() == ShareDataType.MY_PLAN) {
            String webLink = this.shareDataModel.getWebLink();
            return webLink == null ? "" : webLink;
        }
        if (this.shareDataModel.getShareType() != ShareDataType.WEB_LINK) {
            return "";
        }
        if (TextUtils.isEmpty(getRouterCodeValue())) {
            shareUrlFormat = Utils.INSTANCE.getShareUrlFormat(this.shareDataModel.getWebLink(), shareChannelCode.getTrackCtaValue(), this.shareDataModel.getTrackingBean());
        } else {
            Utils utils = Utils.INSTANCE;
            String staticBaseUrl = getEnvironment().getStaticBaseUrl();
            String routerCodeValue = getRouterCodeValue();
            Intrinsics.checkNotNull(routerCodeValue);
            shareUrlFormat = utils.getShareRouterCodeUrl(staticBaseUrl, routerCodeValue, shareChannelCode.getTrackCtaValue(), this.shareDataModel.getTrackingBean());
        }
        String string = URI.create(StringsKt.replace$default(shareUrlFormat, " ", "%20", false, 4, (Object) null)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showToast(String message, MulanBanner.BannerType bannerType) {
        MulanBanner.from(message, this.shareMenuFragmentToastTag, requireActivity()).setBannerType(bannerType).setAutoCancelTime(this.bannerAutoCancelLongTime).cancelable().build().showAllowingStateLoss(requireActivity().getSupportFragmentManager(), this.shareMenuFragmentToastTag);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            return analyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final ShareEnvironment getEnvironment() {
        ShareEnvironment shareEnvironment = this.environment;
        if (shareEnvironment != null) {
            return shareEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("environment");
        return null;
    }

    public final StickyEventBus getEventBus() {
        StickyEventBus stickyEventBus = this.eventBus;
        if (stickyEventBus != null) {
            return stickyEventBus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
        return null;
    }

    public final ShareServiceManager getShareServiceManager() {
        ShareServiceManager shareServiceManager = this.shareServiceManager;
        if (shareServiceManager != null) {
            return shareServiceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shareServiceManager");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.requestFeature(1);
        }
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.share_lib.di.ShareUIComponentProvider");
        ((ShareUIComponentProvider) application).getShareUIComponent().inject(this);
        getEventBus().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mViewBinding = FragmentShareLayoutBinding.inflate(inflater, container, false);
        ShareUIUtils shareUIUtils = ShareUIUtils.INSTANCE;
        if (shareUIUtils.isPosterShare(this.shareDataModel)) {
            SharePosterFragment.Companion companion = SharePosterFragment.INSTANCE;
            FacilityPosterInfo facilityPosterInfo = this.shareDataModel.getFacilityPosterInfo();
            Intrinsics.checkNotNull(facilityPosterInfo);
            SharePosterFragment sharePosterFragmentNewInstance = companion.newInstance(facilityPosterInfo);
            this.sharePosterFragment = sharePosterFragmentNewInstance;
            if (sharePosterFragmentNewInstance != null) {
                getChildFragmentManager().beginTransaction().replace(R.id.fragmentContainer, sharePosterFragmentNewInstance).commit();
            }
        } else if (shareUIUtils.isBitmapShare(this.shareDataModel) && shareUIUtils.isGlimmerShare(this.shareDataModel)) {
            ShareBitmapFragment.Companion companion2 = ShareBitmapFragment.INSTANCE;
            View layoutView = this.shareDataModel.getLayoutView();
            Intrinsics.checkNotNull(layoutView);
            ShareBitmapFragment shareBitmapFragmentNewInstance = companion2.newInstance(layoutView);
            this.shareBitmapFragment = shareBitmapFragmentNewInstance;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            int i = R.id.fragmentContainer;
            Intrinsics.checkNotNull(shareBitmapFragmentNewInstance);
            fragmentTransactionBeginTransaction.replace(i, shareBitmapFragmentNewInstance).commit();
        }
        FragmentShareLayoutBinding fragmentShareLayoutBinding = this.mViewBinding;
        if (fragmentShareLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            fragmentShareLayoutBinding = null;
        }
        ConstraintLayout root = fragmentShareLayoutBinding.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getEventBus().unregister(this);
        this.posterBitmap = null;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Subscribe
    public final void onSharePlanResponseEvent(ShareServiceManager.SharePlanResponseEvent event) {
        String shareGeneralToast;
        String maxShareCountToast;
        String noSharableItemsToast;
        String imageUrl;
        String linkTitle;
        String linkDescription;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = "";
        if (event.isSuccess() && event.getPayload() != null) {
            MyPlanShareResponse payload = event.getPayload();
            if ((payload != null ? payload.getData() : null) != null) {
                SharePlanInfo data = event.getPayload().getData();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                ShareUIUtils.ShareWebLinkConfigs shareWebLinkConfigs = ShareUIUtils.getShareWebLinkConfigs(contextRequireContext, ShareCategoriesCode.MyPlanList.getCode(), data != null ? data.getWebShareUrl() : null);
                this.shareDataModel.setWebLink(data != null ? data.getWebShareUrl() : null);
                ShareDataModel shareDataModel = this.shareDataModel;
                if (data == null || (imageUrl = data.getImageUrl()) == null) {
                    imageUrl = shareWebLinkConfigs.getImageUrl();
                }
                shareDataModel.setImageUrl(imageUrl);
                ShareDataModel shareDataModel2 = this.shareDataModel;
                if ((data == null || (linkTitle = data.getTitle()) == null) && (linkTitle = shareWebLinkConfigs.getLinkTitle()) == null) {
                    linkTitle = "";
                }
                shareDataModel2.setLinkTitle(linkTitle);
                this.shareDataModel.setDescription(((data == null || (linkDescription = data.getDescription()) == null) && (linkDescription = shareWebLinkConfigs.getLinkDescription()) == null) ? "" : linkDescription);
                ChannelMethods channelMethods = this.currentChannelMethods;
                if (channelMethods != null) {
                    handleWebDeeLinkShare(channelMethods);
                    return;
                }
                return;
            }
        }
        MyPlanShareResponse payload2 = event.getPayload();
        String code = payload2 != null ? payload2.getCode() : null;
        if (Intrinsics.areEqual(code, this.myPlanNoPlanShareCode)) {
            MyPlanShareConfig myPlanShareConfig = getAcpUtils().getMyPlanShareConfig();
            if (myPlanShareConfig != null && (noSharableItemsToast = myPlanShareConfig.getNoSharableItemsToast()) != null) {
                str = noSharableItemsToast;
            }
            showToast(str, MulanBanner.BannerType.ERROR);
            return;
        }
        if (Intrinsics.areEqual(code, this.myPlanShareLimitCode)) {
            MyPlanShareConfig myPlanShareConfig2 = getAcpUtils().getMyPlanShareConfig();
            if (myPlanShareConfig2 != null && (maxShareCountToast = myPlanShareConfig2.getMaxShareCountToast()) != null) {
                str = maxShareCountToast;
            }
            showToast(str, MulanBanner.BannerType.ERROR);
            return;
        }
        MyPlanShareConfig myPlanShareConfig3 = getAcpUtils().getMyPlanShareConfig();
        if (myPlanShareConfig3 != null && (shareGeneralToast = myPlanShareConfig3.getShareGeneralToast()) != null) {
            str = shareGeneralToast;
        }
        Pair pair = new Pair(str, MulanBanner.BannerType.ERROR);
        Function1 onShareFailure = this.shareDataModel.getOnShareFailure();
        if (onShareFailure != null) {
            onShareFailure.invoke(pair);
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        setDialogAttributes();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initData();
        initView();
        initShareListener();
        TrackingBean trackingBean = this.trackingBean;
        if (trackingBean != null) {
            ShareAnalyticsHelper shareAnalyticsHelper = this.shareAnalyticsHelper;
            if (shareAnalyticsHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareAnalyticsHelper");
                shareAnalyticsHelper = null;
            }
            shareAnalyticsHelper.sharePopupShowsUpTrack(this.shareDataModel.getShareType(), trackingBean.getScreenType(), trackingBean.getPageName());
        }
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "<set-?>");
        this.analyticsHelper = analyticsHelper;
    }

    public final void setEnvironment(ShareEnvironment shareEnvironment) {
        Intrinsics.checkNotNullParameter(shareEnvironment, "<set-?>");
        this.environment = shareEnvironment;
    }

    public final void setEventBus(StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "<set-?>");
        this.eventBus = stickyEventBus;
    }

    public final void setShareServiceManager(ShareServiceManager shareServiceManager) {
        Intrinsics.checkNotNullParameter(shareServiceManager, "<set-?>");
        this.shareServiceManager = shareServiceManager;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }

    public final void updateImageBitmap(Bitmap bitmap) {
        this.shareDataModel.setImageBitmap(bitmap);
    }
}
