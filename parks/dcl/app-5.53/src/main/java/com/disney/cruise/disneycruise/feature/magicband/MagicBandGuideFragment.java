package com.disney.cruise.disneycruise.feature.magicband;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.SparseArrayCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.feature.magicband.di.MagicBandGuideModule;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.CategorySeeAllDA;
import com.go.disney.disneycruise.common.adapter.GroupedListViewDA;
import com.go.disney.disneycruise.common.adapter.InlineVideoPlayerDA;
import com.go.disney.disneycruise.common.adapter.LoaderBorderRoundedDA;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewDA;
import com.go.disney.disneycruise.common.adapter.RichTextViewDA;
import com.go.disney.disneycruise.common.adapter.SmallCardDA;
import com.go.disney.disneycruise.common.adapter.TitleDA;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.view.CommonLottieView;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.data.magicband.MagicBandGuideApiRepository;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenScreenState;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.RichTextStyles;
import com.google.android.material.appbar.AppBarLayout;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MagicBandGuideFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 M2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001MB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00062\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0019\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b,\u0010!J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\u0006H\u0014¢\u0006\u0004\b.\u0010\u0005J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\u0005J\u0019\u00103\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b5\u00104J\u0019\u00107\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b7\u0010\u001bR(\u0010:\u001a\b\u0012\u0004\u0012\u000209088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010G\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010JR\u0016\u0010L\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010J¨\u0006N"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/magicband/MagicBandGuideFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "Lcom/disney/cruise/disneycruise/feature/magicband/Template415Adapter$DelegateListener;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "<init>", "()V", "", "disableScrollingTemporarily", "clearView", "observeViewModels", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;", "screenState", "handleScreenState", "(Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;)V", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "header", "buildHeader", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;)V", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "sections", "buildSections", "(Ljava/util/List;)V", "setupRecyclerView", "", "deepLink", "navigateWithDeepLink", "(Ljava/lang/String;)V", "localAction", "openInBrowser", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onResume", "trackState", "onBackPressed", "onErrorBannerRetry", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "action", "onListItemEvent", "(Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "onPreviewVideoEvent", Constants.BRAZE_WEBVIEW_URL_EXTRA, "onHyperlinkClicked", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/disney/cruise/disneycruise/feature/magicband/MagicBandGuideViewModel;", "magicbandGuideViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getMagicbandGuideViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setMagicbandGuideViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "Lcom/disney/cruise/disneycruise/feature/magicband/Template415Adapter;", "contentAdapter", "Lcom/disney/cruise/disneycruise/feature/magicband/Template415Adapter;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/cruise/disneycruise/feature/magicband/MagicBandGuideViewModel;", "viewModel", "", "canScrollVertically", "Z", "isLoading", "hasSavedState", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMagicBandGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagicBandGuideFragment.kt\ncom/disney/cruise/disneycruise/feature/magicband/MagicBandGuideFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n11#2,3:302\n14#2:306\n11#3:305\n1#4:307\n*S KotlinDebug\n*F\n+ 1 MagicBandGuideFragment.kt\ncom/disney/cruise/disneycruise/feature/magicband/MagicBandGuideFragment\n*L\n62#1:302,3\n62#1:306\n62#1:305\n*E\n"})
public final class MagicBandGuideFragment extends BaseFragment implements Template415Adapter.DelegateListener, OnHyperlinkClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Template415Adapter contentAdapter;
    private boolean hasSavedState;
    private boolean isLoading;

    @Inject
    public DclViewModelFactory<MagicBandGuideViewModel> magicbandGuideViewModelFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return MagicBandGuideFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private boolean canScrollVertically = true;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry() {
        return INSTANCE.getNavigationEntry();
    }

    public void onHyperlinkClicked(String url) {
    }

    protected void trackState() {
    }

    public final DclViewModelFactory<MagicBandGuideViewModel> getMagicbandGuideViewModelFactory() {
        DclViewModelFactory<MagicBandGuideViewModel> dclViewModelFactory = this.magicbandGuideViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("magicbandGuideViewModelFactory");
        return null;
    }

    private final MagicBandGuideViewModel getViewModel() {
        return (MagicBandGuideViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MagicBandGuideViewModel viewModel_delegate$lambda$0(MagicBandGuideFragment magicBandGuideFragment) {
        return (MagicBandGuideViewModel) ViewModelProviders.of(magicBandGuideFragment, magicBandGuideFragment.getMagicbandGuideViewModelFactory()).get(MagicBandGuideViewModel.class);
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        DclApplication dclApplication = (DclApplication) application;
        DclOnBoardAuthenticationComponent dclOnBoardAuthenticationComponent = dclApplication.getDclOnBoardAuthenticationComponent();
        MagicBandGuideApiRepository magicBandGuideApiRepositoryProvideMagicBandGuideApiRepository = dclApplication.getDclOnBoardCommonsComponent().provideMagicBandGuideApiRepository();
        Intrinsics.checkNotNullExpressionValue(magicBandGuideApiRepositoryProvideMagicBandGuideApiRepository, "provideMagicBandGuideApiRepository(...)");
        ResourceProvider resourceProviderProvideResourcesProvider = dclApplication.getDclCommonsComponent().provideResourcesProvider();
        Intrinsics.checkNotNullExpressionValue(resourceProviderProvideResourcesProvider, "provideResourcesProvider(...)");
        dclOnBoardAuthenticationComponent.plus(new MagicBandGuideModule(magicBandGuideApiRepositoryProvideMagicBandGuideApiRepository, resourceProviderProvideResourcesProvider)).inject(this);
        this.contentAdapter = new Template415Adapter(this);
        Template415Adapter template415Adapter = null;
        SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat = new SparseArrayCompat<>(0, 1, (DefaultConstructorMarker) null);
        Template415Adapter template415Adapter2 = this.contentAdapter;
        if (template415Adapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            template415Adapter2 = null;
        }
        sparseArrayCompat.put(164, new CategorySeeAllDA(template415Adapter2));
        Template415Adapter template415Adapter3 = this.contentAdapter;
        if (template415Adapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            template415Adapter3 = null;
        }
        sparseArrayCompat.put(142, new InlineVideoPlayerDA(template415Adapter3));
        sparseArrayCompat.put(158, new RichTextViewDA(this, (RichTextStyles) null, 2, (DefaultConstructorMarker) null));
        sparseArrayCompat.put(118, new BlankSpaceDelegate());
        sparseArrayCompat.put(165, new TitleDA());
        sparseArrayCompat.put(182, new GroupedListViewDA());
        Template415Adapter template415Adapter4 = this.contentAdapter;
        if (template415Adapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            template415Adapter4 = null;
        }
        sparseArrayCompat.put(171, new SmallCardDA(template415Adapter4));
        sparseArrayCompat.put(131, new MessageWithIconViewDA());
        sparseArrayCompat.put(154, new LoaderBorderRoundedDA());
        Template415Adapter template415Adapter5 = this.contentAdapter;
        if (template415Adapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        } else {
            template415Adapter = template415Adapter5;
        }
        template415Adapter.registerDelegates(sparseArrayCompat);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_magic_band_guide, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        if (Build.VERSION.SDK_INT >= 36) {
            ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment$$ExternalSyntheticLambda4
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    return MagicBandGuideFragment.onViewCreated$lambda$1(view2, windowInsetsCompat);
                }
            });
            view.setBackgroundColor(-1);
        }
        view.findViewById(R$id.cardMagicBandGuideHeader).setPlaceholderImage(R.drawable.ship_placeholder_4_by_3);
        ((TextView) view.findViewById(R$id.whiteCloseButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MagicBandGuideFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
        setupRecyclerView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onViewCreated$lambda$1(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), insets.top, view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(MagicBandGuideFragment magicBandGuideFragment, View view) {
        magicBandGuideFragment.requireActivity().onBackPressed();
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        observeViewModels();
        getViewModel().retrieveData(false, this.hasSavedState);
    }

    public void onResume() {
        super.onResume();
        disableScrollingTemporarily();
    }

    private final void disableScrollingTemporarily() {
        this.canScrollVertically = false;
        new CountDownTimer() { // from class: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment$disableScrollingTemporarily$timer$1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }

            {
                super(500L, 500L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (this.this$0.isLoading) {
                    return;
                }
                this.this$0.canScrollVertically = true;
            }
        }.start();
    }

    private final void clearView() {
        hideServiceErrorBanner();
        Template415Adapter template415Adapter = this.contentAdapter;
        if (template415Adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            template415Adapter = null;
        }
        template415Adapter.clearItemsAndNotify();
    }

    private final void observeViewModels() {
        getViewModel().getScreenStateLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.handleScreenState((GenericServiceDrivenScreenState) obj);
            }
        });
        getViewModel().getDeepLink().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                MagicBandGuideFragment.observeViewModels$lambda$5(this.f$0, (String) obj);
            }
        });
        getViewModel().getLocalAction().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                MagicBandGuideFragment.observeViewModels$lambda$7(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModels$lambda$5(MagicBandGuideFragment magicBandGuideFragment, String str) {
        if (str != null) {
            magicBandGuideFragment.navigateWithDeepLink(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModels$lambda$7(MagicBandGuideFragment magicBandGuideFragment, String str) {
        if (str != null) {
            magicBandGuideFragment.openInBrowser(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenState(GenericServiceDrivenScreenState screenState) {
        TextView textView;
        AppBarLayout appBarLayoutFindViewById;
        this.canScrollVertically = false;
        this.isLoading = false;
        if (screenState != null) {
            if (screenState instanceof GenericServiceDrivenScreenState.Success) {
                this.canScrollVertically = true;
                this.hasSavedState = true;
                GenericServiceDrivenScreenState.Success success = (GenericServiceDrivenScreenState.Success) screenState;
                buildHeader(success.getHeader());
                buildSections(success.getSections());
                return;
            }
            Template415Adapter template415Adapter = null;
            if (screenState instanceof GenericServiceDrivenScreenState.Loading) {
                this.isLoading = true;
                View view = getView();
                if (view != null && (appBarLayoutFindViewById = view.findViewById(R$id.magicBandGuideAppBarLayout)) != null) {
                    appBarLayoutFindViewById.setContentDescription(getString(R$string.landing_page_placeholder_accessibility));
                }
                Template415Adapter template415Adapter2 = this.contentAdapter;
                if (template415Adapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    template415Adapter = template415Adapter2;
                }
                template415Adapter.setData(((GenericServiceDrivenScreenState.Loading) screenState).getSections());
                return;
            }
            if (screenState instanceof GenericServiceDrivenScreenState.Error) {
                View view2 = getView();
                if (view2 != null && (textView = (TextView) view2.findViewById(R$id.whiteCloseButton)) != null) {
                    textView.setVisibility(0);
                }
                Template415Adapter template415Adapter3 = this.contentAdapter;
                if (template415Adapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    template415Adapter = template415Adapter3;
                }
                template415Adapter.setData(((GenericServiceDrivenScreenState.Error) screenState).getSections());
                showGeneralServiceErrorBanner(true);
                return;
            }
            if (!(screenState instanceof GenericServiceDrivenScreenState.ClearView)) {
                throw new NoWhenBranchMatchedException();
            }
            clearView();
        }
    }

    private final void buildHeader(Template210 header) {
        Media media;
        View view;
        CommonLottieView commonLottieViewFindViewById;
        CommonLottieView commonLottieViewFindViewById2;
        View view2 = getView();
        if (view2 != null && (commonLottieViewFindViewById2 = view2.findViewById(R$id.cardMagicBandGuideHeader)) != null) {
            commonLottieViewFindViewById2.setImportantForAccessibility(4);
        }
        if (header == null || (media = header.getMedia()) == null || media.getMediaPath() == null || (view = getView()) == null || (commonLottieViewFindViewById = view.findViewById(R$id.cardMagicBandGuideHeader)) == null) {
            return;
        }
        RecyclerViewType rm = GenericSectionsMapperUtilsKt.toRM(header);
        Intrinsics.checkNotNull(rm);
        commonLottieViewFindViewById.render(rm);
    }

    private final void buildSections(List<? extends RecyclerViewType> sections) {
        if (sections != null) {
            Template415Adapter template415Adapter = this.contentAdapter;
            if (template415Adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                template415Adapter = null;
            }
            template415Adapter.setData(sections);
        }
    }

    public void onBackPressed() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onBackPressed();
        getViewModel().onBackPressed();
    }

    private final void setupRecyclerView() {
        RecyclerView recyclerViewFindViewById;
        View view = getView();
        if (view == null || (recyclerViewFindViewById = view.findViewById(R$id.magicBandContent)) == null) {
            return;
        }
        final Context contextRequireContext = requireContext();
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(contextRequireContext) { // from class: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment$setupRecyclerView$1$1
            public boolean canScrollVertically() {
                return this.this$0.canScrollVertically;
            }
        });
        Template415Adapter template415Adapter = this.contentAdapter;
        if (template415Adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            template415Adapter = null;
        }
        recyclerViewFindViewById.setAdapter(template415Adapter);
    }

    private final void navigateWithDeepLink(String deepLink) {
        DclOnBoardCommonsComponentProvider application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        OnBoardDclRouter onBoardDclRouterProvideOnBoardDclRouter = application.getDclOnBoardCommonsComponent().provideOnBoardDclRouter();
        if (getActivity() instanceof NavigationExecutor) {
            NavigationExecutor activity = getActivity();
            Intrinsics.checkNotNull(activity);
            Uri uri = Uri.parse(deepLink);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            activity.navigate(null, onBoardDclRouterProvideOnBoardDclRouter.getNavigationEntry(uri));
        }
    }

    private final void openInBrowser(String localAction) {
        Utils.openInBrowserDialog(localAction, getContext());
    }

    public void onErrorBannerRetry() {
        MagicBandGuideViewModel.retrieveData$default(getViewModel(), false, false, 3, null);
    }

    /* JADX INFO: compiled from: MagicBandGuideFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\f\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/magicband/MagicBandGuideFragment$Companion;", "", "<init>", "()V", "TIME_TO_ALLOW_VERTICAL_SCROLL_IN_MILLIS", "", "newInstance", "Lcom/disney/cruise/disneycruise/feature/magicband/MagicBandGuideFragment;", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final MagicBandGuideFragment newInstance() {
            MagicBandGuideFragment magicBandGuideFragment = new MagicBandGuideFragment();
            magicBandGuideFragment.setArguments(new Bundle());
            return magicBandGuideFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry() {
            NavigationEntry<Fragment> navigationEntryBuild2 = new FragmentNavigationEntry.Builder(newInstance()).withContainerId(R.id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
            Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "build(...)");
            return navigationEntryBuild2;
        }
    }

    @Override // com.disney.cruise.disneycruise.feature.magicband.Template415Adapter.DelegateListener
    public void onListItemEvent(ActionEvent action) {
        getViewModel().onActionEvent(action);
    }

    @Override // com.disney.cruise.disneycruise.feature.magicband.Template415Adapter.DelegateListener
    public void onPreviewVideoEvent(ActionEvent action) {
        getViewModel().onActionEvent(action);
    }
}
