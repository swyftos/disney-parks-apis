package com.disney.wdpro.tangram_ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.CommonsMapConfiguration;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.park.activities.NotificationListActivity;
import com.disney.wdpro.shdr.push_lib.TagAliasOperatorHelper;
import com.disney.wdpro.support.util.LocationManager;
import com.disney.wdpro.tangram.TangramBuilder;
import com.disney.wdpro.tangram.TangramEngine;
import com.disney.wdpro.tangram.config.viewModel.TangramViewModel;
import com.disney.wdpro.tangram.core.service.CoroutinesManager;
import com.disney.wdpro.tangram.core.service.imp.CoroutinesManagerImp;
import com.disney.wdpro.tangram.structure.card.CompositeCellCard;
import com.disney.wdpro.tangram.structure.card.LinearCard;
import com.disney.wdpro.tangram.structure.card.grid.GridCard;
import com.disney.wdpro.tangram.structure.card.wrapper.LinearScrollCard;
import com.disney.wdpro.tangram.structure.cell.LinearScrollCell;
import com.disney.wdpro.tangram.structure.view.LinearScrollView;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.util.coroutines.HelperKt;
import com.disney.wdpro.tangram_ui.basicCell.GeneralTextCell;
import com.disney.wdpro.tangram_ui.basicCell.GeneralTextView;
import com.disney.wdpro.tangram_ui.basicCell.LabelImageBgCollectionCell;
import com.disney.wdpro.tangram_ui.basicCell.LabelImageBgCollectionCellView;
import com.disney.wdpro.tangram_ui.basicCell.SingleImageCell;
import com.disney.wdpro.tangram_ui.basicCell.SingleImageCellView;
import com.disney.wdpro.tangram_ui.basicCell.SingleImageLinearCard;
import com.disney.wdpro.tangram_ui.basicCell.UpImageTitleCell;
import com.disney.wdpro.tangram_ui.basicCell.UpImageTitleCellView;
import com.disney.wdpro.tangram_ui.carousel_image.cell.CarouselImageCompositeCell;
import com.disney.wdpro.tangram_ui.carousel_image.view.CarouselImageCellView;
import com.disney.wdpro.tangram_ui.cold_knowledge.cell.ColdKnowledgeCompositeCell;
import com.disney.wdpro.tangram_ui.cold_knowledge.view.ColdKnowledgeCellView;
import com.disney.wdpro.tangram_ui.di.TangramUIComponentProvider;
import com.disney.wdpro.tangram_ui.hotGroup.HotGroupItemCell;
import com.disney.wdpro.tangram_ui.hotGroup.HotGroupItemCellView;
import com.disney.wdpro.tangram_ui.hotGroup.HotGroupListCell;
import com.disney.wdpro.tangram_ui.hotGroup.HotGroupListCellView;
import com.disney.wdpro.tangram_ui.key_entry.KeyEntryGridCard;
import com.disney.wdpro.tangram_ui.key_entry.LinkageCTAItemCell;
import com.disney.wdpro.tangram_ui.key_entry.LinkageCTAItemCellView;
import com.disney.wdpro.tangram_ui.legalCard.ElectronicCompositeCell;
import com.disney.wdpro.tangram_ui.legalCard.ElectronicCompositeCellView;
import com.disney.wdpro.tangram_ui.legalCard.LegalCardCompositeCell;
import com.disney.wdpro.tangram_ui.legalCard.LegalCardCompositeCellView;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterBottomView;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterBottomViewCellWrapper;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterLinearCard;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterLinearScrollCard;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterLinearScrollCell;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterLinearScrollView;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterListHeaderCell;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterListHeaderView;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterMiddleView;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterMiddleViewCellWrapper;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterUpImageTitleCell;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterUpImageTitleCellView;
import com.disney.wdpro.tangram_ui.mycenter.aboutRules.AboutRulesHeaderCell;
import com.disney.wdpro.tangram_ui.mycenter.aboutRules.AboutRulesHeaderView;
import com.disney.wdpro.tangram_ui.mycenter.aboutRules.AboutRulesLinearCard;
import com.disney.wdpro.tangram_ui.mycenter.aboutRules.AboutRulesPhoneCell;
import com.disney.wdpro.tangram_ui.mycenter.aboutRules.AboutRulesPhoneView;
import com.disney.wdpro.tangram_ui.notification.MarqueeCellView;
import com.disney.wdpro.tangram_ui.notification.MarqueeCellWrapper;
import com.disney.wdpro.tangram_ui.notification.NotificationItemView;
import com.disney.wdpro.tangram_ui.notification.NotificationLinearCard;
import com.disney.wdpro.tangram_ui.notification.NotificationListItemCellWrapper;
import com.disney.wdpro.tangram_ui.site_map.cell.SiteMapCellWrapper;
import com.disney.wdpro.tangram_ui.site_map.cell.TabLayoutCellWrapper;
import com.disney.wdpro.tangram_ui.site_map.view.SiteMapCellView;
import com.disney.wdpro.tangram_ui.title.HeaderCell;
import com.disney.wdpro.tangram_ui.title.HeaderCellView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000 i2\u00020\u0001:\u0001iB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J\u001a\u0010Y\u001a\u00020V2\u0006\u0010Z\u001a\u00020[2\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J\u0010\u0010\\\u001a\u00020V2\u0006\u0010]\u001a\u00020,H\u0016J\b\u0010^\u001a\u00020VH\u0016J\b\u0010_\u001a\u00020VH\u0016J\b\u0010`\u001a\u00020VH\u0016J\u000e\u0010a\u001a\u00020VH\u0086@¢\u0006\u0002\u0010bJ\b\u0010c\u001a\u00020VH\u0016J\b\u0010d\u001a\u00020VH\u0016J\b\u0010e\u001a\u00020VH\u0016J\b\u0010f\u001a\u00020VH\u0016J\b\u0010g\u001a\u00020,H\u0016J\b\u0010h\u001a\u00020#H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00107\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010=\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001e\u0010C\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001e\u0010I\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001e\u0010O\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T¨\u0006j"}, d2 = {"Lcom/disney/wdpro/tangram_ui/fragment/BaseDynamicFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "engine", "Lcom/disney/wdpro/tangram/TangramEngine;", "getEngine", "()Lcom/disney/wdpro/tangram/TangramEngine;", "setEngine", "(Lcom/disney/wdpro/tangram/TangramEngine;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "builder", "Lcom/disney/wdpro/tangram/TangramBuilder$InnerBuilder;", "getBuilder", "()Lcom/disney/wdpro/tangram/TangramBuilder$InnerBuilder;", "setBuilder", "(Lcom/disney/wdpro/tangram/TangramBuilder$InnerBuilder;)V", "dynamicErrorLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "getDynamicErrorLayout", "()Landroidx/appcompat/widget/LinearLayoutCompat;", "setDynamicErrorLayout", "(Landroidx/appcompat/widget/LinearLayoutCompat;)V", "tangramViewModel", "Lcom/disney/wdpro/tangram/config/viewModel/TangramViewModel;", "getTangramViewModel", "()Lcom/disney/wdpro/tangram/config/viewModel/TangramViewModel;", "setTangramViewModel", "(Lcom/disney/wdpro/tangram/config/viewModel/TangramViewModel;)V", "authenticationUserSwid", "", "getAuthenticationUserSwid", "()Ljava/lang/String;", "setAuthenticationUserSwid", "(Ljava/lang/String;)V", "pageCategory", "getPageCategory", "setPageCategory", "enableReRefresh", "", "getEnableReRefresh", "()Z", "setEnableReRefresh", "(Z)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "geoLocationUtil", "Lcom/disney/shdr/geo_location/GeoLocationUtil;", "getGeoLocationUtil", "()Lcom/disney/shdr/geo_location/GeoLocationUtil;", "setGeoLocationUtil", "(Lcom/disney/shdr/geo_location/GeoLocationUtil;)V", "mapConfiguration", "Lcom/disney/wdpro/commons/CommonsMapConfiguration;", "getMapConfiguration", "()Lcom/disney/wdpro/commons/CommonsMapConfiguration;", "setMapConfiguration", "(Lcom/disney/wdpro/commons/CommonsMapConfiguration;)V", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/LocationMonitor;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/LocationMonitor;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/LocationMonitor;)V", "clickEventsSupport", "Lcom/disney/wdpro/tangram/support/ClickEventsSupport;", "getClickEventsSupport", "()Lcom/disney/wdpro/tangram/support/ClickEventsSupport;", "setClickEventsSupport", "(Lcom/disney/wdpro/tangram/support/ClickEventsSupport;)V", "trackEventsSupport", "Lcom/disney/wdpro/tangram/support/TrackEventsSupport;", "getTrackEventsSupport", "()Lcom/disney/wdpro/tangram/support/TrackEventsSupport;", "setTrackEventsSupport", "(Lcom/disney/wdpro/tangram/support/TrackEventsSupport;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "onHiddenChanged", "hidden", "onResume", "initComponent", "initEngine", "loadCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllPageData", "trackPageView", "addObserver", "refreshPageAsync", "isInPark", "getAnalyticsPageName", "Companion", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseDynamicFragment extends BaseFragment {
    public static final String PAGE_CATEGORY_KEY = "pageCategory";
    public static final String PAGE_HYBRID_KEY = "url";
    private String authenticationUserSwid;
    protected TangramBuilder.InnerBuilder builder;

    @Inject
    public ClickEventsSupport clickEventsSupport;
    protected LinearLayoutCompat dynamicErrorLayout;
    public TangramEngine engine;

    @Inject
    public GeoLocationUtil geoLocationUtil;

    @Inject
    public LocationMonitor locationMonitor;

    @Inject
    public CommonsMapConfiguration mapConfiguration;
    public RecyclerView recyclerView;
    protected TangramViewModel tangramViewModel;

    @Inject
    public TrackEventsSupport trackEventsSupport;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private String pageCategory = "";
    private boolean enableReRefresh = true;

    /* JADX INFO: renamed from: com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment$loadCache$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment", f = "BaseDynamicFragment.kt", l = {228}, m = "loadCache")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseDynamicFragment.this.loadCache(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment$onViewCreated$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment$onViewCreated$1", f = "BaseDynamicFragment.kt", l = {TagAliasOperatorHelper.ACTION_ON_PROPERTY_CHANGED}, m = "invokeSuspend")
    static final class C04591 extends SuspendLambda implements Function2 {
        int label;

        C04591(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BaseDynamicFragment.this.new C04591(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseDynamicFragment.this.initComponent();
                BaseDynamicFragment.this.initEngine();
                BaseDynamicFragment baseDynamicFragment = BaseDynamicFragment.this;
                this.label = 1;
                if (baseDynamicFragment.loadCache(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseDynamicFragment.this.addObserver();
            BaseDynamicFragment.this.refreshPageAsync();
            return Unit.INSTANCE;
        }
    }

    public void addObserver() {
    }

    public void getAllPageData() {
        TangramViewModel tangramViewModel = getTangramViewModel();
        TangramEngine engine = getEngine();
        Pair pair = TuplesKt.to("isInPark", String.valueOf(LocationManager.INSTANCE.getInstance().getInPark()));
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        tangramViewModel.refreshPageAsync(TangramViewModel.REFRESH_ALL_PAGE_KEY, MapsKt.mutableMapOf(pair, TuplesKt.to("swid", userSwid)), engine);
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected final String getAuthenticationUserSwid() {
        return this.authenticationUserSwid;
    }

    protected final TangramBuilder.InnerBuilder getBuilder() {
        TangramBuilder.InnerBuilder innerBuilder = this.builder;
        if (innerBuilder != null) {
            return innerBuilder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("builder");
        return null;
    }

    public final ClickEventsSupport getClickEventsSupport() {
        ClickEventsSupport clickEventsSupport = this.clickEventsSupport;
        if (clickEventsSupport != null) {
            return clickEventsSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clickEventsSupport");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    protected final LinearLayoutCompat getDynamicErrorLayout() {
        LinearLayoutCompat linearLayoutCompat = this.dynamicErrorLayout;
        if (linearLayoutCompat != null) {
            return linearLayoutCompat;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dynamicErrorLayout");
        return null;
    }

    public final boolean getEnableReRefresh() {
        return this.enableReRefresh;
    }

    public final TangramEngine getEngine() {
        TangramEngine tangramEngine = this.engine;
        if (tangramEngine != null) {
            return tangramEngine;
        }
        Intrinsics.throwUninitializedPropertyAccessException("engine");
        return null;
    }

    public final GeoLocationUtil getGeoLocationUtil() {
        GeoLocationUtil geoLocationUtil = this.geoLocationUtil;
        if (geoLocationUtil != null) {
            return geoLocationUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("geoLocationUtil");
        return null;
    }

    public final LocationMonitor getLocationMonitor() {
        LocationMonitor locationMonitor = this.locationMonitor;
        if (locationMonitor != null) {
            return locationMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    public final CommonsMapConfiguration getMapConfiguration() {
        CommonsMapConfiguration commonsMapConfiguration = this.mapConfiguration;
        if (commonsMapConfiguration != null) {
            return commonsMapConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapConfiguration");
        return null;
    }

    public final String getPageCategory() {
        return this.pageCategory;
    }

    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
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

    public final TrackEventsSupport getTrackEventsSupport() {
        TrackEventsSupport trackEventsSupport = this.trackEventsSupport;
        if (trackEventsSupport != null) {
            return trackEventsSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("trackEventsSupport");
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

    public void initComponent() {
        setBuilder(TangramBuilder.newInnerBuilder(requireContext()));
        getBuilder().registerCell("Simple Header", HeaderCell.class, HeaderCellView.class);
        getBuilder().registerCell(TangramUtils.HEADER_MORE_TYPE, HeaderCell.class, HeaderCellView.class);
        getBuilder().registerCard("Horizontal Scroll", LinearScrollCard.class);
        getBuilder().registerCell("Horizontal Scroll_T_CELL_WRAPPER", LinearScrollCell.class, LinearScrollView.class);
        getBuilder().registerCell("Hot List", HotGroupListCell.class, HotGroupListCellView.class);
        getBuilder().registerCell("Hot Item", HotGroupItemCell.class, HotGroupItemCellView.class);
        getBuilder().registerCell("Disney Characters", UpImageTitleCell.class, UpImageTitleCellView.class);
        getBuilder().registerCard("Collection", GridCard.class);
        getBuilder().registerCell("Labels Collection Item", LabelImageBgCollectionCell.class, LabelImageBgCollectionCellView.class);
        getBuilder().registerCard("Key Entries", KeyEntryGridCard.class);
        getBuilder().registerCell("Linkage CTA Item", LinkageCTAItemCell.class, LinkageCTAItemCellView.class);
        getBuilder().registerCard("Single View", CompositeCellCard.class);
        getBuilder().registerCell("Single View_T_CELL_COMPOSITE", CarouselImageCompositeCell.class, CarouselImageCellView.class);
        getBuilder().registerCard("Question", CompositeCellCard.class);
        getBuilder().registerCell("Question_T_CELL_COMPOSITE", ColdKnowledgeCompositeCell.class, ColdKnowledgeCellView.class);
        getBuilder().registerCard("Notification", CompositeCellCard.class);
        getBuilder().registerCell("Notification_T_CELL_COMPOSITE", MarqueeCellWrapper.class, MarqueeCellView.class);
        getBuilder().registerCard(NotificationListActivity.PAGE_CATEGORY_VALUE, NotificationLinearCard.class);
        getBuilder().registerCell("Notification List Item", NotificationListItemCellWrapper.class, NotificationItemView.class);
        getBuilder().registerCard(TangramUtils.HOME_PAGE_HOOK_LEGAL_TYPE, CompositeCellCard.class);
        getBuilder().registerCell("Customized Legal Card_T_CELL_COMPOSITE", LegalCardCompositeCell.class, LegalCardCompositeCellView.class);
        getBuilder().registerCard("Electronic Business Licenses Card", CompositeCellCard.class);
        getBuilder().registerCell("Electronic Business Licenses Card_T_CELL_COMPOSITE", ElectronicCompositeCell.class, ElectronicCompositeCellView.class);
        getBuilder().registerCard("Full Images List", SingleImageLinearCard.class);
        getBuilder().registerCell("Full Images Item", SingleImageCell.class, SingleImageCellView.class);
        getBuilder().registerCell("Customized Left Image Label Collection Cell", MyCenterMiddleViewCellWrapper.class, MyCenterMiddleView.class);
        getBuilder().registerCell("Customized MyCenter Simple Header", MyCenterListHeaderCell.class, MyCenterListHeaderView.class);
        getBuilder().registerCard("Customized MyCenter Horizontal Scroll", MyCenterLinearScrollCard.class);
        getBuilder().registerCell("Customized MyCenter Horizontal Scroll_T_CELL_WRAPPER", MyCenterLinearScrollCell.class, MyCenterLinearScrollView.class);
        getBuilder().registerCell("Customized MyCenter Up Image", MyCenterUpImageTitleCell.class, MyCenterUpImageTitleCellView.class);
        getBuilder().registerCard("Customized MyCenter List", MyCenterLinearCard.class);
        getBuilder().registerCell("Customized Left Image Label More Cell", MyCenterBottomViewCellWrapper.class, MyCenterBottomView.class);
        getBuilder().registerCard("Customized About Head Card", CompositeCellCard.class);
        getBuilder().registerCell("Customized About Head Card_T_CELL_COMPOSITE", AboutRulesHeaderCell.class, AboutRulesHeaderView.class);
        getBuilder().registerCard("Group List", AboutRulesLinearCard.class);
        getBuilder().registerCell("Group List Telephone Cell", AboutRulesPhoneCell.class, AboutRulesPhoneView.class);
        getBuilder().registerCell("iOS Group List Common Cell", MyCenterBottomViewCellWrapper.class, MyCenterBottomView.class);
        getBuilder().registerCell("Group List Common Cell", MyCenterBottomViewCellWrapper.class, MyCenterBottomView.class);
        getBuilder().registerCard("Text Card", LinearCard.class);
        getBuilder().registerCell("Text Card Item", GeneralTextCell.class, GeneralTextView.class);
        getBuilder().registerCard("Sitemap Tab", CompositeCellCard.class);
        getBuilder().registerCell("Sitemap Tab_T_CELL_COMPOSITE", TabLayoutCellWrapper.class, View.class);
        getBuilder().registerCard("Sitemap Section", CompositeCellCard.class);
        getBuilder().registerCell("Sitemap Section_T_CELL_COMPOSITE", SiteMapCellWrapper.class, SiteMapCellView.class);
    }

    public void initEngine() {
        setEngine(getBuilder().build());
        getEngine().addClickSupport(getClickEventsSupport());
        getEngine().addTrackSupport(getTrackEventsSupport());
        getEngine().register(CoroutinesManager.class, new CoroutinesManagerImp(LifecycleOwnerKt.getLifecycleScope(this)));
        getEngine().bindView(getRecyclerView());
        getEngine().bindLifecycleOwner(this);
        getEngine().bindViewModel(getTangramViewModel());
    }

    public boolean isInPark() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadCache(Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            TangramEngine engine = getEngine();
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            if (engine.loadFromCache(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (BaseDynamicFragment) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.getEngine().refreshCurrentPage(this.pageCategory);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.tangram_ui.di.TangramUIComponentProvider");
        ((TangramUIComponentProvider) application).getTangramUIComponent().inject(this);
        setTangramViewModel((TangramViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(TangramViewModel.class));
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("pageCategory")) == null) {
            string = "";
        }
        this.pageCategory = string;
        this.authenticationUserSwid = this.authenticationManager.getUserSwid();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            return;
        }
        trackPageView();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!Intrinsics.areEqual(this.authenticationUserSwid, this.authenticationManager.getUserSwid())) {
            this.authenticationUserSwid = this.authenticationManager.getUserSwid();
            getAllPageData();
        }
        trackPageView();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), HelperKt.getDefaultExceptionHandler(), null, new C04591(null), 2, null);
    }

    public void refreshPageAsync() {
        TangramViewModel tangramViewModel = getTangramViewModel();
        String str = this.pageCategory;
        TangramEngine engine = getEngine();
        Pair pair = TuplesKt.to("pageCategory", this.pageCategory);
        Pair pair2 = TuplesKt.to("isInPark", String.valueOf(LocationManager.INSTANCE.getInstance().getInPark()));
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        tangramViewModel.refreshPageAsync(str, MapsKt.mutableMapOf(pair, pair2, TuplesKt.to("swid", userSwid)), engine);
    }

    protected final void setAuthenticationUserSwid(String str) {
        this.authenticationUserSwid = str;
    }

    protected final void setBuilder(TangramBuilder.InnerBuilder innerBuilder) {
        Intrinsics.checkNotNullParameter(innerBuilder, "<set-?>");
        this.builder = innerBuilder;
    }

    public final void setClickEventsSupport(ClickEventsSupport clickEventsSupport) {
        Intrinsics.checkNotNullParameter(clickEventsSupport, "<set-?>");
        this.clickEventsSupport = clickEventsSupport;
    }

    protected final void setDynamicErrorLayout(LinearLayoutCompat linearLayoutCompat) {
        Intrinsics.checkNotNullParameter(linearLayoutCompat, "<set-?>");
        this.dynamicErrorLayout = linearLayoutCompat;
    }

    public final void setEnableReRefresh(boolean z) {
        this.enableReRefresh = z;
    }

    public final void setEngine(TangramEngine tangramEngine) {
        Intrinsics.checkNotNullParameter(tangramEngine, "<set-?>");
        this.engine = tangramEngine;
    }

    public final void setGeoLocationUtil(GeoLocationUtil geoLocationUtil) {
        Intrinsics.checkNotNullParameter(geoLocationUtil, "<set-?>");
        this.geoLocationUtil = geoLocationUtil;
    }

    public final void setLocationMonitor(LocationMonitor locationMonitor) {
        Intrinsics.checkNotNullParameter(locationMonitor, "<set-?>");
        this.locationMonitor = locationMonitor;
    }

    public final void setMapConfiguration(CommonsMapConfiguration commonsMapConfiguration) {
        Intrinsics.checkNotNullParameter(commonsMapConfiguration, "<set-?>");
        this.mapConfiguration = commonsMapConfiguration;
    }

    public final void setPageCategory(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageCategory = str;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.recyclerView = recyclerView;
    }

    protected final void setTangramViewModel(TangramViewModel tangramViewModel) {
        Intrinsics.checkNotNullParameter(tangramViewModel, "<set-?>");
        this.tangramViewModel = tangramViewModel;
    }

    public final void setTrackEventsSupport(TrackEventsSupport trackEventsSupport) {
        Intrinsics.checkNotNullParameter(trackEventsSupport, "<set-?>");
        this.trackEventsSupport = trackEventsSupport;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    public void trackPageView() {
        getTrackEventsSupport().onTracking(null, getEngine().getCurrentPageBean(this.pageCategory), TrackEventsSupport.TrackType.STATE);
    }
}
