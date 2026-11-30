package com.disney.wdpro.ma.das.ui.booking;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.FrameLayout;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.k;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.party_selection.navigation.DasBookingPartyNavData;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.navigation.DasPrimarySelectionNavData;
import com.disney.wdpro.ma.das.ui.common.navigation.DasGraphActionControllerWithBackNavigation;
import com.disney.wdpro.ma.das.ui.common.navigation.DasScreenNavigationHelper;
import com.disney.wdpro.ma.das.ui.common.ui.DasHeaderIconDisplayHandler;
import com.disney.wdpro.ma.das.ui.databinding.ActivityBookingBinding;
import com.disney.wdpro.ma.das.ui.errors.BannerActionAdapterKt;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier;
import com.disney.wdpro.ma.das.ui.navigation.di.DasNavigationMachineProvider;
import com.disney.wdpro.ma.das.ui.navigation.paths.DasNavigationFlows;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIcon;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.support.navigation.BackAction;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MANavigationActivityDelegate;
import com.disney.wdpro.ma.support.navigation.MANavigationDirectionType;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.support.navigation.MANavigationStateMachine;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 r2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u00052\u00020\u0006:\u0002srB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\rH\u0002¢\u0006\u0004\b\u000b\u0010\u000eJ1\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\bJ\u000f\u0010\"\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\"\u0010\bJ\u000f\u0010#\u001a\u00020\u0014H\u0016¢\u0006\u0004\b#\u0010\bJ1\u0010+\u001a\u00020\u00142\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010'\u001a\u00020&2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b+\u0010,J)\u00101\u001a\u00020\u00142\b\u0010-\u001a\u0004\u0018\u00010\u00042\u0006\u0010.\u001a\u00020\u00042\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0014H\u0016¢\u0006\u0004\b6\u0010\bR(\u00108\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020)078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R,\u0010<\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020)0:j\u0002`;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR2\u0010W\u001a\u0012\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020U0Sj\u0002`V8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R(\u0010_\u001a\b\u0012\u0004\u0012\u00020^0]8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u001b\u0010l\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR2\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010q¨\u0006t"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/ma/das/ui/common/navigation/DasGraphActionControllerWithBackNavigation;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/ma/das/ui/common/navigation/DasScreenNavigationHelper;", "Lcom/disney/wdpro/ma/das/ui/common/ui/DasHeaderIconDisplayHandler;", "<init>", "()V", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "createStartingAction", "(Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;)Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;)Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Landroid/os/Bundle;", "savedInstanceState", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationFlow;", "flow", _UrlKt.FRAGMENT_ENCODE_SET, "startNav", "(Landroid/os/Bundle;Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;)V", "addCloseXNavigationIcon", _UrlKt.FRAGMENT_ENCODE_SET, "add", "addOrRemoveNavigationIcon", "(Z)V", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/aligator/d;", "getType", "()Lcom/disney/wdpro/aligator/d;", "finish", "onBackPressed", "navigateOneStepBack", "Ljava/lang/Class;", "currentClass", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "graphAction", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/navigation/DasScreenActionModifier;", "actionModifiers", "handleAction", "(Ljava/lang/Class;Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;Ljava/util/List;)V", "beforeScreenType", "afterScreenType", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;", "directionType", "onNavigation", "(Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "displayCloseIcon", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "navStateMachine", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationActivityDelegate;", "navigationDelegate", "Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "Lcom/disney/wdpro/ma/das/ui/navigation/di/DasNavigationMachineProvider;", "navigationMachineProvider", "Lcom/disney/wdpro/ma/das/ui/navigation/di/DasNavigationMachineProvider;", "getNavigationMachineProvider$ma_das_ui_release", "()Lcom/disney/wdpro/ma/das/ui/navigation/di/DasNavigationMachineProvider;", "setNavigationMachineProvider$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/navigation/di/DasNavigationMachineProvider;)V", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "navigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "getNavigationIconFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "setNavigationIconFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;)V", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "getImageLoader$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "setImageLoader$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/das/ui/databinding/ActivityBookingBinding;", "binding", "Lcom/disney/wdpro/ma/das/ui/databinding/ActivityBookingBinding;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowViewModel;", "viewModel", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "getFlow", "()Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "setFlow", "(Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;)V", "Companion", "DasBookingConfigData", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasBookingFlowActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingFlowActivity.kt\ncom/disney/wdpro/ma/das/ui/booking/DasBookingFlowActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 MANavigationActivityDelegate.kt\ncom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n*L\n1#1,290:1\n9#2,4:291\n34#3,14:295\n16#4,3:309\n19#4:313\n16#5:312\n*S KotlinDebug\n*F\n+ 1 DasBookingFlowActivity.kt\ncom/disney/wdpro/ma/das/ui/booking/DasBookingFlowActivity\n*L\n115#1:291,4\n265#1:295,14\n100#1:309,3\n100#1:313\n100#1:312\n*E\n"})
public final class DasBookingFlowActivity extends f implements DasGraphActionControllerWithBackNavigation, MANavigationStateMachine.MANavigationListener<DasNavigationScreenType>, DasScreenNavigationHelper, DasHeaderIconDisplayHandler {

    @NotNull
    private static final String ARG_BOOKING_SELECTION = "ARG_BOOKING_SELECTION";

    @Inject
    public BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory;
    private ActivityBookingBinding binding;
    public MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction> flow;

    @Inject
    public MADefaultImageLoader imageLoader;
    private MANavigationStateMachine<DasNavigationScreenType, DasNavigationScreenAction, DasScreenActionModifier> navStateMachine;
    private MANavigationActivityDelegate<DasNavigationScreenType, DasNavigationScreenAction, DasScreenActionModifier> navigationDelegate;

    @Inject
    public MANavigationIconFactory navigationIconFactory;

    @Inject
    public DasNavigationMachineProvider navigationMachineProvider;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.c
        public final Object invoke() {
            return DasBookingFlowActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<DasBookingFlowViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowActivity$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", DasBookingFlowActivity.ARG_BOOKING_SELECTION, _UrlKt.FRAGMENT_ENCODE_SET, "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "bookingConfig", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowActivity$DasBookingConfigData;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull DasBookingConfigData bookingConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bookingConfig, "bookingConfig");
            Intent intent = new Intent(context, (Class<?>) DasBookingFlowActivity.class);
            intent.putExtra(DasBookingFlowActivity.ARG_BOOKING_SELECTION, bookingConfig);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001aHÖ\u0001J\t\u0010 \u001a\u00020\tHÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowActivity$DasBookingConfigData;", "Landroid/os/Parcelable;", "facilityInfo", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "validOnDate", "Ljava/time/LocalDate;", "returnTime", "Ljava/time/LocalTime;", "completionDeeplink", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/support/facility/model/MAFacility;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "getValidOnDate", "()Ljava/time/LocalDate;", "getReturnTime", "()Ljava/time/LocalTime;", "getCompletionDeeplink", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DasBookingConfigData implements Parcelable {

        @Nullable
        private final String completionDeeplink;

        @NotNull
        private final MAFacility facilityInfo;

        @NotNull
        private final LocalTime returnTime;

        @NotNull
        private final LocalDate validOnDate;

        @NotNull
        public static final Parcelable.Creator<DasBookingConfigData> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DasBookingConfigData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DasBookingConfigData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new DasBookingConfigData(parcel.readParcelable(DasBookingConfigData.class.getClassLoader()), (LocalDate) parcel.readSerializable(), (LocalTime) parcel.readSerializable(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DasBookingConfigData[] newArray(int i) {
                return new DasBookingConfigData[i];
            }
        }

        public DasBookingConfigData(@NotNull MAFacility mAFacility, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @Nullable String str) {
            Intrinsics.checkNotNullParameter(mAFacility, "facilityInfo");
            Intrinsics.checkNotNullParameter(localDate, "validOnDate");
            Intrinsics.checkNotNullParameter(localTime, "returnTime");
            this.facilityInfo = mAFacility;
            this.validOnDate = localDate;
            this.returnTime = localTime;
            this.completionDeeplink = str;
        }

        public static /* synthetic */ DasBookingConfigData copy$default(DasBookingConfigData dasBookingConfigData, MAFacility mAFacility, LocalDate localDate, LocalTime localTime, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                mAFacility = dasBookingConfigData.facilityInfo;
            }
            if ((i & 2) != 0) {
                localDate = dasBookingConfigData.validOnDate;
            }
            if ((i & 4) != 0) {
                localTime = dasBookingConfigData.returnTime;
            }
            if ((i & 8) != 0) {
                str = dasBookingConfigData.completionDeeplink;
            }
            return dasBookingConfigData.copy(mAFacility, localDate, localTime, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAFacility getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getValidOnDate() {
            return this.validOnDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getReturnTime() {
            return this.returnTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        @NotNull
        public final DasBookingConfigData copy(@NotNull MAFacility facilityInfo, @NotNull LocalDate validOnDate, @NotNull LocalTime returnTime, @Nullable String completionDeeplink) {
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(validOnDate, "validOnDate");
            Intrinsics.checkNotNullParameter(returnTime, "returnTime");
            return new DasBookingConfigData(facilityInfo, validOnDate, returnTime, completionDeeplink);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DasBookingConfigData)) {
                return false;
            }
            DasBookingConfigData dasBookingConfigData = (DasBookingConfigData) other;
            return Intrinsics.areEqual(this.facilityInfo, dasBookingConfigData.facilityInfo) && Intrinsics.areEqual(this.validOnDate, dasBookingConfigData.validOnDate) && Intrinsics.areEqual(this.returnTime, dasBookingConfigData.returnTime) && Intrinsics.areEqual(this.completionDeeplink, dasBookingConfigData.completionDeeplink);
        }

        @Nullable
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        @NotNull
        public final MAFacility getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final LocalTime getReturnTime() {
            return this.returnTime;
        }

        @NotNull
        public final LocalDate getValidOnDate() {
            return this.validOnDate;
        }

        public int hashCode() {
            int iHashCode = ((((this.facilityInfo.hashCode() * 31) + this.validOnDate.hashCode()) * 31) + this.returnTime.hashCode()) * 31;
            String str = this.completionDeeplink;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "DasBookingConfigData(facilityInfo=" + this.facilityInfo + ", validOnDate=" + this.validOnDate + ", returnTime=" + this.returnTime + ", completionDeeplink=" + this.completionDeeplink + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.facilityInfo, flags);
            dest.writeSerializable(this.validOnDate);
            dest.writeSerializable(this.returnTime);
            dest.writeString(this.completionDeeplink);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addCloseXNavigationIcon() {
        MANavigationIcon navigationIcon = getNavigationIconFactory$ma_das_ui_release().getNavigationIcon(this, MANavigationIconFactory.MANavigationIconStyle.CLOSE);
        SnowballHeader header = MANavigationIconKt.getHeader(this);
        Intrinsics.checkNotNull(header);
        MANavigationIconKt.setNavigationIconStyle(header, navigationIcon, new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.d
            public final Object invoke() {
                return DasBookingFlowActivity.addCloseXNavigationIcon$lambda$0$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addCloseXNavigationIcon$lambda$0$0(DasBookingFlowActivity dasBookingFlowActivity) {
        dasBookingFlowActivity.onBackPressed();
        return Unit.INSTANCE;
    }

    private final void addOrRemoveNavigationIcon(boolean add) {
        if (add) {
            addCloseXNavigationIcon();
        } else {
            MANavigationIconKt.getHeader(this).setNavigationIcon((Drawable) null);
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull DasBookingConfigData dasBookingConfigData) {
        return INSTANCE.createIntent(context, dasBookingConfigData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DasNavigationScreenAction createStartingAction(DasPrimarySelectionNavData dasPrimarySelectionNavData) {
        return new DasNavigationScreenAction.SelectPrimaryGuestAction(dasPrimarySelectionNavData, false);
    }

    private final DasBookingFlowViewModel getViewModel() {
        return (DasBookingFlowViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreate$lambda$0(final DasBookingFlowActivity dasBookingFlowActivity, DasBookingConfigData dasBookingConfigData, Bundle bundle, DasBookingFlowViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(uiState, DasBookingFlowViewModel.UiState.Dismiss.INSTANCE)) {
            dasBookingFlowActivity.finish();
            return;
        }
        ActivityBookingBinding activityBookingBinding = null;
        if (uiState instanceof DasBookingFlowViewModel.UiState.Error) {
            ActivityBookingBinding activityBookingBinding2 = dasBookingFlowActivity.binding;
            if (activityBookingBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBookingBinding = activityBookingBinding2;
            }
            activityBookingBinding.loaderLayout.setVisibility(8);
            DasBookingFlowViewModel.UiState.Error error = (DasBookingFlowViewModel.UiState.Error) uiState;
            dasBookingFlowActivity.getBannerFactory$ma_das_ui_release().showBannerForMessageType(error.getErrorType(), BannerActionAdapterKt.toBannerActionListener(error.getBannerActionListener()));
            return;
        }
        if (Intrinsics.areEqual(uiState, DasBookingFlowViewModel.UiState.Loading.INSTANCE)) {
            ActivityBookingBinding activityBookingBinding3 = dasBookingFlowActivity.binding;
            if (activityBookingBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBookingBinding3 = null;
            }
            activityBookingBinding3.loaderLayout.setVisibility(0);
            ActivityBookingBinding activityBookingBinding4 = dasBookingFlowActivity.binding;
            if (activityBookingBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBookingBinding = activityBookingBinding4;
            }
            MALoaderLayout mALoaderLayout = activityBookingBinding.loaderLayout;
            MADimensionToPixelTransformer mADimensionToPixelTransformer = new MADimensionToPixelTransformer();
            MAAssetType.MALottieAsset.MALocalLottieAsset mALocalLottieAsset = new MAAssetType.MALottieAsset.MALocalLottieAsset(R.raw.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP);
            MADefaultImageLoader imageLoader$ma_das_ui_release = dasBookingFlowActivity.getImageLoader$ma_das_ui_release();
            o oVar = ((com.disney.wdpro.commons.d) dasBookingFlowActivity).crashHelper;
            Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
            mALoaderLayout.setConfiguration(new MALoaderLayout.Config(mADimensionToPixelTransformer, new MALoaderLayout.LoaderType.Lottie(mALocalLottieAsset, new MADefaultAssetTypeRendererFactory(imageLoader$ma_das_ui_release, oVar, new MACrossFadeAnimator()), new MASize(new MADimensionSpec.MADimensionInDp(52.0f), new MADimensionSpec.MADimensionInDp(52.0f)), (MALoaderLayout.LoaderGravity) null, (MAPadding) null, (String) null, 56, (DefaultConstructorMarker) null), new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(TextWithAccessibility.Companion.empty(), (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MADimensionSpec) null, (MALoaderLayout.DescriptionPosition) null, (MALoaderLayout.ElapsedTimeMessage) null, 12, (DefaultConstructorMarker) null)));
            return;
        }
        if (!(uiState instanceof DasBookingFlowViewModel.UiState.PrimariesRetrieved)) {
            throw new NoWhenBranchMatchedException();
        }
        ActivityBookingBinding activityBookingBinding5 = dasBookingFlowActivity.binding;
        if (activityBookingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBookingBinding = activityBookingBinding5;
        }
        activityBookingBinding.loaderLayout.setVisibility(8);
        DasBookingFlowViewModel.DasPrimaryStates primaryStates = ((DasBookingFlowViewModel.UiState.PrimariesRetrieved) uiState).getPrimaryStates();
        if (primaryStates instanceof DasBookingFlowViewModel.DasPrimaryStates.MultiplePrimary) {
            DasBookingFlowViewModel.DasPrimaryStates.MultiplePrimary multiplePrimary = (DasBookingFlowViewModel.DasPrimaryStates.MultiplePrimary) primaryStates;
            final DasPrimarySelectionNavData dasPrimarySelectionNavData = new DasPrimarySelectionNavData(multiplePrimary.getSelectedGuestId(), multiplePrimary.getBookingGuestId(), multiplePrimary.getDasParties(), dasBookingConfigData.getFacilityInfo(), dasBookingConfigData.getValidOnDate(), dasBookingConfigData.getReturnTime(), dasBookingConfigData.getCompletionDeeplink());
            dasBookingFlowActivity.setFlow(DasNavigationFlows.DasNavigationSelectPrimaryGuestFlow.INSTANCE.m188flow(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.a
                public final Object invoke() {
                    return this.a.createStartingAction(dasPrimarySelectionNavData);
                }
            }));
        } else {
            if (!(primaryStates instanceof DasBookingFlowViewModel.DasPrimaryStates.SinglePrimary)) {
                if (!(primaryStates instanceof DasBookingFlowViewModel.DasPrimaryStates.Unknown)) {
                    throw new NoWhenBranchMatchedException();
                }
                DasBookingFlowViewModel.DasPrimaryStates.Unknown unknown = (DasBookingFlowViewModel.DasPrimaryStates.Unknown) primaryStates;
                dasBookingFlowActivity.getBannerFactory$ma_das_ui_release().showBannerForMessageType(unknown.getErrorType(), BannerActionAdapterKt.toBannerActionListener(unknown.getBannerActionListener()));
                return;
            }
            DasBookingFlowViewModel.DasPrimaryStates.SinglePrimary singlePrimary = (DasBookingFlowViewModel.DasPrimaryStates.SinglePrimary) primaryStates;
            final DasBookingPartyNavData dasBookingPartyNavData = new DasBookingPartyNavData(singlePrimary.getBookingGuestId(), singlePrimary.getPrimaryParty().getPrimaryGuest(), singlePrimary.getPrimaryParty().getGuests(), dasBookingConfigData.getFacilityInfo(), dasBookingConfigData.getValidOnDate(), dasBookingConfigData.getReturnTime(), singlePrimary.getPrimaries().size() > 1, singlePrimary.getPrimaries(), dasBookingConfigData.getCompletionDeeplink());
            dasBookingFlowActivity.setFlow(DasNavigationFlows.DasNavigationHasPrimaryGuestFlow.INSTANCE.m187flow(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.b
                public final Object invoke() {
                    return this.a.createStartingAction(dasBookingPartyNavData);
                }
            }));
        }
        dasBookingFlowActivity.startNav(bundle, dasBookingFlowActivity.getFlow());
    }

    private final void startNav(Bundle savedInstanceState, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction> flow) {
        this.navStateMachine = getNavigationMachineProvider$ma_das_ui_release().get(this, flow);
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        MANavigationStateMachine<DasNavigationScreenType, DasNavigationScreenAction, DasScreenActionModifier> mANavigationStateMachine = this.navStateMachine;
        if (mANavigationStateMachine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navStateMachine");
            mANavigationStateMachine = null;
        }
        MANavigationActivityDelegate<DasNavigationScreenType, DasNavigationScreenAction, DasScreenActionModifier> mANavigationActivityDelegate = new MANavigationActivityDelegate<>(this, cVar, mANavigationStateMachine, flow, 0, 16, (DefaultConstructorMarker) null);
        mANavigationActivityDelegate.init(savedInstanceState);
        this.navigationDelegate = mANavigationActivityDelegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasBookingFlowViewModel viewModel_delegate$lambda$0(DasBookingFlowActivity dasBookingFlowActivity) {
        return (DasBookingFlowViewModel) v1.f(dasBookingFlowActivity, dasBookingFlowActivity.getViewModelFactory$ma_das_ui_release()).a(DasBookingFlowViewModel.class);
    }

    @Override // com.disney.wdpro.ma.das.ui.common.ui.DasHeaderIconDisplayHandler
    public void displayCloseIcon() {
        addCloseXNavigationIcon();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @NotNull
    public final BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> getBannerFactory$ma_das_ui_release() {
        BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction> getFlow() {
        MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction> mANavigationFlow = this.flow;
        if (mANavigationFlow != null) {
            return mANavigationFlow;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flow");
        return null;
    }

    @NotNull
    public final MADefaultImageLoader getImageLoader$ma_das_ui_release() {
        MADefaultImageLoader mADefaultImageLoader = this.imageLoader;
        if (mADefaultImageLoader != null) {
            return mADefaultImageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    @NotNull
    public final MANavigationIconFactory getNavigationIconFactory$ma_das_ui_release() {
        MANavigationIconFactory mANavigationIconFactory = this.navigationIconFactory;
        if (mANavigationIconFactory != null) {
            return mANavigationIconFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationIconFactory");
        return null;
    }

    @NotNull
    public final DasNavigationMachineProvider getNavigationMachineProvider$ma_das_ui_release() {
        DasNavigationMachineProvider dasNavigationMachineProvider = this.navigationMachineProvider;
        if (dasNavigationMachineProvider != null) {
            return dasNavigationMachineProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationMachineProvider");
        return null;
    }

    @Override // com.disney.wdpro.ma.das.ui.common.navigation.DasScreenNavigationHelper
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @NotNull
    public com.disney.wdpro.aligator.d getType() {
        return com.disney.wdpro.aligator.d.STACK;
    }

    @NotNull
    public final MAViewModelFactory<DasBookingFlowViewModel> getViewModelFactory$ma_das_ui_release() {
        MAViewModelFactory<DasBookingFlowViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void handleAction(@NotNull Class<?> currentClass, @NotNull MAGraphAction graphAction, @NotNull List<? extends DasScreenActionModifier> actionModifiers) {
        Intrinsics.checkNotNullParameter(currentClass, "currentClass");
        Intrinsics.checkNotNullParameter(graphAction, "graphAction");
        Intrinsics.checkNotNullParameter(actionModifiers, "actionModifiers");
        MANavigationActivityDelegate<DasNavigationScreenType, DasNavigationScreenAction, DasScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
        if (mANavigationActivityDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationDelegate");
            mANavigationActivityDelegate = null;
        }
        if (graphAction instanceof DasNavigationScreenAction) {
            mANavigationActivityDelegate.getNavigationMachine().getNextNavState(currentClass, graphAction, actionModifiers).navigate(mANavigationActivityDelegate.getNavigator());
        } else if (graphAction instanceof BackAction) {
            mANavigationActivityDelegate.onBack();
        } else {
            graphAction.getClass();
        }
    }

    @Override // com.disney.wdpro.ma.das.ui.common.navigation.DasGraphActionControllerWithBackNavigation
    public void navigateOneStepBack() {
        onBackPressed();
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        MANavigationActivityDelegate<DasNavigationScreenType, DasNavigationScreenAction, DasScreenActionModifier> mANavigationActivityDelegate = this.navigationDelegate;
        if (mANavigationActivityDelegate != null) {
            if (mANavigationActivityDelegate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigationDelegate");
                mANavigationActivityDelegate = null;
            }
            if (mANavigationActivityDelegate.onBack()) {
                return;
            }
        }
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable final Bundle savedInstanceState) {
        Parcelable parcelable;
        super.onCreate(savedInstanceState);
        ActivityBookingBinding activityBookingBindingInflate = ActivityBookingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityBookingBindingInflate, "inflate(...)");
        this.binding = activityBookingBindingInflate;
        if (activityBookingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBookingBindingInflate = null;
        }
        FrameLayout root = activityBookingBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        addCloseXNavigationIcon();
        k.d(this, false, 1, (Object) null);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(ARG_BOOKING_SELECTION, DasBookingConfigData.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(ARG_BOOKING_SELECTION);
            parcelable = (DasBookingConfigData) (parcelableExtra instanceof DasBookingConfigData ? parcelableExtra : null);
        }
        if (parcelable == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        final DasBookingConfigData dasBookingConfigData = (DasBookingConfigData) parcelable;
        getViewModel().getState().observe(this, new s0() { // from class: com.disney.wdpro.ma.das.ui.booking.e
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                DasBookingFlowActivity.onCreate$lambda$0(this.a, dasBookingConfigData, savedInstanceState, (DasBookingFlowViewModel.UiState) obj);
            }
        });
        getViewModel().initFlow();
    }

    public final void setBannerFactory$ma_das_ui_release(@NotNull BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setFlow(@NotNull MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction> mANavigationFlow) {
        Intrinsics.checkNotNullParameter(mANavigationFlow, "<set-?>");
        this.flow = mANavigationFlow;
    }

    public final void setImageLoader$ma_das_ui_release(@NotNull MADefaultImageLoader mADefaultImageLoader) {
        Intrinsics.checkNotNullParameter(mADefaultImageLoader, "<set-?>");
        this.imageLoader = mADefaultImageLoader;
    }

    public final void setNavigationIconFactory$ma_das_ui_release(@NotNull MANavigationIconFactory mANavigationIconFactory) {
        Intrinsics.checkNotNullParameter(mANavigationIconFactory, "<set-?>");
        this.navigationIconFactory = mANavigationIconFactory;
    }

    public final void setNavigationMachineProvider$ma_das_ui_release(@NotNull DasNavigationMachineProvider dasNavigationMachineProvider) {
        Intrinsics.checkNotNullParameter(dasNavigationMachineProvider, "<set-?>");
        this.navigationMachineProvider = dasNavigationMachineProvider;
    }

    public final void setViewModelFactory$ma_das_ui_release(@NotNull MAViewModelFactory<DasBookingFlowViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DasNavigationScreenAction createStartingAction(DasBookingPartyNavData dasBookingPartyNavData) {
        return new DasNavigationScreenAction.CreatePartyAction(dasBookingPartyNavData, false);
    }

    public void onNavigation(@Nullable DasNavigationScreenType beforeScreenType, @NotNull DasNavigationScreenType afterScreenType, @NotNull MANavigationDirectionType directionType) {
        Intrinsics.checkNotNullParameter(afterScreenType, "afterScreenType");
        Intrinsics.checkNotNullParameter(directionType, "directionType");
        addOrRemoveNavigationIcon(getFlow().getStartingScreenType() == afterScreenType);
    }
}
