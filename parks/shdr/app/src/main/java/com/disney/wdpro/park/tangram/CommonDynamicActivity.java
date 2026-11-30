package com.disney.wdpro.park.tangram;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.park.databinding.ActivityCommonDynamicBinding;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.Utils;
import com.disney.wdpro.share_lib.entity.ShareDataModel;
import com.disney.wdpro.share_lib.entity.ShareDataType;
import com.disney.wdpro.share_lib.response.ChannelMethods;
import com.disney.wdpro.share_lib.track.ShareAnalyticsHelper;
import com.disney.wdpro.share_lib.track.TrackingBean;
import com.disney.wdpro.share_lib.widget.ShareButton;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.databinding.IncludeTitlebarLeftImageCenterTextBinding;
import com.disney.wdpro.tangram.config.model.PageBean;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.viewModel.TangramViewModel;
import com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment;
import com.disney.wdpro.tangram_ui.site_map.helpter.SiteMapPageHelper;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textview.MaterialTextView;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 V2\u00020\u0001:\u0001VB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0010\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020@H\u0002J\b\u0010A\u001a\u000209H\u0014J\b\u0010B\u001a\u00020/H\u0014J\"\u0010C\u001a\u00020;2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020E2\b\u0010G\u001a\u0004\u0018\u00010HH\u0014J\b\u0010I\u001a\u00020;H\u0016J\u0012\u0010J\u001a\u00020;2\b\u0010K\u001a\u0004\u0018\u00010LH\u0002J\u0012\u0010M\u001a\u00020N2\b\u0010K\u001a\u0004\u0018\u00010LH\u0002J\u0012\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010K\u001a\u00020LH\u0002J\u0010\u0010Q\u001a\u00020;2\u0006\u0010K\u001a\u00020LH\u0002J\u0010\u0010R\u001a\u00020;2\u0006\u0010S\u001a\u000209H\u0002J\u0010\u0010T\u001a\u0002092\u0006\u0010U\u001a\u000209H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020/X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082D¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/disney/wdpro/park/tangram/CommonDynamicActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "tangramViewModel", "Lcom/disney/wdpro/tangram/config/viewModel/TangramViewModel;", "getTangramViewModel", "()Lcom/disney/wdpro/tangram/config/viewModel/TangramViewModel;", "setTangramViewModel", "(Lcom/disney/wdpro/tangram/config/viewModel/TangramViewModel;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "navigationEntriesProvider", "Lcom/disney/wdpro/hybrid_framework/ui/HybridNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/hybrid_framework/ui/HybridNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/hybrid_framework/ui/HybridNavigationEntriesProvider;)V", "facialPassEnvironment", "Lcom/disney/wdpro/facialpass/service/FacialPassEnvironment;", "getFacialPassEnvironment", "()Lcom/disney/wdpro/facialpass/service/FacialPassEnvironment;", "setFacialPassEnvironment", "(Lcom/disney/wdpro/facialpass/service/FacialPassEnvironment;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "httpApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "getHttpApiClient", "()Lcom/disney/wdpro/httpclient/OAuthApiClient;", "setHttpApiClient", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;)V", "shareEnvironment", "Lcom/disney/wdpro/share_lib/ShareEnvironment;", "getShareEnvironment", "()Lcom/disney/wdpro/share_lib/ShareEnvironment;", "setShareEnvironment", "(Lcom/disney/wdpro/share_lib/ShareEnvironment;)V", "baseDynamicFragment", "Lcom/disney/wdpro/tangram_ui/fragment/BaseDynamicFragment;", "getBaseDynamicFragment", "()Lcom/disney/wdpro/tangram_ui/fragment/BaseDynamicFragment;", "setBaseDynamicFragment", "(Lcom/disney/wdpro/tangram_ui/fragment/BaseDynamicFragment;)V", "viewBinding", "Lcom/disney/wdpro/park/databinding/ActivityCommonDynamicBinding;", "includeBinding", "Lcom/disney/wdpro/support/databinding/IncludeTitlebarLeftImageCenterTextBinding;", "shareTrackingScreenType", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "addScrollListener", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "getCategoryValue", "getFragmentInstance", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "", com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "finish", "initShareButton", "pageBean", "Lcom/disney/wdpro/tangram/config/model/PageBean;", "isShowShareButton", "", "buildShareDataModel", "Lcom/disney/wdpro/share_lib/entity/ShareDataModel;", "showShareMenuPopup", "analyticsShareButtonClickEvent", "pageName", "buildShareTrackingPageName", "pageCategory", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CommonDynamicActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    public BaseDynamicFragment baseDynamicFragment;

    @Inject
    public FacialPassEnvironment facialPassEnvironment;

    @Inject
    public OAuthApiClient httpApiClient;
    private IncludeTitlebarLeftImageCenterTextBinding includeBinding;

    @Inject
    public HybridNavigationEntriesProvider navigationEntriesProvider;

    @Inject
    public ShareEnvironment shareEnvironment;
    private final String shareTrackingScreenType = "article";
    protected TangramViewModel tangramViewModel;
    private ActivityCommonDynamicBinding viewBinding;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/tangram/CommonDynamicActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "categoryValue", "", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String categoryValue) {
            Intent intent = new Intent(context, (Class<?>) CommonDynamicActivity.class);
            intent.putExtra("pageCategory", categoryValue);
            return intent;
        }
    }

    private final void addScrollListener(final TabLayout tabLayout) {
        getBaseDynamicFragment().getRecyclerView().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.park.tangram.CommonDynamicActivity.addScrollListener.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                SiteMapPageHelper siteMapPageHelper = SiteMapPageHelper.INSTANCE;
                TabLayout tabLayout2 = tabLayout;
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                siteMapPageHelper.associateScrollRecyclerViewWithTab(tabLayout2, (LinearLayoutManager) layoutManager, dy);
            }
        });
    }

    private final void analyticsShareButtonClickEvent(String pageName) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        new ShareAnalyticsHelper(analyticsHelper).analyticsShareBtnClickTrack(this.shareTrackingScreenType, pageName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ShareDataModel buildShareDataModel(PageBean pageBean) {
        String linkTitle;
        PageBean.ShareSetting shareSetting = pageBean.getShareSetting();
        String shareCategory = shareSetting != null ? shareSetting.getShareCategory() : null;
        if (shareSetting != null && !TextUtils.isEmpty(shareCategory)) {
            Intrinsics.checkNotNull(shareCategory);
            List<ChannelMethods> channelMethodsForCodeStr = ShareUIUtils.getChannelMethodsForCodeStr(this, shareCategory);
            if (!channelMethodsForCodeStr.isEmpty()) {
                Utils utils = Utils.INSTANCE;
                String staticBaseUrl = getFacialPassEnvironment().getStaticBaseUrl();
                Intrinsics.checkNotNullExpressionValue(staticBaseUrl, "getStaticBaseUrl(...)");
                String sharePageCategoryUrl = utils.getSharePageCategoryUrl(staticBaseUrl, pageBean.getPageCategory(), shareCategory);
                ShareDataModel shareDataModel = new ShareDataModel(ShareDataType.WEB_LINK);
                ShareUIUtils.ShareWebLinkConfigs shareWebLinkConfigs = ShareUIUtils.getShareWebLinkConfigs(this, shareCategory, sharePageCategoryUrl);
                String shareDescription = "";
                if (TextUtils.isEmpty(pageBean.getTitle())) {
                    linkTitle = shareWebLinkConfigs.getLinkTitle();
                    if (linkTitle == null) {
                        linkTitle = "";
                    }
                } else {
                    linkTitle = pageBean.getTitle();
                }
                if (TextUtils.isEmpty(shareSetting.getShareDescription())) {
                    String linkDescription = shareWebLinkConfigs.getLinkDescription();
                    if (linkDescription != null) {
                        shareDescription = linkDescription;
                    }
                } else {
                    shareDescription = shareSetting.getShareDescription();
                }
                String iconUrl = !TextUtils.isEmpty(shareSetting.getIconUrl()) ? shareSetting.getIconUrl() : shareWebLinkConfigs.getImageUrl();
                shareDataModel.setLinkTitle(linkTitle);
                shareDataModel.setWebLink(shareWebLinkConfigs.getWebLink());
                shareDataModel.setDescription(shareDescription);
                shareDataModel.setImageUrl(iconUrl);
                shareDataModel.setChannelMethods(channelMethodsForCodeStr);
                shareDataModel.setTrackingBean(new TrackingBean(this.shareTrackingScreenType, buildShareTrackingPageName(pageBean.getPageCategory()), this.shareTrackingScreenType, pageBean.getPageCategory()));
                return shareDataModel;
            }
        }
        return null;
    }

    private final String buildShareTrackingPageName(String pageCategory) {
        return "content/article/" + pageCategory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initShareButton(final PageBean pageBean) {
        if (isShowShareButton(pageBean)) {
            Context baseContext = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            ShareButton shareButton = new ShareButton(baseContext);
            shareButton.setShareViewVisibility(8);
            shareButton.setShareImageRrc(R.drawable.icon_facility_share_dark_btn);
            shareButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.tangram.CommonDynamicActivity$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CommonDynamicActivity.initShareButton$lambda$5(pageBean, this, view);
                }
            });
            IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding = this.includeBinding;
            if (includeTitlebarLeftImageCenterTextBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("includeBinding");
                includeTitlebarLeftImageCenterTextBinding = null;
            }
            includeTitlebarLeftImageCenterTextBinding.rightBlankView.addView(shareButton);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initShareButton$lambda$5(PageBean pageBean, CommonDynamicActivity commonDynamicActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (pageBean != null) {
            commonDynamicActivity.showShareMenuPopup(pageBean);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isShowShareButton(PageBean pageBean) {
        PageBean.ShareSetting shareSetting = pageBean != null ? pageBean.getShareSetting() : null;
        if (pageBean == null || shareSetting == null || TextUtils.isEmpty(shareSetting.getShareCategory())) {
            return false;
        }
        String shareCategory = shareSetting.getShareCategory();
        Intrinsics.checkNotNull(shareCategory);
        return ShareUIUtils.isHybridPageShareToggleOn(this, shareCategory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(CommonDynamicActivity commonDynamicActivity, Boolean bool) {
        String title;
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding = commonDynamicActivity.includeBinding;
        if (includeTitlebarLeftImageCenterTextBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("includeBinding");
            includeTitlebarLeftImageCenterTextBinding = null;
        }
        MaterialTextView materialTextView = includeTitlebarLeftImageCenterTextBinding.titleCenterTextView;
        PageBean pageBean = (PageBean) commonDynamicActivity.getTangramViewModel().getCurrentPageBean().getValue();
        if (pageBean == null || (title = pageBean.getTitle()) == null) {
            title = "";
        }
        materialTextView.setText(title);
        commonDynamicActivity.initShareButton((PageBean) commonDynamicActivity.getTangramViewModel().getCurrentPageBean().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(CommonDynamicActivity commonDynamicActivity, SegmentBean segmentBean) {
        TabLayout tabLayout = (TabLayout) commonDynamicActivity.findViewById(com.disney.wdpro.park.R.id.tab_layout);
        commonDynamicActivity.findViewById(com.disney.wdpro.park.R.id.tab_line).setVisibility(0);
        commonDynamicActivity.getBaseDynamicFragment().setEnableReRefresh(false);
        RecyclerView recyclerView = commonDynamicActivity.getBaseDynamicFragment().getRecyclerView();
        SiteMapPageHelper siteMapPageHelper = SiteMapPageHelper.INSTANCE;
        siteMapPageHelper.setSectionListData(commonDynamicActivity.getBaseDynamicFragment().getEngine().getSectionListWithCompositeCellCard());
        Intrinsics.checkNotNull(tabLayout);
        Intrinsics.checkNotNull(segmentBean);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        siteMapPageHelper.initTabLayout(tabLayout, segmentBean, (LinearLayoutManager) layoutManager, commonDynamicActivity.getBaseDynamicFragment().getTrackEventsSupport());
        commonDynamicActivity.addScrollListener(tabLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreate$lambda$3(CommonDynamicActivity commonDynamicActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        commonDynamicActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void showShareMenuPopup(PageBean pageBean) {
        CommonDynamicActivity commonDynamicActivity;
        ShareDataModel shareDataModelBuildShareDataModel = buildShareDataModel(pageBean);
        if (shareDataModelBuildShareDataModel != null) {
            commonDynamicActivity = this;
            ShareUIUtils.showShareDialogFragment(commonDynamicActivity, shareDataModelBuildShareDataModel, getAcpUtils(), getHttpApiClient(), getShareEnvironment(), new ShareUIUtils.ShareUICallbackInterface() { // from class: com.disney.wdpro.park.tangram.CommonDynamicActivity$showShareMenuPopup$1$1
                @Override // com.disney.wdpro.share_lib.ShareUIUtils.ShareUICallbackInterface
                public void onLinkClick(String linkUrl) {
                    Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
                    ((BaseActivity) this.this$0).navigator.navigateTo((NavigationEntry) this.this$0.getNavigationEntriesProvider().getHybridWebViewNavigationEntry(linkUrl));
                }
            });
        } else {
            commonDynamicActivity = this;
        }
        commonDynamicActivity.analyticsShareButtonClickEvent(commonDynamicActivity.buildShareTrackingPageName(pageBean.getPageCategory()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(com.disney.wdpro.support.R.anim.do_nothing, com.disney.wdpro.support.R.anim.slide_out_to_right);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final BaseDynamicFragment getBaseDynamicFragment() {
        BaseDynamicFragment baseDynamicFragment = this.baseDynamicFragment;
        if (baseDynamicFragment != null) {
            return baseDynamicFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("baseDynamicFragment");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String getCategoryValue() {
        String stringExtra;
        Intent intent = getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra("pageCategory")) == null) ? "" : stringExtra;
    }

    public final FacialPassEnvironment getFacialPassEnvironment() {
        FacialPassEnvironment facialPassEnvironment = this.facialPassEnvironment;
        if (facialPassEnvironment != null) {
            return facialPassEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facialPassEnvironment");
        return null;
    }

    protected BaseDynamicFragment getFragmentInstance() {
        setBaseDynamicFragment(CommonDynamicFragment.INSTANCE.newInstance(getCategoryValue()));
        return getBaseDynamicFragment();
    }

    public final OAuthApiClient getHttpApiClient() {
        OAuthApiClient oAuthApiClient = this.httpApiClient;
        if (oAuthApiClient != null) {
            return oAuthApiClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("httpApiClient");
        return null;
    }

    public final HybridNavigationEntriesProvider getNavigationEntriesProvider() {
        HybridNavigationEntriesProvider hybridNavigationEntriesProvider = this.navigationEntriesProvider;
        if (hybridNavigationEntriesProvider != null) {
            return hybridNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
        return null;
    }

    public final ShareEnvironment getShareEnvironment() {
        ShareEnvironment shareEnvironment = this.shareEnvironment;
        if (shareEnvironment != null) {
            return shareEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shareEnvironment");
        return null;
    }

    protected final TangramViewModel getTangramViewModel() {
        TangramViewModel tangramViewModel = this.tangramViewModel;
        if (tangramViewModel != null) {
            return tangramViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tangramViewModel");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        ShareUIUtils.onActivityResult(requestCode, resultCode, data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        ActivityCommonDynamicBinding activityCommonDynamicBindingInflate = ActivityCommonDynamicBinding.inflate(getLayoutInflater());
        this.viewBinding = activityCommonDynamicBindingInflate;
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding = null;
        if (activityCommonDynamicBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityCommonDynamicBindingInflate = null;
        }
        this.includeBinding = IncludeTitlebarLeftImageCenterTextBinding.bind(activityCommonDynamicBindingInflate.titleBar);
        ActivityCommonDynamicBinding activityCommonDynamicBinding = this.viewBinding;
        if (activityCommonDynamicBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityCommonDynamicBinding = null;
        }
        setContentView(activityCommonDynamicBinding.getRoot());
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.park.ParkLibComponentProvider");
        ((ParkLibComponentProvider) application).getParkLibComponent().inject(this);
        setTangramViewModel((TangramViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(TangramViewModel.class));
        if (savedInstanceState == null) {
            if (StringsKt.isBlank(getCategoryValue())) {
                finish();
            } else {
                getSupportFragmentManager().beginTransaction().add(com.disney.wdpro.park.R.id.fragment_container, getFragmentInstance()).commit();
            }
        }
        getTangramViewModel().getJobStatusLiveData().observe(this, new Observer() { // from class: com.disney.wdpro.park.tangram.CommonDynamicActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommonDynamicActivity.onCreate$lambda$0(this.f$0, (Boolean) obj);
            }
        });
        getTangramViewModel().getSiteMapTabData().observe(this, new Observer() { // from class: com.disney.wdpro.park.tangram.CommonDynamicActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommonDynamicActivity.onCreate$lambda$2(this.f$0, (SegmentBean) obj);
            }
        });
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding2 = this.includeBinding;
        if (includeTitlebarLeftImageCenterTextBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("includeBinding");
        } else {
            includeTitlebarLeftImageCenterTextBinding = includeTitlebarLeftImageCenterTextBinding2;
        }
        includeTitlebarLeftImageCenterTextBinding.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.tangram.CommonDynamicActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonDynamicActivity.onCreate$lambda$3(this.f$0, view);
            }
        });
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super/*android.app.Activity*/.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setBaseDynamicFragment(BaseDynamicFragment baseDynamicFragment) {
        Intrinsics.checkNotNullParameter(baseDynamicFragment, "<set-?>");
        this.baseDynamicFragment = baseDynamicFragment;
    }

    public final void setFacialPassEnvironment(FacialPassEnvironment facialPassEnvironment) {
        Intrinsics.checkNotNullParameter(facialPassEnvironment, "<set-?>");
        this.facialPassEnvironment = facialPassEnvironment;
    }

    public final void setHttpApiClient(OAuthApiClient oAuthApiClient) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "<set-?>");
        this.httpApiClient = oAuthApiClient;
    }

    public final void setNavigationEntriesProvider(HybridNavigationEntriesProvider hybridNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(hybridNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = hybridNavigationEntriesProvider;
    }

    public final void setShareEnvironment(ShareEnvironment shareEnvironment) {
        Intrinsics.checkNotNullParameter(shareEnvironment, "<set-?>");
        this.shareEnvironment = shareEnvironment;
    }

    protected final void setTangramViewModel(TangramViewModel tangramViewModel) {
        Intrinsics.checkNotNullParameter(tangramViewModel, "<set-?>");
        this.tangramViewModel = tangramViewModel;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
