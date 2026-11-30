package com.disney.wdpro.myplanrevamp.activities;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.facilityui.activities.DetailMapType;
import com.disney.wdpro.facilityui.activities.FinderDetailMapActivity;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailInfoListAdapter;
import com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailListAdapter;
import com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailOrderListAdapter;
import com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailViewPageAdapter;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.databinding.MyplanDetailLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.CancelTicketInfo;
import com.disney.wdpro.myplanrevamp.model.DetailListModel;
import com.disney.wdpro.myplanrevamp.model.EntitlementType;
import com.disney.wdpro.myplanrevamp.model.Facilities;
import com.disney.wdpro.myplanrevamp.model.MyPlanDetailInfo;
import com.disney.wdpro.myplanrevamp.model.NewPlanData;
import com.disney.wdpro.myplanrevamp.model.OrderInfo;
import com.disney.wdpro.myplanrevamp.model.RedeemInfo;
import com.disney.wdpro.myplanrevamp.page_param.DetailBgHeightType;
import com.disney.wdpro.myplanrevamp.page_param.MyPlanDetailsPageParam;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeCallBackUtils;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanDetailFactory;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.myplanrevamp.widget.MyPlanDetailInfoCardLayout;
import com.disney.wdpro.myplanrevamp.widget.MyPlanDetailListCardLayout;
import com.disney.wdpro.myplanrevamp.widget.MyPlanDetailOrderCardLayout;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrDefaultHandlerImpl;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrMulanHeader;
import com.fort.andjni.JniLib0;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 b2\u00020\u0001:\u0001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@H\u0014J\"\u0010A\u001a\u00020>2\u0006\u0010B\u001a\u00020#2\u0006\u0010C\u001a\u00020#2\b\u0010D\u001a\u0004\u0018\u00010EH\u0014J\b\u0010F\u001a\u00020>H\u0016J\b\u0010G\u001a\u00020>H\u0002J\b\u0010H\u001a\u00020>H\u0002J\u0018\u0010I\u001a\u00020>2\u0006\u0010J\u001a\u00020#2\u0006\u0010K\u001a\u00020#H\u0002J\b\u0010L\u001a\u00020>H\u0002J\b\u0010M\u001a\u00020>H\u0002J\b\u0010N\u001a\u00020>H\u0002J\b\u0010O\u001a\u00020>H\u0002J\b\u0010P\u001a\u00020>H\u0002J\b\u0010Q\u001a\u00020>H\u0002J\u0010\u0010R\u001a\u00020>2\u0006\u0010S\u001a\u00020TH\u0002J\u0010\u0010U\u001a\u00020>2\u0006\u0010S\u001a\u00020TH\u0002J\u0010\u0010V\u001a\u00020>2\u0006\u0010W\u001a\u00020XH\u0002J\u0010\u0010Y\u001a\u00020>2\u0006\u0010W\u001a\u00020XH\u0002J\b\u0010Z\u001a\u00020>H\u0002J\u001c\u0010[\u001a\u00020>2\u0006\u0010\\\u001a\u00020]2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010_H\u0002J\b\u0010`\u001a\u00020aH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020#X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00104\u001a\n\u0012\u0004\u0012\u000206\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00107\u001a\n\u0012\u0004\u0012\u000208\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/MyPlanDetailActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "facetCategoryConfig", "Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;", "getFacetCategoryConfig", "()Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;", "setFacetCategoryConfig", "(Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;)V", "myPlanRevampNavigationEntriesProvider", "Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "getMyPlanRevampNavigationEntriesProvider", "()Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "setMyPlanRevampNavigationEntriesProvider", "(Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;)V", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "getSharedViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "setSharedViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "zeroAlpha", "", "titleBarBackgroundStartAlpha", "titleBarBackgroundAlpha", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailLayoutBinding;", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanDetailsViewModel;", "detailsPageParam", "Lcom/disney/wdpro/myplanrevamp/page_param/MyPlanDetailsPageParam;", "detailListAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailListAdapter;", "detailViewPageAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailViewPageAdapter;", "detailInfoListAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailInfoListAdapter;", "orderListAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailOrderListAdapter;", "cancelTicketList", "", "Lcom/disney/wdpro/myplanrevamp/model/CancelTicketInfo;", "facilityIds", "", "dspTrackProductName", "dspTrackFacilityId", "dspTrackProductType", "dspTrackTimeSlot", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "finish", "initView", "initRefreshLayout", "headerTitleBarAlpha", "scrollY", "viewTop", "initViewModel", "observeLiveData", "initViewPageAdapter", "initFacilityListAdapter", "initInfoListAdapter", "initOrderListAdapter", "handelDetailInfoBindingView", "detailInfo", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDetailInfo;", "initFacilityListCard", "navigatorToFinderDetailActivity", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "navigatorToFinderDetailMapActivity", "navigatorToCancelDSPActivity", "setFacilityListCardMargin", "listCardLayout", "Landroid/view/View;", "detailBgType", "Lcom/disney/wdpro/myplanrevamp/page_param/DetailBgHeightType;", "getPullRefreshHandler", "Lcom/disney/wdpro/support/widget/pull_to_refresh/handler/PtrHandler;", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String MY_PLAN_DETAIL_PARAM = "my_plan_detail_param";

    @Inject
    public ACPUtils acpUtils;
    private MyplanDetailLayoutBinding bindingView;
    private List<CancelTicketInfo> cancelTicketList;
    private MyPlanDetailInfoListAdapter detailInfoListAdapter;
    private MyPlanDetailListAdapter detailListAdapter;
    private MyPlanDetailViewPageAdapter detailViewPageAdapter;
    private MyPlanDetailsPageParam detailsPageParam;

    @Inject
    public FacetCategoryConfig facetCategoryConfig;
    private List<String> facilityIds;

    @Inject
    public MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider;
    private MyPlanDetailOrderListAdapter orderListAdapter;

    @Inject
    public MyPlanSharedViewModel sharedViewModel;
    private MyPlanDetailsViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private final int zeroAlpha;
    private final int titleBarBackgroundStartAlpha = 82;
    private final int titleBarBackgroundAlpha = 255;
    private String dspTrackProductName = "";
    private String dspTrackFacilityId = "";
    private String dspTrackProductType = "";
    private String dspTrackTimeSlot = "";

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/MyPlanDetailActivity$Companion;", "", "<init>", "()V", "MY_PLAN_DETAIL_PARAM", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "params", "Lcom/disney/wdpro/myplanrevamp/page_param/MyPlanDetailsPageParam;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized Intent createIntent(Context context, MyPlanDetailsPageParam params) {
            Intent intent;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            intent = new Intent(context, (Class<?>) MyPlanDetailActivity.class);
            intent.putExtra(MyPlanDetailActivity.MY_PLAN_DETAIL_PARAM, params);
            return intent;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntitlementType.values().length];
            try {
                iArr[EntitlementType.TERRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntitlementType.VIP_TOUR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntitlementType.DREAM_DAY_EPEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EntitlementType.DREAM_DAY_WITHOUT_EPEP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EntitlementType.ANNUAL_PASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EntitlementType.TICKET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final PtrHandler getPullRefreshHandler() {
        return new PtrHandler() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity.getPullRefreshHandler.1
            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                Intrinsics.checkNotNullParameter(header, "header");
                if (content == null) {
                    return false;
                }
                return PtrDefaultHandlerImpl.checkContentCanBePulledDown(frame, content, header);
            }

            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public void onRefreshBegin(PtrBaseContainer frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                MyPlanDetailsViewModel myPlanDetailsViewModel = MyPlanDetailActivity.this.viewModel;
                if (myPlanDetailsViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    myPlanDetailsViewModel = null;
                }
                myPlanDetailsViewModel.callDetailService(true);
            }
        };
    }

    private final void handelDetailInfoBindingView(final MyPlanDetailInfo detailInfo) {
        this.cancelTicketList = detailInfo.getCancelTicketInfos();
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = this.bindingView;
        MyplanDetailLayoutBinding myplanDetailLayoutBinding2 = null;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        TextView titleTv = myplanDetailLayoutBinding.titleBar.getTitleTv();
        String detailTitle = detailInfo.getDetailTitle();
        if (detailTitle == null) {
            detailTitle = "";
        }
        titleTv.setText(detailTitle);
        MyplanDetailLayoutBinding myplanDetailLayoutBinding3 = this.bindingView;
        if (myplanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanDetailLayoutBinding2 = myplanDetailLayoutBinding3;
        }
        myplanDetailLayoutBinding2.bannerLayout.post(new Runnable() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                MyPlanDetailActivity.handelDetailInfoBindingView$lambda$15$lambda$14(detailInfo, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handelDetailInfoBindingView$lambda$15$lambda$14(MyPlanDetailInfo myPlanDetailInfo, MyPlanDetailActivity myPlanDetailActivity) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, myPlanDetailActivity.getResources().getDimensionPixelSize(MyPlanDetailFactory.INSTANCE.getDetailBgHeightResId(myPlanDetailInfo.getDetailBackgroundImageType())));
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = myPlanDetailActivity.bindingView;
        MyplanDetailLayoutBinding myplanDetailLayoutBinding2 = null;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myplanDetailLayoutBinding.bannerLayout.setLayoutParams(layoutParams);
        MyplanDetailLayoutBinding myplanDetailLayoutBinding3 = myPlanDetailActivity.bindingView;
        if (myplanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding3 = null;
        }
        myplanDetailLayoutBinding3.bannerLayout.loadBackground(myPlanDetailInfo.getDetailBackgroundImage());
        MyplanDetailLayoutBinding myplanDetailLayoutBinding4 = myPlanDetailActivity.bindingView;
        if (myplanDetailLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding4 = null;
        }
        MyPlanDetailOrderCardLayout myPlanDetailOrderCardLayout = myplanDetailLayoutBinding4.orderListLayout;
        List<OrderInfo> orderInfo = myPlanDetailInfo.getOrderInfo();
        myPlanDetailOrderCardLayout.setVisibility((orderInfo == null || orderInfo.isEmpty()) ? 8 : 0);
        MyplanDetailLayoutBinding myplanDetailLayoutBinding5 = myPlanDetailActivity.bindingView;
        if (myplanDetailLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding5 = null;
        }
        MyPlanDetailListCardLayout myPlanDetailListCardLayout = myplanDetailLayoutBinding5.facilityListLayout;
        List<Facilities> facilities = myPlanDetailInfo.getFacilities();
        myPlanDetailListCardLayout.setVisibility((facilities == null || facilities.isEmpty()) ? 8 : 0);
        MyplanDetailLayoutBinding myplanDetailLayoutBinding6 = myPlanDetailActivity.bindingView;
        if (myplanDetailLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding6 = null;
        }
        myplanDetailLayoutBinding6.infoCardLayout.initSubTipLayout(myPlanDetailInfo.getTipsIcon(), myPlanDetailInfo.getTipsText(), myPlanDetailInfo.getTipsBackgroundColor(), myPlanDetailInfo.getTipsTextColor());
        EntitlementType entitlementType = myPlanDetailInfo.getEntitlementType();
        switch (entitlementType != null ? WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()] : -1) {
            case 1:
            case 2:
            case 3:
            case 4:
                MyplanDetailLayoutBinding myplanDetailLayoutBinding7 = myPlanDetailActivity.bindingView;
                if (myplanDetailLayoutBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    myplanDetailLayoutBinding7 = null;
                }
                myplanDetailLayoutBinding7.orderListLayout.loadOrderIcon(myPlanDetailInfo.getOrderCardFloatingIcon());
                MyplanDetailLayoutBinding myplanDetailLayoutBinding8 = myPlanDetailActivity.bindingView;
                if (myplanDetailLayoutBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    myplanDetailLayoutBinding8 = null;
                }
                myplanDetailLayoutBinding8.orderListLayout.setCardBackgroundType(myPlanDetailInfo.getEntitlementType());
                MyplanDetailLayoutBinding myplanDetailLayoutBinding9 = myPlanDetailActivity.bindingView;
                if (myplanDetailLayoutBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                } else {
                    myplanDetailLayoutBinding2 = myplanDetailLayoutBinding9;
                }
                MyPlanDetailOrderCardLayout orderListLayout = myplanDetailLayoutBinding2.orderListLayout;
                Intrinsics.checkNotNullExpressionValue(orderListLayout, "orderListLayout");
                myPlanDetailActivity.setFacilityListCardMargin(orderListLayout, myPlanDetailInfo.getDetailBackgroundImageType());
                myPlanDetailActivity.initFacilityListCard(myPlanDetailInfo);
                break;
            case 5:
            case 6:
                MyplanDetailLayoutBinding myplanDetailLayoutBinding10 = myPlanDetailActivity.bindingView;
                if (myplanDetailLayoutBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    myplanDetailLayoutBinding10 = null;
                }
                myplanDetailLayoutBinding10.orderListLayout.setVisibility(8);
                MyplanDetailLayoutBinding myplanDetailLayoutBinding11 = myPlanDetailActivity.bindingView;
                if (myplanDetailLayoutBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    myplanDetailLayoutBinding11 = null;
                }
                myplanDetailLayoutBinding11.facilityListLayout.setVisibility(8);
                MyplanDetailLayoutBinding myplanDetailLayoutBinding12 = myPlanDetailActivity.bindingView;
                if (myplanDetailLayoutBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    myplanDetailLayoutBinding12 = null;
                }
                myplanDetailLayoutBinding12.infoCardLayout.initDateTipLayout(myPlanDetailInfo.getAvailableTimeCardHeaderText(), myPlanDetailInfo.getCardHeaderFontColor(), myPlanDetailInfo.getCardBackgroundImage());
                MyplanDetailLayoutBinding myplanDetailLayoutBinding13 = myPlanDetailActivity.bindingView;
                if (myplanDetailLayoutBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                } else {
                    myplanDetailLayoutBinding2 = myplanDetailLayoutBinding13;
                }
                MyPlanDetailInfoCardLayout infoCardLayout = myplanDetailLayoutBinding2.infoCardLayout;
                Intrinsics.checkNotNullExpressionValue(infoCardLayout, "infoCardLayout");
                myPlanDetailActivity.setFacilityListCardMargin(infoCardLayout, myPlanDetailInfo.getDetailBackgroundImageType());
                break;
            default:
                MyplanDetailLayoutBinding myplanDetailLayoutBinding14 = myPlanDetailActivity.bindingView;
                if (myplanDetailLayoutBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                } else {
                    myplanDetailLayoutBinding2 = myplanDetailLayoutBinding14;
                }
                MyPlanDetailListCardLayout facilityListLayout = myplanDetailLayoutBinding2.facilityListLayout;
                Intrinsics.checkNotNullExpressionValue(facilityListLayout, "facilityListLayout");
                myPlanDetailActivity.setFacilityListCardMargin(facilityListLayout, myPlanDetailInfo.getDetailBackgroundImageType());
                myPlanDetailActivity.initFacilityListCard(myPlanDetailInfo);
                break;
        }
        if (myPlanDetailInfo.getEntitlementType() == EntitlementType.DSP) {
            myPlanDetailActivity.dspTrackTimeSlot = myPlanDetailInfo.getAvailableStartTime() + Constants.STRIP_LINE + myPlanDetailInfo.getAvailableEndTime();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void headerTitleBarAlpha(int scrollY, int viewTop) {
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = null;
        if (scrollY <= this.zeroAlpha) {
            MyplanDetailLayoutBinding myplanDetailLayoutBinding2 = this.bindingView;
            if (myplanDetailLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                myplanDetailLayoutBinding2 = null;
            }
            myplanDetailLayoutBinding2.titleBar.getTitleBarCl().getBackground().setAlpha(this.zeroAlpha);
            MyplanDetailLayoutBinding myplanDetailLayoutBinding3 = this.bindingView;
            if (myplanDetailLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                myplanDetailLayoutBinding3 = null;
            }
            myplanDetailLayoutBinding3.titleBar.getTitleTv().setTextColor(getColor(R.color.white));
            MyplanDetailLayoutBinding myplanDetailLayoutBinding4 = this.bindingView;
            if (myplanDetailLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                myplanDetailLayoutBinding = myplanDetailLayoutBinding4;
            }
            myplanDetailLayoutBinding.titleBar.getBackIv().setImageResource(com.disney.wdpro.myplanrevamp.R.drawable.back_icon_white);
            return;
        }
        if (1 <= scrollY && scrollY <= viewTop) {
            int i = (int) ((scrollY / viewTop) * this.titleBarBackgroundAlpha);
            if (i > this.titleBarBackgroundStartAlpha) {
                MyplanDetailLayoutBinding myplanDetailLayoutBinding5 = this.bindingView;
                if (myplanDetailLayoutBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                } else {
                    myplanDetailLayoutBinding = myplanDetailLayoutBinding5;
                }
                myplanDetailLayoutBinding.titleBar.getTitleBarCl().getBackground().setAlpha(i);
                return;
            }
            MyplanDetailLayoutBinding myplanDetailLayoutBinding6 = this.bindingView;
            if (myplanDetailLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                myplanDetailLayoutBinding = myplanDetailLayoutBinding6;
            }
            myplanDetailLayoutBinding.titleBar.getTitleBarCl().getBackground().setAlpha(this.titleBarBackgroundStartAlpha);
            return;
        }
        MyplanDetailLayoutBinding myplanDetailLayoutBinding7 = this.bindingView;
        if (myplanDetailLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding7 = null;
        }
        myplanDetailLayoutBinding7.titleBar.getTitleBarCl().setBackgroundColor(getColor(R.color.white));
        MyplanDetailLayoutBinding myplanDetailLayoutBinding8 = this.bindingView;
        if (myplanDetailLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding8 = null;
        }
        myplanDetailLayoutBinding8.titleBar.getTitleTv().setTextColor(getColor(R.color.shdr_mulan_gray));
        MyplanDetailLayoutBinding myplanDetailLayoutBinding9 = this.bindingView;
        if (myplanDetailLayoutBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanDetailLayoutBinding = myplanDetailLayoutBinding9;
        }
        myplanDetailLayoutBinding.titleBar.getBackIv().setImageResource(com.disney.wdpro.myplanrevamp.R.drawable.back_icon_dark);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initFacilityListAdapter() {
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = this.bindingView;
        MyplanDetailLayoutBinding myplanDetailLayoutBinding2 = null;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myplanDetailLayoutBinding.facilityListLayout.getRecyclerView().setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.detailListAdapter = new MyPlanDetailListAdapter(this, getFacetCategoryConfig(), new ArrayList());
        MyplanDetailLayoutBinding myplanDetailLayoutBinding3 = this.bindingView;
        if (myplanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanDetailLayoutBinding2 = myplanDetailLayoutBinding3;
        }
        myplanDetailLayoutBinding2.facilityListLayout.getRecyclerView().setAdapter(this.detailListAdapter);
        MyPlanDetailListAdapter myPlanDetailListAdapter = this.detailListAdapter;
        if (myPlanDetailListAdapter != null) {
            myPlanDetailListAdapter.setOnItemClickListener(new ViewBindingBaseAdapter.OnItemClickListener<DetailListModel>() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity.initFacilityListAdapter.1
                @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter.OnItemClickListener
                public void onItemClick(DetailListModel item, int position) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    MyPlanDetailActivity.this.navigatorToFinderDetailActivity(item.getFinderItem());
                    MyPlanDetailsViewModel myPlanDetailsViewModel = MyPlanDetailActivity.this.viewModel;
                    if (myPlanDetailsViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        myPlanDetailsViewModel = null;
                    }
                    myPlanDetailsViewModel.trackingFacilityClickEvent(MyPlanTrackingConstants.DETAIL_PAGE_CTA_NAME, item.getFinderItem().getId());
                }
            });
        }
        MyPlanDetailListAdapter myPlanDetailListAdapter2 = this.detailListAdapter;
        if (myPlanDetailListAdapter2 != null) {
            myPlanDetailListAdapter2.setOnItemListener(new MyPlanDetailListAdapter.OnItemListener() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity.initFacilityListAdapter.2
                @Override // com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailListAdapter.OnItemListener
                public void onMapBtnClick(FinderItem finderItem) {
                    Intrinsics.checkNotNullParameter(finderItem, "finderItem");
                    MyPlanDetailActivity.this.navigatorToFinderDetailMapActivity(finderItem);
                    MyPlanDetailsViewModel myPlanDetailsViewModel = MyPlanDetailActivity.this.viewModel;
                    if (myPlanDetailsViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        myPlanDetailsViewModel = null;
                    }
                    myPlanDetailsViewModel.trackingFacilityClickEvent("map", finderItem.getId());
                }
            });
        }
    }

    private final void initFacilityListCard(MyPlanDetailInfo detailInfo) {
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = this.bindingView;
        MyplanDetailLayoutBinding myplanDetailLayoutBinding2 = null;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myplanDetailLayoutBinding.facilityListLayout.loadListTipBg(detailInfo.getCardBackgroundImage());
        MyplanDetailLayoutBinding myplanDetailLayoutBinding3 = this.bindingView;
        if (myplanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding3 = null;
        }
        myplanDetailLayoutBinding3.facilityListLayout.setListTipTitle(detailInfo.getAvailableTimeCardHeaderText(), detailInfo.getCardHeaderFontColor());
        MyplanDetailLayoutBinding myplanDetailLayoutBinding4 = this.bindingView;
        if (myplanDetailLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanDetailLayoutBinding2 = myplanDetailLayoutBinding4;
        }
        myplanDetailLayoutBinding2.facilityListLayout.setListSubTitle(detailInfo.getFacilityInfoTitle());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initInfoListAdapter() {
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = this.bindingView;
        MyplanDetailLayoutBinding myplanDetailLayoutBinding2 = null;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myplanDetailLayoutBinding.infoCardLayout.getRecyclerView().setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.detailInfoListAdapter = new MyPlanDetailInfoListAdapter(this, new ArrayList());
        MyplanDetailLayoutBinding myplanDetailLayoutBinding3 = this.bindingView;
        if (myplanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanDetailLayoutBinding2 = myplanDetailLayoutBinding3;
        }
        myplanDetailLayoutBinding2.infoCardLayout.getRecyclerView().setAdapter(this.detailInfoListAdapter);
        MyPlanDetailInfoListAdapter myPlanDetailInfoListAdapter = this.detailInfoListAdapter;
        if (myPlanDetailInfoListAdapter != null) {
            myPlanDetailInfoListAdapter.setClickLinkListener(new MyPlanDetailInfoListAdapter.ClickLinkListener() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity.initInfoListAdapter.1
                @Override // com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailInfoListAdapter.ClickLinkListener
                public void onLinkClick(String url) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    Uri uri = Uri.parse(url);
                    if (StringsKt.contains$default((CharSequence) url, (CharSequence) "commerce/party", false, 2, (Object) null)) {
                        MyPlanDetailsViewModel myPlanDetailsViewModel = MyPlanDetailActivity.this.viewModel;
                        if (myPlanDetailsViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            myPlanDetailsViewModel = null;
                        }
                        List list = MyPlanDetailActivity.this.facilityIds;
                        myPlanDetailsViewModel.trackingFacilityClickEvent("confirm", list != null ? CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null) : null);
                    }
                    String host = uri.getHost();
                    if (host == null || !StringsKt.contains$default((CharSequence) host, (CharSequence) "cancel-dsp", false, 2, (Object) null)) {
                        ((BaseActivity) MyPlanDetailActivity.this).navigator.navigateTo((NavigationEntry) MyPlanDetailActivity.this.getMyPlanRevampNavigationEntriesProvider().getDeepLinkNavigationEntry(FinderUtils.INSTANCE.decodeDeepLink(url)));
                        return;
                    }
                    MyPlanDetailActivity.this.navigatorToCancelDSPActivity();
                    MyPlanDetailsViewModel myPlanDetailsViewModel2 = MyPlanDetailActivity.this.viewModel;
                    if (myPlanDetailsViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        myPlanDetailsViewModel2 = null;
                    }
                    List list2 = MyPlanDetailActivity.this.facilityIds;
                    myPlanDetailsViewModel2.trackingFacilityClickEvent("cancel", list2 != null ? CollectionsKt.joinToString$default(list2, ",", null, null, 0, null, null, 62, null) : null);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initOrderListAdapter() {
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = this.bindingView;
        MyplanDetailLayoutBinding myplanDetailLayoutBinding2 = null;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myplanDetailLayoutBinding.orderListLayout.getRecyclerView().setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.orderListAdapter = new MyPlanDetailOrderListAdapter(this, new ArrayList());
        MyplanDetailLayoutBinding myplanDetailLayoutBinding3 = this.bindingView;
        if (myplanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanDetailLayoutBinding2 = myplanDetailLayoutBinding3;
        }
        myplanDetailLayoutBinding2.orderListLayout.getRecyclerView().setAdapter(this.orderListAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initRefreshLayout() {
        PtrMulanHeader ptrMulanHeader = new PtrMulanHeader(this);
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = this.bindingView;
        MyplanDetailLayoutBinding myplanDetailLayoutBinding2 = null;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myplanDetailLayoutBinding.refreshLayout.setEnabled(true);
        MyplanDetailLayoutBinding myplanDetailLayoutBinding3 = this.bindingView;
        if (myplanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding3 = null;
        }
        myplanDetailLayoutBinding3.refreshLayout.setPtrHandler(getPullRefreshHandler());
        MyplanDetailLayoutBinding myplanDetailLayoutBinding4 = this.bindingView;
        if (myplanDetailLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding4 = null;
        }
        myplanDetailLayoutBinding4.refreshLayout.addPtrUIHandler(ptrMulanHeader);
        MyplanDetailLayoutBinding myplanDetailLayoutBinding5 = this.bindingView;
        if (myplanDetailLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanDetailLayoutBinding2 = myplanDetailLayoutBinding5;
        }
        myplanDetailLayoutBinding2.refreshLayout.setHeaderView(ptrMulanHeader);
    }

    private final void initView() {
        initRefreshLayout();
        headerTitleBarAlpha(0, 0);
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = this.bindingView;
        MyplanDetailLayoutBinding myplanDetailLayoutBinding2 = null;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myplanDetailLayoutBinding.titleBar.getBackIv().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanDetailActivity.initView$lambda$0(this.f$0, view);
            }
        });
        MyplanDetailLayoutBinding myplanDetailLayoutBinding3 = this.bindingView;
        if (myplanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding3 = null;
        }
        myplanDetailLayoutBinding3.nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda11
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                MyPlanDetailActivity.initView$lambda$1(this.f$0, nestedScrollView, i, i2, i3, i4);
            }
        });
        MyplanDetailLayoutBinding myplanDetailLayoutBinding4 = this.bindingView;
        if (myplanDetailLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanDetailLayoutBinding2 = myplanDetailLayoutBinding4;
        }
        myplanDetailLayoutBinding2.loadFailedLayout.setRetryClickListener(new Function0() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return MyPlanDetailActivity.initView$lambda$2(this.f$0);
            }
        });
        initViewPageAdapter();
        initOrderListAdapter();
        initFacilityListAdapter();
        initInfoListAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$0(MyPlanDetailActivity myPlanDetailActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanDetailActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(MyPlanDetailActivity myPlanDetailActivity, NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = myPlanDetailActivity.bindingView;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myPlanDetailActivity.headerTitleBarAlpha(i2, myplanDetailLayoutBinding.bannerLayout.getViewPage2().getTop());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$2(MyPlanDetailActivity myPlanDetailActivity) {
        MyPlanDetailsViewModel myPlanDetailsViewModel = myPlanDetailActivity.viewModel;
        if (myPlanDetailsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanDetailsViewModel = null;
        }
        MyPlanDetailsViewModel.callDetailService$default(myPlanDetailsViewModel, false, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initViewModel() {
        Serializable serializableExtra = getIntent().getSerializableExtra(MY_PLAN_DETAIL_PARAM);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.page_param.MyPlanDetailsPageParam");
        this.detailsPageParam = (MyPlanDetailsPageParam) serializableExtra;
        MyPlanDetailsViewModel myPlanDetailsViewModel = (MyPlanDetailsViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(MyPlanDetailsViewModel.class);
        this.viewModel = myPlanDetailsViewModel;
        MyPlanDetailsViewModel myPlanDetailsViewModel2 = null;
        if (myPlanDetailsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanDetailsViewModel = null;
        }
        myPlanDetailsViewModel.initData(this.detailsPageParam);
        Lifecycle lifecycle = getLifecycle();
        MyPlanDetailsViewModel myPlanDetailsViewModel3 = this.viewModel;
        if (myPlanDetailsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            myPlanDetailsViewModel2 = myPlanDetailsViewModel3;
        }
        lifecycle.addObserver(myPlanDetailsViewModel2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initViewPageAdapter() {
        MyPlanDetailViewPageAdapter myPlanDetailViewPageAdapter = new MyPlanDetailViewPageAdapter(this, new ArrayList());
        this.detailViewPageAdapter = myPlanDetailViewPageAdapter;
        myPlanDetailViewPageAdapter.setOnRefreshQrCodeItemClickListener(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanDetailActivity.initViewPageAdapter$lambda$13(this.f$0, (RedeemInfo) obj);
            }
        });
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = this.bindingView;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myplanDetailLayoutBinding.bannerLayout.getViewPage2().setAdapter(this.detailViewPageAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViewPageAdapter$lambda$13(MyPlanDetailActivity myPlanDetailActivity, RedeemInfo redeemInfo) {
        Intrinsics.checkNotNullParameter(redeemInfo, "<unused var>");
        MyPlanDetailsViewModel myPlanDetailsViewModel = myPlanDetailActivity.viewModel;
        if (myPlanDetailsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanDetailsViewModel = null;
        }
        myPlanDetailsViewModel.retryRefreshDynamicQrCode();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigatorToCancelDSPActivity() {
        MyPlanCancelDSPActivity.Companion companion = MyPlanCancelDSPActivity.INSTANCE;
        List<CancelTicketInfo> listEmptyList = this.cancelTicketList;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(companion.createIntent(this, listEmptyList, this.dspTrackProductName, this.dspTrackFacilityId, this.dspTrackProductType, this.dspTrackTimeSlot)).withAnimations(new SlidingFromRightAnimation())).withRequestCode(1).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigatorToFinderDetailActivity(FinderItem finderItem) {
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createDummyTypeIntentForFacility(this, finderItem, finderItem.getType().getType(), null, null, false)).withAnimations(new SlidingFromRightAnimation())).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigatorToFinderDetailMapActivity(FinderItem finderItem) {
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailMapActivity.INSTANCE.createIntent((Context) this, CollectionsKt.listOf(finderItem), DetailMapType.DPA)).withAnimations(new SlidingFromRightAnimation())).build());
    }

    private final void observeLiveData() {
        MyPlanDetailsViewModel myPlanDetailsViewModel = this.viewModel;
        MyPlanDetailsViewModel myPlanDetailsViewModel2 = null;
        if (myPlanDetailsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanDetailsViewModel = null;
        }
        myPlanDetailsViewModel.getShowToast().observe(this, new MyPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanDetailActivity.observeLiveData$lambda$3(this.f$0, (ToastCopyCase) obj);
            }
        }));
        MyPlanDetailsViewModel myPlanDetailsViewModel3 = this.viewModel;
        if (myPlanDetailsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanDetailsViewModel3 = null;
        }
        myPlanDetailsViewModel3.getShowDialog().observe(this, new MyPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanDetailActivity.observeLiveData$lambda$4(this.f$0, (Boolean) obj);
            }
        }));
        MyPlanDetailsViewModel myPlanDetailsViewModel4 = this.viewModel;
        if (myPlanDetailsViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanDetailsViewModel4 = null;
        }
        myPlanDetailsViewModel4.getDetailInfo().observe(this, new MyPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanDetailActivity.observeLiveData$lambda$5(this.f$0, (MyPlanDetailInfo) obj);
            }
        }));
        MyPlanDetailsViewModel myPlanDetailsViewModel5 = this.viewModel;
        if (myPlanDetailsViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanDetailsViewModel5 = null;
        }
        myPlanDetailsViewModel5.getOrderList().observe(this, new MyPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanDetailActivity.observeLiveData$lambda$6(this.f$0, (List) obj);
            }
        }));
        MyPlanDetailsViewModel myPlanDetailsViewModel6 = this.viewModel;
        if (myPlanDetailsViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanDetailsViewModel6 = null;
        }
        myPlanDetailsViewModel6.getDetailFacilityList().observe(this, new MyPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanDetailActivity.observeLiveData$lambda$8(this.f$0, (List) obj);
            }
        }));
        MyPlanDetailsViewModel myPlanDetailsViewModel7 = this.viewModel;
        if (myPlanDetailsViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanDetailsViewModel7 = null;
        }
        myPlanDetailsViewModel7.getQRCodeInfoList().observe(this, new MyPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanDetailActivity.observeLiveData$lambda$9(this.f$0, (Pair) obj);
            }
        }));
        MyPlanDetailsViewModel myPlanDetailsViewModel8 = this.viewModel;
        if (myPlanDetailsViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanDetailsViewModel8 = null;
        }
        myPlanDetailsViewModel8.getUpdateDynamicQrCodeServiceTime().observe(this, new MyPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanDetailActivity.observeLiveData$lambda$10(this.f$0, (List) obj);
            }
        }));
        MyPlanDetailsViewModel myPlanDetailsViewModel9 = this.viewModel;
        if (myPlanDetailsViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            myPlanDetailsViewModel2 = myPlanDetailsViewModel9;
        }
        myPlanDetailsViewModel2.getGeneralInfoList().observe(this, new MyPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanDetailActivity.observeLiveData$lambda$11(this.f$0, (List) obj);
            }
        }));
        getSharedViewModel().getShowLoadFailedView().observe(this, new MyPlanDetailActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanDetailActivity.observeLiveData$lambda$12(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$10(MyPlanDetailActivity myPlanDetailActivity, List list) {
        MyPlanDetailViewPageAdapter myPlanDetailViewPageAdapter = myPlanDetailActivity.detailViewPageAdapter;
        if (myPlanDetailViewPageAdapter != null) {
            Intrinsics.checkNotNull(list);
            myPlanDetailViewPageAdapter.updateData(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$11(MyPlanDetailActivity myPlanDetailActivity, List list) {
        MyPlanDetailInfoListAdapter myPlanDetailInfoListAdapter = myPlanDetailActivity.detailInfoListAdapter;
        if (myPlanDetailInfoListAdapter != null) {
            Intrinsics.checkNotNull(list);
            myPlanDetailInfoListAdapter.updateData(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$12(MyPlanDetailActivity myPlanDetailActivity, Boolean bool) {
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = myPlanDetailActivity.bindingView;
        MyplanDetailLayoutBinding myplanDetailLayoutBinding2 = null;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myplanDetailLayoutBinding.refreshLayout.refreshComplete();
        MyplanDetailLayoutBinding myplanDetailLayoutBinding3 = myPlanDetailActivity.bindingView;
        if (myplanDetailLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanDetailLayoutBinding2 = myplanDetailLayoutBinding3;
        }
        myplanDetailLayoutBinding2.loadFailedLayout.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$3(MyPlanDetailActivity myPlanDetailActivity, ToastCopyCase toastCopyCase) {
        if (toastCopyCase == null) {
            return Unit.INSTANCE;
        }
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = myPlanDetailActivity.bindingView;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myplanDetailLayoutBinding.refreshLayout.refreshComplete();
        ViewUtils.INSTANCE.showToast(myPlanDetailActivity, toastCopyCase);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observeLiveData$lambda$4(final MyPlanDetailActivity myPlanDetailActivity, Boolean bool) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return Unit.INSTANCE;
        }
        ErrorCodeCallBackUtils.INSTANCE.showDialogErrorCodeForPlanDateHasBeforeCurrentDay(myPlanDetailActivity, myPlanDetailActivity.getAcpUtils(), new ButtonClickCallBack() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity$observeLiveData$2$1
            @Override // com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack
            public void clickPositiveButton() {
                this.this$0.getSharedViewModel().getNewPlanData().setValue(new NewPlanData("", "", ""));
                this.this$0.finish();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$5(MyPlanDetailActivity myPlanDetailActivity, MyPlanDetailInfo myPlanDetailInfo) {
        MyplanDetailLayoutBinding myplanDetailLayoutBinding = myPlanDetailActivity.bindingView;
        if (myplanDetailLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanDetailLayoutBinding = null;
        }
        myplanDetailLayoutBinding.refreshLayout.refreshComplete();
        Intrinsics.checkNotNull(myPlanDetailInfo);
        myPlanDetailActivity.handelDetailInfoBindingView(myPlanDetailInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$6(MyPlanDetailActivity myPlanDetailActivity, List list) {
        MyPlanDetailOrderListAdapter myPlanDetailOrderListAdapter = myPlanDetailActivity.orderListAdapter;
        if (myPlanDetailOrderListAdapter != null) {
            Intrinsics.checkNotNull(list);
            myPlanDetailOrderListAdapter.updateData(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$8(MyPlanDetailActivity myPlanDetailActivity, List list) {
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String id = ((DetailListModel) it.next()).getFinderItem().getId();
            if (id != null) {
                arrayList.add(id);
            }
        }
        myPlanDetailActivity.facilityIds = arrayList;
        MyPlanDetailListAdapter myPlanDetailListAdapter = myPlanDetailActivity.detailListAdapter;
        if (myPlanDetailListAdapter != null) {
            myPlanDetailListAdapter.updateData(list);
        }
        if (!list.isEmpty()) {
            myPlanDetailActivity.dspTrackProductName = ((DetailListModel) CollectionsKt.first(list)).getFinderItem().getName();
            String id2 = ((DetailListModel) CollectionsKt.first(list)).getFinderItem().getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            myPlanDetailActivity.dspTrackFacilityId = FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2);
            myPlanDetailActivity.dspTrackProductType = ((DetailListModel) CollectionsKt.first(list)).getFinderItem().getType().getType();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$9(MyPlanDetailActivity myPlanDetailActivity, Pair pair) {
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        List list = (List) pair.getSecond();
        MyPlanDetailViewPageAdapter myPlanDetailViewPageAdapter = myPlanDetailActivity.detailViewPageAdapter;
        if (myPlanDetailViewPageAdapter != null) {
            myPlanDetailViewPageAdapter.updateData(list);
        }
        if (zBooleanValue && !list.isEmpty()) {
            MyplanDetailLayoutBinding myplanDetailLayoutBinding = myPlanDetailActivity.bindingView;
            if (myplanDetailLayoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                myplanDetailLayoutBinding = null;
            }
            myplanDetailLayoutBinding.bannerLayout.initIndicatorView(list.size());
        }
        return Unit.INSTANCE;
    }

    private final void setFacilityListCardMargin(View listCardLayout, DetailBgHeightType detailBgType) {
        ViewGroup.LayoutParams layoutParams = listCardLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = -getResources().getDimensionPixelSize(MyPlanDetailFactory.INSTANCE.getCardMarginTopHeightResId(detailBgType));
    }

    static /* synthetic */ void setFacilityListCardMargin$default(MyPlanDetailActivity myPlanDetailActivity, View view, DetailBgHeightType detailBgHeightType, int i, Object obj) {
        if ((i & 2) != 0) {
            detailBgHeightType = DetailBgHeightType.REDEMPTION;
        }
        myPlanDetailActivity.setFacilityListCardMargin(view, detailBgHeightType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.slide_out_to_right);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final FacetCategoryConfig getFacetCategoryConfig() {
        FacetCategoryConfig facetCategoryConfig = this.facetCategoryConfig;
        if (facetCategoryConfig != null) {
            return facetCategoryConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facetCategoryConfig");
        return null;
    }

    public final MyPlanRevampNavigationEntriesProvider getMyPlanRevampNavigationEntriesProvider() {
        MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider = this.myPlanRevampNavigationEntriesProvider;
        if (myPlanRevampNavigationEntriesProvider != null) {
            return myPlanRevampNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanRevampNavigationEntriesProvider");
        return null;
    }

    public final MyPlanSharedViewModel getSharedViewModel() {
        MyPlanSharedViewModel myPlanSharedViewModel = this.sharedViewModel;
        if (myPlanSharedViewModel != null) {
            return myPlanSharedViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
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
        if (resultCode == 1) {
            finish();
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(MyPlanDetailActivity.class, this, savedInstanceState, 35);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setFacetCategoryConfig(FacetCategoryConfig facetCategoryConfig) {
        Intrinsics.checkNotNullParameter(facetCategoryConfig, "<set-?>");
        this.facetCategoryConfig = facetCategoryConfig;
    }

    public final void setMyPlanRevampNavigationEntriesProvider(MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(myPlanRevampNavigationEntriesProvider, "<set-?>");
        this.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public final void setSharedViewModel(MyPlanSharedViewModel myPlanSharedViewModel) {
        Intrinsics.checkNotNullParameter(myPlanSharedViewModel, "<set-?>");
        this.sharedViewModel = myPlanSharedViewModel;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
