package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.FinderDetailTncPopupListener;
import com.disney.wdpro.facilityui.fragments.FinderReminderFragment;
import com.disney.wdpro.facilityui.fragments.FinderReminderListener;
import com.disney.wdpro.facilityui.fragments.detail.analytics.FinderDetailAnalyticsHelper;
import com.disney.wdpro.facilityui.fragments.detail.analytics.FinderDetailTrackingParam;
import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import com.disney.wdpro.facilityui.fragments.detail.split.SplitAdapter;
import com.disney.wdpro.facilityui.fragments.detail.split.SplitLinearLayoutManager;
import com.disney.wdpro.facilityui.fragments.detail.split.SplitRecyclerView;
import com.disney.wdpro.facilityui.manager.AssembleUpsellManager;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.DSPBookingTimeSlotInfo;
import com.disney.wdpro.facilityui.model.FacilityAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FacilityDetailScreenConfigsWrapper;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderDetailShowTimeItem;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.ProcessedData;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.facilityui.util.FinderReminderUtil;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.PromotionValidationUtils;
import com.disney.wdpro.facilityui.util.SchedulesFilter;
import com.disney.wdpro.facilityui.util.WaitTimesUpdateTask;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BannerViewModel;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.SimpleBanner;
import com.disney.wdpro.media_player_lib.banner.adapter.imp.ModelHalfAdapter;
import com.disney.wdpro.media_player_lib.banner.analytics.MedeiaPlayerAnalyticsConstantsKt;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.media_player_lib.banner.controller.IndicatorController;
import com.disney.wdpro.media_player_lib.banner.controller.video.VideoController;
import com.disney.wdpro.media_player_lib.banner.fragment.BannerDialogFragment;
import com.disney.wdpro.media_player_lib.banner.listener.BannerClickListener;
import com.disney.wdpro.media_player_lib.banner.util.BannerUtils;
import com.disney.wdpro.media_player_lib.utils.PlayerUtils;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.entity.FacilityPosterInfo;
import com.disney.wdpro.share_lib.entity.ShareCategoriesCode;
import com.disney.wdpro.share_lib.entity.ShareDataModel;
import com.disney.wdpro.share_lib.entity.ShareDataType;
import com.disney.wdpro.share_lib.track.TrackingBean;
import com.disney.wdpro.share_lib.widget.ShareButton;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MyFavourite;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.dialog.TncDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.views.CallToAction;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.disney.wdpro.support.widget.LineDividerItemDecoration;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.squareup.otto.Subscribe;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FinderDetailFragment extends BaseFragment implements FinderDetailsActivity.OnBackPressedListener, SplitAdapter.SplitListener, PromotionDelegateAdapter.PromotionLoadListener, FinderReminderListener, FinderDetailTncPopupListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String COLLECT_BANNER_TAG = "collectBannerTag";
    public static final String FACILITY_ID = "facilityId";
    public static final String FACILITY_PARAM = "facility";
    private static final String FACILITY_STATE = "facilityState";
    public static final String FACILITY_TYPE = "type";
    private static final String LIST_STATE = "listState";
    public static final String OPP_FLOW_PARAM = "OppFlow";
    public static final String POI_FACILITY_ID = "poiFacilityId";
    public static final String TAG = "FinderDetailFragment";
    public static final String TRACKING_PARAM = "trackingParam";

    @Inject
    ACPUtils acpUtils;
    private FinderDetailAdapter adapter;
    private Map<String, String> analyticsState;

    @Inject
    AssembleUpsellManager assembleUpsellManager;

    @Inject
    AuthenticationManager authenticationManager;
    private ImageView backIcon;
    private View backView;
    private BannerViewModel bannerViewModel;
    private SimpleBanner baseBanner;
    private LottieAnimationView collectLottieAnimationView;
    private MulanBannerFragment collectToastBanner;
    private View collectView;
    private Context currentContext;
    protected FacilityDisplayInType displayInType;
    private String dummyType;

    @Inject
    FacetCategoryConfig facetCategoryConfig;

    @Inject
    FacilityDAO facilityDAO;

    @Inject
    protected FacilityDetailScreenConfigsWrapper facilityDetailScreenConfigsWrapper;
    private FacilityDetailsProvider facilityDetailsProvider;

    @Inject
    FacilityLocationRule facilityLocationRule;

    @Inject
    FacilityStatusRule facilityStatusRule;

    @Inject
    FacilityTypeContainer facilityTypeContainer;

    @Inject
    FacilityUIManager facilityUIManager;
    private MyFavourite favouriteConfigure;
    private FinderDetailAnalyticsHelper finderDetailAnalyticsHelper;
    private FinderDetailModel finderDetailModel;
    private FinderItem finderItem;

    @Inject
    FinderShareViewModel finderShareViewModel;
    private BaseHotListDelegateAdapter.HotListTag hotListTag;

    @Inject
    OAuthApiClient httpApiClient;
    private boolean isRestartCallCollectService;
    private boolean isShowToolbar;
    private SplitLinearLayoutManager layoutManager;

    @Inject
    FacilityNavigationEntriesProvider navigator;
    private NestedScrollView nestedScrollView;
    private FinderItem poiFinderItem;
    private String poiId;
    private SplitRecyclerView recyclerView;

    @Inject
    SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;

    @Inject
    SchedulesFilter schedulesFilter;
    private MulanStyleDialog.Builder settingNotificationDialog;
    private ShareButton shareBtn;

    @Inject
    ShareEnvironment shareEnvironment;

    @Inject
    protected Time time;
    private ConstraintLayout titleBar;
    private View titleBarDividerView;
    private MaterialTextView titleText;
    private AppCompatImageView toolbarBackIcon;
    private LottieAnimationView toolbarCollectLottieView;
    private FinderDetailTrackingParam trackingParam;

    @Inject
    protected Lazy waitTimesUpdateTaskLazy;
    private final int COLLECT_BUTTON_TNC_TYPE = 1;
    private final int MAP_BUTTON_TNC_TYPE = 2;
    private final int REMINDER_TNC_TYPE = 3;
    private boolean isAddCollectStatus = false;
    private List<BannerDataBean> trackNotFinishedPlayVideos = new ArrayList();
    private float headLayoutAspectRatio = 0.68f;
    private boolean isShowHotBannerDialogFragment = false;
    private final int titleBarBackgroundStartAlpha = 82;
    private final int titleBarBackgroundAlpha = 255;
    private final int ZERO = 0;
    private boolean isMultiLocationFirstVisible = false;
    protected boolean isShowTitleLayout = true;

    public static /* synthetic */ void $r8$lambda$4J8Av6o9MT_GPoDDHdAW5Dj14QU(FinderDetailFragment finderDetailFragment, Boolean bool) {
        finderDetailFragment.getClass();
        if (bool == null || bool.booleanValue() || finderDetailFragment.isShowHotBannerDialogFragment) {
            return;
        }
        finderDetailFragment.baseBanner.setCurrentItem(finderDetailFragment.bannerViewModel.getCurrentPosition());
        finderDetailFragment.baseBanner.startBanner();
    }

    /* JADX INFO: renamed from: $r8$lambda$ATR3l48SrMX8i-HYPQMI9Kdy5Kc, reason: not valid java name */
    public static /* synthetic */ void m2069$r8$lambda$ATR3l48SrMX8iHYPQMI9Kdy5Kc(FinderDetailFragment finderDetailFragment, BannerDataBean bannerDataBean) {
        if (bannerDataBean == null) {
            finderDetailFragment.getClass();
            return;
        }
        if (finderDetailFragment.isShowHotBannerDialogFragment) {
            return;
        }
        if (MedeiaPlayerAnalyticsConstantsKt.isStartPlayVideo(bannerDataBean)) {
            MedeiaPlayerAnalyticsConstantsKt.analyticsVideoStartPlay(finderDetailFragment.analyticsHelper, bannerDataBean);
        } else if (MedeiaPlayerAnalyticsConstantsKt.isVideoPlayCompleted(bannerDataBean)) {
            MedeiaPlayerAnalyticsConstantsKt.analyticsVideoStopPlayEvent(finderDetailFragment.analyticsHelper, bannerDataBean);
        } else {
            finderDetailFragment.trackNotFinishedPlayVideos.add(bannerDataBean);
        }
    }

    public static /* synthetic */ void $r8$lambda$D2mMb5LXxxCNfTund5lGo9TwdoE(FinderDetailFragment finderDetailFragment, View view) {
        finderDetailFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        finderDetailFragment.handelShareMenuClick();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ void $r8$lambda$HiPQkoIHeiAzo_GQhfX0qSYunrE(FinderDetailFragment finderDetailFragment, View view) {
        finderDetailFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        finderDetailFragment.requireActivity().onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ void $r8$lambda$Is_OgFSkCQN2NvF0aQVXD9tELt0(FinderDetailFragment finderDetailFragment, NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        finderDetailFragment.headerTitleBarAlpha(i2, finderDetailFragment.recyclerView.getTop());
        finderDetailFragment.checkMultiLocationFirstVisible();
    }

    public static /* synthetic */ void $r8$lambda$dPy2hCjWX9SQTZGIQIEJbqFtlKA(FinderDetailFragment finderDetailFragment, List list, View view, BannerDataBean bannerDataBean, int i) {
        finderDetailFragment.baseBanner.stopBanner();
        finderDetailFragment.bannerViewModel.setBannerData(list);
        finderDetailFragment.bannerViewModel.setCurrentPosition(i);
        finderDetailFragment.bannerViewModel.setLoop(finderDetailFragment.baseBanner.isLoop());
        finderDetailFragment.isShowHotBannerDialogFragment = false;
        BannerDialogFragment.getInstance(finderDetailFragment.baseBanner.getPreloadManager(), finderDetailFragment.analyticsHelper).show(finderDetailFragment.requireActivity().getSupportFragmentManager(), TAG);
        finderDetailFragment.analyticsGalleryEvent();
    }

    public static /* synthetic */ void $r8$lambda$eOG0BFZVoRHrOt8DvCR9KPLIHJg(String str) {
    }

    /* JADX INFO: renamed from: $r8$lambda$qnqReC_CdzHEx2-MrVrobWhPvIc, reason: not valid java name */
    public static /* synthetic */ void m2070$r8$lambda$qnqReC_CdzHEx2MrVrobWhPvIc(FinderDetailFragment finderDetailFragment, View view) {
        finderDetailFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        finderDetailFragment.requireActivity().onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: renamed from: $r8$lambda$v5DvpkgtBd43G8-N5ZmJXa9YDUk, reason: not valid java name */
    public static /* synthetic */ void m2071$r8$lambda$v5DvpkgtBd43G8N5ZmJXa9YDUk(BaseBanner baseBanner) {
        baseBanner.addController(new VideoController());
        baseBanner.addController(new IndicatorController(R.layout.view_finder_detail_banner_indicator_layout));
    }

    public static /* synthetic */ void $r8$lambda$zhiGPirfTzC2y0lERBRVyQD_3dk(FinderDetailFragment finderDetailFragment) {
        int width = finderDetailFragment.baseBanner.getWidth();
        finderDetailFragment.baseBanner.setLayoutParams(new LinearLayout.LayoutParams(width, (int) (width * finderDetailFragment.headLayoutAspectRatio)));
    }

    private void analyticsFinderDetailScreen(List<ProcessedData> list, boolean z) {
        Map<String, String> map;
        if (this.adapter == null || (map = this.analyticsState) == null) {
            return;
        }
        if (z) {
            map.put(FacilityAnalyticsConstants.ANALYTICS_S_LIST, FacilityAnalyticsHelperUtilsKt.getAnalyticsPromotionListInfo(list));
        }
        this.finderDetailAnalyticsHelper.analyticsContentFinderDetail(getClass().getSimpleName(), this.analyticsState);
    }

    private FacilityDisplayInType buildDisplayInType(FinderItem finderItem) {
        FacilityDisplayInType facilityDisplayInType = this.displayInType;
        if (facilityDisplayInType != null) {
            return facilityDisplayInType;
        }
        return (TextUtils.isEmpty(finderItem.getDisplayIn()) || finderItem.getDisplayIn().equals("Finder")) ? FacilityDisplayInType.MAP_LIST_PAGE : FacilityDisplayInType.HOT_PAGE;
    }

    private String buildDummyType() {
        String str = "";
        String string = getArguments().containsKey("type") ? getArguments().getString("type") : "";
        if (!FacilityConstantsKt.FAVOURITE.equalsIgnoreCase(string) && !FacilityConstantsKt.NEARBY.equalsIgnoreCase(string) && !FacilityConstantsKt.TODAY_PLAN.equalsIgnoreCase(string)) {
            str = string;
        }
        return TextUtils.isEmpty(str) ? this.facilityUIManager.getDummyTypeByFacility(this.finderItem) : str;
    }

    private FinderItem buildFinderItem() {
        if (getArguments() == null) {
            return null;
        }
        FinderItem finderItem = (FinderItem) getArguments().getSerializable("facility");
        if (finderItem == null) {
            String string = getArguments().getString("facilityId");
            if (!TextUtils.isEmpty(string)) {
                return this.facilityUIManager.getFinderItem(string);
            }
        }
        return finderItem;
    }

    private FinderItem buildPoiFinderItem() {
        String poiFacilityId = getPoiFacilityId();
        if (TextUtils.isEmpty(poiFacilityId)) {
            return null;
        }
        return this.facilityUIManager.getFinderItem(poiFacilityId);
    }

    private String buildPoiId() {
        String poiFacilityId = getPoiFacilityId();
        if (TextUtils.isEmpty(poiFacilityId) && FinderItemUtils.INSTANCE.isPOIType(this.finderItem.getType())) {
            poiFacilityId = this.finderItem.getId();
        }
        return StringUtils.substringBefore(poiFacilityId, Constants.SEMICOLON_STRING);
    }

    private ShareDataModel buildShareDataModel() {
        ShareDataModel shareDataModel = new ShareDataModel(ShareDataType.POSTER);
        List<BannerDataBean> listBuildFinderDetailTopGallery = FinderUtils.INSTANCE.buildFinderDetailTopGallery(this.facilityDAO, this.finderItem, this.poiFinderItem);
        String url = null;
        for (BannerDataBean bannerDataBean : listBuildFinderDetailTopGallery) {
            if (bannerDataBean.getViewType().equals(BannerMediaType.IMAGE)) {
                url = bannerDataBean.getUrl();
                if (!TextUtils.isEmpty(url)) {
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(url)) {
            for (BannerDataBean bannerDataBean2 : listBuildFinderDetailTopGallery) {
                if (bannerDataBean2.getViewType().equals(BannerMediaType.VIDEO)) {
                    url = (String) bannerDataBean2.getCoverUri();
                    String str = (String) bannerDataBean2.getCoverMinUri();
                    if (TextUtils.isEmpty(url)) {
                        url = str;
                    }
                    if (!TextUtils.isEmpty(url)) {
                        break;
                    }
                }
            }
        }
        String str2 = url;
        FinderItem finderItem = this.poiFinderItem;
        if (finderItem == null) {
            finderItem = this.finderItem;
        }
        shareDataModel.setFacilityPosterInfo(new FacilityPosterInfo(finderItem.getId(), str2, finderItem.getName(), FinderReminderUtil.DEEPLINK_FINDER_DETAIL_HOST + finderItem.getId(), this.finderDetailModel.getFacilityDetailsTags()));
        shareDataModel.setChannelMethods(ShareUIUtils.getChannelMethodsForCodeStr(requireContext(), ShareCategoriesCode.FinderDetails.getCode()));
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        shareDataModel.setTrackingBean(new TrackingBean(finderAnalyticsConstants.buildFinderDetailScreenType(finderItem.getType().getType()), finderAnalyticsConstants.buildFinderDetailPageName(finderItem.getFacilityType().name(), FacilityAnalyticsHelperUtilsKt.splitFacilityId(finderItem.getId())), null, null));
        return shareDataModel;
    }

    private FinderDetailTrackingParam buildTrackingParam() {
        FinderDetailTrackingParam finderDetailTrackingParam = (FinderDetailTrackingParam) getArguments().getSerializable(TRACKING_PARAM);
        return finderDetailTrackingParam == null ? new FinderDetailTrackingParam(false, null, null) : finderDetailTrackingParam;
    }

    private void callAddOrCancelCollect() {
        if (this.isAddCollectStatus) {
            this.assembleUpsellManager.callCancelCollect(this.authenticationManager.getUserSwid(), this.finderItem.getId());
            this.finderDetailAnalyticsHelper.analyticsCollectEvent(this.finderItem, false);
        } else {
            this.assembleUpsellManager.callAddCollect(this.authenticationManager.getUserSwid(), this.finderItem.getId());
            this.finderDetailAnalyticsHelper.analyticsCollectEvent(this.finderItem, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callCollectNext() {
        if (this.authenticationManager.isUserAuthenticated()) {
            callAddOrCancelCollect();
        } else {
            this.isRestartCallCollectService = true;
            navigateToLoginActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callCollectService() {
        if (isNotConnectNetwork()) {
            toastNoNetwork();
        } else if (SharedPreferenceUtility.getBoolean(this.currentContext, Utils.PRIVACY_POLICY, false)) {
            callCollectNext();
        } else {
            showTncPopupDialog(1);
        }
    }

    private void callCollectStatusService() {
        if (this.authenticationManager.isUserAuthenticated() && isShowCollectView()) {
            this.assembleUpsellManager.callCollectStatus(this.authenticationManager.getUserSwid(), this.finderItem.getId());
        }
    }

    private void checkMultiLocationFirstVisible() {
        FinderDetailAdapter finderDetailAdapter;
        int multiLocationPosition;
        View viewFindViewByPosition;
        if (this.isMultiLocationFirstVisible || (finderDetailAdapter = this.adapter) == null || (multiLocationPosition = finderDetailAdapter.getMultiLocationPosition()) < 0 || (viewFindViewByPosition = this.layoutManager.findViewByPosition(multiLocationPosition)) == null) {
            return;
        }
        Rect rect = new Rect();
        if (!viewFindViewByPosition.getGlobalVisibleRect(rect) || rect.height() <= 0) {
            return;
        }
        this.isMultiLocationFirstVisible = true;
        this.finderDetailAnalyticsHelper.analyticsAllLocationModuleViewEvent(this.finderItem);
    }

    private void dismissToastBanner() {
        MulanBannerFragment mulanBannerFragment = this.collectToastBanner;
        if (mulanBannerFragment == null || !mulanBannerFragment.isAdded() || this.collectToastBanner.isRemoving()) {
            return;
        }
        this.collectToastBanner.dismissAllowingStateLoss();
    }

    private void getAnalyticsState() {
        FinderDetailAdapter finderDetailAdapter = this.adapter;
        if (finderDetailAdapter != null) {
            finderDetailAdapter.onWaitTimesUpdated();
            Map<String, String> defaultContext = this.analyticsHelper.getDefaultContext();
            this.analyticsState = defaultContext;
            defaultContext.putAll(this.adapter.getTrackableAttributes());
        }
    }

    private String getPoiFacilityId() {
        return (getArguments() != null && getArguments().containsKey("poiFacilityId") && getArguments().containsKey("poiFacilityId")) ? getArguments().getString("poiFacilityId") : "";
    }

    private void handelShareMenuClick() {
        this.finderDetailAnalyticsHelper.analyticsShareButtonClickEvent(this.finderItem);
        ShareUIUtils.showShareDialogFragment(requireActivity(), buildShareDataModel(), this.acpUtils, this.httpApiClient, this.shareEnvironment, new ShareUIUtils.ShareUICallbackInterface() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.share_lib.ShareUIUtils.ShareUICallbackInterface
            public final void onLinkClick(String str) {
                this.f$0.navigateToHybridWebView(str);
            }
        });
    }

    private void handleCollectError() {
        if (this.isAddCollectStatus) {
            MyFavourite myFavourite = this.favouriteConfigure;
            if (myFavourite == null || myFavourite.getUnCollectFail() == null) {
                return;
            }
            showCollectStatusToastBanner(this.favouriteConfigure.getUnCollectFail().getTitle(), null, MulanBanner.BannerType.ERROR, false);
            this.finderDetailAnalyticsHelper.analyticsCollectAlertViewEvent(this.finderItem, FinderDetailAnalyticsHelper.CollectCallbackCode.CANCEL_COLLECT_FAILED);
            return;
        }
        MyFavourite myFavourite2 = this.favouriteConfigure;
        if (myFavourite2 == null || myFavourite2.getCollectFail() == null) {
            return;
        }
        showCollectStatusToastBanner(this.favouriteConfigure.getCollectFail().getTitle(), null, MulanBanner.BannerType.ERROR, false);
        this.finderDetailAnalyticsHelper.analyticsCollectAlertViewEvent(this.finderItem, FinderDetailAnalyticsHelper.CollectCallbackCode.ADD_COLLECT_FAILED);
    }

    private void handleCollectSuccess() {
        if (this.isAddCollectStatus) {
            MyFavourite myFavourite = this.favouriteConfigure;
            if (myFavourite == null || myFavourite.getUnCollectSuccess() == null) {
                return;
            }
            showCollectStatusToastBanner(this.favouriteConfigure.getUnCollectSuccess().getTitle(), null, MulanBanner.BannerType.SUCCESS, true);
            setCollectImageStatus(false, false);
            FinderUtils.INSTANCE.removeCollectFacilityId(this.finderItem.getId() + this.authenticationManager.getUserSwid());
            this.finderDetailAnalyticsHelper.analyticsCollectAlertViewEvent(this.finderItem, FinderDetailAnalyticsHelper.CollectCallbackCode.CANCEL_COLLECT_SUCCESS);
            return;
        }
        MyFavourite myFavourite2 = this.favouriteConfigure;
        if (myFavourite2 == null || myFavourite2.getCollectSuccess() == null) {
            return;
        }
        showCollectStatusToastBanner(this.favouriteConfigure.getCollectSuccess().getTitle(), this.favouriteConfigure.getCollectSuccess().getSubTitle(), MulanBanner.BannerType.SUCCESS, true);
        setCollectImageStatus(true, true);
        FinderUtils.INSTANCE.addCollectFacilityId(this.finderItem.getId() + this.authenticationManager.getUserSwid());
        this.finderDetailAnalyticsHelper.analyticsCollectAlertViewEvent(this.finderItem, FinderDetailAnalyticsHelper.CollectCallbackCode.ADD_COLLECT_SUCCESS);
    }

    private void headerTitleBarAlpha(int i, int i2) {
        if (i <= 0) {
            this.titleBar.getBackground().setAlpha(0);
            initTitleBar(false, false);
            return;
        }
        if (i > i2) {
            this.titleBar.setBackgroundColor(getResources().getColor(com.disney.wdpro.support.R.color.white));
            initTitleBar(true, true);
            return;
        }
        int i3 = (int) ((i / i2) * 255.0f);
        initTitleBar(i >= 255, i3 >= 255);
        if (i3 > 82) {
            this.titleBar.getBackground().setAlpha(i3);
        } else {
            this.titleBar.getBackground().setAlpha(0);
        }
    }

    private void initBannerView() {
        setHeadBannerWidthHeightRatio();
        this.trackNotFinishedPlayVideos.clear();
        this.bannerViewModel = (BannerViewModel) ViewModelProviders.of(requireActivity()).get(BannerViewModel.class);
        final List<BannerDataBean> listBuildFinderDetailTopGallery = FinderUtils.INSTANCE.buildFinderDetailTopGallery(this.facilityDAO, this.finderItem, this.poiFinderItem);
        this.bannerViewModel.setBannerData(listBuildFinderDetailTopGallery);
        ModelHalfAdapter modelHalfAdapter = new ModelHalfAdapter(this.bannerViewModel.getBannerData(), this.bannerViewModel.getProcessManager(), this.bannerViewModel, BannerUtils.BannerViewType.FINDER_DETAIL, this.headLayoutAspectRatio);
        this.baseBanner.bindLifecycleOwner(requireActivity());
        this.baseBanner.setAdapter(modelHalfAdapter, null);
        modelHalfAdapter.setBannerClickListener(new BannerClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda3
            @Override // com.disney.wdpro.media_player_lib.banner.listener.BannerClickListener
            public final void onClick(View view, Object obj, int i) {
                FinderDetailFragment.$r8$lambda$dPy2hCjWX9SQTZGIQIEJbqFtlKA(this.f$0, listBuildFinderDetailTopGallery, view, (BannerDataBean) obj, i);
            }
        });
        this.bannerViewModel.isInFullMode().observe(requireActivity(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderDetailFragment.$r8$lambda$4J8Av6o9MT_GPoDDHdAW5Dj14QU(this.f$0, (Boolean) obj);
            }
        });
        this.bannerViewModel.getVideoPlayProgressTrackMode().observe(requireActivity(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderDetailFragment.m2069$r8$lambda$ATR3l48SrMX8iHYPQMI9Kdy5Kc(this.f$0, (BannerDataBean) obj);
            }
        });
        this.baseBanner.getCurrentPageView2().registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment.4
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i) {
                super.onPageSelected(i);
                if (CollectionsUtils.isNullOrEmpty(FinderDetailFragment.this.bannerViewModel.getBannerData()) || FinderDetailFragment.this.isShowHotBannerDialogFragment) {
                    return;
                }
                int size = FinderDetailFragment.this.bannerViewModel.getBannerData().size();
                if (i == size) {
                    MedeiaPlayerAnalyticsConstantsKt.analyticsImageViewEvent(((BaseFragment) FinderDetailFragment.this).analyticsHelper, (BannerDataBean) FinderDetailFragment.this.bannerViewModel.getBannerData().get(size - 1), String.valueOf(i));
                } else if (i == size + 1) {
                    MedeiaPlayerAnalyticsConstantsKt.analyticsImageViewEvent(((BaseFragment) FinderDetailFragment.this).analyticsHelper, (BannerDataBean) FinderDetailFragment.this.bannerViewModel.getBannerData().get(0), String.valueOf(i));
                } else {
                    MedeiaPlayerAnalyticsConstantsKt.analyticsImageViewEvent(((BaseFragment) FinderDetailFragment.this).analyticsHelper, (BannerDataBean) FinderDetailFragment.this.bannerViewModel.getBannerData().get(i), String.valueOf(i));
                }
            }
        });
        this.baseBanner.attachController(true, new BannerController() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda6
            @Override // com.disney.wdpro.media_player_lib.banner.BannerController
            public final void onAttached(BaseBanner baseBanner) {
                FinderDetailFragment.m2071$r8$lambda$v5DvpkgtBd43G8N5ZmJXa9YDUk(baseBanner);
            }
        });
        this.baseBanner.setLoopAndScrollToFirst(true);
    }

    private void initCollectView() {
        if (isShowCollectView()) {
            this.collectView.setVisibility(this.isShowToolbar ? 8 : 0);
            this.collectLottieAnimationView.setVisibility(this.isShowToolbar ? 4 : 0);
            this.toolbarCollectLottieView.setVisibility(this.isShowToolbar ? 0 : 4);
        } else {
            this.collectView.setVisibility(8);
            this.collectLottieAnimationView.setVisibility(8);
            this.toolbarCollectLottieView.setVisibility(8);
        }
    }

    private void initFinderDetailLayout(boolean z) {
        if (!z) {
            this.titleBar.setVisibility(8);
            return;
        }
        this.titleText.setText(FinderItemUtils.INSTANCE.getFinderItemTitle(this.finderItem, this.poiFinderItem));
        this.titleBar.setBackgroundColor(getResources().getColor(com.disney.wdpro.support.R.color.white));
        initTitleBar(false, false);
        initCollectView();
        headerTitleBarAlpha(0, 0);
    }

    private void initShareView(boolean z) {
        if (!ShareUIUtils.isFinderDetailsShareToggleOn(requireContext())) {
            this.shareBtn.setShareImageVisibility(8);
            this.shareBtn.setShareViewVisibility(8);
        } else {
            this.shareBtn.setShareImageVisibility(0);
            this.shareBtn.setShareImageRrc(z ? R.drawable.icon_facility_share_dark_btn : R.drawable.icon_facility_share_button);
            this.shareBtn.setShareViewVisibility(z ? 4 : 0);
        }
    }

    private void initTitleBar(boolean z, boolean z2) {
        this.isShowToolbar = z;
        this.titleBarDividerView.setVisibility(z2 ? 0 : 8);
        this.backView.setVisibility(z ? 4 : 0);
        this.backIcon.setVisibility(z ? 8 : 0);
        this.toolbarBackIcon.setVisibility(z ? 0 : 8);
        this.titleText.setVisibility(z ? 0 : 8);
        initShareView(z);
        if (isShowCollectView()) {
            this.collectView.setVisibility(z ? 4 : 0);
            this.collectLottieAnimationView.setVisibility(z ? 4 : 0);
            this.toolbarCollectLottieView.setVisibility(z ? 0 : 4);
        } else {
            this.collectView.setVisibility(8);
            this.collectLottieAnimationView.setVisibility(8);
            this.toolbarCollectLottieView.setVisibility(8);
        }
        if (this.collectLottieAnimationView.getProgress() > 0.0f) {
            this.toolbarCollectLottieView.cancelAnimation();
            this.toolbarCollectLottieView.setProgress(1.0f);
        } else if (this.toolbarCollectLottieView.getProgress() > 0.0f) {
            this.collectLottieAnimationView.cancelAnimation();
            this.collectLottieAnimationView.setProgress(1.0f);
        }
    }

    private void initViewClickListener() {
        this.backView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderDetailFragment.$r8$lambda$HiPQkoIHeiAzo_GQhfX0qSYunrE(this.f$0, view);
            }
        });
        this.toolbarBackIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderDetailFragment.m2070$r8$lambda$qnqReC_CdzHEx2MrVrobWhPvIc(this.f$0, view);
            }
        });
        long j = 1500;
        this.collectView.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment.2
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                FinderDetailFragment.this.callCollectService();
            }
        });
        this.toolbarCollectLottieView.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment.3
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                FinderDetailFragment.this.callCollectService();
            }
        });
        if (this.isShowTitleLayout) {
            this.nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda10
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                    FinderDetailFragment.$r8$lambda$Is_OgFSkCQN2NvF0aQVXD9tELt0(this.f$0, nestedScrollView, i, i2, i3, i4);
                }
            });
        }
        this.shareBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderDetailFragment.$r8$lambda$D2mMb5LXxxCNfTund5lGo9TwdoE(this.f$0, view);
            }
        });
    }

    private boolean isNotConnectNetwork() {
        return PlayerUtils.getNetworkType(this.currentContext) == 0 || -1 == PlayerUtils.getNetworkType(this.currentContext);
    }

    private boolean isShowCollectView() {
        if (this.displayInType == FacilityDisplayInType.HOT_PAGE || !TextUtils.isEmpty(this.poiId) || FinderItemUtils.INSTANCE.isPOIType(this.finderItem.getType())) {
            return false;
        }
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        return finderUtils.isCollectFacilityType(this.finderItem.getFacilityType()) && finderUtils.collectToggleOn(this.favouriteConfigure);
    }

    private void loadAssembleUpsell() {
        FinderItem finderItem = this.finderItem;
        if (finderItem != null) {
            this.assembleUpsellManager.loadAssembleUpsell(FinderItemUtils.INSTANCE.isPOIType(finderItem.getType()) ? this.finderItem.getAncestorFacilityId() : this.finderItem.getId(), this.poiId, this.dummyType);
        }
    }

    private void loadFacilityInformation() {
        boolean z = getArguments().getBoolean(OPP_FLOW_PARAM, false);
        if (this.finderDetailModel == null) {
            return;
        }
        FinderDetailAdapter finderDetailAdapter = new FinderDetailAdapter(getActivity(), this.finderDetailModel, this.recyclerView, z);
        this.adapter = finderDetailAdapter;
        finderDetailAdapter.setLoadListener(this);
        this.adapter.setReminderListener(this);
        this.adapter.setTncpopupListener(this);
        this.adapter.setSplitListener(this);
        refreshDividerPosition();
        this.recyclerView.setAdapter(this.adapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void navigateToHybridWebView(String str) {
        if (!(requireActivity() instanceof BaseActivity) || this.navigator == null) {
            return;
        }
        ((BaseActivity) requireActivity()).navigate("", this.navigator.getHybridWebViewNavigationEntry(str));
    }

    private void navigateToLoginActivity() {
        if (!(requireActivity() instanceof BaseActivity) || this.navigator == null) {
            return;
        }
        ((BaseActivity) requireActivity()).navigate("", this.navigator.getHybridLoginNavigationEntry(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void navigateToMyFavouritePage() {
        MyFavourite myFavourite = this.favouriteConfigure;
        if (myFavourite == null || myFavourite.getCollectSuccess() == null || this.favouriteConfigure.getCollectSuccess().getDeeplink() == null || TextUtils.isEmpty(this.favouriteConfigure.getCollectSuccess().getDeeplink())) {
            return;
        }
        String deeplink = this.favouriteConfigure.getCollectSuccess().getDeeplink();
        if (requireActivity() instanceof BaseActivity) {
            ((BaseActivity) requireActivity()).navigate("", this.navigator.getDeepLinkNavigationEntry(deeplink));
            this.finderDetailAnalyticsHelper.analyticsCollectAlertClickEvent(this.finderItem);
        }
    }

    public static FinderDetailFragment newInstance(String str, String str2, FinderItem finderItem, String str3, boolean z, FinderDetailTrackingParam finderDetailTrackingParam) {
        FinderDetailFragment finderDetailFragment = new FinderDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("facility", finderItem);
        bundle.putSerializable(TRACKING_PARAM, finderDetailTrackingParam);
        bundle.putString("type", str3);
        bundle.putString("facilityId", str);
        bundle.putString("poiFacilityId", str2);
        bundle.putBoolean(OPP_FLOW_PARAM, z);
        finderDetailFragment.setArguments(bundle);
        return finderDetailFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdapter() {
        FinderDetailAdapter finderDetailAdapter = this.adapter;
        if (finderDetailAdapter != null) {
            finderDetailAdapter.setFinderDetailModel(this.finderDetailModel);
            this.adapter.refreshSection();
            refreshDividerPosition();
            this.adapter.notifyDataSetChanged();
        }
    }

    private void refreshDividerPosition() {
        if (this.recyclerView.getItemDecorationCount() <= 0 || !(this.recyclerView.getItemDecorationAt(0) instanceof LineDividerItemDecoration)) {
            return;
        }
        LineDividerItemDecoration lineDividerItemDecoration = (LineDividerItemDecoration) this.recyclerView.getItemDecorationAt(0);
        lineDividerItemDecoration.setNoDividerViewIndexes(this.adapter.getAvoidDividerList());
        this.recyclerView.addItemDecoration(lineDividerItemDecoration, 0);
    }

    private void setCollectImageStatus(boolean z, boolean z2) {
        this.isAddCollectStatus = z;
        if (!z) {
            this.collectLottieAnimationView.cancelAnimation();
            this.toolbarCollectLottieView.cancelAnimation();
            this.collectLottieAnimationView.setProgress(0.0f);
            this.toolbarCollectLottieView.setProgress(0.0f);
            return;
        }
        if (!z2) {
            this.collectLottieAnimationView.cancelAnimation();
            this.toolbarCollectLottieView.cancelAnimation();
            this.collectLottieAnimationView.setProgress(1.0f);
            this.toolbarCollectLottieView.setProgress(1.0f);
            return;
        }
        if (this.collectLottieAnimationView.isShown()) {
            this.collectLottieAnimationView.playAnimation();
        }
        if (this.toolbarCollectLottieView.isShown()) {
            this.toolbarCollectLottieView.playAnimation();
        }
    }

    private void setHeadBannerWidthHeightRatio() {
        this.baseBanner.post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                FinderDetailFragment.$r8$lambda$zhiGPirfTzC2y0lERBRVyQD_3dk(this.f$0);
            }
        });
    }

    private void setResultData() {
        if (this.isAddCollectStatus) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("facilityId", this.finderItem.getId());
        getActivity().setResult(-1, intent);
    }

    private void showCollectStatusToastBanner(String str, String str2, MulanBanner.BannerType bannerType, boolean z) {
        dismissToastBanner();
        if (z) {
            this.collectToastBanner = MulanBanner.from(str, COLLECT_BANNER_TAG, requireActivity()).setBannerType(bannerType).withSingleLayout().withConfirmContent(str2).setAutoCancelTime(3000).addConfirmListener(new MulanBannerFragment.ConfirmListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda2
                @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ConfirmListener
                public final void onConfirm() {
                    this.f$0.navigateToMyFavouritePage();
                }
            }).cancelable().build();
        } else {
            this.collectToastBanner = MulanBanner.from(str, COLLECT_BANNER_TAG, requireActivity()).setBannerType(bannerType).withConfirmContent(str2).setAutoCancelTime(3000).addConfirmListener(new MulanBannerFragment.ConfirmListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda2
                @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ConfirmListener
                public final void onConfirm() {
                    this.f$0.navigateToMyFavouritePage();
                }
            }).cancelable().build();
        }
        this.collectToastBanner.show(requireActivity().getSupportFragmentManager(), COLLECT_BANNER_TAG);
    }

    private void showGeneralServiceErrorBinner() {
        if (isNotConnectNetwork()) {
            toastNoNetwork();
        } else {
            MulanBanner.from(getString(R.string.general_service_error_binner_content), getActivity()).withTitle(getString(R.string.general_service_error_binner_title)).setBannerType(MulanBanner.BannerType.WARNING).addListener(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda13
                @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
                public final void onErrorBannerDismiss(String str) {
                    FinderDetailFragment.$r8$lambda$eOG0BFZVoRHrOt8DvCR9KPLIHJg(str);
                }
            }).cancelable().setHierarchy(MulanBanner.Hierarchy.SERVICE_ERROR).show();
        }
    }

    private void showHotBannerDialogFragment(List<BannerDataBean> list, int i) {
        BannerViewModel bannerViewModel = this.bannerViewModel;
        if (bannerViewModel == null) {
            return;
        }
        bannerViewModel.setBannerData(list);
        this.bannerViewModel.setCurrentPosition(i + 1);
        this.bannerViewModel.setLoop(true);
        this.isShowHotBannerDialogFragment = true;
        BannerDialogFragment.getInstance(null, this.analyticsHelper).show(requireActivity().getSupportFragmentManager(), TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showReminderFragment(List<FinderDetailShowTimeItem> list, boolean z) {
        boolean zIsAdvanceShowNextTime = FinderAdapterUtils.isAdvanceShowNextTime(this.finderDetailModel.getFacetList());
        FinderReminderFragment finderReminderFragment = new FinderReminderFragment();
        finderReminderFragment.setShowTimes(this.finderItem, z, zIsAdvanceShowNextTime, list);
        try {
            finderReminderFragment.show(requireActivity().getSupportFragmentManager(), NotificationCompat.CATEGORY_REMINDER);
        } catch (IllegalStateException e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    private void showSettingNotificationDialog() {
        final String string = this.currentContext.getString(com.disney.wdpro.support.R.string.push_notifications_msg);
        if (this.settingNotificationDialog == null) {
            this.settingNotificationDialog = new MulanStyleDialog.Builder(this.currentContext).setMulanCancelable(true).setMulanTitle(this.currentContext.getString(R.string.setting_notification_dialog_title)).setMulanMessage(string).setPositiveButton(this.currentContext.getString(R.string.setting_notification_dialog_set_btn)).setNegativeButton(this.currentContext.getString(R.string.setting_notification_dialog_cancel_btn)).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment.5
                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onCancelTextClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onNegativeButtonClick() {
                    FinderDetailFragment.this.finderDetailAnalyticsHelper.analyticsNotificationSettingPopUpClickTrack(FinderDetailFragment.this.finderItem, string, FinderAnalyticsConstants.NOTIFICATION_PERMISSION_POPUP_WINDOW_NOT_FOR_NOW);
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                    FinderReminderUtil.INSTANCE.navigationToNotificationSettings(FinderDetailFragment.this.currentContext);
                    FinderDetailFragment.this.finderDetailAnalyticsHelper.analyticsNotificationSettingPopUpClickTrack(FinderDetailFragment.this.finderItem, string, "go_to_setting");
                }
            });
        }
        this.settingNotificationDialog.show();
        this.finderDetailAnalyticsHelper.analyticsNotificationSettingPopUpViewTrack(this.finderItem, string);
    }

    private void showTncPopupDialog(int i) {
        showTncPopupDialog(null, false, null, i);
    }

    private void showTncPopupDialog(CallToAction callToAction, int i) {
        if (callToAction != null) {
            showTncPopupDialog(null, false, callToAction, i);
        }
    }

    private void showTncPopupDialog(List<FinderDetailShowTimeItem> list, boolean z, int i) {
        if (list.isEmpty()) {
            return;
        }
        showTncPopupDialog(list, z, null, i);
    }

    private void showTncPopupDialog(final List<FinderDetailShowTimeItem> list, final boolean z, final CallToAction callToAction, final int i) {
        TncDialog.showTncPopupDialogUtil(this.currentContext, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                int i2 = i;
                if (2 == i2) {
                    ((BaseActivity) FinderDetailFragment.this.requireActivity()).navigate("", callToAction.getNavigation());
                } else if (1 == i2) {
                    FinderDetailFragment.this.callCollectNext();
                } else if (3 == i2) {
                    FinderDetailFragment.this.showReminderFragment(list, z);
                }
            }
        }, new MulanStyleDialog.ClickLinkListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda7
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickLinkListener
            public final void onLinkClick(String str) {
                this.f$0.navigator.getTncHybridWebViewNavigationEntry(str);
            }
        }, null, TncDialog.getAcpTncVersion(this.acpUtils));
    }

    private void toastNoNetwork() {
        MulanBanner.fromNetworkError(requireActivity()).show();
    }

    protected void analyticsGalleryEvent() {
        this.finderDetailAnalyticsHelper.analyticsGalleryEvent(this.finderItem, this.trackingParam.isBestSellers());
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    protected FinderDetailAnalyticsHelper initFinderDetailAnalyticsHelper() {
        return new FinderDetailAnalyticsHelper(this.analyticsHelper, FinderDetailAnalyticsHelper.FinderPageCode.FINDER_DETAIL_PAGE);
    }

    protected int layoutId() {
        return R.layout.fragment_facility_detail;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean loadDSPBookingTimeSLotInfo(DSPBookingTimeSlotInfo dSPBookingTimeSlotInfo) {
        FinderDetailModel finderDetailModel;
        if (this.adapter == null || (finderDetailModel = this.finderDetailModel) == null) {
            return false;
        }
        finderDetailModel.setDSPBookingTimeSLotInfo(dSPBookingTimeSlotInfo);
        notifyAdapter();
        return true;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.PromotionDelegateAdapter.PromotionLoadListener
    public void loaded(List<ProcessedData> list) {
        analyticsFinderDetailScreen(list, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && 202 == i) {
            callCollectStatusService();
        }
    }

    @Subscribe
    public void onAssembleUpSellInfoEvent(AssembleUpsellManager.AssembleUpSellInfoEvent assembleUpSellInfoEvent) {
        if (!assembleUpSellInfoEvent.isSuccess() || assembleUpSellInfoEvent.getPayload() == null || assembleUpSellInfoEvent.getPayload().getData() == null || assembleUpSellInfoEvent.getPayload().getData().getFacility() == null) {
            showGeneralServiceErrorBinner();
            analyticsFinderDetailScreen(null, true);
        } else {
            getAnalyticsState();
            FinderDetailModel finderDetailModel = this.finderDetailModel;
            if (finderDetailModel != null) {
                finderDetailModel.setPromotion(assembleUpSellInfoEvent.getPayload().getData().getFacility());
                if (assembleUpSellInfoEvent.getPayload().getData().getFacility().getComplimentaryPass() != null) {
                    this.finderDetailModel.setNextAvailableInventory(assembleUpSellInfoEvent.getPayload().getData().getFacility().getComplimentaryPass().getNextAvailableInventory());
                }
                this.finderDetailModel.setCouponInfo(assembleUpSellInfoEvent.getPayload().getData().getFacility().getEcoupon());
                this.finderDetailModel.setMerchandiseInfo(assembleUpSellInfoEvent.getPayload().getData().getFacility().getMerchandise());
                this.finderDetailModel.setDishInfo(assembleUpSellInfoEvent.getPayload().getData().getFacility().getDish());
                this.finderDetailModel.setNearbyInfo(assembleUpSellInfoEvent.getPayload().getData().getFacility().getNearby());
                this.finderDetailModel.setFindInHereEntity(assembleUpSellInfoEvent.getPayload().getData().getFacility().getFindInHereEntity());
                this.finderDetailModel.setMultiLocationEntity(assembleUpSellInfoEvent.getPayload().getData().getFacility().getMultiLocationEntity());
            }
            if (!PromotionValidationUtils.isValid(assembleUpSellInfoEvent.getPayload().getData().getFacility())) {
                analyticsFinderDetailScreen(null, false);
            }
        }
        notifyAdapter();
    }

    @Override // com.disney.wdpro.facilityui.activities.FinderDetailsActivity.OnBackPressedListener
    public boolean onBackPressed() {
        setResultData();
        return false;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (getActivity() != null) {
            ((FacilityUIComponentProvider) getActivity().getApplication()).getFacilityUiComponent().inject(this);
        }
        FinderItem finderItemBuildFinderItem = buildFinderItem();
        this.finderItem = finderItemBuildFinderItem;
        if (finderItemBuildFinderItem == null) {
            throw new IllegalStateException("Facility Detail called with no facility");
        }
        this.poiFinderItem = buildPoiFinderItem();
        this.poiId = buildPoiId();
        this.dummyType = buildDummyType();
        this.displayInType = buildDisplayInType(this.finderItem);
        this.favouriteConfigure = this.acpUtils.getCollectAcpConfigure();
        this.trackingParam = buildTrackingParam();
        FinderDetailAnalyticsHelper finderDetailAnalyticsHelperInitFinderDetailAnalyticsHelper = initFinderDetailAnalyticsHelper();
        this.finderDetailAnalyticsHelper = finderDetailAnalyticsHelperInitFinderDetailAnalyticsHelper;
        finderDetailAnalyticsHelperInitFinderDetailAnalyticsHelper.analyticsFinderDetailPageEvent(this.trackingParam.getPreviousScreenType(), this.trackingParam.getEntryPoint(), this.trackingParam.isBestSellers(), this.finderItem);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(layoutId(), viewGroup, false);
        this.nestedScrollView = (NestedScrollView) viewInflate.findViewById(R.id.nestedScrollView);
        this.titleBar = (ConstraintLayout) viewInflate.findViewById(R.id.titleBar);
        this.titleBarDividerView = viewInflate.findViewById(R.id.titleBarDividerView);
        this.recyclerView = (SplitRecyclerView) viewInflate.findViewById(R.id.facilityRecycler);
        this.baseBanner = (SimpleBanner) viewInflate.findViewById(R.id.simpleBanner);
        this.backView = viewInflate.findViewById(R.id.backView);
        this.backIcon = (ImageView) viewInflate.findViewById(R.id.backIcon);
        this.shareBtn = (ShareButton) viewInflate.findViewById(R.id.shareBtn);
        this.collectView = viewInflate.findViewById(R.id.collectView);
        this.collectLottieAnimationView = (LottieAnimationView) viewInflate.findViewById(R.id.collectLottieAnimationView);
        this.toolbarCollectLottieView = (LottieAnimationView) viewInflate.findViewById(R.id.toolbarCollectLottieView);
        this.toolbarBackIcon = (AppCompatImageView) viewInflate.findViewById(R.id.toolbarBackIcon);
        this.titleText = (MaterialTextView) viewInflate.findViewById(R.id.titleText);
        SplitLinearLayoutManager splitLinearLayoutManager = new SplitLinearLayoutManager(getContext());
        this.layoutManager = splitLinearLayoutManager;
        this.recyclerView.setLayoutManager(splitLinearLayoutManager);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Iterator<BannerDataBean> it = this.trackNotFinishedPlayVideos.iterator();
        while (it.hasNext()) {
            MedeiaPlayerAnalyticsConstantsKt.analyticsVideoStopPlayEvent(this.analyticsHelper, it.next());
        }
    }

    @Subscribe
    public void onFacilityCollectCallResponseEvent(AssembleUpsellManager.FacilityCollectCallResponseEvent facilityCollectCallResponseEvent) {
        if (facilityCollectCallResponseEvent == null || !facilityCollectCallResponseEvent.isSuccess() || facilityCollectCallResponseEvent.getPayload() == null || facilityCollectCallResponseEvent.getPayload().getData() == null) {
            handleCollectError();
        } else {
            handleCollectSuccess();
        }
    }

    @Subscribe
    public void onFacilityCollectStatusCallResponseEvent(AssembleUpsellManager.FacilityCollectStatusEvent facilityCollectStatusEvent) {
        if (facilityCollectStatusEvent == null || !facilityCollectStatusEvent.isSuccess() || facilityCollectStatusEvent.getPayload() == null || facilityCollectStatusEvent.getPayload().getData() == null) {
            showGeneralServiceErrorBinner();
            return;
        }
        setCollectImageStatus(facilityCollectStatusEvent.getPayload().getData().booleanValue(), false);
        if (facilityCollectStatusEvent.getPayload().getData().booleanValue()) {
            FinderUtils.INSTANCE.addCollectFacilityId(this.finderItem.getId() + this.authenticationManager.getUserSwid());
        }
    }

    @Subscribe
    public void onFacilityInformation(FacilityUIManager.FacilityInformationEvent facilityInformationEvent) {
        if (!facilityInformationEvent.isSuccess()) {
            getActivity().finish();
            return;
        }
        FinderDetailModel payload = facilityInformationEvent.getPayload();
        this.finderDetailModel = payload;
        payload.setPoiFinderItem(this.poiFinderItem);
        this.finderDetailModel.setFinderDetailTrackingParam(this.trackingParam);
        this.finderDetailModel.setCategoryKey(this.dummyType);
        this.finderDetailModel.setFacilityDisplayInType(this.displayInType);
        this.finderDetailModel.setReserveEntries(facilityInformationEvent.reserveEntriesModelList);
        loadFacilityInformation();
        loadAssembleUpsell();
    }

    @Subscribe
    public void onFinderDetailHotListItemClickEvent(FacilityUIManager.FinderDetailHotListItemClickEvent finderDetailHotListItemClickEvent) {
        if (finderDetailHotListItemClickEvent == null || CollectionsUtils.isNullOrEmpty(finderDetailHotListItemClickEvent.bannerDataBeans)) {
            return;
        }
        this.hotListTag = finderDetailHotListItemClickEvent.hotListTag;
        showHotBannerDialogFragment(finderDetailHotListItemClickEvent.bannerDataBeans, finderDetailHotListItemClickEvent.position);
    }

    public void onHotBannerFragmentDismissCallback() {
        BannerViewModel bannerViewModel = this.bannerViewModel;
        if (bannerViewModel == null || this.hotListTag == null) {
            return;
        }
        bannerViewModel.setBannerData(FinderUtils.INSTANCE.buildFinderDetailTopGallery(this.facilityDAO, this.finderItem, this.poiFinderItem));
        BaseHotListDelegateAdapter baseHotListDelegateAdapter = this.adapter.getBaseHotListDelegateAdapter(this.hotListTag);
        if (baseHotListDelegateAdapter == null) {
            return;
        }
        baseHotListDelegateAdapter.setHotListSmoothScrollToPosition(this.bannerViewModel.getCurrentPosition() - 1);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ((WaitTimesUpdateTask) this.waitTimesUpdateTaskLazy.get()).stopUpdates();
        dismissToastBanner();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        FacilityType.FacilityTypes type = this.finderItem.getFacilityType().getType();
        if (this.facilityDetailsProvider == null) {
            FacilityDetailsProvider dataProvider = this.facilityDetailScreenConfigsWrapper.getDetailScreenConfig(type, this.displayInType).getDataProvider();
            this.facilityDetailsProvider = dataProvider;
            dataProvider.getInformation(this.finderItem);
        }
        if (this.isRestartCallCollectService && this.authenticationManager.isUserAuthenticated()) {
            this.isRestartCallCollectService = false;
            this.isAddCollectStatus = false;
            callAddOrCancelCollect();
        } else {
            refreshCollectStatus();
        }
        ((WaitTimesUpdateTask) this.waitTimesUpdateTaskLazy.get()).startUpdates();
        this.finderDetailAnalyticsHelper.analyticsFinderDetailPageViewEvent(this.finderItem);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(LIST_STATE, this.layoutManager.onSaveInstanceState());
        bundle.putSerializable(FACILITY_STATE, this.finderDetailModel);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.split.SplitAdapter.SplitListener
    public void onSplit() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.split.SplitAdapter.SplitListener
    public void onUnSplit() {
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.currentContext = requireContext();
        initViewClickListener();
        initBannerView();
        initFinderDetailLayout(this.isShowTitleLayout);
        this.finderShareViewModel.getUserLocationRefreshEvent().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.notifyAdapter();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle == null || !bundle.containsKey(FACILITY_STATE)) {
            return;
        }
        this.finderDetailModel = (FinderDetailModel) bundle.get(FACILITY_STATE);
        loadFacilityInformation();
        this.layoutManager.onRestoreInstanceState(bundle.getParcelable(LIST_STATE));
    }

    @Subscribe
    public void onWaitTimesAndSchedules(WaitTimesEvent waitTimesEvent) {
        FinderDetailAdapter finderDetailAdapter = this.adapter;
        if (finderDetailAdapter != null) {
            finderDetailAdapter.onWaitTimesUpdated();
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderReminderListener
    public void openReminder(List<FinderDetailShowTimeItem> list, boolean z) {
        if (!SharedPreferenceUtility.getBoolean(this.currentContext, Utils.PRIVACY_POLICY, false)) {
            showTncPopupDialog(list, z, 3);
        } else if (!FinderReminderUtil.INSTANCE.isNotificationEnabled(this.currentContext)) {
            showSettingNotificationDialog();
        } else {
            showReminderFragment(list, z);
            this.finderDetailAnalyticsHelper.analyticsSettingReminderClickEvent(this.finderItem);
        }
    }

    public void refreshCollectStatus() {
        if (!isNotConnectNetwork() && this.authenticationManager.isUserAuthenticated()) {
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            if (finderUtils.getCollectFacilityIds() != null && !finderUtils.getCollectFacilityIds().isEmpty()) {
                if (finderUtils.getCollectFacilityIds().contains(this.finderItem.getId() + this.authenticationManager.getUserSwid())) {
                    setCollectImageStatus(true, false);
                    return;
                }
            }
        }
        callCollectStatusService();
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderDetailTncPopupListener
    public void showMapTncPopup(CallToAction callToAction) {
        showTncPopupDialog(callToAction, 2);
    }
}
