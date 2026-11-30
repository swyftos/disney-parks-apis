package com.disney.wdpro.my_plans_ui.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.adapter.MyPlansLandingAdapter;
import com.disney.wdpro.my_plans_ui.interfaces.MyPlansLandingNavigationListener;
import com.disney.wdpro.my_plans_ui.interfaces.SnowballHeaderProvider;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansNewRelicManager;
import com.disney.wdpro.my_plans_ui.presentation.presenter.MyPlansFilterPresenter;
import com.disney.wdpro.my_plans_ui.presentation.view.MyPlansFilterableView;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansLandingActivity;
import com.disney.wdpro.my_plans_ui.ui.decorator.EmptyOffsetDecoration;
import com.disney.wdpro.my_plans_ui.ui.decorator.LoaderOffsetDecoration;
import com.disney.wdpro.my_plans_ui.ui.view.LinearLayoutManagerWrapper;
import com.disney.wdpro.my_plans_ui.ui.view.PtrMyPlansHeader;
import com.disney.wdpro.my_plans_ui.util.MyPlanUtils;
import com.disney.wdpro.my_plans_ui.util.MyPlansAccessibilityUtils;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.disney.wdpro.my_plans_ui.util.MyPlansBannerConstants;
import com.disney.wdpro.profile_ui.mvp.BaseErrorModel;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.filter.v;
import com.disney.wdpro.support.sticky_header.m;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.j;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u0098\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0098\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J3\u0010\u0011\u001a\u00020\u00062\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u000f¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005J+\u0010)\u001a\u00020\u00062\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\nH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0005J3\u0010)\u001a\u00020\u00062\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b)\u0010\u0012J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010\u0005J!\u00103\u001a\u00020\u00062\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u000fH\u0016¢\u0006\u0004\b:\u0010&J\u0011\u0010;\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b;\u0010<J\u0011\u0010=\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b=\u0010<J#\u0010>\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\nH\u0016¢\u0006\u0004\b>\u0010?J#\u0010B\u001a\u0004\u0018\u00010\u000b2\b\u0010@\u001a\u0004\u0018\u00010\u000b2\u0006\u0010A\u001a\u00020\u000fH\u0016¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000b0DH\u0016¢\u0006\u0004\bE\u0010FJ\u0011\u0010G\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bG\u0010<R$\u0010I\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010]\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\"\u0010`\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010g\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010n\u001a\u00020m8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR$\u0010|\u001a\u00020{8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R;\u0010\u0082\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u0084\u0001\u0010?\"\u0005\b\u0085\u0001\u0010*R*\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010<\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0092\u0001\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010<R\u0016\u0010\u0094\u0001\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010<R\u0017\u0010\u0097\u0001\u001a\u0002018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u0099\u0001"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansLandingFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/support/views/CTASection$c;", "Lcom/disney/wdpro/my_plans_ui/presentation/view/MyPlansFilterableView;", "<init>", "()V", "", "setScreenName", "startPlansRetrieving", "stopPlansRetrieving", "Ljava/util/LinkedHashMap;", "", "", "Lcom/disney/wdpro/my_plans_ui/model/UIItineraryItem;", "content", "", "filtered", "doInsertItems", "(Ljava/util/LinkedHashMap;Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "refreshItems", "updateRefreshItems", "(Z)V", "renderLoading", "hideLoading", "insertAllItems", "(Ljava/util/LinkedHashMap;)V", "onDocumentUpdated", "errorRetrievingPlans", "showFilterToggle", "hideFilterToggle", "Lcom/disney/wdpro/profile_ui/mvp/BaseErrorModel;", "errorModel", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "listener", "render", "(Lcom/disney/wdpro/profile_ui/mvp/BaseErrorModel;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "Lcom/disney/wdpro/support/views/j;", "callToAction", "onCallToActionClicked", "(Lcom/disney/wdpro/support/views/j;)V", "isPartyOnBoarded", "updateOnBoardingPartyCTA", "getTypeFilterTitle", "()Ljava/lang/String;", "getDateFilterTitle", "getAllItems", "()Ljava/util/LinkedHashMap;", EADetailsManagerImpl.TYPE, "isAnalytics", "getItemName", "(Ljava/lang/String;Z)Ljava/lang/String;", "Ljava/util/LinkedHashSet;", "getTypeFilterExclusions", "()Ljava/util/LinkedHashSet;", "getAnalyticsPageName", "Lcom/disney/wdpro/my_plans_ui/ui/view/PtrMyPlansHeader;", "headerView", "Lcom/disney/wdpro/my_plans_ui/ui/view/PtrMyPlansHeader;", "getHeaderView", "()Lcom/disney/wdpro/my_plans_ui/ui/view/PtrMyPlansHeader;", "setHeaderView", "(Lcom/disney/wdpro/my_plans_ui/ui/view/PtrMyPlansHeader;)V", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrDisneyContainer;", "pullToRefreshContainer", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrDisneyContainer;", "getPullToRefreshContainer", "()Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrDisneyContainer;", "setPullToRefreshContainer", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrDisneyContainer;)V", "Lcom/disney/wdpro/my_plans_ui/interfaces/SnowballHeaderProvider;", "snowballHeaderProvider", "Lcom/disney/wdpro/my_plans_ui/interfaces/SnowballHeaderProvider;", "Lcom/disney/wdpro/my_plans_ui/interfaces/MyPlansLandingNavigationListener;", "myPlansNavListener", "Lcom/disney/wdpro/my_plans_ui/interfaces/MyPlansLandingNavigationListener;", "Lcom/disney/wdpro/support/filter/v;", "filterInteractionListener", "Lcom/disney/wdpro/support/filter/v;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "myPlansConfiguration", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "getMyPlansConfiguration", "()Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "setMyPlansConfiguration", "(Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;)V", "Lcom/disney/wdpro/my_plans_ui/presentation/presenter/MyPlansFilterPresenter;", "presenter", "Lcom/disney/wdpro/my_plans_ui/presentation/presenter/MyPlansFilterPresenter;", "getPresenter", "()Lcom/disney/wdpro/my_plans_ui/presentation/presenter/MyPlansFilterPresenter;", "setPresenter", "(Lcom/disney/wdpro/my_plans_ui/presentation/presenter/MyPlansFilterPresenter;)V", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "getMyPlansRepository", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "setMyPlansRepository", "(Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansNewRelicManager;", "myPlansNewRelicManager", "Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansNewRelicManager;", "getMyPlansNewRelicManager", "()Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansNewRelicManager;", "setMyPlansNewRelicManager", "(Lcom/disney/wdpro/my_plans_ui/presentation/analytics/MyPlansNewRelicManager;)V", "allPlansContent", "Ljava/util/LinkedHashMap;", "getAllPlansContent", "setAllPlansContent", "cancelledItemId", "Ljava/lang/String;", "getCancelledItemId", "setCancelledItemId", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLandingAdapter;", "myPlansAdapter", "Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLandingAdapter;", "Lkotlinx/coroutines/f2;", "getPlansJob", "Lkotlinx/coroutines/f2;", "getErrorTitle", "errorTitle", "getErrorMessage", "errorMessage", "getErrorListener", "()Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorListener", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansLandingFragment extends f implements CTASection.c, MyPlansFilterableView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String ENABLE_PTR = "ENABLE_PTR";
    public static final int PLAN_DETAIL_REQUEST_CODE = 9998;

    @NotNull
    public static final String REFRESH_ITEMS = "REFRESH_ITEMS";
    public static final long REFRESH_TIME_DELAY = 180000;

    @Nullable
    private LinkedHashMap<String, List<UIItineraryItem>> allPlansContent;

    @Nullable
    private String cancelledItemId;

    @Nullable
    private v filterInteractionListener;

    @Nullable
    private f2 getPlansJob;

    @Nullable
    private PtrMyPlansHeader headerView;
    private MyPlansLandingAdapter myPlansAdapter;

    @Inject
    public MyPlansConfiguration myPlansConfiguration;

    @Nullable
    private MyPlansLandingNavigationListener myPlansNavListener;

    @Inject
    public MyPlansNewRelicManager myPlansNewRelicManager;

    @Inject
    public MyPlansRepository myPlansRepository;

    @Inject
    public MyPlansFilterPresenter presenter;
    public PtrDisneyContainer pullToRefreshContainer;

    @Nullable
    private SnowballHeaderProvider snowballHeaderProvider;

    @Inject
    public x time;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansLandingFragment$Companion;", "", "<init>", "()V", MyPlansLandingFragment.ENABLE_PTR, "", MyPlansLandingFragment.REFRESH_ITEMS, "REFRESH_TIME_DELAY", "", "PLAN_DETAIL_REQUEST_CODE", "", "newInstance", "Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansLandingFragment;", "enablePTR", "", "refreshItems", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final MyPlansLandingFragment newInstance() {
            return newInstance(true);
        }

        private Companion() {
        }

        @Nullable
        public final MyPlansLandingFragment newInstance(boolean enablePTR) {
            return newInstance(enablePTR, true);
        }

        @Nullable
        public final MyPlansLandingFragment newInstance(boolean enablePTR, boolean refreshItems) {
            MyPlansLandingFragment myPlansLandingFragment = new MyPlansLandingFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean(MyPlansLandingFragment.ENABLE_PTR, enablePTR);
            bundle.putBoolean(MyPlansLandingFragment.REFRESH_ITEMS, refreshItems);
            myPlansLandingFragment.setArguments(bundle);
            return myPlansLandingFragment;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ItineraryType.values().length];
            try {
                iArr[ItineraryType.RESORT_ITINERARY_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItineraryType.DINING_ITINERARY_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ItineraryType.FASTPASS_ITINERARY_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ItineraryType.PERSONAL_SCHEDULE_ITINERARY_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ItineraryType.NON_BOOKABLE_ITINERARY_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ItineraryType.FDS_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansLandingFragment$startPlansRetrieving$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansLandingFragment$startPlansRetrieving$1", f = "MyPlansLandingFragment.kt", i = {0}, l = {233}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class C01091 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C01091(Continuation<? super C01091> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01091 c01091 = MyPlansLandingFragment.this.new C01091(continuation);
            c01091.L$0 = obj;
            return c01091;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            while (q0.i(p0Var)) {
                MyPlansLandingFragment.this.getMyPlansRepository().getStringFormatted(MyPlansLandingFragment.this.getString(R.string.log_start_retrieving_plans), new Object[]{new Date(System.currentTimeMillis())});
                MyPlansLandingFragment.this.getPresenter().retrieveItemsAndUpdate(MyPlansLandingFragment.this.requireArguments().getBoolean(MyPlansLandingFragment.REFRESH_ITEMS, true), Boxing.boxLong(System.nanoTime()));
                this.L$0 = p0Var;
                this.label = 1;
                if (z0.b(MyPlansLandingFragment.REFRESH_TIME_DELAY, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void doInsertItems(LinkedHashMap<String, List<UIItineraryItem>> content, boolean filtered) {
        if (content != null && content.isEmpty() && !filtered) {
            hideFilterToggle();
        }
        RecyclerView.h hVar = null;
        this.cancelledItemId = null;
        MyPlansLandingAdapter myPlansLandingAdapter = this.myPlansAdapter;
        if (myPlansLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansAdapter");
            myPlansLandingAdapter = null;
        }
        myPlansLandingAdapter.showItineraryItems(content, filtered);
        RecyclerView.h hVar2 = this.myPlansAdapter;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansAdapter");
        } else {
            hVar = hVar2;
        }
        hVar.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDocumentUpdated$lambda$0(MyPlansLandingFragment myPlansLandingFragment) {
        RecyclerView.h hVar = myPlansLandingFragment.myPlansAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansAdapter");
            hVar = null;
        }
        hVar.notifyDataSetChanged();
        myPlansLandingFragment.setScreenName();
    }

    private final void setScreenName() {
        SnowballHeader snowballHeader;
        try {
            String landingScreenName = MyPlanUtils.INSTANCE.getLandingScreenName(getActivity(), getMyPlansRepository());
            String landingScreenAccessibilityName = MyPlansAccessibilityUtils.INSTANCE.getLandingScreenAccessibilityName(getActivity(), getMyPlansRepository());
            MyPlansLandingActivity activity = getActivity();
            if (activity != null && (snowballHeader = activity.getSnowballHeader()) != null) {
                snowballHeader.setHeaderTitle(landingScreenName);
            }
            com.disney.wdpro.support.accessibility.a activity2 = getActivity();
            if (activity2 != null) {
                activity2.setScreenTitleContentDescription(landingScreenName);
            }
            if (activity2 != null) {
                activity2.announceScreenName(landingScreenAccessibilityName);
            }
        } catch (ClassCastException unused) {
            throw new ClassCastException("MyPlansActivity must implement AccessibilityListener interface");
        }
    }

    private final void startPlansRetrieving() {
        if (DestinationCode.DLR == getMyPlansConfiguration().getDestinationCode()) {
            this.getPlansJob = i.d(f0.a(this), (CoroutineContext) null, (r0) null, new C01091(null), 3, (Object) null);
        } else {
            getMyPlansRepository().getStringFormatted(getString(R.string.log_start_retrieving_plans), new Object[]{new Date(System.currentTimeMillis())});
            getPresenter().retrieveItemsAndUpdate(requireArguments().getBoolean(REFRESH_ITEMS, true), Long.valueOf(System.nanoTime()));
        }
    }

    private final void stopPlansRetrieving() {
        f2 f2Var = this.getPlansJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        getMyPlansRepository().getString(getString(R.string.log_stop_retrieving_plans));
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansView
    public void errorRetrievingPlans() {
        LinkedHashMap<String, List<UIItineraryItem>> linkedHashMap = this.allPlansContent;
        MyPlansLandingAdapter myPlansLandingAdapter = null;
        if (linkedHashMap != null) {
            Intrinsics.checkNotNull(linkedHashMap);
            if (!linkedHashMap.isEmpty()) {
                MyPlansLandingAdapter myPlansLandingAdapter2 = this.myPlansAdapter;
                if (myPlansLandingAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("myPlansAdapter");
                } else {
                    myPlansLandingAdapter = myPlansLandingAdapter2;
                }
                myPlansLandingAdapter.showItineraryItems(this.allPlansContent, false);
                return;
            }
        }
        MyPlansLandingAdapter myPlansLandingAdapter3 = this.myPlansAdapter;
        if (myPlansLandingAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansAdapter");
        } else {
            myPlansLandingAdapter = myPlansLandingAdapter3;
        }
        myPlansLandingAdapter.showEmptyScreen();
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansFilterableView
    @Nullable
    public LinkedHashMap<String, List<UIItineraryItem>> getAllItems() {
        return this.allPlansContent;
    }

    @Nullable
    public final LinkedHashMap<String, List<UIItineraryItem>> getAllPlansContent() {
        return this.allPlansContent;
    }

    @Nullable
    public String getAnalyticsPageName() {
        return MyPlansAnalytics.PAGE_NAME;
    }

    @Nullable
    public final String getCancelledItemId() {
        return this.cancelledItemId;
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansFilterableView
    @Nullable
    public String getDateFilterTitle() {
        return getMyPlansRepository().getString(getString(R.string.date_filter_group_title));
    }

    @NotNull
    public ErrorBannerFragment.d getErrorListener() {
        return new ErrorBannerFragment.d() { // from class: com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansLandingFragment$errorListener$1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                PtrMyPlansHeader headerView = this.this$0.getHeaderView();
                if (headerView != null) {
                    headerView.clearLastUpdate();
                }
                this.this$0.getPresenter().refreshItems(this.this$0.getCancelledItemId(), Long.valueOf(System.nanoTime()));
            }
        };
    }

    @NotNull
    public String getErrorMessage() {
        String string = getMyPlansRepository().getString(getString(R.string.banner_error_message_my_plans_landing));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public String getErrorTitle() {
        String string = getMyPlansRepository().getString(getString(R.string.banner_error_title_my_plans_landing));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Nullable
    public final PtrMyPlansHeader getHeaderView() {
        return this.headerView;
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansFilterableView
    @Nullable
    public String getItemName(@Nullable String type, boolean isAnalytics) {
        ItineraryType itineraryTypeFindType = ItineraryType.findType(type);
        switch (itineraryTypeFindType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itineraryTypeFindType.ordinal()]) {
            case 1:
                MyPlansRepository myPlansRepository = getMyPlansRepository();
                return isAnalytics ? myPlansRepository.getString(getString(R.string.resort_reservation_analytics_name)) : myPlansRepository.getString(getString(R.string.resort_reservation_filter_item_name));
            case 2:
                MyPlansRepository myPlansRepository2 = getMyPlansRepository();
                return isAnalytics ? myPlansRepository2.getString(getString(R.string.dining_reservation_analytics_name)) : myPlansRepository2.getString(getString(R.string.dining_reservation_filter_item_name));
            case 3:
                MyPlansRepository myPlansRepository3 = getMyPlansRepository();
                return isAnalytics ? myPlansRepository3.getString(getString(R.string.fastpass_analytics_name)) : myPlansRepository3.getString(getString(R.string.fastpass_filter_item_name));
            case 4:
                MyPlansRepository myPlansRepository4 = getMyPlansRepository();
                return isAnalytics ? myPlansRepository4.getString(getString(R.string.note_analytics_name)) : myPlansRepository4.getString(getString(R.string.note_filter_item_name));
            case 5:
                MyPlansRepository myPlansRepository5 = getMyPlansRepository();
                return isAnalytics ? myPlansRepository5.getString(getString(R.string.reminder_analytics_name)) : myPlansRepository5.getString(getString(R.string.reminder_filter_item_name));
            case 6:
                MyPlansRepository myPlansRepository6 = getMyPlansRepository();
                return isAnalytics ? myPlansRepository6.getString(getString(R.string.eec_analytics_name)) : myPlansRepository6.getString(getString(R.string.eec_filter_item_name));
            case 7:
                return isAnalytics ? getString(R.string.fds_analytics_name) : getMyPlansRepository().getString(getString(R.string.fds_filter_name));
            default:
                return getString(R.string.word_plus_white_space);
        }
    }

    @NotNull
    public final MyPlansConfiguration getMyPlansConfiguration() {
        MyPlansConfiguration myPlansConfiguration = this.myPlansConfiguration;
        if (myPlansConfiguration != null) {
            return myPlansConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlansConfiguration");
        return null;
    }

    @NotNull
    public final MyPlansNewRelicManager getMyPlansNewRelicManager() {
        MyPlansNewRelicManager myPlansNewRelicManager = this.myPlansNewRelicManager;
        if (myPlansNewRelicManager != null) {
            return myPlansNewRelicManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlansNewRelicManager");
        return null;
    }

    @NotNull
    public final MyPlansRepository getMyPlansRepository() {
        MyPlansRepository myPlansRepository = this.myPlansRepository;
        if (myPlansRepository != null) {
            return myPlansRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlansRepository");
        return null;
    }

    @NotNull
    public final MyPlansFilterPresenter getPresenter() {
        MyPlansFilterPresenter myPlansFilterPresenter = this.presenter;
        if (myPlansFilterPresenter != null) {
            return myPlansFilterPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @NotNull
    public final PtrDisneyContainer getPullToRefreshContainer() {
        PtrDisneyContainer ptrDisneyContainer = this.pullToRefreshContainer;
        if (ptrDisneyContainer != null) {
            return ptrDisneyContainer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pullToRefreshContainer");
        return null;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansFilterableView
    @NotNull
    public LinkedHashSet<String> getTypeFilterExclusions() {
        return new LinkedHashSet<>(CollectionsKt.listOf(new String[]{ItineraryType.FASTPASS_ITINERARY_TYPE.getItemType(), ItineraryType.FDS_TYPE.getItemType()}));
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansFilterableView
    @Nullable
    public String getTypeFilterTitle() {
        return getMyPlansRepository().getString(getString(R.string.type_filter_group_title));
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansFilterableView
    public void hideFilterToggle() {
        v vVar = this.filterInteractionListener;
        Intrinsics.checkNotNull(vVar);
        vVar.onToggleFilterVisibility(false);
    }

    public void hideLoading() {
        getPullToRefreshContainer().refreshComplete();
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansView
    public void insertAllItems(@Nullable LinkedHashMap<String, List<UIItineraryItem>> content) {
        this.allPlansContent = content;
        doInsertItems(content, false);
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        setScreenName();
        this.myPlansAdapter = new MyPlansLandingAdapter(getContext(), getTime(), getMyPlansConfiguration(), ((f) this).childNavigator, ((f) this).analyticsHelper, getMyPlansRepository());
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), 1, false, getMyPlansNewRelicManager());
        RecyclerView recyclerViewFindViewById = requireView().findViewById(R.id.recycler_view_my_plans_landing);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        recyclerView.setLayoutManager(linearLayoutManagerWrapper);
        RecyclerView.h hVar = this.myPlansAdapter;
        MyPlansLandingAdapter myPlansLandingAdapter = null;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        Context context = getContext();
        int i = R.dimen.my_plans_empty_top_offset;
        int i2 = R.dimen.zero_dimen;
        recyclerView.addItemDecoration(new EmptyOffsetDecoration(context, i, i2, i2, i2));
        Context context2 = getContext();
        int i3 = R.dimen.my_plans_loader_top_offset;
        int i4 = R.dimen.zero_dimen;
        recyclerView.addItemDecoration(new LoaderOffsetDecoration(context2, i3, i4, i4, i4));
        MyPlansLandingAdapter myPlansLandingAdapter2 = this.myPlansAdapter;
        if (myPlansLandingAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansAdapter");
        } else {
            myPlansLandingAdapter = myPlansLandingAdapter2;
        }
        recyclerView.addItemDecoration(new m(myPlansLandingAdapter));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!(context instanceof SnowballHeaderProvider)) {
            throw new ClassCastException("Activity must implement SnowballHeaderProvider interface");
        }
        this.snowballHeaderProvider = (SnowballHeaderProvider) context;
        if (!(context instanceof MyPlansLandingNavigationListener)) {
            throw new ClassCastException("Activity must implement MyPlansLandingNavigationListener interface.");
        }
        this.myPlansNavListener = (MyPlansLandingNavigationListener) context;
        if (!(context instanceof v)) {
            throw new ClassCastException("Activity must implement FilterInteractionListener interface");
        }
        this.filterInteractionListener = (v) context;
    }

    public void onCallToActionClicked(@NotNull j callToAction) {
        Intrinsics.checkNotNullParameter(callToAction, "callToAction");
        NavigationEntry<?> navigationEntry = callToAction.getNavigationEntry();
        if (navigationEntry != null) {
            MyPlansLandingNavigationListener myPlansLandingNavigationListener = this.myPlansNavListener;
            Intrinsics.checkNotNull(myPlansLandingNavigationListener);
            myPlansLandingNavigationListener.navigateToItineraryDetail(navigationEntry);
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_my_plans_landing, container, false);
        this.headerView = new PtrMyPlansHeader(viewInflate.getContext(), getMyPlansRepository());
        View viewFindViewById = viewInflate.findViewById(R.id.ptr_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setPullToRefreshContainer((PtrDisneyContainer) viewFindViewById);
        getPullToRefreshContainer().addPtrUIHandler(this.headerView);
        getPullToRefreshContainer().setHeaderView(this.headerView);
        getPullToRefreshContainer().setPtrHandler(new e80.b() { // from class: com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansLandingFragment.onCreateView.1
            public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(header, "header");
                return e80.a.b(frame, content, header);
            }

            public void onRefreshBegin(PtrBaseContainer frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                MyPlansLandingFragment.this.getPullToRefreshContainer().setEnabled(false);
                MyPlansLandingFragment.this.getPresenter().refreshItems(MyPlansLandingFragment.this.getCancelledItemId(), Long.valueOf(System.nanoTime()));
            }

            public void onRefreshFinish() {
                MyPlansLandingFragment.this.getPullToRefreshContainer().setEnabled(MyPlansLandingFragment.this.requireArguments().getBoolean(MyPlansLandingFragment.ENABLE_PTR, true));
            }
        });
        getPullToRefreshContainer().setEnabled(requireArguments().getBoolean(ENABLE_PTR, true));
        return viewInflate;
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansView
    public void onDocumentUpdated() {
        r activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.fragment.d
                @Override // java.lang.Runnable
                public final void run() {
                    MyPlansLandingFragment.onDocumentUpdated$lambda$0(this.a);
                }
            });
        }
    }

    public void onPause() {
        super.onPause();
        getPresenter().unregister();
        getPresenter().detachView();
        stopPlansRetrieving();
    }

    public void onResume() {
        super.onResume();
        getPresenter().attachView(this);
        getPresenter().register();
        startPlansRetrieving();
        requireArguments().putBoolean(REFRESH_ITEMS, false);
    }

    public void render(@NotNull BaseErrorModel errorModel, @Nullable ErrorBannerFragment.d listener) {
        Intrinsics.checkNotNullParameter(errorModel, "errorModel");
        com.disney.wdpro.support.dialog.c.b bVarC = com.disney.wdpro.support.dialog.c.i(errorModel.getMessage(), MyPlansBannerConstants.LOADING_MY_PLANS_LANDING, getActivity()).g().c(listener);
        if (errorModel.enableRetry()) {
            bVarC.B();
        }
        if (errorModel.isCancelable()) {
            bVarC.g();
        }
        bVarC.y();
    }

    public void renderLoading() {
        getPullToRefreshContainer().setEnabled(false);
        v vVar = this.filterInteractionListener;
        Intrinsics.checkNotNull(vVar);
        vVar.onToggleFilterVisibility(false);
        PtrMyPlansHeader ptrMyPlansHeader = this.headerView;
        Intrinsics.checkNotNull(ptrMyPlansHeader);
        ptrMyPlansHeader.clearLastUpdate();
        getPullToRefreshContainer().showLoadingHeader();
    }

    public final void setAllPlansContent(@Nullable LinkedHashMap<String, List<UIItineraryItem>> linkedHashMap) {
        this.allPlansContent = linkedHashMap;
    }

    public final void setCancelledItemId(@Nullable String str) {
        this.cancelledItemId = str;
    }

    public final void setHeaderView(@Nullable PtrMyPlansHeader ptrMyPlansHeader) {
        this.headerView = ptrMyPlansHeader;
    }

    public final void setMyPlansConfiguration(@NotNull MyPlansConfiguration myPlansConfiguration) {
        Intrinsics.checkNotNullParameter(myPlansConfiguration, "<set-?>");
        this.myPlansConfiguration = myPlansConfiguration;
    }

    public final void setMyPlansNewRelicManager(@NotNull MyPlansNewRelicManager myPlansNewRelicManager) {
        Intrinsics.checkNotNullParameter(myPlansNewRelicManager, "<set-?>");
        this.myPlansNewRelicManager = myPlansNewRelicManager;
    }

    public final void setMyPlansRepository(@NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(myPlansRepository, "<set-?>");
        this.myPlansRepository = myPlansRepository;
    }

    public final void setPresenter(@NotNull MyPlansFilterPresenter myPlansFilterPresenter) {
        Intrinsics.checkNotNullParameter(myPlansFilterPresenter, "<set-?>");
        this.presenter = myPlansFilterPresenter;
    }

    public final void setPullToRefreshContainer(@NotNull PtrDisneyContainer ptrDisneyContainer) {
        Intrinsics.checkNotNullParameter(ptrDisneyContainer, "<set-?>");
        this.pullToRefreshContainer = ptrDisneyContainer;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansFilterableView
    public void showFilterToggle() {
        v vVar = this.filterInteractionListener;
        Intrinsics.checkNotNull(vVar);
        vVar.onToggleFilterVisibility(true);
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansView
    public void updateOnBoardingPartyCTA(boolean isPartyOnBoarded) {
        MyPlansLandingAdapter myPlansLandingAdapter = this.myPlansAdapter;
        if (myPlansLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlansAdapter");
            myPlansLandingAdapter = null;
        }
        myPlansLandingAdapter.updateTodayPlansCTA(isPartyOnBoarded);
    }

    public final void updateRefreshItems(boolean refreshItems) {
        requireArguments().putBoolean(REFRESH_ITEMS, refreshItems);
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.MyPlansFilterableView
    public void insertAllItems(@Nullable LinkedHashMap<String, List<UIItineraryItem>> content, boolean filtered) {
        doInsertItems(content, filtered);
    }
}
