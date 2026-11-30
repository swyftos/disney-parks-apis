package com.disney.wdpro.park.activities;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.fragments.FinderFragment;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.DLRFacilityType;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.viewmodels.FinderViewModel;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.analytics.ParkLibAnalyticsConstants;
import com.disney.wdpro.park.dashboard.DashboardConstants;
import com.disney.wdpro.park.databinding.ActivityMyFavoriteBinding;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.park.manager.MyFavoriteManager;
import com.disney.wdpro.park.model.FavoriteListData;
import com.disney.wdpro.park.model.FavoriteListModel;
import com.disney.wdpro.park.model.FavoriteListTab;
import com.disney.wdpro.park.tangram.support.RouterUtil;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MyFavoriteListEmptySetting;
import com.disney.wdpro.support.acp.model.MyFavourite;
import com.disney.wdpro.support.adapter.MyFragmentAdapter;
import com.disney.wdpro.support.databinding.IncludeTitlebarLeftImageCenterTextBinding;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.disney.wdpro.support.views.NoScrollViewPager;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrDefaultHandlerImpl;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrMulanHeader;
import com.fort.andjni.JniLib0;
import com.google.android.material.tabs.TabLayout;
import com.google.common.collect.Maps;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 Y2\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0014J\"\u00106\u001a\u0002032\u0006\u00107\u001a\u00020*2\u0006\u00108\u001a\u00020*2\b\u00109\u001a\u0004\u0018\u00010:H\u0014J\u0010\u0010;\u001a\u0002032\u0006\u0010<\u001a\u00020=H\u0007J\b\u0010>\u001a\u000203H\u0002J\b\u0010?\u001a\u000203H\u0002J\b\u0010@\u001a\u000203H\u0002J\b\u0010A\u001a\u000203H\u0002J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020 0\u001d2\u0006\u0010C\u001a\u00020*H\u0002J\u0010\u0010D\u001a\u0002032\u0006\u0010<\u001a\u00020EH\u0007J\u0018\u0010F\u001a\u0002032\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0002J\u0010\u0010K\u001a\u0002032\u0006\u0010L\u001a\u00020JH\u0002J\b\u0010M\u001a\u00020NH\u0002J\b\u0010O\u001a\u000203H\u0002J\u0006\u0010P\u001a\u00020*J\"\u0010Q\u001a\u0002032\b\u0010R\u001a\u0004\u0018\u00010\u001e2\b\u0010S\u001a\u0004\u0018\u00010\u001e2\u0006\u0010T\u001a\u00020*J\b\u0010U\u001a\u000203H\u0016J\b\u0010V\u001a\u000203H\u0002J\u0006\u0010W\u001a\u000203J\u0006\u0010X\u001a\u000203R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/park/activities/MyFavoriteActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "myFavoriteManager", "Lcom/disney/wdpro/park/manager/MyFavoriteManager;", "getMyFavoriteManager", "()Lcom/disney/wdpro/park/manager/MyFavoriteManager;", "setMyFavoriteManager", "(Lcom/disney/wdpro/park/manager/MyFavoriteManager;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "facilityManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getFacilityManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "setFacilityManager", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "titles", "", "", "finderItems", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "fragments", "Landroidx/fragment/app/Fragment;", "dialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "viewPagerAdapter", "Lcom/disney/wdpro/support/adapter/MyFragmentAdapter;", "entityTypeTabs", "Lcom/disney/wdpro/park/model/FavoriteListTab;", "selectPosition", "", "finderViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/FinderViewModel;", "allFacilityIds", "viewBinding", "Lcom/disney/wdpro/park/databinding/ActivityMyFavoriteBinding;", "includeBinding", "Lcom/disney/wdpro/support/databinding/IncludeTitlebarLeftImageCenterTextBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "onMyFavoriteList", "event", "Lcom/disney/wdpro/park/manager/MyFavoriteManager$FavoriteListEvent;", "initDatas", "initPullRefreshAndLoadingPage", "initAcpData", "initTabLayoutAndFragment", "getHandledFindItems", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onFacilityTypeQuery", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$FacilityTypeQueryEvent;", "changeTabStatus", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "selected", "", "setEmptyViewStatus", "isEmpty", "getPullRefreshHandler", "Lcom/disney/wdpro/support/widget/pull_to_refresh/handler/PtrHandler;", "refreshPage", "getSelectPosition", "deleteIdOrTab", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "id", "fragmentPosition", "onBackPressed", "dismissDialogAndRefreshComplete", "showDialog", "dismissDialog", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyFavoriteActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DEEP_LINK_ATTR = RouterUtil.APP_FINDER_PAGE_DEEPLINK;
    public static final long DELAY_REFRESH_TIME = 500;

    @Inject
    public ACPUtils acpUtils;
    private MulanLoadingDialog dialog;
    private List<FavoriteListTab> entityTypeTabs;

    @Inject
    public FacilityUIManager facilityManager;
    private FinderViewModel finderViewModel;
    private IncludeTitlebarLeftImageCenterTextBinding includeBinding;

    @Inject
    public MyFavoriteManager myFavoriteManager;
    private int selectPosition;
    private ActivityMyFavoriteBinding viewBinding;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private MyFragmentAdapter viewPagerAdapter;
    private List<String> titles = new ArrayList();
    private List<FinderItem> finderItems = new ArrayList();
    private List<Fragment> fragments = new ArrayList();
    private List<String> allFacilityIds = new ArrayList();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/activities/MyFavoriteActivity$Companion;", "", "<init>", "()V", "DEEP_LINK_ATTR", "", "getDEEP_LINK_ATTR", "()Ljava/lang/String;", "DELAY_REFRESH_TIME", "", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getDEEP_LINK_ATTR() {
            return MyFavoriteActivity.DEEP_LINK_ATTR;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.activities.MyFavoriteActivity$refreshPage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.activities.MyFavoriteActivity$refreshPage$1", f = "MyFavoriteActivity.kt", l = {328}, m = "invokeSuspend")
    static final class C04191 extends SuspendLambda implements Function2 {
        int label;

        C04191(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MyFavoriteActivity.this.new C04191(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MyFavoriteActivity.this.titles.clear();
            MyFavoriteActivity.this.fragments.clear();
            List list = MyFavoriteActivity.this.entityTypeTabs;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entityTypeTabs");
                list = null;
            }
            boolean z = list.size() == 0;
            MyFavoriteActivity.this.setEmptyViewStatus(z);
            if (!z) {
                MyFavoriteActivity.this.showDialog();
                MyFavoriteActivity.this.getMyFavoriteManager().fetchFavoriteList();
                MyFavoriteActivity.this.selectPosition = 0;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeTabStatus(TabLayout.Tab tab, boolean selected) {
        View customView = tab.getCustomView();
        TextView textView = customView != null ? (TextView) customView.findViewById(R.id.tab_bar_text_view) : null;
        View customView2 = tab.getCustomView();
        ImageView imageView = customView2 != null ? (ImageView) customView2.findViewById(R.id.tab_bar_indicator) : null;
        if (selected) {
            if (textView != null) {
                textView.setTextAppearance(com.disney.wdpro.support.R.style.TabLayoutTextSelect);
            }
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.my_favorite_indicator_bg);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setTextAppearance(com.disney.wdpro.support.R.style.TabLayoutTextUnSelect);
        }
        if (imageView != null) {
            imageView.setBackgroundResource(0);
        }
    }

    private final void dismissDialogAndRefreshComplete() {
        ActivityMyFavoriteBinding activityMyFavoriteBinding = this.viewBinding;
        if (activityMyFavoriteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding = null;
        }
        activityMyFavoriteBinding.refreshLayout.refreshComplete();
        dismissDialog();
    }

    private final List<FinderItem> getHandledFindItems(int position) {
        ArrayList arrayList = new ArrayList();
        for (FinderItem finderItem : this.finderItems) {
            List<FavoriteListTab> list = this.entityTypeTabs;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entityTypeTabs");
                list = null;
            }
            Iterator<T> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                if (((FavoriteListTab) it.next()).getIds().contains(finderItem.getId()) && position == i) {
                    arrayList.add(finderItem);
                    break;
                }
                i = i2;
            }
        }
        return arrayList;
    }

    private final PtrHandler getPullRefreshHandler() {
        return new PtrHandler() { // from class: com.disney.wdpro.park.activities.MyFavoriteActivity.getPullRefreshHandler.1
            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                Intrinsics.checkNotNullParameter(header, "header");
                if (MyFavoriteActivity.this.fragments.size() == 0) {
                    if (content == null) {
                        return false;
                    }
                    return PtrDefaultHandlerImpl.checkContentCanBePulledDown(frame, content, header);
                }
                Object obj = MyFavoriteActivity.this.fragments.get(MyFavoriteActivity.this.selectPosition);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.park.fragments.MyFavoriteFragment");
                RecyclerView selectRecycleView = ((MyFavoriteFragment) obj).getSelectRecycleView();
                if (selectRecycleView == null) {
                    return false;
                }
                return PtrDefaultHandlerImpl.checkContentCanBePulledDown(frame, selectRecycleView, header);
            }

            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public void onRefreshBegin(PtrBaseContainer frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                MyFavoriteActivity.this.titles.clear();
                MyFavoriteActivity.this.fragments.clear();
                MyFavoriteActivity.this.selectPosition = 0;
                MyFavoriteActivity.this.getMyFavoriteManager().fetchFavoriteList();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initAcpData() {
        MyFavoriteListEmptySetting myFavouriteListEmpty;
        String myFavourite;
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding = this.includeBinding;
        ActivityMyFavoriteBinding activityMyFavoriteBinding = null;
        if (includeTitlebarLeftImageCenterTextBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("includeBinding");
            includeTitlebarLeftImageCenterTextBinding = null;
        }
        includeTitlebarLeftImageCenterTextBinding.titleCenterTextView.setText(getString(R.string.my_favorite_title_text));
        MyFavourite collectAcpConfigure = getAcpUtils().getCollectAcpConfigure();
        if (collectAcpConfigure != null && (myFavourite = collectAcpConfigure.getMyFavourite()) != null) {
            IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding2 = this.includeBinding;
            if (includeTitlebarLeftImageCenterTextBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("includeBinding");
                includeTitlebarLeftImageCenterTextBinding2 = null;
            }
            includeTitlebarLeftImageCenterTextBinding2.titleCenterTextView.setText(myFavourite);
        }
        MyFavourite collectAcpConfigure2 = getAcpUtils().getCollectAcpConfigure();
        if (collectAcpConfigure2 != null && (myFavouriteListEmpty = collectAcpConfigure2.getMyFavouriteListEmpty()) != null) {
            String emptyListContent = myFavouriteListEmpty.getEmptyListContent();
            if (emptyListContent != null) {
                ActivityMyFavoriteBinding activityMyFavoriteBinding2 = this.viewBinding;
                if (activityMyFavoriteBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityMyFavoriteBinding2 = null;
                }
                activityMyFavoriteBinding2.myFavoriteNoDataText.setText(emptyListContent);
            }
            String viewMoreButton = myFavouriteListEmpty.getViewMoreButton();
            if (viewMoreButton != null) {
                ActivityMyFavoriteBinding activityMyFavoriteBinding3 = this.viewBinding;
                if (activityMyFavoriteBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityMyFavoriteBinding3 = null;
                }
                activityMyFavoriteBinding3.myFavoriteNoDataButtonGo.setText(viewMoreButton);
            }
            String emptyListIcon = myFavouriteListEmpty.getEmptyListIcon();
            if (emptyListIcon != null) {
                RequestBuilder requestBuilderError = Glide.with(getApplicationContext()).load(emptyListIcon).error(com.disney.wdpro.facilityui.R.drawable.filter_empty);
                ActivityMyFavoriteBinding activityMyFavoriteBinding4 = this.viewBinding;
                if (activityMyFavoriteBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityMyFavoriteBinding4 = null;
                }
                requestBuilderError.into(activityMyFavoriteBinding4.myFavoriteNoDataImage);
            }
        }
        ActivityMyFavoriteBinding activityMyFavoriteBinding5 = this.viewBinding;
        if (activityMyFavoriteBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            activityMyFavoriteBinding = activityMyFavoriteBinding5;
        }
        activityMyFavoriteBinding.myFavoriteNoDataButtonGo.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.MyFavoriteActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyFavoriteActivity.initAcpData$lambda$7(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initAcpData$lambda$7(MyFavoriteActivity myFavoriteActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myFavoriteActivity.analyticsHelper.trackEvent(ParkLibAnalyticsConstants.MY_FAVORITE_EVENT_MORE_EXPERIENCES_CLICK, Maps.immutableEntry("screen_type", ParkLibAnalyticsConstants.MY_FAVORITE_PROPERTY_SCREEN_TYPE), Maps.immutableEntry("page_name", ParkLibAnalyticsConstants.MY_FAVORITE_PROPERTY_PAGE_NAME));
        Intent intent = new Intent((Context) myFavoriteActivity, (Class<?>) FinderActivity.class);
        intent.putExtra(DashboardConstants.IS_TAB_BAR_DEEP_LINK, true).setData(Uri.parse(DEEP_LINK_ATTR));
        myFavoriteActivity.navigator.navigateTo((NavigationEntry) new IntentNavigationEntry.Builder(intent).clearTop().build());
        myFavoriteActivity.finish();
        int i = com.disney.wdpro.support.R.anim.do_nothing;
        myFavoriteActivity.overridePendingTransition(i, i);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initDatas() {
        initAcpData();
        initPullRefreshAndLoadingPage();
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding = this.includeBinding;
        FinderViewModel finderViewModel = null;
        if (includeTitlebarLeftImageCenterTextBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("includeBinding");
            includeTitlebarLeftImageCenterTextBinding = null;
        }
        includeTitlebarLeftImageCenterTextBinding.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.MyFavoriteActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyFavoriteActivity.initDatas$lambda$1(this.f$0, view);
            }
        });
        ActivityMyFavoriteBinding activityMyFavoriteBinding = this.viewBinding;
        if (activityMyFavoriteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding = null;
        }
        activityMyFavoriteBinding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.disney.wdpro.park.activities.MyFavoriteActivity.initDatas.2
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            @SensorsDataInstrumented
            public void onTabSelected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                MyFavoriteActivity.this.changeTabStatus(tab, true);
                MyFavoriteActivity.this.selectPosition = tab.getPosition();
                AnalyticsHelper analyticsHelper = ((BaseActivity) MyFavoriteActivity.this).analyticsHelper;
                Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", ParkLibAnalyticsConstants.MY_FAVORITE_PROPERTY_SCREEN_TYPE);
                Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", ParkLibAnalyticsConstants.MY_FAVORITE_PROPERTY_PAGE_NAME);
                List list = MyFavoriteActivity.this.entityTypeTabs;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("entityTypeTabs");
                    list = null;
                }
                analyticsHelper.trackEvent("module_click", entryImmutableEntry, entryImmutableEntry2, Maps.immutableEntry("cta_name", ((FavoriteListTab) list.get(MyFavoriteActivity.this.selectPosition)).getEntityType()));
                SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, tab);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                MyFavoriteActivity.this.changeTabStatus(tab, false);
            }
        });
        showDialog();
        getMyFavoriteManager().fetchFavoriteList();
        FinderViewModel finderViewModel2 = this.finderViewModel;
        if (finderViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            finderViewModel = finderViewModel2;
        }
        finderViewModel.resume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initDatas$lambda$1(MyFavoriteActivity myFavoriteActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myFavoriteActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initPullRefreshAndLoadingPage() {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(this, com.disney.wdpro.support.R.style.MulanLoadingDialog);
        this.dialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
        LoadingAnimationUtil loadingAnimationUtil = LoadingAnimationUtil.INSTANCE;
        MulanLoadingDialog mulanLoadingDialog2 = this.dialog;
        ActivityMyFavoriteBinding activityMyFavoriteBinding = null;
        if (mulanLoadingDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog2 = null;
        }
        loadingAnimationUtil.showLoadingPage(mulanLoadingDialog2);
        PtrMulanHeader ptrMulanHeader = new PtrMulanHeader(this);
        ActivityMyFavoriteBinding activityMyFavoriteBinding2 = this.viewBinding;
        if (activityMyFavoriteBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding2 = null;
        }
        activityMyFavoriteBinding2.refreshLayout.setEnabled(true);
        ActivityMyFavoriteBinding activityMyFavoriteBinding3 = this.viewBinding;
        if (activityMyFavoriteBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding3 = null;
        }
        activityMyFavoriteBinding3.refreshLayout.setPtrHandler(getPullRefreshHandler());
        ActivityMyFavoriteBinding activityMyFavoriteBinding4 = this.viewBinding;
        if (activityMyFavoriteBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding4 = null;
        }
        activityMyFavoriteBinding4.refreshLayout.addPtrUIHandler(ptrMulanHeader);
        ActivityMyFavoriteBinding activityMyFavoriteBinding5 = this.viewBinding;
        if (activityMyFavoriteBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            activityMyFavoriteBinding = activityMyFavoriteBinding5;
        }
        activityMyFavoriteBinding.refreshLayout.setHeaderView(ptrMulanHeader);
    }

    private final void initTabLayoutAndFragment() {
        int size = this.titles.size();
        int i = 0;
        while (true) {
            List<FavoriteListTab> list = null;
            if (i >= size) {
                break;
            }
            List<Fragment> list2 = this.fragments;
            MyFavoriteFragment.Companion companion = MyFavoriteFragment.INSTANCE;
            Integer numValueOf = Integer.valueOf(i);
            List<FavoriteListTab> list3 = this.entityTypeTabs;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entityTypeTabs");
            } else {
                list = list3;
            }
            list2.add(companion.newInstance(numValueOf, list.get(i).getEntityType(), getHandledFindItems(i)));
            i++;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        this.viewPagerAdapter = new MyFragmentAdapter(supportFragmentManager, this.fragments);
        ActivityMyFavoriteBinding activityMyFavoriteBinding = this.viewBinding;
        if (activityMyFavoriteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding = null;
        }
        NoScrollViewPager noScrollViewPager = activityMyFavoriteBinding.viewPager;
        MyFragmentAdapter myFragmentAdapter = this.viewPagerAdapter;
        if (myFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerAdapter");
            myFragmentAdapter = null;
        }
        noScrollViewPager.setAdapter(myFragmentAdapter);
        ActivityMyFavoriteBinding activityMyFavoriteBinding2 = this.viewBinding;
        if (activityMyFavoriteBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding2 = null;
        }
        NoScrollViewPager noScrollViewPager2 = activityMyFavoriteBinding2.viewPager;
        ActivityMyFavoriteBinding activityMyFavoriteBinding3 = this.viewBinding;
        if (activityMyFavoriteBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding3 = null;
        }
        noScrollViewPager2.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(activityMyFavoriteBinding3.tabLayout));
        ActivityMyFavoriteBinding activityMyFavoriteBinding4 = this.viewBinding;
        if (activityMyFavoriteBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding4 = null;
        }
        TabLayout tabLayout = activityMyFavoriteBinding4.tabLayout;
        ActivityMyFavoriteBinding activityMyFavoriteBinding5 = this.viewBinding;
        if (activityMyFavoriteBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding5 = null;
        }
        tabLayout.setupWithViewPager(activityMyFavoriteBinding5.viewPager);
        int size2 = this.titles.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ActivityMyFavoriteBinding activityMyFavoriteBinding6 = this.viewBinding;
            if (activityMyFavoriteBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityMyFavoriteBinding6 = null;
            }
            TabLayout.Tab tabAt = activityMyFavoriteBinding6.tabLayout.getTabAt(i2);
            Intrinsics.checkNotNull(tabAt);
            tabAt.setCustomView(R.layout.my_favorite_tab_layout);
            View customView = tabAt.getCustomView();
            Intrinsics.checkNotNull(customView);
            ((TextView) customView.findViewById(R.id.tab_bar_text_view)).setText(this.titles.get(tabAt.getPosition()));
            if (i2 == 0) {
                changeTabStatus(tabAt, true);
            } else {
                changeTabStatus(tabAt, false);
            }
        }
    }

    private final void refreshPage() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04191(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setEmptyViewStatus(boolean isEmpty) {
        ActivityMyFavoriteBinding activityMyFavoriteBinding = null;
        if (isEmpty) {
            ActivityMyFavoriteBinding activityMyFavoriteBinding2 = this.viewBinding;
            if (activityMyFavoriteBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityMyFavoriteBinding2 = null;
            }
            activityMyFavoriteBinding2.myFavoriteNoDataLayout.setVisibility(0);
            ActivityMyFavoriteBinding activityMyFavoriteBinding3 = this.viewBinding;
            if (activityMyFavoriteBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityMyFavoriteBinding3 = null;
            }
            activityMyFavoriteBinding3.tabLayout.setVisibility(8);
            ActivityMyFavoriteBinding activityMyFavoriteBinding4 = this.viewBinding;
            if (activityMyFavoriteBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                activityMyFavoriteBinding = activityMyFavoriteBinding4;
            }
            activityMyFavoriteBinding.viewPager.setVisibility(8);
            return;
        }
        ActivityMyFavoriteBinding activityMyFavoriteBinding5 = this.viewBinding;
        if (activityMyFavoriteBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding5 = null;
        }
        activityMyFavoriteBinding5.myFavoriteNoDataLayout.setVisibility(8);
        ActivityMyFavoriteBinding activityMyFavoriteBinding6 = this.viewBinding;
        if (activityMyFavoriteBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityMyFavoriteBinding6 = null;
        }
        activityMyFavoriteBinding6.tabLayout.setVisibility(0);
        ActivityMyFavoriteBinding activityMyFavoriteBinding7 = this.viewBinding;
        if (activityMyFavoriteBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            activityMyFavoriteBinding = activityMyFavoriteBinding7;
        }
        activityMyFavoriteBinding.viewPager.setVisibility(0);
    }

    public final void deleteIdOrTab(String entityType, String id, int fragmentPosition) {
        List<FavoriteListTab> list = null;
        boolean z = false;
        if (fragmentPosition > 0) {
            Fragment fragment = this.fragments.get(0);
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.disney.wdpro.park.fragments.MyFavoriteFragment");
            ((MyFavoriteFragment) fragment).deleteDataById(id, false);
        } else {
            List<FavoriteListTab> list2 = this.entityTypeTabs;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entityTypeTabs");
                list2 = null;
            }
            Iterator<T> it = list2.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                int i2 = i + 1;
                FavoriteListTab favoriteListTab = (FavoriteListTab) it.next();
                if (i != 0 && CollectionsKt.contains(favoriteListTab.getIds(), id)) {
                    break;
                } else {
                    i = i2;
                }
            }
            if (i != -1) {
                Fragment fragment2 = this.fragments.get(i);
                Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.disney.wdpro.park.fragments.MyFavoriteFragment");
                ((MyFavoriteFragment) fragment2).deleteDataById(id, false);
            }
        }
        if (entityType != null && id != null) {
            List<FavoriteListTab> list3 = this.entityTypeTabs;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entityTypeTabs");
                list3 = null;
            }
            int size = list3.size();
            for (int i3 = 0; i3 < size; i3++) {
                List<FavoriteListTab> list4 = this.entityTypeTabs;
                if (list4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("entityTypeTabs");
                    list4 = null;
                }
                Iterator<String> it2 = list4.get(i3).getIds().iterator();
                while (it2.hasNext()) {
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(it2.next(), id)) {
                            it2.remove();
                        }
                    }
                }
            }
            List<FavoriteListTab> list5 = this.entityTypeTabs;
            if (list5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entityTypeTabs");
            } else {
                list = list5;
            }
            Iterator<FavoriteListTab> it3 = list.iterator();
            while (it3.hasNext()) {
                while (it3.hasNext()) {
                    if (it3.next().getIds().size() == 0) {
                        it3.remove();
                        z = true;
                    }
                }
            }
        }
        Iterator<FinderItem> it4 = this.finderItems.iterator();
        while (it4.hasNext()) {
            while (it4.hasNext()) {
                if (Intrinsics.areEqual(it4.next().getId(), id)) {
                    it4.remove();
                }
            }
        }
        if (z) {
            refreshPage();
        }
    }

    public final void dismissDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
            if (mulanLoadingDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                mulanLoadingDialog2 = mulanLoadingDialog3;
            }
            mulanLoadingDialog2.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final FacilityUIManager getFacilityManager() {
        FacilityUIManager facilityUIManager = this.facilityManager;
        if (facilityUIManager != null) {
            return facilityUIManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    public final MyFavoriteManager getMyFavoriteManager() {
        MyFavoriteManager myFavoriteManager = this.myFavoriteManager;
        if (myFavoriteManager != null) {
            return myFavoriteManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myFavoriteManager");
        return null;
    }

    public final int getSelectPosition() {
        return this.selectPosition;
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
        if (resultCode == -1 && requestCode == 100) {
            ActivityMyFavoriteBinding activityMyFavoriteBinding = null;
            String stringExtra = data != null ? data.getStringExtra("facilityId") : null;
            Fragment fragment = this.fragments.get(this.selectPosition);
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.disney.wdpro.park.fragments.MyFavoriteFragment");
            ((MyFavoriteFragment) fragment).deleteDataById(stringExtra, true);
            ActivityMyFavoriteBinding activityMyFavoriteBinding2 = this.viewBinding;
            if (activityMyFavoriteBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                activityMyFavoriteBinding = activityMyFavoriteBinding2;
            }
            activityMyFavoriteBinding.viewPager.setCurrentItem(0, false);
        }
    }

    public void onBackPressed() {
        if (FinderFragment.INSTANCE.isShowFinderEntry()) {
            super.onBackPressed();
        } else {
            ActivityManager.getInstance().finishAtSpecifiedActivity(FinderActivity.class);
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(MyFavoriteActivity.class, this, savedInstanceState, 44);
    }

    @Subscribe
    public final void onFacilityTypeQuery(FacilityUIManager.FacilityTypeQueryEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissDialogAndRefreshComplete();
        this.finderItems.clear();
        int size = this.allFacilityIds.size();
        for (int i = 0; i < size; i++) {
            String str = this.allFacilityIds.get(i);
            List<FinderItem> payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            Iterator it = CollectionsKt.toMutableList((Collection) payload).iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.finderItems.add(i, new FacilityFinderItem(new Facility.Builder().id(str).type(Facility.FacilityDataType.UNKNONW).build(), DLRFacilityType.EXPIRE));
                    break;
                }
                FinderItem finderItem = (FinderItem) it.next();
                if (Intrinsics.areEqual(str, finderItem.getId())) {
                    List<FinderItem> list = this.finderItems;
                    Intrinsics.checkNotNull(finderItem);
                    list.add(finderItem);
                    break;
                }
            }
        }
        initTabLayoutAndFragment();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    @Subscribe
    public final void onMyFavoriteList(MyFavoriteManager.FavoriteListEvent event) {
        FavoriteListData data;
        List<FavoriteListTab> entityTypeTab;
        FavoriteListModel payload;
        FavoriteListData data2;
        List<FavoriteListTab> entityTypeTab2;
        FavoriteListData data3;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = true;
        if (!event.isSuccess()) {
            setEmptyViewStatus(true);
            dismissDialogAndRefreshComplete();
            return;
        }
        FavoriteListModel payload2 = event.getPayload();
        List<FavoriteListTab> list = null;
        if ((payload2 != null ? payload2.getData() : null) != null) {
            FavoriteListModel payload3 = event.getPayload();
            if (((payload3 == null || (data3 = payload3.getData()) == null) ? null : data3.getEntityTypeTab()) != null && ((payload = event.getPayload()) == null || (data2 = payload.getData()) == null || (entityTypeTab2 = data2.getEntityTypeTab()) == null || entityTypeTab2.size() != 0)) {
                z = false;
            }
        }
        if (z) {
            dismissDialogAndRefreshComplete();
        }
        setEmptyViewStatus(z);
        FavoriteListModel payload4 = event.getPayload();
        if (payload4 == null || (data = payload4.getData()) == null || (entityTypeTab = data.getEntityTypeTab()) == null) {
            return;
        }
        this.entityTypeTabs = entityTypeTab;
        Iterator<FavoriteListTab> it = entityTypeTab.iterator();
        while (it.hasNext()) {
            this.titles.add(it.next().getEntityName());
        }
        List<FavoriteListTab> list2 = this.entityTypeTabs;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entityTypeTabs");
        } else {
            list = list2;
        }
        this.allFacilityIds = list.get(0).getIds();
        getFacilityManager().getFinderItemsTypeByFacilityIds(this.allFacilityIds);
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

    public final void setFacilityManager(FacilityUIManager facilityUIManager) {
        Intrinsics.checkNotNullParameter(facilityUIManager, "<set-?>");
        this.facilityManager = facilityUIManager;
    }

    public final void setMyFavoriteManager(MyFavoriteManager myFavoriteManager) {
        Intrinsics.checkNotNullParameter(myFavoriteManager, "<set-?>");
        this.myFavoriteManager = myFavoriteManager;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    public final void showDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            return;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            mulanLoadingDialog2 = mulanLoadingDialog3;
        }
        mulanLoadingDialog2.show();
    }
}
