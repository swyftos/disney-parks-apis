package com.disney.wdpro.facilityui.maps;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.activities.FinderNavigationActivity;
import com.disney.wdpro.facilityui.adapters.FinderMapCardAdapter;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.detail.analytics.FinderDetailAnalyticsHelper;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import com.disney.wdpro.facilityui.manager.AssembleUpsellManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.FavoriteManager;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.facilityui.viewmodels.FinderViewModel;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MyFavourite;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.dialog.MulanBottomDialog;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.views.WrapContentLinearLayoutManager;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class MapBottomDetailDialogFragment extends DialogFragment implements FinderMapCardAdapter.MapCardClickListener {

    @Inject
    ACPUtils acpUtils;

    @Inject
    protected AnalyticsHelper analyticsHelper;
    private ImmutableMap<String, FinderItem> ancestors;

    @Inject
    AssembleUpsellManager assembleUpsellManager;

    @Inject
    AuthenticationManager authenticationManager;

    @Inject
    protected StickyEventBus bus;
    protected Navigator childNavigator;
    private LinearLayout collectLayout;
    private LottieAnimationView collectLottieAnimationView;
    private TextView collectTip;
    private ArrayListMultimap<String, String> coupons;
    private ArrayListMultimap<String, FacilityFacet> detailFacets;
    private String dummyType;
    private ArrayListMultimap<String, FacilityFacet> facets;

    @Inject
    protected FacilityDAO facilityDAO;

    @Inject
    protected FacilityLocationRule facilityLocationRule;

    @Inject
    protected FacilityStatusRule facilityStatusRule;

    @Inject
    protected FacilityUIManager facilityUIManager;

    @Inject
    protected FavoriteManager favoriteManager;
    private FinderDetailAnalyticsHelper finderDetailAnalyticsHelper;
    private FinderItem finderItem;
    private List<FinderItem> finderItems;
    private RecyclerView finderListView;

    @Inject
    protected FinderMapCardAdapter finderMapCardAdapter;

    @Inject
    protected FinderShareViewModel finderShareViewModel;
    private FinderViewModel finderViewModel;
    private boolean isPreViewCollect;
    private boolean isShowCalled;
    private View itemView;
    private LinearLayout layoutRoot;
    private ArrayListMultimap<String, FacilityFacet> listFacets;
    private MapBottomDetailDialogListener listener;
    private MyFavourite myFavourite;
    private NavigationExecutor navigationExecutor;

    @Inject
    protected Navigator.NavigationListener navigationListener;

    @Inject
    FacilityNavigationEntriesProvider navigator;
    private SchedulesEvent schedulesEvent;
    private ArrayListMultimap<String, RelatedTickets> tickets;
    private LinearLayout viewMapButtons;

    @Inject
    protected ViewModelProvider.Factory viewModelFactory;
    private WaitTimesEvent waitTimesEvent;
    private boolean isCollectAction = true;
    private DialogInterface.OnKeyListener keyListener = new DialogInterface.OnKeyListener() { // from class: com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment.2
        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getRepeatCount() != 0) {
                return false;
            }
            MapBottomDetailDialogFragment.this.finderViewModel.mapPhysicalBackClickListener();
            return true;
        }
    };

    public interface MapBottomDetailDialogListener {
        void dismiss();

        boolean isFromDCSMap();

        void onNavigateToDetails(FinderItem finderItem);

        void show(int i);
    }

    /* JADX INFO: renamed from: $r8$lambda$IKqxK-5HEJt-MgqY55FV6AeyEZU, reason: not valid java name */
    public static /* synthetic */ void m2150$r8$lambda$IKqxK5HEJtMgqY55FV6AeyEZU(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, View view) {
        mapBottomDetailDialogFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        mapBottomDetailDialogFragment.finderViewModel.onLocateMeClicked();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private void executeCollectAction() {
        if (this.isCollectAction) {
            this.assembleUpsellManager.callAddCollect(this.authenticationManager.getUserSwid(), getGeneralFacilityId());
            this.finderDetailAnalyticsHelper.analyticsCollectEvent(this.finderItem, true);
        } else {
            this.assembleUpsellManager.callCancelCollect(this.authenticationManager.getUserSwid(), getGeneralFacilityId());
            this.finderDetailAnalyticsHelper.analyticsCollectEvent(this.finderItem, false);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void getCollectStatus() {
        if (FinderUtils.INSTANCE.isNetworkNotConnected(requireActivity())) {
            showNetworkErrorBanner();
        } else if (this.authenticationManager.isUserAuthenticated()) {
            executeCollectAction();
        } else {
            this.isPreViewCollect = true;
            navigateToLoginActivity();
        }
    }

    private String getGeneralFacilityId() {
        return TextUtils.isEmpty(this.finderItem.getAncestorFacilityId()) ? this.finderItem.getId() : this.finderItem.getAncestorFacilityId();
    }

    private void handleCollectError() {
        if (this.isCollectAction) {
            MyFavourite myFavourite = this.myFavourite;
            if (myFavourite == null || myFavourite.getCollectFail() == null) {
                return;
            }
            showCollectStatusToastBanner(this.myFavourite.getCollectFail().getTitle(), null, MulanBanner.BannerType.ERROR);
            this.finderDetailAnalyticsHelper.analyticsCollectAlertViewEvent(this.finderItem, FinderDetailAnalyticsHelper.CollectCallbackCode.ADD_COLLECT_FAILED);
            return;
        }
        MyFavourite myFavourite2 = this.myFavourite;
        if (myFavourite2 == null || myFavourite2.getUnCollectFail() == null) {
            return;
        }
        showCollectStatusToastBanner(this.myFavourite.getUnCollectFail().getTitle(), null, MulanBanner.BannerType.ERROR);
        this.finderDetailAnalyticsHelper.analyticsCollectAlertViewEvent(this.finderItem, FinderDetailAnalyticsHelper.CollectCallbackCode.CANCEL_COLLECT_FAILED);
    }

    private void handleCollectSuccess() {
        if (this.isCollectAction) {
            MyFavourite myFavourite = this.myFavourite;
            if (myFavourite == null || myFavourite.getCollectSuccess() == null) {
                return;
            }
            showCollectStatusToastBanner(this.myFavourite.getCollectSuccess().getTitle(), this.myFavourite.getCollectSuccess().getSubTitle(), MulanBanner.BannerType.SUCCESS);
            setCollectImageStatus(true, true);
            FinderUtils.INSTANCE.addCollectFacilityId(getGeneralFacilityId() + this.authenticationManager.getUserSwid());
            this.finderDetailAnalyticsHelper.analyticsCollectAlertViewEvent(this.finderItem, FinderDetailAnalyticsHelper.CollectCallbackCode.ADD_COLLECT_SUCCESS);
            return;
        }
        MyFavourite myFavourite2 = this.myFavourite;
        if (myFavourite2 == null || myFavourite2.getUnCollectSuccess() == null) {
            return;
        }
        showCollectStatusToastBanner(this.myFavourite.getUnCollectSuccess().getTitle(), null, MulanBanner.BannerType.SUCCESS);
        setCollectImageStatus(false, false);
        FinderUtils.INSTANCE.removeCollectFacilityId(getGeneralFacilityId() + this.authenticationManager.getUserSwid());
        this.finderDetailAnalyticsHelper.analyticsCollectAlertViewEvent(this.finderItem, FinderDetailAnalyticsHelper.CollectCallbackCode.CANCEL_COLLECT_SUCCESS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initCollectViewStatus() {
        if (isShowCollectView(this.finderItem).booleanValue()) {
            this.collectLayout.setVisibility(0);
            this.collectLottieAnimationView.setVisibility(0);
            this.collectTip.setVisibility(0);
        } else {
            this.collectLayout.setVisibility(8);
            this.collectLottieAnimationView.setVisibility(8);
            this.collectTip.setVisibility(8);
        }
    }

    private void initView() {
        this.finderListView = (RecyclerView) this.itemView.findViewById(R.id.finder_list);
        this.layoutRoot = (LinearLayout) this.itemView.findViewById(R.id.find_map_bottom_root);
        this.viewMapButtons = (LinearLayout) this.itemView.findViewById(R.id.viewMapButtons);
        this.finderListView.setLayoutManager(new WrapContentLinearLayoutManager(this.itemView.getContext()));
        this.finderListView.setAdapter(this.finderMapCardAdapter);
        MapBottomDetailDialogListener mapBottomDetailDialogListener = this.listener;
        if (mapBottomDetailDialogListener == null || !mapBottomDetailDialogListener.isFromDCSMap()) {
            this.finderMapCardAdapter.setFacilities(this.finderItems, this.ancestors);
        } else {
            this.finderMapCardAdapter.setFacilities(this.finderItems, this.ancestors);
            this.viewMapButtons.setVisibility(8);
        }
        this.finderMapCardAdapter.setSchedules(this.schedulesEvent);
        this.finderMapCardAdapter.setWaitTimes(this.waitTimesEvent);
        this.finderMapCardAdapter.setFacets(this.facets);
        this.finderMapCardAdapter.setListFacets(this.listFacets);
        this.finderMapCardAdapter.setDetailFacets(this.detailFacets);
        this.finderMapCardAdapter.setTickets(this.tickets);
        this.finderMapCardAdapter.setCoupons(this.coupons);
        this.finderMapCardAdapter.setMapCardClickListener(this);
        this.layoutRoot.post(new Runnable() { // from class: com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                int measuredHeight = MapBottomDetailDialogFragment.this.layoutRoot.getMeasuredHeight();
                if (MapBottomDetailDialogFragment.this.listener != null) {
                    MapBottomDetailDialogFragment.this.listener.show(measuredHeight);
                }
                MapBottomDetailDialogFragment mapBottomDetailDialogFragment = MapBottomDetailDialogFragment.this;
                mapBottomDetailDialogFragment.collectLayout = mapBottomDetailDialogFragment.finderMapCardAdapter.mapViewHolder.collectLayout;
                MapBottomDetailDialogFragment mapBottomDetailDialogFragment2 = MapBottomDetailDialogFragment.this;
                mapBottomDetailDialogFragment2.collectLottieAnimationView = mapBottomDetailDialogFragment2.finderMapCardAdapter.mapViewHolder.collectView;
                MapBottomDetailDialogFragment mapBottomDetailDialogFragment3 = MapBottomDetailDialogFragment.this;
                mapBottomDetailDialogFragment3.collectTip = mapBottomDetailDialogFragment3.finderMapCardAdapter.mapViewHolder.collectTip;
                MapBottomDetailDialogFragment.this.initCollectViewStatus();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        this.viewMapButtons.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapBottomDetailDialogFragment.m2150$r8$lambda$IKqxK5HEJtMgqY55FV6AeyEZU(this.f$0, view);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    private Boolean isShowCollectView(FinderItem finderItem) {
        boolean z;
        if (FinderItemUtils.INSTANCE.isPOIType(finderItem.getType())) {
            z = false;
        } else {
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            if (finderUtils.buildDisplayInType(finderItem) != FacilityDisplayInType.HOT_PAGE && finderUtils.isCollectFacilityType(finderItem.getFacilityType()) && finderUtils.collectToggleOn(this.acpUtils.getCollectAcpConfigure())) {
                z = true;
            } else {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void navigateToDetailsPage() {
        trackNavigateToDetailsPageAction();
        Context context = getContext();
        if (context != null) {
            MapBottomDetailDialogListener mapBottomDetailDialogListener = this.listener;
            if (mapBottomDetailDialogListener != null && mapBottomDetailDialogListener.isFromDCSMap()) {
                this.listener.onNavigateToDetails(this.finderItem);
                return;
            }
            FacilityFinderItem facilityFinderItem = new FacilityFinderItem(this.finderItem.getFacility(), this.finderItem.getFacilityType());
            String ancestorFacilityId = facilityFinderItem.getAncestorFacilityId();
            if (TextUtils.isEmpty(ancestorFacilityId)) {
                ancestorFacilityId = facilityFinderItem.getId();
            }
            this.navigationExecutor.navigate("", ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createPoiFacilityDetailActivityIntent(context, ancestorFacilityId, FinderItemUtils.INSTANCE.isPOIType(facilityFinderItem.getType()) ? facilityFinderItem.getId() : "", this.dummyType, "map", "map")).withAnimations(new SlidingFromRightAnimation())).build());
        }
    }

    private void navigateToLoginActivity() {
        this.childNavigator.navigateTo((NavigationEntry) this.navigator.getHybridLoginNavigationEntry(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void navigateToMyFavouritePage() {
        MyFavourite myFavourite = this.myFavourite;
        if (myFavourite == null || myFavourite.getCollectSuccess() == null || this.myFavourite.getCollectSuccess().getDeeplink() == null || TextUtils.isEmpty(this.myFavourite.getCollectSuccess().getDeeplink())) {
            return;
        }
        this.childNavigator.navigateTo((NavigationEntry) this.navigator.getDeepLinkNavigationEntry(this.myFavourite.getCollectSuccess().getDeeplink()));
        this.finderDetailAnalyticsHelper.analyticsCollectAlertClickEvent(this.finderItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void navigateToNavigationActivity() {
        this.navigationExecutor.navigate("", ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderNavigationActivity.createIntent(requireContext(), new FacilityFinderItem(this.finderItem.getFacility(), this.finderItem.getFacilityType()))).withAnimations(new SlidingFromRightAnimation())).build());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void refreshCollectServiceStatus() {
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        if (!finderUtils.isNetworkNotConnected(requireActivity()) && this.authenticationManager.isUserAuthenticated() && finderUtils.collectToggleOn(this.myFavourite)) {
            this.assembleUpsellManager.callCollectStatus(this.authenticationManager.getUserSwid(), getGeneralFacilityId());
        } else {
            this.layoutRoot.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment.5
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (MapBottomDetailDialogFragment.this.myFavourite != null) {
                        MapBottomDetailDialogFragment.this.collectTip.setText(MapBottomDetailDialogFragment.this.myFavourite.getUnCollectContentonMap());
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 200L);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void refreshCollectStatus() {
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        if (!finderUtils.isNetworkNotConnected(requireActivity()) && this.authenticationManager.isUserAuthenticated() && finderUtils.getCollectFacilityIds() != null && !finderUtils.getCollectFacilityIds().isEmpty()) {
            if (finderUtils.getCollectFacilityIds().contains(getGeneralFacilityId() + this.authenticationManager.getUserSwid())) {
                this.layoutRoot.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment.3
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        MapBottomDetailDialogFragment.this.setCollectImageStatus(true, false);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 200L);
                return;
            }
        }
        refreshCollectServiceStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCollectImageStatus(boolean z, boolean z2) {
        this.isCollectAction = !z;
        LottieAnimationView lottieAnimationView = this.collectLottieAnimationView;
        if (lottieAnimationView == null || this.collectTip == null) {
            return;
        }
        if (!z) {
            lottieAnimationView.cancelAnimation();
            this.collectLottieAnimationView.setProgress(0.0f);
            this.collectTip.setText(this.myFavourite.getUnCollectContentonMap());
        } else {
            if (z2) {
                lottieAnimationView.playAnimation();
            } else {
                lottieAnimationView.cancelAnimation();
                this.collectLottieAnimationView.setProgress(1.0f);
            }
            this.collectTip.setText(this.myFavourite.getCollectContentonMap());
        }
    }

    private void showCollectStatusToastBanner(String str, String str2, MulanBanner.BannerType bannerType) {
        MulanBanner.from(str, getActivity()).setBannerType(bannerType).withSingleLayout().withConfirmContent(str2).setAutoCancelTime(3000).addConfirmListener(new MulanBannerFragment.ConfirmListener() { // from class: com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment$$ExternalSyntheticLambda2
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ConfirmListener
            public final void onConfirm() {
                this.f$0.navigateToMyFavouritePage();
            }
        }).show();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void showGeneralServiceErrorBanner() {
        if (FinderUtils.INSTANCE.isNetworkNotConnected(requireActivity())) {
            showNetworkErrorBanner();
        } else {
            MulanBanner.from(getString(R.string.general_service_error_binner_content), getActivity()).withTitle(getString(R.string.general_service_error_binner_title)).setBannerType(MulanBanner.BannerType.WARNING).addListener(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment.6
                @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
                public void onErrorBannerDismiss(String str) {
                }
            }).cancelable().setHierarchy(MulanBanner.Hierarchy.SERVICE_ERROR).show();
        }
    }

    private void showNetworkErrorBanner() {
        MulanBanner.fromNetworkError(requireActivity()).show();
    }

    private void trackNavigateToDetailsPageAction() {
        this.analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_MAP_CARD_TRACK_ACTION, Maps.immutableEntry("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType(this.dummyType)), Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(this.finderItem.getId())), Maps.immutableEntry("screen_type", "map"), Maps.immutableEntry("page_name", "content/map"));
    }

    @Override // com.disney.wdpro.facilityui.adapters.FinderMapCardAdapter.MapCardClickListener
    public void collectClick() {
        getCollectStatus();
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public FinderItem getFinderItem() {
        return this.finderItem;
    }

    public boolean isShowing() {
        if (this.isShowCalled) {
            return true;
        }
        return (getDialog() == null || !getDialog().isShowing() || isRemoving()) ? false : true;
    }

    @Override // com.disney.wdpro.facilityui.adapters.FinderMapCardAdapter.MapCardClickListener
    public void itemClick() {
        if (AccessibilityUtil.getInstance(requireContext()).isAccessibilityService()) {
            AccessibilityUtil.getInstance(requireContext()).showAccessibilityDialog(requireContext(), new AccessibilityUtil.DialogButtonCallback() { // from class: com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment$$ExternalSyntheticLambda3
                @Override // com.disney.wdpro.support.util.AccessibilityUtil.DialogButtonCallback
                public final void onNegativeButtonClick() {
                    this.f$0.navigateToDetailsPage();
                }
            });
        } else {
            navigateToDetailsPage();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.disney.wdpro.facilityui.adapters.FinderMapCardAdapter.MapCardClickListener
    public void navigateClick() {
        this.analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_NAVI_EVENT_MAP_ROUTE_CLICK, Maps.immutableEntry("page_name", "content/map"), Maps.immutableEntry("screen_type", "map"), Maps.immutableEntry("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType(this.finderItem.getType().getType())), Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(this.finderItem.getId())));
        if (FinderUtils.INSTANCE.hasPermission(requireActivity(), "android.permission.ACCESS_FINE_LOCATION")) {
            navigateToNavigationActivity();
        } else {
            new MulanBottomDialog.Builder(requireActivity()).setMulanTitle(requireContext().getString(R.string.location_permission_title)).setCloseButtonVisibility(0).setMulanSpanMessage(new SpannableString(Html.fromHtml(requireContext().getString(R.string.location_permission_des), 0))).setPositiveButton(requireContext().getString(R.string.location_permission_positive)).setMulanDynamicHeight(true).setMulanDialogDimAmount(0.6f).setMulanButtonClickListener(new MulanBottomDialog.ClickButtonListener() { // from class: com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment.4
                @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
                public void onCancelTextClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
                public void onCloseButtonClick() {
                    MapBottomDetailDialogFragment.this.navigateToNavigationActivity();
                }

                @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                    Utils.goToSettingPage(MapBottomDetailDialogFragment.this.requireActivity());
                }
            }).show();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((FacilityUIComponentProvider) getActivity().getApplication()).getFacilityUiComponent().inject(this);
        this.finderViewModel = (FinderViewModel) ViewModelProviders.of(requireActivity(), this.viewModelFactory).get(FinderViewModel.class);
        this.myFavourite = this.acpUtils.getCollectAcpConfigure();
        this.childNavigator = new Navigator(this, bundle, R.id.find_map_bottom_root, this.navigationListener);
        this.finderDetailAnalyticsHelper = new FinderDetailAnalyticsHelper(this.analyticsHelper, FinderDetailAnalyticsHelper.FinderPageCode.FINDER_MAIN_MAP_PAGE);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialogShow = new AlertDialog.Builder(getActivity(), com.disney.wdpro.support.R.style.DialogActivityTheme).show();
        alertDialogShow.setCanceledOnTouchOutside(false);
        alertDialogShow.setOnKeyListener(this.keyListener);
        alertDialogShow.setCancelable(false);
        Window window = alertDialogShow.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.flags &= -3;
        attributes.width = -1;
        int i = R.style.BottomDialogAnimation;
        attributes.windowAnimations = i;
        window.setWindowAnimations(i);
        window.setFlags(32, 32);
        window.setFlags(262144, 262144);
        window.setAttributes(attributes);
        return alertDialogShow;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        this.itemView = layoutInflater.inflate(R.layout.fragment_map_bottom_ditail_dialog, viewGroup, false);
        initView();
        View view = this.itemView;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.isShowCalled = false;
        MapBottomDetailDialogListener mapBottomDetailDialogListener = this.listener;
        if (mapBottomDetailDialogListener != null) {
            mapBottomDetailDialogListener.dismiss();
        }
    }

    @Subscribe
    public void onFacilityCollectCallResponseEvent(AssembleUpsellManager.FacilityCollectCallResponseEvent facilityCollectCallResponseEvent) {
        if (facilityCollectCallResponseEvent == null || !facilityCollectCallResponseEvent.isSuccess() || facilityCollectCallResponseEvent.getPayload() == null || facilityCollectCallResponseEvent.getPayload().getData() == null) {
            handleCollectError();
        } else {
            this.favoriteManager.sendFinderListFavoriteRefreshEvent(this.isCollectAction);
            handleCollectSuccess();
        }
    }

    @Subscribe
    public void onFacilityCollectStatusCallResponseEvent(AssembleUpsellManager.FacilityCollectStatusEvent facilityCollectStatusEvent) {
        if (facilityCollectStatusEvent == null || !facilityCollectStatusEvent.isSuccess() || facilityCollectStatusEvent.getPayload() == null || facilityCollectStatusEvent.getPayload().getData() == null) {
            showGeneralServiceErrorBanner();
            return;
        }
        setCollectImageStatus(facilityCollectStatusEvent.getPayload().getData().booleanValue(), false);
        if (facilityCollectStatusEvent.getPayload().getData().booleanValue()) {
            FinderUtils.INSTANCE.addCollectFacilityId(getGeneralFacilityId() + this.authenticationManager.getUserSwid());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onPause() {
        super.onPause();
        try {
            this.bus.unregister(this);
        } catch (Exception unused) {
        }
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentPause(this);
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        try {
            this.bus.register(this);
        } catch (Exception unused) {
        }
        if (this.isPreViewCollect && this.authenticationManager.isUserAuthenticated()) {
            this.isPreViewCollect = false;
            this.isCollectAction = true;
            executeCollectAction();
        } else {
            refreshCollectStatus();
        }
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentResume(this);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        if (getDialog() != null) {
            getDialog().getWindow().setWindowAnimations(R.style.bottomFilter_animation);
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -2);
        }
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.finderShareViewModel.getUserLocationRefreshEvent().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.maps.MapBottomDetailDialogFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.finderMapCardAdapter.notifyDataSetChanged();
            }
        });
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    public void refreshWaitTime(WaitTimesEvent waitTimesEvent) {
        FinderMapCardAdapter finderMapCardAdapter = this.finderMapCardAdapter;
        if (finderMapCardAdapter != null) {
            finderMapCardAdapter.setWaitTimes(waitTimesEvent);
        }
    }

    public void setData(FinderItem finderItem, NavigationExecutor navigationExecutor, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, ArrayListMultimap<String, FacilityFacet> arrayListMultimap, ArrayListMultimap<String, FacilityFacet> arrayListMultimap2, ArrayListMultimap<String, FacilityFacet> arrayListMultimap3, ArrayListMultimap<String, RelatedTickets> arrayListMultimap4, ArrayListMultimap<String, String> arrayListMultimap5, ImmutableMap<String, FinderItem> immutableMap, String str) {
        this.finderItem = finderItem;
        this.navigationExecutor = navigationExecutor;
        this.waitTimesEvent = waitTimesEvent;
        this.schedulesEvent = schedulesEvent;
        this.facets = arrayListMultimap;
        this.listFacets = arrayListMultimap2;
        this.detailFacets = arrayListMultimap3;
        this.tickets = arrayListMultimap4;
        this.coupons = arrayListMultimap5;
        ArrayList arrayList = new ArrayList();
        this.finderItems = arrayList;
        arrayList.add(finderItem);
        this.ancestors = immutableMap;
        this.dummyType = str;
    }

    public void setOnMapBottomDetailDialogListener(MapBottomDetailDialogListener mapBottomDetailDialogListener) {
        this.listener = mapBottomDetailDialogListener;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
        this.isShowCalled = true;
    }
}
