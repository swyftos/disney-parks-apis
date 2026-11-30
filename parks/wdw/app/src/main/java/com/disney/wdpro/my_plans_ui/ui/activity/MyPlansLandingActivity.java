package com.disney.wdpro.my_plans_ui.ui.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.commons.deeplink.k0;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.interfaces.MyPlansLandingNavigationListener;
import com.disney.wdpro.my_plans_ui.interfaces.SnowballHeaderProvider;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.presentation.presenter.FilterTogglePresenter;
import com.disney.wdpro.my_plans_ui.presentation.view.FilterToggleView;
import com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansFilterFragment;
import com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansLandingFragment;
import com.disney.wdpro.my_plans_ui.util.MyPlanUtils;
import com.disney.wdpro.my_plans_ui.util.MyPlansBannerConstants;
import com.disney.wdpro.service.model.resort_dlr.DlrAccommodation;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.filter.u;
import com.disney.wdpro.support.filter.v;
import com.disney.wdpro.support.widget.CheckableButton;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.squareup.otto.Subscribe;
import h80.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \u0081\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0002\u0081\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u001b\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\rH\u0014¢\u0006\u0004\b\u001a\u0010\tJ\u000f\u0010\u001b\u001a\u00020\rH\u0014¢\u0006\u0004\b\u001b\u0010\tJ)\u0010!\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0015¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\rH\u0014¢\u0006\u0004\b#\u0010\tJ\u0017\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u001fH\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010\tJ\u0019\u0010*\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b,\u0010+J\u000f\u0010-\u001a\u00020\u001cH\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b0\u0010+J\u001b\u00103\u001a\u00020\r2\n\u00102\u001a\u0006\u0012\u0002\b\u000301H\u0016¢\u0006\u0004\b3\u00104J\u001b\u00105\u001a\u00020\r2\n\u00102\u001a\u0006\u0012\u0002\b\u000301H\u0016¢\u0006\u0004\b5\u00104J%\u00108\u001a\u00020\r2\n\u00102\u001a\u0006\u0012\u0002\b\u0003012\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u00020\r2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u0011H\u0016¢\u0006\u0004\bB\u0010@J\u0017\u0010C\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\bC\u0010@J!\u0010G\u001a\u00020\r2\u0010\u0010F\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010E\u0018\u00010DH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\r2\u0006\u0010I\u001a\u00020\u0011H\u0016¢\u0006\u0004\bJ\u0010@J\u0017\u0010M\u001a\u00020\r2\u0006\u0010L\u001a\u00020KH\u0007¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\r2\u0006\u0010L\u001a\u00020OH\u0007¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\r2\u0006\u0010L\u001a\u00020RH\u0007¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\r2\u0006\u0010L\u001a\u00020UH\u0007¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\r2\u0006\u0010L\u001a\u00020XH\u0007¢\u0006\u0004\bY\u0010ZR\u0018\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010m\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010t\u001a\u00020s8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR#\u0010{\u001a\u00020z8\u0006@\u0006X\u0087.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0082\u0001"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/MyPlansLandingActivity;", "Lcom/disney/wdpro/support/activities/d;", "Lcom/disney/wdpro/my_plans_ui/interfaces/SnowballHeaderProvider;", "Lcom/disney/wdpro/my_plans_ui/interfaces/MyPlansLandingNavigationListener;", "Lcom/disney/wdpro/support/accessibility/a;", "Lcom/disney/wdpro/my_plans_ui/presentation/view/FilterToggleView;", "Lcom/disney/wdpro/support/filter/v;", "Lcom/disney/wdpro/support/recyclerview/e;", "<init>", "()V", "Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansLandingFragment;", "getMyPlansLandingFragment", "()Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansLandingFragment;", "", "setUpNavigation", "updateFilterButtonContentDescription", "initHeader", "", "clickable", "updateHeaderFilterButton", "(Ljava/lang/Boolean;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPostCreate", "onPause", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResumeFragments", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onBackPressed", "", ItineraryHybridActivity.TITlE_PARAM, "setScreenTitleContentDescription", "(Ljava/lang/String;)V", "setScreenTitleContentDescriptionWithoutHeading", "getLayoutResourceId", "()I", "screenName", "announceScreenName", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "navigateToItineraryDetail", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "navigateToLinkToAccount", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "onItemClicked", "(Lcom/disney/wdpro/aligator/NavigationEntry;Lcom/disney/wdpro/commons/adapter/g;)V", "Lcom/disney/wdpro/analytics/m;", "analyticsModel", "onAnalyticsModelFired", "(Lcom/disney/wdpro/analytics/m;)V", "showToggle", "updateFilterView", "(Z)V", "filtersApplied", "updateFilterButtonColor", "onToggleFilterVisibility", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/support/filter/u;", "filterGroups", "setFilterGroups", "(Ljava/util/ArrayList;)V", "hasCapture", "onPointerCaptureChanged", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$OrderFoodCTAEvent;", "event", "onOrderFoodCTAClicked", "(Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$OrderFoodCTAEvent;)V", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$StdRedeemCTAEvent;", "onStdRedeemCTAClicked", "(Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$StdRedeemCTAEvent;)V", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$NonStdRedeemCTAEvent;", "onNonStdRedeemCTAClicked", "(Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$NonStdRedeemCTAEvent;)V", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$OlciCTAEvent;", "unlockDoorCTAEventClicked", "(Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$OlciCTAEvent;)V", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$StartCheckInCTAEvent;", "startCheckInCTAEventClicked", "(Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager$StartCheckInCTAEvent;)V", "Lcom/disney/wdpro/support/widget/CheckableButton;", "filterButton", "Lcom/disney/wdpro/support/widget/CheckableButton;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "myPlansConfiguration", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "getMyPlansConfiguration", "()Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "setMyPlansConfiguration", "(Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;)V", "Lcom/disney/wdpro/my_plans_ui/presentation/presenter/FilterTogglePresenter;", "presenter", "Lcom/disney/wdpro/my_plans_ui/presentation/presenter/FilterTogglePresenter;", "getPresenter", "()Lcom/disney/wdpro/my_plans_ui/presentation/presenter/FilterTogglePresenter;", "setPresenter", "(Lcom/disney/wdpro/my_plans_ui/presentation/presenter/FilterTogglePresenter;)V", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "getMyPlansRepository", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "setMyPlansRepository", "(Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Lcom/disney/wdpro/my_plans_ui/ui/activity/ResortHybridEnvironment;", "resortHybridEnvironment", "Lcom/disney/wdpro/my_plans_ui/ui/activity/ResortHybridEnvironment;", "getResortHybridEnvironment", "()Lcom/disney/wdpro/my_plans_ui/ui/activity/ResortHybridEnvironment;", "setResortHybridEnvironment", "(Lcom/disney/wdpro/my_plans_ui/ui/activity/ResortHybridEnvironment;)V", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MyPlansLandingActivity extends com.disney.wdpro.support.activities.d implements SnowballHeaderProvider, MyPlansLandingNavigationListener, com.disney.wdpro.support.accessibility.a, FilterToggleView, v, com.disney.wdpro.support.recyclerview.e {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String ENABLE_PTR = "ENABLE_PTR";

    @NotNull
    private static final String EXTRA_REFRESH_REQUIRED = "EXTRA_REFRESH_REQUIRED";
    public static final int MY_PLANS_FILTER_CODE = 9999;
    public static final int NON_BOOKABLE_CANCEL_RESULT_CODE = 601;

    @Nullable
    private CheckableButton filterButton;

    @Inject
    public MyPlansConfiguration myPlansConfiguration;

    @Inject
    public MyPlansRepository myPlansRepository;

    @Inject
    public FilterTogglePresenter presenter;

    @Inject
    public ResortHybridEnvironment resortHybridEnvironment;
    public SnowballHeader snowballHeader;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\"\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/MyPlansLandingActivity$Companion;", "", "<init>", "()V", "MY_PLANS_FILTER_CODE", "", "ENABLE_PTR", "", MyPlansLandingActivity.EXTRA_REFRESH_REQUIRED, "NON_BOOKABLE_CANCEL_RESULT_CODE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "enablePTR", "", "refreshRequired", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context) {
            return createIntent(context, true);
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context, boolean enablePTR) {
            Intent intent = new Intent(context, (Class<?>) MyPlansLandingActivity.class);
            intent.putExtra("ENABLE_PTR", enablePTR);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context, boolean enablePTR, boolean refreshRequired) {
            Intent intent = new Intent(context, (Class<?>) MyPlansLandingActivity.class);
            intent.putExtra("ENABLE_PTR", enablePTR);
            intent.putExtra(MyPlansLandingActivity.EXTRA_REFRESH_REQUIRED, refreshRequired);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context) {
        return INSTANCE.createIntent(context);
    }

    private final MyPlansLandingFragment getMyPlansLandingFragment() {
        MyPlansLandingFragment myPlansLandingFragmentP0 = getSupportFragmentManager().p0(MyPlansLandingFragment.class.getSimpleName());
        Intrinsics.checkNotNull(myPlansLandingFragmentP0, "null cannot be cast to non-null type com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansLandingFragment");
        return myPlansLandingFragmentP0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initHeader() {
        if (this.filterButton != null) {
            return;
        }
        SnowballHeader snowballHeaderFindViewById = findViewById(R.id.landing_header_container);
        Intrinsics.checkNotNullExpressionValue(snowballHeaderFindViewById, "findViewById(...)");
        setSnowballHeader(snowballHeaderFindViewById);
        getSnowballHeader().setHeaderTitle(MyPlanUtils.INSTANCE.getLandingScreenName(this, getMyPlansRepository()));
        CheckableButton checkableButtonFindViewById = getLayoutInflater().inflate(R.layout.my_plans_landing_header_filter_view, (ViewGroup) null).findViewById(R.id.landing_filter_button);
        this.filterButton = checkableButtonFindViewById;
        if (checkableButtonFindViewById != null) {
            MAAccessibleViewType.Header header = MAAccessibleViewType.Header.INSTANCE;
            String string = getMyPlansRepository().getString(getResources().getString(R.string.accessibility_my_plans_filter_button_role));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            header.setRoleDescription(checkableButtonFindViewById, string);
        }
        CheckableButton checkableButton = this.filterButton;
        if (checkableButton != null) {
            checkableButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MyPlansLandingActivity.initHeader$lambda$0(this.a, view);
                }
            });
        }
        getSnowballHeader().addRightView(this.filterButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initHeader$lambda$0(MyPlansLandingActivity myPlansLandingActivity, View view) {
        view.setClickable(false);
        ((com.disney.wdpro.commons.d) myPlansLandingActivity).navigator.o(new IntentNavigationEntry.b(MyPlansFilterActivity.INSTANCE.createIntent(myPlansLandingActivity)).v(MY_PLANS_FILTER_CODE).m());
        myPlansLandingActivity.getPresenter().trackFiltersButtonClicked();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setUpNavigation() {
        if (getPresenter().isUserLoggedIn()) {
            ((com.disney.wdpro.commons.d) this).navigator.v(MyPlansLandingFragment.INSTANCE.newInstance(getIntent().getBooleanExtra("ENABLE_PTR", true), getIntent().getBooleanExtra(EXTRA_REFRESH_REQUIRED, true))).withLoginCheck().m().navigate();
        } else {
            finish();
            Toast.makeText((Context) this, (CharSequence) getMyPlansRepository().getString(getString(R.string.must_login)), 1).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateFilterButtonContentDescription() {
        if (getPresenter().getSelectedFilterItems() == null || getPresenter().getSelectedFilterItems().isEmpty()) {
            CheckableButton checkableButton = this.filterButton;
            if (checkableButton != null) {
                checkableButton.setContentDescription(getString(l.accessibility_filter_toggle_view));
                return;
            }
            return;
        }
        int size = getPresenter().getSelectedFilterItems().size();
        String quantityString = getResources().getQuantityString(h80.j.accessibility_plural_filter_toggle_view, size, Integer.valueOf(size));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        CheckableButton checkableButton2 = this.filterButton;
        if (checkableButton2 != null) {
            checkableButton2.setContentDescription(quantityString);
        }
    }

    private final void updateHeaderFilterButton(Boolean clickable) {
        LinkedHashMap<String, List<UIItineraryItem>> allPlansContent = getMyPlansLandingFragment().getAllPlansContent();
        boolean z = false;
        int size = allPlansContent != null ? allPlansContent.size() : 0;
        if (Intrinsics.areEqual(clickable, Boolean.TRUE) && (getPresenter().isFilterApplied() || size > 0)) {
            z = true;
        }
        CheckableButton checkableButton = this.filterButton;
        if (checkableButton != null) {
            checkableButton.setChecked(getPresenter().isFilterApplied());
        }
        CheckableButton checkableButton2 = this.filterButton;
        if (checkableButton2 != null) {
            checkableButton2.setEnabled(z);
        }
        CheckableButton checkableButton3 = this.filterButton;
        if (checkableButton3 != null) {
            checkableButton3.setClickable(z);
        }
    }

    static /* synthetic */ void updateHeaderFilterButton$default(MyPlansLandingActivity myPlansLandingActivity, Boolean bool, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateHeaderFilterButton");
        }
        if ((i & 1) != 0) {
            CheckableButton checkableButton = myPlansLandingActivity.filterButton;
            bool = checkableButton != null ? Boolean.valueOf(checkableButton.isClickable()) : null;
        }
        myPlansLandingActivity.updateHeaderFilterButton(bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void announceScreenName(@Nullable String screenName) {
        com.disney.wdpro.support.util.b.H(this, screenName);
    }

    public int getLayoutResourceId() {
        return R.layout.activity_my_plans_landing;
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
    public final MyPlansRepository getMyPlansRepository() {
        MyPlansRepository myPlansRepository = this.myPlansRepository;
        if (myPlansRepository != null) {
            return myPlansRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlansRepository");
        return null;
    }

    @NotNull
    public final FilterTogglePresenter getPresenter() {
        FilterTogglePresenter filterTogglePresenter = this.presenter;
        if (filterTogglePresenter != null) {
            return filterTogglePresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @NotNull
    public final ResortHybridEnvironment getResortHybridEnvironment() {
        ResortHybridEnvironment resortHybridEnvironment = this.resortHybridEnvironment;
        if (resortHybridEnvironment != null) {
            return resortHybridEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resortHybridEnvironment");
        return null;
    }

    @Override // com.disney.wdpro.my_plans_ui.interfaces.SnowballHeaderProvider
    @NotNull
    public SnowballHeader getSnowballHeader() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        return null;
    }

    @Override // com.disney.wdpro.my_plans_ui.interfaces.MyPlansLandingNavigationListener
    public void navigateToItineraryDetail(@NotNull NavigationEntry<?> navigationEntry) {
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
    }

    @Override // com.disney.wdpro.my_plans_ui.interfaces.MyPlansLandingNavigationListener
    public void navigateToLinkToAccount(@NotNull NavigationEntry<?> navigationEntry) {
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"RestrictedApi"})
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            if (resultCode == 601 && requestCode == 9998) {
                getIntent().putExtra(EXTRA_REFRESH_REQUIRED, true);
                return;
            }
            return;
        }
        if (requestCode == 100) {
            Banner.from(getMyPlansRepository().getString(getString(R.string.reservation_cancelled_successfully)), MyPlansBannerConstants.RESERVATION_CANCELLED_SUCCESSFULLY, this).x(Banner.c.POSITIVE_ALERT).y();
            return;
        }
        if (requestCode != 9999) {
            return;
        }
        Serializable serializableExtra = data != null ? data.getSerializableExtra(MyPlansFilterFragment.KEY_FILTERED_ITEMS) : null;
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.support.filter.BasicFilter");
        com.disney.wdpro.support.filter.a aVar = (com.disney.wdpro.support.filter.a) serializableExtra;
        if (aVar.a().isEmpty()) {
            getPresenter().clearFilters();
        } else {
            getPresenter().applyFilter(aVar);
        }
        updateHeaderFilterButton$default(this, null, 1, null);
        updateFilterButtonContentDescription();
    }

    public void onAnalyticsModelFired(@Nullable m analyticsModel) {
        if (analyticsModel != null) {
            ((com.disney.wdpro.commons.d) this).analyticsHelper.b(analyticsModel.a(), analyticsModel.b());
        }
    }

    public void onBackPressed() {
        getPresenter().landingBackAction();
        super/*androidx.activity.s*/.onBackPressed();
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initHeader();
    }

    public void onItemClicked(@NotNull NavigationEntry<?> navigationEntry, @Nullable com.disney.wdpro.commons.adapter.g recyclerViewType) {
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        navigateToItineraryDetail(navigationEntry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        setIntent(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onNonStdRedeemCTAClicked(@NotNull MyPlansManager.NonStdRedeemCTAEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MyPlanUtils.Companion companion = MyPlanUtils.INSTANCE;
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        DeepLinkNavigationEntry deepLinkNavigationEntryK = companion.createDeeplinkNavigation(baseContext, getMyPlansConfiguration().getNonStdRedeemFlowDeepLink().getLink(), CollectionsKt.listOf(new Pair("id", event.getPayload()))).k();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        if (cVar != null) {
            cVar.o(deepLinkNavigationEntryK);
        }
    }

    @Subscribe
    public final void onOrderFoodCTAClicked(@NotNull MyPlansManager.OrderFoodCTAEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intent orderFoodIntent = getMyPlansConfiguration().getOrderFoodIntent();
        if (orderFoodIntent != null) {
            ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(orderFoodIntent).m());
        }
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        getPresenter().unregister();
        getPresenter().detachView();
    }

    public void onPointerCaptureChanged(boolean hasCapture) {
    }

    protected void onPostCreate(@Nullable Bundle savedInstanceState) {
        if (savedInstanceState == null) {
            setUpNavigation();
        }
        super/*androidx.appcompat.app.d*/.onPostCreate(savedInstanceState);
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        getPresenter().attachView(this);
        getPresenter().register();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResumeFragments() {
        MyPlansLandingFragment myPlansLandingFragment = getMyPlansLandingFragment();
        if (myPlansLandingFragment != null && getIntent().hasExtra(EXTRA_REFRESH_REQUIRED)) {
            myPlansLandingFragment.updateRefreshItems(getIntent().getBooleanExtra(EXTRA_REFRESH_REQUIRED, false));
            getIntent().removeExtra(EXTRA_REFRESH_REQUIRED);
        }
        super/*androidx.fragment.app.r*/.onResumeFragments();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onStdRedeemCTAClicked(@NotNull MyPlansManager.StdRedeemCTAEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MyPlanUtils.Companion companion = MyPlanUtils.INSTANCE;
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        DeepLinkNavigationEntry deepLinkNavigationEntryK = companion.createDeeplinkNavigation(baseContext, getMyPlansConfiguration().getStdRedeemFlowDeepLink().getLink(), CollectionsKt.listOf(new Pair("id", event.getPayload()))).k();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        if (cVar != null) {
            cVar.o(deepLinkNavigationEntryK);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void onToggleFilterVisibility(boolean clickable) {
        updateHeaderFilterButton(Boolean.valueOf(clickable));
    }

    public void setFilterGroups(@Nullable ArrayList<u> filterGroups) {
    }

    public final void setMyPlansConfiguration(@NotNull MyPlansConfiguration myPlansConfiguration) {
        Intrinsics.checkNotNullParameter(myPlansConfiguration, "<set-?>");
        this.myPlansConfiguration = myPlansConfiguration;
    }

    public final void setMyPlansRepository(@NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(myPlansRepository, "<set-?>");
        this.myPlansRepository = myPlansRepository;
    }

    public final void setPresenter(@NotNull FilterTogglePresenter filterTogglePresenter) {
        Intrinsics.checkNotNullParameter(filterTogglePresenter, "<set-?>");
        this.presenter = filterTogglePresenter;
    }

    public final void setResortHybridEnvironment(@NotNull ResortHybridEnvironment resortHybridEnvironment) {
        Intrinsics.checkNotNullParameter(resortHybridEnvironment, "<set-?>");
        this.resortHybridEnvironment = resortHybridEnvironment;
    }

    public void setScreenTitleContentDescription(@Nullable String title) {
        getSnowballHeader().setTitleContentDescription(title);
    }

    public void setScreenTitleContentDescriptionWithoutHeading(@Nullable String title) {
        getSnowballHeader().setScreenTitleContentDescriptionWithoutHeading(title);
    }

    public void setSnowballHeader(@NotNull SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.snowballHeader = snowballHeader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void startCheckInCTAEventClicked(@NotNull MyPlansManager.StartCheckInCTAEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        DlrResortItem dlrResortItem = (DlrResortItem) event.getPayload();
        HashMap<String, String> mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("reservationId", dlrResortItem.getReservationNumber()), TuplesKt.to("hotelCode", ((DlrAccommodation) dlrResortItem.getAccommodations().get(0)).getCode())});
        ItineraryHybridActivity.Companion companion = ItineraryHybridActivity.INSTANCE;
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        Intent intentCreateIntentForUrl = companion.createIntentForUrl(baseContext, getResortHybridEnvironment().getResortCheckInUrl(), mapHashMapOf);
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        if (cVar != null) {
            cVar.o(new IntentNavigationEntry.b(intentCreateIntentForUrl).m());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void unlockDoorCTAEventClicked(@NotNull MyPlansManager.OlciCTAEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MyPlanUtils.Companion companion = MyPlanUtils.INSTANCE;
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        DeepLinkNavigationEntry deepLinkNavigationEntryK = companion.createDeeplinkNavigation(baseContext, k0.DIGITAL_KEY.getLink(), CollectionsKt.listOf(new Pair("TravelPlanSegmentId", event.getPayload()))).withLoginCheck().k();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        if (cVar != null) {
            cVar.o(deepLinkNavigationEntryK);
        }
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.FilterToggleView
    public void updateFilterButtonColor(boolean filtersApplied) {
        updateHeaderFilterButton$default(this, null, 1, null);
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.view.FilterToggleView
    public void updateFilterView(boolean showToggle) {
        onToggleFilterVisibility(showToggle);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context, boolean z) {
        return INSTANCE.createIntent(context, z);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context, boolean z, boolean z2) {
        return INSTANCE.createIntent(context, z, z2);
    }
}
