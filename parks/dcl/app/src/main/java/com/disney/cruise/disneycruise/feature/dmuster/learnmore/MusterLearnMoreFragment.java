package com.disney.cruise.disneycruise.feature.dmuster.learnmore;

import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillModule;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment;
import com.go.disney.disneycruise.sdui.viewmodel.GenericServiceDrivenViewModel;
import com.go.disney.disneycruise.util.ResourceProvider;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MusterLearnMoreFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0018\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreFragment;", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/go/disney/disneycruise/sdui/viewmodel/GenericServiceDrivenViewModel;", "provideViewModel", "()Lcom/go/disney/disneycruise/sdui/viewmodel/GenericServiceDrivenViewModel;", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreViewModel;", "viewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "learnMoreViewModel$delegate", "Lkotlin/Lazy;", "getLearnMoreViewModel", "()Lcom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreViewModel;", "learnMoreViewModel", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMusterLearnMoreFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusterLearnMoreFragment.kt\ncom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,64:1\n11#2,3:65\n14#2:69\n11#3:68\n*S KotlinDebug\n*F\n+ 1 MusterLearnMoreFragment.kt\ncom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreFragment\n*L\n27#1:65,3\n27#1:69\n27#1:68\n*E\n"})
public final class MusterLearnMoreFragment extends GenericServiceDrivenFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: learnMoreViewModel$delegate, reason: from kotlin metadata */
    private final Lazy learnMoreViewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.disney.cruise.disneycruise.feature.dmuster.learnmore.MusterLearnMoreFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MusterLearnMoreFragment.learnMoreViewModel_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public DclViewModelFactory<MusterLearnMoreViewModel> viewModelFactory;

    @JvmStatic
    public static final NavigationEntry<?> getLearnMoreNavigationEntry(String str, String str2) {
        return INSTANCE.getLearnMoreNavigationEntry(str, str2);
    }

    public final DclViewModelFactory<MusterLearnMoreViewModel> getViewModelFactory() {
        DclViewModelFactory<MusterLearnMoreViewModel> dclViewModelFactory = this.viewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    private final MusterLearnMoreViewModel getLearnMoreViewModel() {
        return (MusterLearnMoreViewModel) this.learnMoreViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MusterLearnMoreViewModel learnMoreViewModel_delegate$lambda$0(MusterLearnMoreFragment musterLearnMoreFragment) {
        return (MusterLearnMoreViewModel) ViewModelProviders.of(musterLearnMoreFragment, musterLearnMoreFragment.getViewModelFactory()).get(MusterLearnMoreViewModel.class);
    }

    @Override // com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        DclApplication dclApplication = (DclApplication) application;
        DclOnBoardAuthenticationComponent dclOnBoardAuthenticationComponent = dclApplication.getDclOnBoardAuthenticationComponent();
        MusterDrillManager musterDrillManagerProvideMusterDrillManager = dclApplication.getDclOnBoardCommonsComponent().provideMusterDrillManager();
        Intrinsics.checkNotNullExpressionValue(musterDrillManagerProvideMusterDrillManager, "provideMusterDrillManager(...)");
        OnBoardDclRouter onBoardDclRouterProvideOnBoardDclRouter = dclApplication.getDclOnBoardCommonsComponent().provideOnBoardDclRouter();
        Intrinsics.checkNotNullExpressionValue(onBoardDclRouterProvideOnBoardDclRouter, "provideOnBoardDclRouter(...)");
        ResourceProvider resourceProviderProvideResourcesProvider = dclApplication.getDclCommonsComponent().provideResourcesProvider();
        Intrinsics.checkNotNullExpressionValue(resourceProviderProvideResourcesProvider, "provideResourcesProvider(...)");
        AppFlowControlPreferences appFlowControlPreferences = AppFlowControlPreferences.getInstance();
        Intrinsics.checkNotNullExpressionValue(appFlowControlPreferences, "getInstance(...)");
        dclOnBoardAuthenticationComponent.plus(new MusterDrillModule(musterDrillManagerProvideMusterDrillManager, onBoardDclRouterProvideOnBoardDclRouter, resourceProviderProvideResourcesProvider, appFlowControlPreferences)).inject(this);
        super.onCreate(savedInstanceState);
    }

    @Override // com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment
    public GenericServiceDrivenViewModel provideViewModel() {
        return getLearnMoreViewModel();
    }

    /* JADX INFO: compiled from: MusterLearnMoreFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007J \u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreFragment$Companion;", "", "<init>", "()V", "newLearnMoreInstance", "Lcom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreFragment;", GenericServiceDrivenFragment.ARG_JSON, "", "presentation", "getLearnMoreNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MusterLearnMoreFragment newLearnMoreInstance(String jsonContent, String presentation) {
            Intrinsics.checkNotNullParameter(jsonContent, "jsonContent");
            MusterLearnMoreFragment musterLearnMoreFragment = new MusterLearnMoreFragment();
            musterLearnMoreFragment.setArguments(GenericServiceDrivenFragment.INSTANCE.buildArguments(jsonContent, presentation));
            return musterLearnMoreFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getLearnMoreNavigationEntry(String jsonContent, String presentation) {
            Intrinsics.checkNotNullParameter(jsonContent, "jsonContent");
            NavigationEntry<Fragment> navigationEntryBuild2 = new FragmentNavigationEntry.Builder(newLearnMoreInstance(jsonContent, presentation)).withContainerId(R$id.fragment_container).withAnimations(GenericServiceDrivenFragment.INSTANCE.buildCustomAnimation(presentation)).build2();
            Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "build(...)");
            return navigationEntryBuild2;
        }
    }
}
