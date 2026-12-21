package com.go.disney.disneycruise.athome.fragment;

import android.content.ComponentCallbacks2;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeCategoryViewModel;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.sdui.view.Template45PageFragment;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ExploreCategoryFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0012H\u0016R$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/ExploreCategoryFragment;", "Lcom/go/disney/disneycruise/sdui/view/Template45PageFragment;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "()V", "categoryPageViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeCategoryViewModel;", "getCategoryPageViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setCategoryPageViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "categoryPageViewModel", "getCategoryPageViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeCategoryViewModel;", "categoryPageViewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "observeViewModels", "navigateWithDeepLink", "deepLink", "", "onNetworkConnectivityLost", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nExploreCategoryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreCategoryFragment.kt\ncom/go/disney/disneycruise/athome/fragment/ExploreCategoryFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,100:1\n11#2,3:101\n14#2:105\n11#3:104\n*S KotlinDebug\n*F\n+ 1 ExploreCategoryFragment.kt\ncom/go/disney/disneycruise/athome/fragment/ExploreCategoryFragment\n*L\n30#1:101,3\n30#1:105\n30#1:104\n*E\n"})
public final class ExploreCategoryFragment extends Template45PageFragment implements DelegateClickEventListener {
    public static final String TAG = "at_home_category_fragment";

    /* JADX INFO: renamed from: categoryPageViewModel$delegate, reason: from kotlin metadata */
    private final Lazy categoryPageViewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.athome.fragment.ExploreCategoryFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return ExploreCategoryFragment.categoryPageViewModel_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public DclViewModelFactory<AtHomeCategoryViewModel> categoryPageViewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry(String str) {
        return INSTANCE.getNavigationEntry(str);
    }

    @JvmStatic
    public static final ExploreCategoryFragment newInstance(String str) {
        return INSTANCE.newInstance(str);
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onNetworkConnectivityLost() {
    }

    public final DclViewModelFactory<AtHomeCategoryViewModel> getCategoryPageViewModelFactory() {
        DclViewModelFactory<AtHomeCategoryViewModel> dclViewModelFactory = this.categoryPageViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("categoryPageViewModelFactory");
        return null;
    }

    public final void setCategoryPageViewModelFactory(DclViewModelFactory<AtHomeCategoryViewModel> dclViewModelFactory) {
        Intrinsics.checkNotNullParameter(dclViewModelFactory, "<set-?>");
        this.categoryPageViewModelFactory = dclViewModelFactory;
    }

    private final AtHomeCategoryViewModel getCategoryPageViewModel() {
        return (AtHomeCategoryViewModel) this.categoryPageViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtHomeCategoryViewModel categoryPageViewModel_delegate$lambda$0(ExploreCategoryFragment exploreCategoryFragment) {
        return (AtHomeCategoryViewModel) ViewModelProviders.of(exploreCategoryFragment, exploreCategoryFragment.getCategoryPageViewModelFactory()).get(AtHomeCategoryViewModel.class);
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template45PageFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        ((AtHomeComponentProvider) application).getAtHomeComponent().inject(this);
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template45PageFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        observeViewModels();
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template45PageFragment
    public void observeViewModels() {
        super.observeViewModels();
        provideViewModel().getDeepLink().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.ExploreCategoryFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                ExploreCategoryFragment.observeViewModels$lambda$2(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModels$lambda$2(ExploreCategoryFragment exploreCategoryFragment, String str) {
        if (str != null) {
            exploreCategoryFragment.navigateWithDeepLink(str);
            exploreCategoryFragment.provideViewModel().resetDeeplink();
        }
    }

    private final void navigateWithDeepLink(String deepLink) {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        DclRouter dclRouterProvideDclRouter = ((AtHomeComponentProvider) application).getAtHomeComponent().provideDclRouter();
        if (getActivity() instanceof NavigationExecutor) {
            NavigationExecutor activity = getActivity();
            Intrinsics.checkNotNull(activity);
            Uri uri = Uri.parse(deepLink);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            activity.navigate((String) null, dclRouterProvideDclRouter.getNavigationEntry(uri));
        }
    }

    /* JADX INFO: compiled from: ExploreCategoryFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J\u0018\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/ExploreCategoryFragment$Companion;", "", "<init>", "()V", "TAG", "", "newInstance", "Lcom/go/disney/disneycruise/athome/fragment/ExploreCategoryFragment;", "presentation", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ ExploreCategoryFragment newInstance$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.newInstance(str);
        }

        @JvmStatic
        public final ExploreCategoryFragment newInstance(String presentation) {
            ExploreCategoryFragment exploreCategoryFragment = new ExploreCategoryFragment();
            exploreCategoryFragment.setArguments(Template45PageFragment.INSTANCE.buildArguments(presentation));
            return exploreCategoryFragment;
        }

        public static /* synthetic */ NavigationEntry getNavigationEntry$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.getNavigationEntry(str);
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(String presentation) {
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(newInstance(presentation)).withContainerId(R.id.fragment_container).withAnimations(Template45PageFragment.INSTANCE.buildCustomAnimation(presentation)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
