package com.disney.wdpro.opp.dine.mvvm.home.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.e;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryModel;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.common.MyOrdersActivity;
import com.disney.wdpro.opp.dine.common.OppStackActivity;
import com.disney.wdpro.opp.dine.di.OppDineComponentProvider;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di.MobileOrderArrivalWindowErrorSubComponent;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorFragment;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.di.MobileOrderHomeActivitySubcomponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersFragment;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.di.MobileOrderHomeFiltersFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.di.MobileOrderHomeListFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error.MobileOrderHomeListErrorFragment;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error.di.MobileOrderHomeListErrorFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.MobileOrderHomeMapWidgetFragment;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.di.MobileOrderHomeMapWidgetSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapFragment;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.map.di.MobileOrderHomeMapFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.MobileOrderHomeMediaStoryFragment;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigationKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.di.MobileOrderMediaStoryFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import com.disney.wdpro.opp.dine.util.ActivityExtKt;
import gp.q;
import gp.x;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0001gB\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000fH\u0016¢\u0006\u0004\b'\u0010\fJ\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000fH\u0016¢\u0006\u0004\b.\u0010\fJ\u000f\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\b/\u0010\fJ\u000f\u00100\u001a\u00020\u000fH\u0016¢\u0006\u0004\b0\u0010\fJ\u0011\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b5\u00106J\u0011\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b8\u00109J\u0011\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000fH\u0016¢\u0006\u0004\b=\u0010\fJ\u000f\u0010>\u001a\u00020\u000fH\u0016¢\u0006\u0004\b>\u0010\fJ\u000f\u0010?\u001a\u00020\u000fH\u0016¢\u0006\u0004\b?\u0010\fJ\u000f\u0010@\u001a\u00020\u000fH\u0016¢\u0006\u0004\b@\u0010\fJ\u0011\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u000fH\u0016¢\u0006\u0004\bD\u0010\fJ)\u0010J\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020E2\b\u0010I\u001a\u0004\u0018\u00010HH\u0014¢\u0006\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010XR(\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001b\u0010f\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e¨\u0006h"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeActivity;", "Lcom/disney/wdpro/opp/dine/common/OppStackActivity;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/core/navigation/NavigationProvider;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent;", "event", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleHomeEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel$MobileOrderHomeEvent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/di/MobileOrderHomeListFragmentSubComponent;", "getHomeListFragmentSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/di/MobileOrderHomeListFragmentSubComponent;", "navigateToMap", "navigateToListFilters", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", MobileOrderMediaStoryNavigationKt.MEDIA_STORY_HOME, "navigateToMediaStory", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityId", "navigateToGetDirections", "(Ljava/lang/String;)V", "Lgp/x;", "finderItem", "navigateToFinderDetails", "(Lgp/x;)V", "navigateToMyOrders", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/di/MobileOrderHomeMapFragmentSubComponent;", "getHomeMapFragmentSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/di/MobileOrderHomeMapFragmentSubComponent;", "navigateToList", "navigateToMapFilters", "goToListFromMediaStory", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/di/MobileOrderMediaStoryFragmentSubComponent;", "getMobileOrderMediaGallerySubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/di/MobileOrderMediaStoryFragmentSubComponent;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/di/MobileOrderHomeListErrorFragmentSubComponent;", "getListErrorFragmentSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/di/MobileOrderHomeListErrorFragmentSubComponent;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/di/MobileOrderHomeMapWidgetSubComponent;", "getMobileOrderHomeMapWidgetFragmentSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/di/MobileOrderHomeMapWidgetSubComponent;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/di/MobileOrderHomeFiltersFragmentSubComponent;", "getHomeFiltersFragmentSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/di/MobileOrderHomeFiltersFragmentSubComponent;", "navigateToListFromFilterSheet", "navigateToPreviousScreenFromFilterSheet", "pauseVNManager", "resumeVNManager", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/di/MobileOrderArrivalWindowErrorSubComponent;", "getMobileOrderRecommendArrivalWindowFragmentSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/di/MobileOrderArrivalWindowErrorSubComponent;", "onNavigateToMenuFromRecommendArrivalWindow", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "Lcom/disney/wdpro/facilityui/fragments/y0;", "getFacilityConfig", "()Lcom/disney/wdpro/facilityui/fragments/y0;", "setFacilityConfig", "(Lcom/disney/wdpro/facilityui/fragments/y0;)V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/di/MobileOrderHomeActivitySubcomponent;", "activitySubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/di/MobileOrderHomeActivitySubcomponent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isDeepLink", "Z", "isQrCode", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeViewModel;", "viewModel", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n*L\n1#1,288:1\n65#2,2:289\n50#2:291\n67#2:292\n40#2,3:293\n43#2:297\n40#3:296\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeActivity\n*L\n81#1:289,2\n81#1:291\n81#1:292\n68#1:293,3\n68#1:297\n68#1:296\n*E\n"})
public final class MobileOrderHomeActivity extends OppStackActivity implements MobileOrderHomeListFragment.Listener, MobileOrderHomeMapFragment.Listener, MobileOrderHomeFiltersFragment.Listener, MobileOrderHomeMediaStoryFragment.Listener, MobileOrderHomeListErrorFragment.Listener, MobileOrderBaseFragment.Listener, MobileOrderHomeMapWidgetFragment.Listener, MobileOrderArrivalWindowErrorFragment.Listener, NavigationProvider {

    @NotNull
    private static final String EXTRA_MOBILE_ORDER_MAP_VIEW = "mobileOrderMapView";

    @NotNull
    private static final String EXTRA_RESTAURANT_DEEP_LINK = "restaurantDeepLink";

    @NotNull
    private static final String EXTRA_RESTAURANT_QR_CODE = "restaurantQrCode";

    @Nullable
    private MobileOrderHomeActivitySubcomponent activitySubComponent;

    @Inject
    public y0 facilityConfig;
    private boolean isDeepLink;
    private boolean isQrCode;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.a
        public final Object invoke() {
            return MobileOrderHomeActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderHomeViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeActivity$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "EXTRA_MOBILE_ORDER_MAP_VIEW", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "EXTRA_RESTAURANT_DEEP_LINK", "EXTRA_RESTAURANT_QR_CODE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "isDeeplink", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isQrCode", "createIntentNavigation", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "createMapViewIntent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            return companion.createIntent(context, z, z2);
        }

        public static /* synthetic */ IntentNavigationEntry createIntentNavigation$default(Companion companion, Context context, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            return companion.createIntentNavigation(context, z, z2);
        }

        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, false, false, 6, null);
        }

        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createIntentNavigation(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntentNavigation$default(this, context, false, false, 6, null);
        }

        @NotNull
        public final Intent createMapViewIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentCreateIntent$default = createIntent$default(this, context, true, false, 4, null);
            intentCreateIntent$default.putExtra(MobileOrderHomeActivity.EXTRA_MOBILE_ORDER_MAP_VIEW, true);
            return intentCreateIntent$default;
        }

        private Companion() {
        }

        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntent$default(this, context, z, false, 4, null);
        }

        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createIntentNavigation(@NotNull Context context, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createIntentNavigation$default(this, context, z, false, 4, null);
        }

        @JvmOverloads
        @NotNull
        public final Intent createIntent(@NotNull Context context, boolean isDeeplink, boolean isQrCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) MobileOrderHomeActivity.class);
            intent.setFlags(67108864);
            intent.putExtra(MobileOrderHomeActivity.EXTRA_RESTAURANT_DEEP_LINK, isDeeplink);
            intent.putExtra(MobileOrderHomeActivity.EXTRA_RESTAURANT_QR_CODE, isQrCode);
            return intent;
        }

        @JvmOverloads
        @NotNull
        public final IntentNavigationEntry createIntentNavigation(@NotNull Context context, boolean isDeeplink, boolean isQrCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(createIntent(context, isDeeplink, isQrCode)).withLoginCheck().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }
    }

    private final MobileOrderHomeViewModel getViewModel() {
        return (MobileOrderHomeViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleHomeEvents(MobileOrderHomeViewModel.MobileOrderHomeEvent event) {
        if (event instanceof MobileOrderHomeViewModel.MobileOrderHomeEvent.FinishFlow) {
            finish();
            return;
        }
        if (event instanceof MobileOrderHomeViewModel.MobileOrderHomeEvent.StartList) {
            navigateToList();
        } else if (event instanceof MobileOrderHomeViewModel.MobileOrderHomeEvent.StartMap) {
            navigateToMap();
        } else if (event instanceof MobileOrderHomeViewModel.MobileOrderHomeEvent.PopFragment) {
            getSupportFragmentManager().m1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderHomeViewModel viewModel_delegate$lambda$0(MobileOrderHomeActivity mobileOrderHomeActivity) {
        return (MobileOrderHomeViewModel) v1.f(mobileOrderHomeActivity, mobileOrderHomeActivity.getViewModelFactory()).a(MobileOrderHomeViewModel.class);
    }

    @NotNull
    public final y0 getFacilityConfig() {
        y0 y0Var = this.facilityConfig;
        if (y0Var != null) {
            return y0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityConfig");
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersFragment.Listener
    @Nullable
    public MobileOrderHomeFiltersFragmentSubComponent getHomeFiltersFragmentSubComponent() {
        MobileOrderHomeActivitySubcomponent mobileOrderHomeActivitySubcomponent = this.activitySubComponent;
        if (mobileOrderHomeActivitySubcomponent != null) {
            return mobileOrderHomeActivitySubcomponent.filtersFragmentSubComponent();
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.Listener
    @Nullable
    public MobileOrderHomeListFragmentSubComponent getHomeListFragmentSubComponent() {
        MobileOrderHomeActivitySubcomponent mobileOrderHomeActivitySubcomponent = this.activitySubComponent;
        if (mobileOrderHomeActivitySubcomponent != null) {
            return mobileOrderHomeActivitySubcomponent.listFragmentSubComponent();
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapFragment.Listener
    @Nullable
    public MobileOrderHomeMapFragmentSubComponent getHomeMapFragmentSubComponent() {
        MobileOrderHomeActivitySubcomponent mobileOrderHomeActivitySubcomponent = this.activitySubComponent;
        if (mobileOrderHomeActivitySubcomponent != null) {
            return mobileOrderHomeActivitySubcomponent.mapFragmentSubComponent();
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error.MobileOrderHomeListErrorFragment.Listener
    @Nullable
    public MobileOrderHomeListErrorFragmentSubComponent getListErrorFragmentSubComponent() {
        MobileOrderHomeActivitySubcomponent mobileOrderHomeActivitySubcomponent = this.activitySubComponent;
        if (mobileOrderHomeActivitySubcomponent != null) {
            return mobileOrderHomeActivitySubcomponent.errorFragmentSubComponent();
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.MobileOrderHomeMapWidgetFragment.Listener
    @Nullable
    public MobileOrderHomeMapWidgetSubComponent getMobileOrderHomeMapWidgetFragmentSubComponent() {
        MobileOrderHomeActivitySubcomponent mobileOrderHomeActivitySubcomponent = this.activitySubComponent;
        if (mobileOrderHomeActivitySubcomponent != null) {
            return mobileOrderHomeActivitySubcomponent.mapWidgetSubComponent();
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.MobileOrderHomeMediaStoryFragment.Listener
    @Nullable
    public MobileOrderMediaStoryFragmentSubComponent getMobileOrderMediaGallerySubComponent() {
        MobileOrderHomeActivitySubcomponent mobileOrderHomeActivitySubcomponent = this.activitySubComponent;
        if (mobileOrderHomeActivitySubcomponent != null) {
            return mobileOrderHomeActivitySubcomponent.mediaGallerySubComponent();
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorFragment.Listener
    @Nullable
    public MobileOrderArrivalWindowErrorSubComponent getMobileOrderRecommendArrivalWindowFragmentSubComponent() {
        MobileOrderHomeActivitySubcomponent mobileOrderHomeActivitySubcomponent = this.activitySubComponent;
        if (mobileOrderHomeActivitySubcomponent != null) {
            return mobileOrderHomeActivitySubcomponent.recommendArrivalWindowSubComponent();
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment.Listener, com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider
    @NotNull
    public c getNavigator() {
        c cVar = ((d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
    }

    @NotNull
    public final k<MobileOrderHomeViewModel> getViewModelFactory() {
        k<MobileOrderHomeViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.MobileOrderHomeMediaStoryFragment.Listener
    public void goToListFromMediaStory() {
        ((d) this).navigator.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.Listener
    public void navigateToFinderDetails(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        ((d) this).navigator.w(MobileOrderFinderDetailsActivity.INSTANCE.createIntentForMobileOrderFacility(this, finderItem)).withAnimations(new com.disney.wdpro.support.anim.c()).v(1101).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.Listener
    public void navigateToGetDirections(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        ((d) this).navigator.o(getFacilityConfig().f().a().a(facilityId, this, (q) null, true));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapFragment.Listener
    public void navigateToList() {
        ((d) this).navigator.d();
        ((d) this).navigator.o(MobileOrderHomeListFragment.INSTANCE.createNavigationEntry(this.isDeepLink, this.isQrCode));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.Listener
    public void navigateToListFilters() {
        ((d) this).navigator.o(MobileOrderHomeFiltersFragment.INSTANCE.createNavigationEntry());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersFragment.Listener
    public void navigateToListFromFilterSheet() {
        c cVar = ((d) this).navigator;
        if (cVar != null) {
            cVar.o(MobileOrderHomeListFragment.INSTANCE.createNavigationEntry(this.isDeepLink, this.isQrCode));
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.Listener
    public void navigateToMap() {
        ((d) this).navigator.o(MobileOrderHomeMapFragment.INSTANCE.createNavigationEntry());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapFragment.Listener
    public void navigateToMapFilters() {
        ((d) this).navigator.o(MobileOrderHomeFiltersFragment.INSTANCE.createNavigationEntry());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.Listener
    public void navigateToMediaStory(@NotNull LocationMediaStoryModel mediaStory) {
        Intrinsics.checkNotNullParameter(mediaStory, MobileOrderMediaStoryNavigationKt.MEDIA_STORY_HOME);
        hideHeaderNoAnimation();
        ((d) this).navigator.o(MobileOrderHomeMediaStoryFragment.INSTANCE.createNavigationEntry(mediaStory));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.Listener
    public void navigateToMyOrders() {
        ((d) this).navigator.o(MyOrdersActivity.createIntentNavigationToMyOrders(this));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersFragment.Listener
    public void navigateToPreviousScreenFromFilterSheet() {
        ((d) this).navigator.j();
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        ActivityExtKt.onActivityResultCloseFlow(this, requestCode, data);
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCancelled();
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCommitted(fragment, z);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        OppDineComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.di.OppDineComponentProvider");
        MobileOrderHomeActivitySubcomponent mobileOrderHomeActivitySubcomponentBuild = application.getOppDineComponent().mobileOderHomeActivitySubComponent().navigationProvider(this).build();
        this.activitySubComponent = mobileOrderHomeActivitySubcomponentBuild;
        if (mobileOrderHomeActivitySubcomponentBuild != null) {
            mobileOrderHomeActivitySubcomponentBuild.inject(this);
        }
        super.onCreate(savedInstanceState);
        getLifecycle().a(getViewModel());
        m0<MobileOrderHomeViewModel.MobileOrderHomeEvent> homeEvents = getViewModel().getHomeEvents();
        ViewModelExtKt.a(this, homeEvents);
        homeEvents.observe(this, new MobileOrderHomeActivity$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderHomeViewModel.MobileOrderHomeEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity$onCreate$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m161invoke((MobileOrderHomeViewModel.MobileOrderHomeEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m161invoke(MobileOrderHomeViewModel.MobileOrderHomeEvent mobileOrderHomeEvent) {
                this.$receiver$inlined.handleHomeEvents(mobileOrderHomeEvent);
            }
        }));
        boolean booleanExtra = getIntent().getBooleanExtra(EXTRA_MOBILE_ORDER_MAP_VIEW, false);
        this.isDeepLink = getIntent().getBooleanExtra(EXTRA_RESTAURANT_DEEP_LINK, false);
        this.isQrCode = getIntent().getBooleanExtra(EXTRA_RESTAURANT_QR_CODE, false);
        getViewModel().initIfAuthorized(booleanExtra, this.isDeepLink);
        disableAutoDismissNavigation();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorFragment.Listener
    public void onNavigateToMenuFromRecommendArrivalWindow() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment fragmentP0 = supportFragmentManager.p0(MobileOrderArrivalWindowErrorFragment.TAG);
        if (fragmentP0 != null) {
            supportFragmentManager.r().u(fragmentP0).k();
            getViewModel().needToPopListFragment();
        }
    }

    public void pauseVNManager() {
    }

    public void resumeVNManager() {
    }

    public final void setFacilityConfig(@NotNull y0 y0Var) {
        Intrinsics.checkNotNullParameter(y0Var, "<set-?>");
        this.facilityConfig = y0Var;
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderHomeViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
