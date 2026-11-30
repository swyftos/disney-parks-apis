package com.disney.wdpro.transportation.car_finder_ui.detail;

import android.animation.Animator;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.d0;
import androidx.lifecycle.u1;
import be.b0;
import be.v;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.transportation.car_finder_ui.R;
import com.disney.wdpro.transportation.car_finder_ui.base.CarFinderBaseFragment;
import com.disney.wdpro.transportation.car_finder_ui.databinding.AboutSectionBinding;
import com.disney.wdpro.transportation.car_finder_ui.databinding.ActionSectionBinding;
import com.disney.wdpro.transportation.car_finder_ui.databinding.CarFinderHubFragmentBinding;
import com.disney.wdpro.transportation.car_finder_ui.databinding.GuestParkingInformationBinding;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.AboutCopiesModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderToggles;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.FindParkingLocationCopiesModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.FindParkingLocationCopiesState;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationInfoCopiesModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkListCopiesModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkingStatus;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.SavedParkInformationModel;
import com.disney.wdpro.transportation.car_finder_ui.manual.CarLocatorBottomSheetDialogFragment;
import com.disney.wdpro.transportation.car_finder_ui.manual.ManualFragment;
import com.disney.wdpro.transportation.car_finder_ui.navigation.CarFinderNavigationListener;
import com.disney.wdpro.transportation.car_finder_ui.util.StringUtilsKt;
import com.disney.wdpro.transportation.car_finder_ui.util.TransformationUtilsKt;
import com.disney.wdpro.transportation.car_finder_ui.util.ViewAccessibilityExtensionsKt;
import gp.x;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001gB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"JG\u0010)\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010(\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010\u0004J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b0\u00101J+\u00108\u001a\u00020\u00052\u0006\u00103\u001a\u0002022\b\u00105\u001a\u0004\u0018\u0001042\b\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0005H\u0002¢\u0006\u0004\b<\u0010\u0004J\u000f\u0010=\u001a\u00020\u0005H\u0002¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\u0005H\u0002¢\u0006\u0004\b?\u0010\u0004J\u000f\u0010@\u001a\u00020\u0005H\u0002¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\u0005H\u0002¢\u0006\u0004\bA\u0010\u0004J\u000f\u0010B\u001a\u00020\fH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bG\u0010HJ+\u0010P\u001a\u00020O2\u0006\u0010J\u001a\u00020I2\b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u00020\u00052\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0005H\u0016¢\u0006\u0004\bT\u0010\u0004J\u000f\u0010U\u001a\u00020\u0005H\u0016¢\u0006\u0004\bU\u0010\u0004J)\u0010[\u001a\u00020\u00052\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020V2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b[\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010a\u001a\u00020`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010e¨\u0006h"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderHubFragment;", "Lcom/disney/wdpro/transportation/car_finder_ui/base/CarFinderBaseFragment;", "Landroidx/lifecycle/d0;", "<init>", "()V", "", "init", "loadObservers", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "state", "handleState", "(Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;)V", "", "title", "showLocation", "(Ljava/lang/String;)V", "showTooFarAway", "Lgp/x;", "finderItem", "showLearnMore", "(Lgp/x;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SavedParkInformationModel;", "savedParkInformation", "updateActionSection", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SavedParkInformationModel;)V", "fillScreenData", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/databinding/ActionSectionBinding;", "actionSectionBinding", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationInfoCopiesModel;", "locationInfoCopiesModel", "fillGuestParkingSection", "(Lcom/disney/wdpro/transportation/car_finder_ui/databinding/ActionSectionBinding;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationInfoCopiesModel;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingStatus;", "status", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/FindParkingLocationCopiesModel;", "findParkingLocationCopiesModel", "manualFragmentTitle", "carLocatorTitle", "fillActionSection", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingStatus;Lcom/disney/wdpro/transportation/car_finder_ui/databinding/ActionSectionBinding;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/FindParkingLocationCopiesModel;Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SavedParkInformationModel;Ljava/lang/String;)V", "hideParkingInfo", "Lcom/airbnb/lottie/LottieAnimationView;", "actionImage", "fillAnimation", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "toggleActionDescription", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingStatus;Lcom/disney/wdpro/transportation/car_finder_ui/databinding/ActionSectionBinding;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/databinding/AboutSectionBinding;", "aboutSectionBinding", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/AboutCopiesModel;", "aboutModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderToggles;", "toggles", "fillAboutSection", "(Lcom/disney/wdpro/transportation/car_finder_ui/databinding/AboutSectionBinding;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/AboutCopiesModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderToggles;)V", "fillParkingInfo", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SavedParkInformationModel;)V", "showErrorSection", "showHub", "showActionSection", "showLoading", "showActionLoading", "activityHeaderFocus", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "factory", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel;", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "onPause", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/databinding/CarFinderHubFragmentBinding;", "binding", "Lcom/disney/wdpro/transportation/car_finder_ui/databinding/CarFinderHubFragmentBinding;", "", "isNextAnimation", "Z", "Lbe/j;", "initialAnimation", "Lbe/j;", "nextAnimation", "Companion", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nCarFinderHubFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarFinderHubFragment.kt\ncom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderHubFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,537:1\n1#2:538\n*E\n"})
public final class CarFinderHubFragment extends CarFinderBaseFragment implements d0 {
    public static final int ABOUT_DESCRIPTION_ICON_BOTTOM_PADDING = 4;
    public static final int ABOUT_DESCRIPTION_ICON_LEFT_PADDING = 12;
    public static final float ALPHA_GONE = 0.1f;
    public static final float ALPHA_VISIBLE = 1.0f;

    @NotNull
    public static final String BULLET_CHARACTER = "•";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private CarFinderHubFragmentBinding binding;

    @Nullable
    private be.j initialAnimation;
    private boolean isNextAnimation;

    @Nullable
    private be.j nextAnimation;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderHubFragment$Companion;", "", "<init>", "()V", "ALPHA_VISIBLE", "", "ALPHA_GONE", "ABOUT_DESCRIPTION_ICON_LEFT_PADDING", "", "ABOUT_DESCRIPTION_ICON_BOTTOM_PADDING", "BULLET_CHARACTER", "", "newInstance", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderHubFragment;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CarFinderHubFragment newInstance() {
            return new CarFinderHubFragment();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ParkingStatus.values().length];
            try {
                iArr[ParkingStatus.NO_DATA_LOCATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ParkingStatus.SAVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ CarFinderViewModel access$getViewModel(CarFinderHubFragment carFinderHubFragment) {
        return (CarFinderViewModel) carFinderHubFragment.getViewModel();
    }

    private final void activityHeaderFocus() {
        CarFinderActivity carFinderActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(carFinderActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderActivity");
        carFinderActivityRequireActivity.focusHeader();
    }

    private final void fillAboutSection(final AboutSectionBinding aboutSectionBinding, AboutCopiesModel aboutModel, CarFinderToggles toggles) {
        String description;
        aboutSectionBinding.aboutTitle.setText(aboutModel != null ? aboutModel.getTitle() : null);
        AppCompatTextView appCompatTextView = aboutSectionBinding.aboutTitle;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "aboutTitle");
        ViewAccessibilityExtensionsKt.setAsAccessibilityHeading$default(appCompatTextView, false, 1, null);
        aboutSectionBinding.aboutDescription.setText((aboutModel == null || (description = aboutModel.getDescription()) == null) ? null : StringUtilsKt.toSpannable(description, BULLET_CHARACTER));
        aboutSectionBinding.aboutLearnMore.setText(aboutModel != null ? aboutModel.getSecondaryButtonTitle() : null);
        aboutSectionBinding.aboutLearnMore.setContentDescription(requireContext().getString(R.string.accessibility_car_locator_learn_more_button, aboutSectionBinding.aboutLearnMore.getText(), aboutModel != null ? aboutModel.getTitle() : null));
        AppCompatImageView appCompatImageView = aboutSectionBinding.carFinderIcon;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "carFinderIcon");
        c.e(appCompatImageView, aboutModel != null ? aboutModel.getIcon() : null);
        aboutSectionBinding.carFinderIcon.setContentDescription(null);
        aboutSectionBinding.carFinderIcon.setImportantForAccessibility(2);
        AppCompatTextView appCompatTextView2 = aboutSectionBinding.aboutSponsoredBy;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "aboutSponsoredBy");
        c.g(appCompatTextView2, aboutModel != null ? aboutModel.getSponsorImage() : null);
        aboutSectionBinding.aboutSponsoredBy.setContentDescription(aboutModel != null ? aboutModel.getSponsorAccessibility() : null);
        if (toggles != null) {
            if (toggles.getShowBranding()) {
                aboutSectionBinding.aboutSponsoredBy.setText(aboutModel != null ? aboutModel.getSponsorText() : null);
            } else {
                aboutSectionBinding.aboutSponsoredBy.setVisibility(8);
            }
            final String carFinderLearnMoreFacilityId = toggles.getCarFinderLearnMoreFacilityId();
            if (carFinderLearnMoreFacilityId != null) {
                aboutSectionBinding.aboutLearnMore.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CarFinderHubFragment.fillAboutSection$lambda$0$0$0$0(this.a, carFinderLearnMoreFacilityId, view);
                    }
                });
            }
        }
        final ViewTreeObserver viewTreeObserver = aboutSectionBinding.carFinderIcon.getViewTreeObserver();
        Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderHubFragment$fillAboutSection$1$2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                AppCompatTextView appCompatTextView3 = aboutSectionBinding.aboutDescription;
                Intrinsics.checkNotNullExpressionValue(appCompatTextView3, "aboutDescription");
                AppCompatImageView appCompatImageView2 = aboutSectionBinding.carFinderIcon;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "carFinderIcon");
                c.o(appCompatTextView3, appCompatImageView2, aboutSectionBinding.aboutTitle);
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                } else {
                    aboutSectionBinding.carFinderIcon.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fillAboutSection$lambda$0$0$0$0(CarFinderHubFragment carFinderHubFragment, String str, View view) {
        ((CarFinderViewModel) carFinderHubFragment.getViewModel()).onLearnMoreButtonClicked(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fillActionSection(ParkingStatus status, ActionSectionBinding actionSectionBinding, FindParkingLocationCopiesModel findParkingLocationCopiesModel, final String manualFragmentTitle, SavedParkInformationModel savedParkInformation, String carLocatorTitle) throws NoWhenBranchMatchedException {
        FindParkingLocationCopiesState copiesByStatus;
        if (findParkingLocationCopiesModel != null && (copiesByStatus = findParkingLocationCopiesModel.getCopiesByStatus(status)) != null) {
            actionSectionBinding.actionTitle.setText(copiesByStatus.getTitle());
            AppCompatTextView appCompatTextView = actionSectionBinding.actionTitle;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "actionTitle");
            SpannableStringBuilder coloredSpannable = null;
            ViewAccessibilityExtensionsKt.setAsAccessibilityHeading$default(appCompatTextView, false, 1, null);
            actionSectionBinding.actionDescription.setText(copiesByStatus.getDescription());
            toggleActionDescription(status, actionSectionBinding);
            actionSectionBinding.actionFindLocation.setText(copiesByStatus.getPrimaryButtonTitle());
            Button button = actionSectionBinding.actionFindLocation;
            button.setContentDescription(button.getText());
            AppCompatTextView appCompatTextView2 = actionSectionBinding.actionFindLocationManually;
            String secondaryButtonTitle = copiesByStatus.getSecondaryButtonTitle();
            if (secondaryButtonTitle != null) {
                String secondaryButtonHighlightedTitle = copiesByStatus.getSecondaryButtonHighlightedTitle();
                if (secondaryButtonHighlightedTitle == null) {
                    secondaryButtonHighlightedTitle = "";
                }
                coloredSpannable = TransformationUtilsKt.toColoredSpannable(secondaryButtonTitle, secondaryButtonHighlightedTitle, getResources().getColor(R.color.disney_actionable_blue, null));
            }
            appCompatTextView2.setText(coloredSpannable);
            actionSectionBinding.actionFindLocationManually.setContentDescription(requireContext().getString(R.string.accessibility_car_locator_button, actionSectionBinding.actionFindLocationManually.getText()));
        }
        if (status == ParkingStatus.NO_DATA_LOCATION) {
            hideParkingInfo();
            if (c.a(this)) {
                LottieAnimationView lottieAnimationView = actionSectionBinding.actionImage;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "actionImage");
                fillAnimation(lottieAnimationView);
            }
        } else {
            actionSectionBinding.actionImage.setVisibility(8);
            if (savedParkInformation != null) {
                fillParkingInfo(savedParkInformation);
                ((CarFinderViewModel) getViewModel()).trackSavedState();
            }
        }
        actionSectionBinding.actionFindLocationManually.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CarFinderHubFragment.fillActionSection$lambda$0$2(manualFragmentTitle, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fillActionSection$lambda$0$2(String str, final CarFinderHubFragment carFinderHubFragment, View view) {
        CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragmentShowAsBottomSheet = CarLocatorBottomSheetDialogFragment.INSTANCE.showAsBottomSheet(str);
        carLocatorBottomSheetDialogFragmentShowAsBottomSheet.setManualFragment(ManualFragment.Companion.newInstance$default(ManualFragment.INSTANCE, false, 1, null));
        carLocatorBottomSheetDialogFragmentShowAsBottomSheet.setCallback(new CarLocatorBottomSheetDialogFragment.CarLocatorBottomSheetCallback() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderHubFragment$fillActionSection$1$3$1$1
            @Override // com.disney.wdpro.transportation.car_finder_ui.manual.CarLocatorBottomSheetDialogFragment.CarLocatorBottomSheetCallback
            public void closeButtonListener() {
                CarFinderHubFragment.access$getViewModel(this.this$0).trackCloseCTAAction();
            }

            @Override // com.disney.wdpro.transportation.car_finder_ui.manual.CarLocatorBottomSheetDialogFragment.CarLocatorBottomSheetCallback
            public void dismissCallback() {
                CarFinderHubFragment.access$getViewModel(this.this$0).trackDismissCTAAction();
            }
        });
        carLocatorBottomSheetDialogFragmentShowAsBottomSheet.show(carFinderHubFragment.getChildFragmentManager(), Reflection.getOrCreateKotlinClass(CarLocatorBottomSheetDialogFragment.class).getSimpleName());
    }

    private final void fillAnimation(final LottieAnimationView actionImage) {
        actionImage.setContentDescription(null);
        actionImage.setImportantForAccessibility(2);
        actionImage.v();
        if (this.isNextAnimation) {
            actionImage.setAnimation(R.raw.no_location_animation_loop);
        } else {
            be.j jVar = this.initialAnimation;
            if (jVar != null) {
                actionImage.setComposition(jVar);
            }
            actionImage.setRepeatCount(0);
            actionImage.i(new Animator.AnimatorListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderHubFragment.fillAnimation.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    be.j jVar2 = CarFinderHubFragment.this.nextAnimation;
                    if (jVar2 != null) {
                        actionImage.setComposition(jVar2);
                    }
                    actionImage.setRepeatCount(-1);
                    actionImage.u();
                    CarFinderHubFragment.this.isNextAnimation = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
        }
        actionImage.setVisibility(0);
    }

    private final void fillGuestParkingSection(ActionSectionBinding actionSectionBinding, LocationInfoCopiesModel locationInfoCopiesModel) {
        GuestParkingInformationBinding guestParkingInformationBinding = actionSectionBinding.includeGuestParkingInformation;
        guestParkingInformationBinding.level.rowLevelName.setText(locationInfoCopiesModel != null ? locationInfoCopiesModel.getLevelTitle() : null);
        guestParkingInformationBinding.row.rowLevelName.setText(locationInfoCopiesModel != null ? locationInfoCopiesModel.getRowTitle() : null);
    }

    private final void fillParkingInfo(SavedParkInformationModel savedParkInformation) {
        Object systemService = requireActivity().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (!(accessibilityManager != null ? accessibilityManager.isEnabled() : false)) {
            CarFinderActivity carFinderActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(carFinderActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderActivity");
            carFinderActivityRequireActivity.setHeaderTransparent();
        }
        CarFinderHubFragmentBinding carFinderHubFragmentBinding = this.binding;
        if (carFinderHubFragmentBinding != null) {
            GuestParkingInformationBinding guestParkingInformationBinding = carFinderHubFragmentBinding.includeAction.includeGuestParkingInformation;
            guestParkingInformationBinding.getRoot().setVisibility(0);
            AppCompatTextView appCompatTextView = guestParkingInformationBinding.garageName;
            String garageName = savedParkInformation.getGarageName();
            appCompatTextView.setText(garageName != null ? TransformationUtilsKt.removeLineBreak(garageName) : null);
            AppCompatTextView appCompatTextView2 = guestParkingInformationBinding.garageName;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "garageName");
            boolean z = true;
            ViewAccessibilityExtensionsKt.setAsAccessibilityHeading$default(appCompatTextView2, false, 1, null);
            String description = savedParkInformation.getDescription();
            String string = !(description == null || description.length() == 0) ? requireContext().getString(R.string.garage_section, savedParkInformation.getDescription(), savedParkInformation.getParkName()) : savedParkInformation.getParkName();
            if (string == null || string.length() == 0) {
                guestParkingInformationBinding.parkName.setVisibility(8);
            } else {
                guestParkingInformationBinding.parkName.setVisibility(0);
                guestParkingInformationBinding.parkName.setText(string);
                guestParkingInformationBinding.parkName.setContentDescription(requireContext().getString(R.string.accessibility_car_locator_home_property, string));
            }
            String levelNumber = savedParkInformation.getLevelNumber();
            if (levelNumber != null && levelNumber.length() != 0) {
                z = false;
            }
            if (z) {
                guestParkingInformationBinding.groupLevel.setVisibility(8);
            } else {
                guestParkingInformationBinding.level.rowLevelNumber.setText(savedParkInformation.getLevelNumber());
                guestParkingInformationBinding.groupLevel.setVisibility(0);
            }
            guestParkingInformationBinding.row.rowLevelNumber.setText(savedParkInformation.getRowNumber());
            ImageView imageView = guestParkingInformationBinding.imageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            c.e(imageView, savedParkInformation.getImage());
            guestParkingInformationBinding.imageView.setContentDescription(null);
            guestParkingInformationBinding.imageView.setImportantForAccessibility(2);
            guestParkingInformationBinding.gradientView.paint(savedParkInformation.getGradientColor().getLighterColor(), savedParkInformation.getGradientColor().getDarkerColor());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fillScreenData(CarFinderModel carFinderModel) throws NoWhenBranchMatchedException {
        CarFinderHubFragment carFinderHubFragment;
        CarFinderHubFragmentBinding carFinderHubFragmentBinding = this.binding;
        if (carFinderHubFragmentBinding == null || carFinderModel == null) {
            carFinderHubFragment = this;
        } else {
            ActionSectionBinding actionSectionBinding = carFinderHubFragmentBinding.includeAction;
            Intrinsics.checkNotNullExpressionValue(actionSectionBinding, "includeAction");
            fillGuestParkingSection(actionSectionBinding, carFinderModel.getLocationInfoCopiesModel());
            ParkingStatus parkingStatus = ParkingStatus.NO_DATA_LOCATION;
            ActionSectionBinding actionSectionBinding2 = carFinderHubFragmentBinding.includeAction;
            Intrinsics.checkNotNullExpressionValue(actionSectionBinding2, "includeAction");
            FindParkingLocationCopiesModel findParkingLocationCopiesModel = carFinderModel.getFindParkingLocationCopiesModel();
            ParkListCopiesModel parkListCopiesModel = carFinderModel.getParkListCopiesModel();
            carFinderHubFragment = this;
            carFinderHubFragment.fillActionSection(parkingStatus, actionSectionBinding2, findParkingLocationCopiesModel, parkListCopiesModel != null ? parkListCopiesModel.getManualEntryTitle() : null, null, carFinderModel.getTitle());
            AboutSectionBinding aboutSectionBinding = carFinderHubFragmentBinding.includeAbout;
            Intrinsics.checkNotNullExpressionValue(aboutSectionBinding, "includeAbout");
            carFinderHubFragment.fillAboutSection(aboutSectionBinding, carFinderModel.getAboutCopiesModel(), carFinderModel.getToggles());
        }
        carFinderHubFragment.showHub();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleState(CarFinderViewModel.State state) throws NoWhenBranchMatchedException {
        ParkListCopiesModel parkListCopiesModel;
        ParkListCopiesModel parkListCopiesModel2;
        if (state instanceof CarFinderViewModel.State.Loading) {
            showLoading();
            return;
        }
        if (state instanceof CarFinderViewModel.State.ActionLoading) {
            showActionLoading();
            return;
        }
        if (state instanceof CarFinderViewModel.State.LoadedState) {
            fillScreenData(((CarFinderViewModel.State.LoadedState) state).getCarFinderModel());
            return;
        }
        if (state instanceof CarFinderViewModel.State.SavedLocationState) {
            CarFinderViewModel.State.SavedLocationState savedLocationState = (CarFinderViewModel.State.SavedLocationState) state;
            updateActionSection(savedLocationState.getCarFinderModel(), savedLocationState.getSavedParkInformation());
            return;
        }
        if (state instanceof CarFinderViewModel.State.Error) {
            showErrorSection();
            return;
        }
        if (state instanceof CarFinderViewModel.State.FinderItemLoaded) {
            showLearnMore(((CarFinderViewModel.State.FinderItemLoaded) state).getFinderItem());
            return;
        }
        String tooFarTitle = null;
        if (state instanceof CarFinderViewModel.State.LocationLoaded) {
            CarFinderModel carFinderModel = ((CarFinderViewModel.State.LocationLoaded) state).getCarFinderModel();
            if (carFinderModel != null && (parkListCopiesModel2 = carFinderModel.getParkListCopiesModel()) != null) {
                tooFarTitle = parkListCopiesModel2.getAutoLocateEntryTitle();
            }
            showLocation(tooFarTitle);
            return;
        }
        if (state instanceof CarFinderViewModel.State.LocationNotFound) {
            CarFinderModel carFinderModel2 = ((CarFinderViewModel.State.LocationNotFound) state).getCarFinderModel();
            if (carFinderModel2 != null && (parkListCopiesModel = carFinderModel2.getParkListCopiesModel()) != null) {
                tooFarTitle = parkListCopiesModel.getTooFarTitle();
            }
            showTooFarAway(tooFarTitle);
        }
    }

    private final void hideParkingInfo() {
        ActionSectionBinding actionSectionBinding;
        GuestParkingInformationBinding guestParkingInformationBinding;
        ConstraintLayout root;
        CarFinderActivity carFinderActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(carFinderActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderActivity");
        carFinderActivityRequireActivity.setHeaderColor();
        CarFinderHubFragmentBinding carFinderHubFragmentBinding = this.binding;
        if (carFinderHubFragmentBinding == null || (actionSectionBinding = carFinderHubFragmentBinding.includeAction) == null || (guestParkingInformationBinding = actionSectionBinding.includeGuestParkingInformation) == null || (root = guestParkingInformationBinding.getRoot()) == null) {
            return;
        }
        root.setVisibility(8);
    }

    private final void init() {
        CarFinderActivity carFinderActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(carFinderActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderActivity");
        carFinderActivityRequireActivity.showHeader();
        CarFinderHubFragmentBinding carFinderHubFragmentBinding = this.binding;
        if (carFinderHubFragmentBinding != null) {
            carFinderHubFragmentBinding.includeAction.actionFindLocation.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CarFinderHubFragment.init$lambda$0$0$0(this.a, view);
                }
            });
        }
        v.F(requireContext(), R.raw.no_location_animation).d(new b0() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.g
            public final void onResult(Object obj) {
                this.a.initialAnimation = (be.j) obj;
            }
        });
        v.F(requireContext(), R.raw.no_location_animation_loop).d(new b0() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.h
            public final void onResult(Object obj) {
                this.a.nextAnimation = (be.j) obj;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0$0$0(CarFinderHubFragment carFinderHubFragment, View view) {
        if (c.c(carFinderHubFragment)) {
            ((CarFinderViewModel) carFinderHubFragment.getViewModel()).onAutoLocation();
        } else {
            c.f(carFinderHubFragment, CarFinderActivity.FTUE_REQUEST_CODE);
        }
    }

    private final void loadObservers() {
        ((CarFinderViewModel) getViewModel()).getCarFinderStatesLiveData().removeObservers(this);
        ((CarFinderViewModel) getViewModel()).getCarFinderStatesLiveData().observe(getViewLifecycleOwner(), new CarFinderHubFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.e
            public final Object invoke(Object obj) {
                return CarFinderHubFragment.loadObservers$lambda$0(this.a, (CarFinderViewModel.State) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$0(CarFinderHubFragment carFinderHubFragment, CarFinderViewModel.State state) throws NoWhenBranchMatchedException {
        carFinderHubFragment.handleState(state);
        return Unit.INSTANCE;
    }

    private final void showActionLoading() {
        CarFinderHubFragmentBinding carFinderHubFragmentBinding = this.binding;
        if (carFinderHubFragmentBinding != null) {
            carFinderHubFragmentBinding.loader.setVisibility(0);
            carFinderHubFragmentBinding.includeAction.getRoot().setAlpha(0.1f);
        }
    }

    private final void showActionSection() {
        CarFinderHubFragmentBinding carFinderHubFragmentBinding = this.binding;
        if (carFinderHubFragmentBinding != null) {
            carFinderHubFragmentBinding.loader.setVisibility(8);
            carFinderHubFragmentBinding.includeAction.getRoot().setAlpha(1.0f);
            carFinderHubFragmentBinding.includeAction.actionImage.u();
        }
    }

    private final void showErrorSection() {
        c.l(this, 0, 0, (p.d) null, 7, (Object) null);
        showActionSection();
    }

    private final void showHub() {
        CarFinderHubFragmentBinding carFinderHubFragmentBinding = this.binding;
        if (carFinderHubFragmentBinding != null) {
            carFinderHubFragmentBinding.loader.setVisibility(8);
            carFinderHubFragmentBinding.loaderTool.setVisibility(8);
            carFinderHubFragmentBinding.hubGroup.setVisibility(0);
        }
    }

    private final void showLearnMore(x finderItem) {
        CarFinderActivity carFinderActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(carFinderActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderActivity");
        carFinderActivityRequireActivity.hideHeader();
        CarFinderNavigationListener carFinderNavigationListener = getCarFinderNavigationListener();
        if (carFinderNavigationListener != null) {
            carFinderNavigationListener.navigateToGuestServicesPage(finderItem);
        }
    }

    private final void showLoading() {
        CarFinderHubFragmentBinding carFinderHubFragmentBinding = this.binding;
        if (carFinderHubFragmentBinding != null) {
            carFinderHubFragmentBinding.loader.setVisibility(0);
            carFinderHubFragmentBinding.loaderTool.setVisibility(0);
            carFinderHubFragmentBinding.hubGroup.setVisibility(8);
        }
    }

    private final void showLocation(String title) {
        showActionSection();
        CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragmentShowAsBottomSheet = CarLocatorBottomSheetDialogFragment.INSTANCE.showAsBottomSheet(title);
        carLocatorBottomSheetDialogFragmentShowAsBottomSheet.setManualFragment(ManualFragment.Companion.newInstance$default(ManualFragment.INSTANCE, false, 1, null));
        carLocatorBottomSheetDialogFragmentShowAsBottomSheet.setCallback(new CarLocatorBottomSheetDialogFragment.CarLocatorBottomSheetCallback() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderHubFragment$showLocation$1$1
            @Override // com.disney.wdpro.transportation.car_finder_ui.manual.CarLocatorBottomSheetDialogFragment.CarLocatorBottomSheetCallback
            public void closeButtonListener() {
                CarFinderHubFragment.access$getViewModel(this.this$0).trackCloseCTAAction();
            }

            @Override // com.disney.wdpro.transportation.car_finder_ui.manual.CarLocatorBottomSheetDialogFragment.CarLocatorBottomSheetCallback
            public void dismissCallback() {
                CarFinderHubFragment.access$getViewModel(this.this$0).trackDismissCTAAction();
            }
        });
        carLocatorBottomSheetDialogFragmentShowAsBottomSheet.show(getChildFragmentManager(), Reflection.getOrCreateKotlinClass(CarLocatorBottomSheetDialogFragment.class).getSimpleName());
    }

    private final void showTooFarAway(String title) {
        showActionSection();
        CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragmentShowAsBottomSheet = CarLocatorBottomSheetDialogFragment.INSTANCE.showAsBottomSheet(title);
        carLocatorBottomSheetDialogFragmentShowAsBottomSheet.setManualFragment(ManualFragment.INSTANCE.newInstance(true));
        carLocatorBottomSheetDialogFragmentShowAsBottomSheet.setCallback(new CarLocatorBottomSheetDialogFragment.CarLocatorBottomSheetCallback() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderHubFragment$showTooFarAway$1$1
            @Override // com.disney.wdpro.transportation.car_finder_ui.manual.CarLocatorBottomSheetDialogFragment.CarLocatorBottomSheetCallback
            public void closeButtonListener() {
                CarFinderHubFragment.access$getViewModel(this.this$0).trackCloseCTAAction();
            }

            @Override // com.disney.wdpro.transportation.car_finder_ui.manual.CarLocatorBottomSheetDialogFragment.CarLocatorBottomSheetCallback
            public void dismissCallback() {
                CarFinderHubFragment.access$getViewModel(this.this$0).trackDismissCTAAction();
            }
        });
        carLocatorBottomSheetDialogFragmentShowAsBottomSheet.show(getChildFragmentManager(), Reflection.getOrCreateKotlinClass(CarLocatorBottomSheetDialogFragment.class).getSimpleName());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void toggleActionDescription(ParkingStatus status, ActionSectionBinding actionSectionBinding) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        if (i == 1) {
            actionSectionBinding.actionDescription.setVisibility(0);
            actionSectionBinding.actionTitle.setVisibility(0);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            actionSectionBinding.actionTitle.setVisibility(8);
            actionSectionBinding.actionDescription.setVisibility(8);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateActionSection(CarFinderModel carFinderModel, SavedParkInformationModel savedParkInformation) throws NoWhenBranchMatchedException {
        CarFinderHubFragment carFinderHubFragment;
        CarFinderHubFragmentBinding carFinderHubFragmentBinding = this.binding;
        if (carFinderHubFragmentBinding != null) {
            ParkingStatus status = carFinderModel.getStatus();
            ActionSectionBinding actionSectionBinding = carFinderHubFragmentBinding.includeAction;
            Intrinsics.checkNotNullExpressionValue(actionSectionBinding, "includeAction");
            FindParkingLocationCopiesModel findParkingLocationCopiesModel = carFinderModel.getFindParkingLocationCopiesModel();
            ParkListCopiesModel parkListCopiesModel = carFinderModel.getParkListCopiesModel();
            carFinderHubFragment = this;
            carFinderHubFragment.fillActionSection(status, actionSectionBinding, findParkingLocationCopiesModel, parkListCopiesModel != null ? parkListCopiesModel.getManualEntryTitle() : null, savedParkInformation, carFinderModel.getTitle());
        } else {
            carFinderHubFragment = this;
        }
        carFinderHubFragment.showActionSection();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        loadObservers();
        init();
        ((CarFinderViewModel) getViewModel()).onLoadHubScreen();
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1000 && resultCode == -1) {
            ((CarFinderViewModel) getViewModel()).startTracking();
            ((CarFinderViewModel) getViewModel()).onAutoLocation();
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        CarFinderHubFragmentBinding carFinderHubFragmentBindingInflate = CarFinderHubFragmentBinding.inflate(getLayoutInflater(), container, false);
        this.binding = carFinderHubFragmentBindingInflate;
        Intrinsics.checkNotNull(carFinderHubFragmentBindingInflate);
        ConstraintLayout root = carFinderHubFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onPause() {
        super/*com.disney.wdpro.commons.f*/.onPause();
        this.isNextAnimation = true;
        ((CarFinderViewModel) getViewModel()).onHubScreenPause();
        ((CarFinderViewModel) getViewModel()).stopTracking();
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        ((CarFinderViewModel) getViewModel()).onHubScreenResume();
        if (c.c(this)) {
            ((CarFinderViewModel) getViewModel()).startTracking();
        }
        activityHeaderFocus();
        com.google.android.material.bottomsheet.b bVarP0 = getChildFragmentManager().p0(Reflection.getOrCreateKotlinClass(CarLocatorBottomSheetDialogFragment.class).getSimpleName());
        if (bVarP0 instanceof com.google.android.material.bottomsheet.b) {
            bVarP0.dismissAllowingStateLoss();
            getChildFragmentManager().r().u(bVarP0).l();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public CarFinderViewModel m86getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (CarFinderViewModel) new u1(rVarRequireActivity, factory).a(CarFinderViewModel.class);
    }
}
