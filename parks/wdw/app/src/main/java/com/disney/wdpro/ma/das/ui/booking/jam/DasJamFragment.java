package com.disney.wdpro.ma.das.ui.booking.jam;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamNavData;
import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamScreenConfig;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.das.ui.common.ui.DasFragment;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconKt;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.jam.MAJamSectionDelegateAdapterListener;
import com.disney.wdpro.ma.support.jam.models.MAJamConflictResolution;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 O2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0001OB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010;\u001a\u0002062\b\u0010<\u001a\u0004\u0018\u00010=H\u0002J&\u0010>\u001a\u0004\u0018\u0001082\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010B2\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0006\u0010C\u001a\u000206J\u0010\u0010D\u001a\u0002062\u0006\u0010E\u001a\u00020FH\u0002J\u0010\u0010G\u001a\u0002062\u0006\u0010E\u001a\u00020HH\u0002J\u0016\u0010I\u001a\u0002062\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00030KH\u0016J\u001e\u0010L\u001a\u0002062\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00030K2\u0006\u0010M\u001a\u00020NH\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013j\u0002`\u00168\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b)\u0010*R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b.\u0010/R\u001b\u00101\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b2\u00103¨\u0006P"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamFragment;", "Lcom/disney/wdpro/ma/das/ui/common/ui/DasFragment;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "<init>", "()V", "screenLoaderTag", _UrlKt.FRAGMENT_ENCODE_SET, "getScreenLoaderTag", "()Ljava/lang/String;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel;", "getViewModelFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerFactory;", "getBannerFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "dasDestination", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "getDasDestination$ma_das_ui_release", "()Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "setDasDestination$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;)V", "adapter", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamAdapter;", "getAdapter", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "screenConfig", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;", "getScreenConfig", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;", "screenConfig$delegate", "jamConfig", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamNavData;", "getJamConfig", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamNavData;", "jamConfig$delegate", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel;", "viewModel$delegate", "onViewCreated", _UrlKt.FRAGMENT_ENCODE_SET, "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "announceHeader", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initFlow", "allSetStateContinueAction", "state", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$AllSetState;", "failureStateAction", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamViewModel$UIState$Failure;", "onRemoveSectionClicked", "section", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "onResolveButtonClicked", "resolution", "Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasJamFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasJamFragment.kt\ncom/disney/wdpro/ma/das/ui/booking/jam/DasJamFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,183:1\n9#2,4:184\n10#3,3:188\n13#3:192\n10#4:191\n*S KotlinDebug\n*F\n+ 1 DasJamFragment.kt\ncom/disney/wdpro/ma/das/ui/booking/jam/DasJamFragment\n*L\n69#1:184,4\n76#1:188,3\n76#1:192\n76#1:191\n*E\n"})
public final class DasJamFragment extends DasFragment implements MAJamSectionDelegateAdapterListener<DasJamGuestModel>, MACoreCollectionExtensions {

    @NotNull
    private static final String ARG_JAM_NAV_DATA = "ARG_JAM_NAV_DATA";

    @NotNull
    private static final String SELECTED_PARTY_KEY = "SELECTED_PARTY_KEY";

    @Inject
    public BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory;

    @Inject
    public DasDestination dasDestination;

    @Inject
    public MAViewModelFactory<DasJamViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final String screenLoaderTag = "DasJamLoader";

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.d
        public final Object invoke() {
            return DasJamFragment.adapter_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: screenConfig$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy screenConfig = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.e
        public final Object invoke() {
            return DasJamFragment.screenConfig_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: jamConfig$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy jamConfig = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.f
        public final Object invoke() {
            return DasJamFragment.jamConfig_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.g
        public final Object invoke() {
            return DasJamFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamFragment$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", DasJamFragment.ARG_JAM_NAV_DATA, _UrlKt.FRAGMENT_ENCODE_SET, DasJamFragment.SELECTED_PARTY_KEY, "newInstance", "Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamFragment;", "navData", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamNavData;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DasJamFragment newInstance(@NotNull DasJamNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            Bundle bundle = new Bundle();
            bundle.putParcelable(DasJamFragment.ARG_JAM_NAV_DATA, navData);
            DasJamFragment dasJamFragment = new DasJamFragment();
            dasJamFragment.setArguments(bundle);
            return dasJamFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasJamAdapter adapter_delegate$lambda$0(DasJamFragment dasJamFragment) {
        return new DasJamAdapter(dasJamFragment, dasJamFragment.getRendererFactory(), dasJamFragment.getScreenConfig());
    }

    private final void allSetStateContinueAction(DasJamViewModel.UIState.AllSetState state) {
        getViewModel().onContinueButtonPressed();
        getJamConfig().getNextScreenBundle().putParcelableArrayList(SELECTED_PARTY_KEY, toArrayList(state.getAllSetSection().getPartyMembers()));
    }

    private final void announceHeader(SnowballHeader snowballHeader) {
        AccessibilityManager accessibilityManager;
        View view = getView();
        if (view == null || (accessibilityManager = getAccessibilityManager(view)) == null || !AccessibilityManagerExtensionsKt.isScreenReaderOn(accessibilityManager)) {
            return;
        }
        if (snowballHeader != null) {
            snowballHeader.announceTitleContentDescription();
        }
        if (snowballHeader != null) {
            snowballHeader.focusTitleInAccessibilityMode();
        }
    }

    private final void failureStateAction(DasJamViewModel.UIState.Failure state) {
        BannerFactory.showBannerForMessageType$default(getBannerFactory$ma_das_ui_release(), new DasErrors.General(false, null, 2, null), (Function1) null, 2, (Object) null);
    }

    private final DasJamAdapter getAdapter() {
        return (DasJamAdapter) this.adapter.getValue();
    }

    private final DasJamNavData getJamConfig() {
        return (DasJamNavData) this.jamConfig.getValue();
    }

    private final DasJamScreenConfig getScreenConfig() {
        return (DasJamScreenConfig) this.screenConfig.getValue();
    }

    private final DasJamViewModel getViewModel() {
        return (DasJamViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasJamNavData jamConfig_delegate$lambda$0(DasJamFragment dasJamFragment) {
        Parcelable parcelable;
        Bundle arguments = dasJamFragment.getArguments();
        DasJamNavData dasJamNavData = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_JAM_NAV_DATA, DasJamNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_JAM_NAV_DATA);
                parcelable = (DasJamNavData) (parcelable2 instanceof DasJamNavData ? parcelable2 : null);
            }
            dasJamNavData = (DasJamNavData) parcelable;
        }
        if (dasJamNavData != null) {
            return dasJamNavData;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onViewCreated$lambda$0(SnowballHeader snowballHeader, final DasJamFragment dasJamFragment, HyperionButton hyperionButton, final DasJamViewModel.UIState uIState) throws NoWhenBranchMatchedException {
        if (uIState instanceof DasJamViewModel.UIState.InitialConflictSections) {
            if (snowballHeader != null) {
                snowballHeader.setHeaderTitle(((DasJamViewModel.UIState.InitialConflictSections) uIState).getTitle());
            }
            dasJamFragment.announceHeader(snowballHeader);
            DasJamViewModel.UIState.InitialConflictSections initialConflictSections = (DasJamViewModel.UIState.InitialConflictSections) uIState;
            dasJamFragment.getAdapter().addSections(initialConflictSections.getSections());
            hyperionButton.setText(initialConflictSections.getContinueCTA().getText());
        } else if (uIState instanceof DasJamViewModel.UIState.InitialConflictSectionsWithDeadEnd) {
            if (snowballHeader != null) {
                snowballHeader.setHeaderTitle(((DasJamViewModel.UIState.InitialConflictSectionsWithDeadEnd) uIState).getTitle());
            }
            dasJamFragment.announceHeader(snowballHeader);
            DasJamViewModel.UIState.InitialConflictSectionsWithDeadEnd initialConflictSectionsWithDeadEnd = (DasJamViewModel.UIState.InitialConflictSectionsWithDeadEnd) uIState;
            dasJamFragment.getAdapter().addSections(initialConflictSectionsWithDeadEnd.getSections());
            hyperionButton.setText(initialConflictSectionsWithDeadEnd.getDeadEndCTA().getText());
            hyperionButton.setEnabled(true);
            Intrinsics.checkNotNull(hyperionButton);
            ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.a
                public final Object invoke() {
                    return DasJamFragment.onViewCreated$lambda$0$0(this.a);
                }
            }, 1, (Object) null);
        } else if (uIState instanceof DasJamViewModel.UIState.UpdateSections) {
            dasJamFragment.getAdapter().updateSections(((DasJamViewModel.UIState.UpdateSections) uIState).getSections());
        } else if (uIState instanceof DasJamViewModel.UIState.NoRemainingGuestToContinue) {
            r activity = dasJamFragment.getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        } else if (uIState instanceof DasJamViewModel.UIState.AllSetState) {
            if (snowballHeader != null) {
                snowballHeader.setHeaderTitle(((DasJamViewModel.UIState.AllSetState) uIState).getScreenTitle());
            }
            dasJamFragment.announceHeader(snowballHeader);
            dasJamFragment.getAdapter().updateSections(CollectionsKt.listOf(((DasJamViewModel.UIState.AllSetState) uIState).getAllSetSection()));
            hyperionButton.setEnabled(true);
            Intrinsics.checkNotNull(hyperionButton);
            ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.b
                public final Object invoke() {
                    return DasJamFragment.onViewCreated$lambda$0$1(this.a, uIState);
                }
            }, 1, (Object) null);
        } else {
            if (!(uIState instanceof DasJamViewModel.UIState.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            dasJamFragment.failureStateAction((DasJamViewModel.UIState.Failure) uIState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$0(DasJamFragment dasJamFragment) {
        dasJamFragment.getViewModel().acceptAndCloseClicked();
        r activity = dasJamFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$1(DasJamFragment dasJamFragment, DasJamViewModel.UIState uIState) {
        dasJamFragment.allSetStateContinueAction((DasJamViewModel.UIState.AllSetState) uIState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasJamScreenConfig screenConfig_delegate$lambda$0(DasJamFragment dasJamFragment) {
        return new DasJamScreenConfig(!dasJamFragment.getJamConfig().getPrimaryGuestConflicted(), true, dasJamFragment.getDasDestination$ma_das_ui_release() == DasDestination.HKDL || dasJamFragment.getDasDestination$ma_das_ui_release() == DasDestination.DLR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasJamViewModel viewModel_delegate$lambda$0(DasJamFragment dasJamFragment) {
        return (DasJamViewModel) v1.d(dasJamFragment, dasJamFragment.getViewModelFactory$ma_das_ui_release()).a(DasJamViewModel.class);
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
    public final DasDestination getDasDestination$ma_das_ui_release() {
        DasDestination dasDestination = this.dasDestination;
        if (dasDestination != null) {
            return dasDestination;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dasDestination");
        return null;
    }

    @Override // com.disney.wdpro.ma.das.ui.common.ui.DasFragment
    @NotNull
    protected String getScreenLoaderTag() {
        return this.screenLoaderTag;
    }

    @NotNull
    public final MAViewModelFactory<DasJamViewModel> getViewModelFactory$ma_das_ui_release() {
        MAViewModelFactory<DasJamViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void initFlow() {
        getViewModel().initFlow(getJamConfig(), getScreenConfig());
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.ma_jam_fragment, container, false);
    }

    public void onRemoveSectionClicked(@NotNull MAJamSection<DasJamGuestModel> section) {
        Intrinsics.checkNotNullParameter(section, "section");
        getViewModel().onSectionRemoved(section);
    }

    public void onResolveButtonClicked(@NotNull MAJamSection<DasJamGuestModel> section, @NotNull MAJamConflictResolution resolution) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        com.disney.wdpro.support.activities.f activity = getActivity();
        com.disney.wdpro.support.activities.f fVar = activity instanceof com.disney.wdpro.support.activities.f ? activity : null;
        final SnowballHeader header = fVar != null ? MANavigationIconKt.getHeader(fVar) : null;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.recycler_container);
        final HyperionButton hyperionButtonFindViewById = view.findViewById(R.id.jam_continue);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        recyclerViewFindViewById.setAdapter(getAdapter());
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new DasJamFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.c
            public final Object invoke(Object obj) {
                return DasJamFragment.onViewCreated$lambda$0(header, this, hyperionButtonFindViewById, (DasJamViewModel.UIState) obj);
            }
        }));
        initFlow();
    }

    public final void setBannerFactory$ma_das_ui_release(@NotNull BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setDasDestination$ma_das_ui_release(@NotNull DasDestination dasDestination) {
        Intrinsics.checkNotNullParameter(dasDestination, "<set-?>");
        this.dasDestination = dasDestination;
    }

    public final void setViewModelFactory$ma_das_ui_release(@NotNull MAViewModelFactory<DasJamViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    @NotNull
    public /* bridge */ <T> ArrayList<T> toArrayList(@NotNull Collection<? extends T> collection) {
        return super.toArrayList(collection);
    }

    @NotNull
    public /* bridge */ <K, T, R> Map<K, R> transformMapValue(@NotNull Map<K, ? extends T> map, @NotNull Function1<? super T, ? extends R> function1) {
        return super.transformMapValue(map, function1);
    }

    @NotNull
    public /* bridge */ <T> List<T> update(@NotNull List<? extends T> list, @NotNull Function1<? super T, Boolean> function1, @NotNull Function1<? super T, ? extends T> function2) {
        return super.update(list, function1, function2);
    }
}
