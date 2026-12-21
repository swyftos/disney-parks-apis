package com.go.disney.disneycruise.sdui.view;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.SparseArrayCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.CardCarouselDA;
import com.go.disney.disneycruise.common.adapter.CardTitleSubtitleViewDA;
import com.go.disney.disneycruise.common.adapter.CategorySeeAllDA;
import com.go.disney.disneycruise.common.adapter.CommonCtaDA;
import com.go.disney.disneycruise.common.adapter.CommonGridDA;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorDA;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorFixedSpacingDA;
import com.go.disney.disneycruise.common.adapter.CommonImageViewDA;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import com.go.disney.disneycruise.common.adapter.FeaturedContentCardDA;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.MusterDrillTitleStatusDescriptionDA;
import com.go.disney.disneycruise.common.adapter.MusterMoreInfoDA;
import com.go.disney.disneycruise.common.adapter.MusterStationDescriptionCardDA;
import com.go.disney.disneycruise.common.adapter.NavigationButtonDA;
import com.go.disney.disneycruise.common.adapter.SeparatorDA;
import com.go.disney.disneycruise.common.adapter.TitleBulletListDA;
import com.go.disney.disneycruise.common.adapter.TitleDA;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.home.bookables.adapter.BookableSectionDelegate;
import com.go.disney.disneycruise.home.bookables.adapter.BookableTileDelegate;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.sdui.viewmodel.Template45PageViewModel;
import com.go.disney.disneycruise.widget.adapter.ViewType;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Template45PageFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0017\u0018\u0000 :2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001:B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J&\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020 H\u0002J\u0012\u0010(\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010)\u001a\u00020\bH\u0016J\b\u0010*\u001a\u00020\u001cH\u0016J\u0012\u0010+\u001a\u00020\u001c2\b\u0010,\u001a\u0004\u0018\u00010-H\u0002J\b\u0010.\u001a\u00020\u001cH\u0002J\b\u0010/\u001a\u00020\u001cH\u0002J\b\u00100\u001a\u00020\u001cH\u0002J\b\u00101\u001a\u00020\u001cH\u0016J\b\u00102\u001a\u00020\u001cH\u0002J\u001a\u00103\u001a\u00020\u001c2\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u001a\u00108\u001a\u00020\u001c2\u0006\u00104\u001a\u0002052\b\u00109\u001a\u0004\u0018\u000107H\u0016R$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template45PageFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateCarouselEventListener;", "<init>", "()V", "template45ViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/go/disney/disneycruise/sdui/viewmodel/Template45PageViewModel;", "getTemplate45ViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setTemplate45ViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "viewModel", "getViewModel", "()Lcom/go/disney/disneycruise/sdui/viewmodel/Template45PageViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "contentAdapter", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;", "isStackPresentation", "", "title", "Landroid/widget/TextView;", "btnClose", "sectionsContent", "Landroidx/recyclerview/widget/RecyclerView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setupViews", "onActivityCreated", "provideViewModel", "observeViewModels", "handleScreenState", "screenState", "Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState;", "setupContentAdapter", "setUpAccessibilityAfterScreenState", "setupCloseButton", "onBackPressed", "setupRecyclerView", "onClickEvent", "actionEventId", "", OnBoardMetricsAnalyticsConstants.ACTION, "", "onItemVisibleEvent", "analytics", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nTemplate45PageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Template45PageFragment.kt\ncom/go/disney/disneycruise/sdui/view/Template45PageFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,283:1\n11#2,3:284\n14#2:288\n11#3:287\n*S KotlinDebug\n*F\n+ 1 Template45PageFragment.kt\ncom/go/disney/disneycruise/sdui/view/Template45PageFragment\n*L\n69#1:284,3\n69#1:288\n69#1:287\n*E\n"})
public class Template45PageFragment extends DclFragment implements DelegateClickEventListener, DelegateCarouselEventListener {
    private static final String ARG_PRESENTATION = "presentation";
    private TextView btnClose;
    private GenericServiceDrivenAdapter contentAdapter;
    private boolean isStackPresentation;
    private RecyclerView sectionsContent;

    @Inject
    public DclViewModelFactory<Template45PageViewModel> template45ViewModelFactory;
    private TextView title;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.sdui.view.Template45PageFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return Template45PageFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry(String str) {
        return INSTANCE.getNavigationEntry(str);
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onItemVisibleEvent(int actionEventId, Object analytics) {
    }

    public final DclViewModelFactory<Template45PageViewModel> getTemplate45ViewModelFactory() {
        DclViewModelFactory<Template45PageViewModel> dclViewModelFactory = this.template45ViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("template45ViewModelFactory");
        return null;
    }

    public final void setTemplate45ViewModelFactory(DclViewModelFactory<Template45PageViewModel> dclViewModelFactory) {
        Intrinsics.checkNotNullParameter(dclViewModelFactory, "<set-?>");
        this.template45ViewModelFactory = dclViewModelFactory;
    }

    private final Template45PageViewModel getViewModel() {
        return (Template45PageViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Template45PageViewModel viewModel_delegate$lambda$0(Template45PageFragment template45PageFragment) {
        return (Template45PageViewModel) ViewModelProviders.of(template45PageFragment, template45PageFragment.getTemplate45ViewModelFactory()).get(Template45PageViewModel.class);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        ((DclCommonsComponentProvider) application).getDclCommonsComponent().inject(this);
        setupContentAdapter();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_template45_page, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViews(view);
        setupCloseButton();
        setupRecyclerView();
    }

    private final void setupViews(View view) {
        this.title = (TextView) view.findViewById(R$id.title);
        this.btnClose = (TextView) view.findViewById(R$id.btnClose);
        this.sectionsContent = view.findViewById(R$id.sectionsContent);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        observeViewModels();
        getViewModel().init();
    }

    public Template45PageViewModel provideViewModel() {
        return getViewModel();
    }

    public void observeViewModels() {
        getViewModel().getScreenStateLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.sdui.view.Template45PageFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.handleScreenState((Template45PageScreenState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenState(Template45PageScreenState screenState) {
        if (screenState != null) {
            GenericServiceDrivenAdapter genericServiceDrivenAdapter = null;
            if (screenState instanceof Template45PageScreenState.Loading) {
                GenericServiceDrivenAdapter genericServiceDrivenAdapter2 = this.contentAdapter;
                if (genericServiceDrivenAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    genericServiceDrivenAdapter = genericServiceDrivenAdapter2;
                }
                genericServiceDrivenAdapter.setData(((Template45PageScreenState.Loading) screenState).getSections());
                showContentLoadingDialog(R$string.loading_ellipsis);
                return;
            }
            if (screenState instanceof Template45PageScreenState.Success) {
                GenericServiceDrivenAdapter genericServiceDrivenAdapter3 = this.contentAdapter;
                if (genericServiceDrivenAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    genericServiceDrivenAdapter = genericServiceDrivenAdapter3;
                }
                Template45PageScreenState.Success success = (Template45PageScreenState.Success) screenState;
                genericServiceDrivenAdapter.setData(success.getSections());
                TextView textView = this.title;
                if (textView != null) {
                    textView.setText(success.getTitle());
                }
                hideContentLoadingDialog();
                setUpAccessibilityAfterScreenState();
                return;
            }
            if (screenState instanceof Template45PageScreenState.Error) {
                GenericServiceDrivenAdapter genericServiceDrivenAdapter4 = this.contentAdapter;
                if (genericServiceDrivenAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    genericServiceDrivenAdapter = genericServiceDrivenAdapter4;
                }
                genericServiceDrivenAdapter.setData(((Template45PageScreenState.Error) screenState).getSections());
                hideContentLoadingDialog();
                showGeneralServiceErrorBanner();
            }
        }
    }

    private final void setupContentAdapter() {
        this.contentAdapter = new GenericServiceDrivenAdapter();
        GenericServiceDrivenAdapter genericServiceDrivenAdapter = null;
        SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat = new SparseArrayCompat<>(0, 1, (DefaultConstructorMarker) null);
        sparseArrayCompat.put(ViewType.EMPTY_SPACE.ordinal(), new BlankSpaceDelegate());
        int iOrdinal = ViewType.SHIP_ANIMATION_HEADER.ordinal();
        GenericServiceDrivenAdapter genericServiceDrivenAdapter2 = this.contentAdapter;
        if (genericServiceDrivenAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            genericServiceDrivenAdapter2 = null;
        }
        sparseArrayCompat.put(iOrdinal, new HeaderHomeSectionDA(genericServiceDrivenAdapter2));
        int iOrdinal2 = ViewType.BOOKABLE_SECTION_DASHBOARD.ordinal();
        GenericServiceDrivenAdapter genericServiceDrivenAdapter3 = this.contentAdapter;
        if (genericServiceDrivenAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            genericServiceDrivenAdapter3 = null;
        }
        sparseArrayCompat.put(iOrdinal2, new BookableSectionDelegate(genericServiceDrivenAdapter3));
        sparseArrayCompat.put(120, new CommonCtaDA());
        GenericServiceDrivenAdapter genericServiceDrivenAdapter4 = this.contentAdapter;
        if (genericServiceDrivenAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            genericServiceDrivenAdapter4 = null;
        }
        sparseArrayCompat.put(106, new CommonLottieViewDA(genericServiceDrivenAdapter4));
        sparseArrayCompat.put(117, new CardTitleSubtitleViewDA());
        sparseArrayCompat.put(125, new CommonImageViewDA());
        sparseArrayCompat.put(ViewType.BOOKABLE_TILE_ITEM.ordinal(), new BookableTileDelegate());
        sparseArrayCompat.put(156, new CommonHorizontalSeparatorDA());
        sparseArrayCompat.put(157, new CommonHorizontalSeparatorFixedSpacingDA());
        sparseArrayCompat.put(101, new FeaturedListItemCtaDA(null, 1, null));
        GenericServiceDrivenAdapter genericServiceDrivenAdapter5 = this.contentAdapter;
        if (genericServiceDrivenAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            genericServiceDrivenAdapter5 = null;
        }
        sparseArrayCompat.put(100, new ListItemCtaDA(genericServiceDrivenAdapter5, this));
        sparseArrayCompat.put(135, new MusterStationDescriptionCardDA(this));
        sparseArrayCompat.put(136, new MusterDrillTitleStatusDescriptionDA());
        sparseArrayCompat.put(118, new BlankSpaceDelegate());
        sparseArrayCompat.put(141, new MusterMoreInfoDA());
        sparseArrayCompat.put(149, new TitleBulletListDA());
        sparseArrayCompat.put(155, new CommonGridDA(sparseArrayCompat));
        sparseArrayCompat.put(165, new TitleDA());
        sparseArrayCompat.put(164, new CategorySeeAllDA(this));
        sparseArrayCompat.put(163, new FeaturedContentCardDA(this));
        sparseArrayCompat.put(162, new CardCarouselDA(this));
        sparseArrayCompat.put(168, new NavigationButtonDA(this));
        sparseArrayCompat.put(170, new SeparatorDA());
        GenericServiceDrivenAdapter genericServiceDrivenAdapter6 = this.contentAdapter;
        if (genericServiceDrivenAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        } else {
            genericServiceDrivenAdapter = genericServiceDrivenAdapter6;
        }
        genericServiceDrivenAdapter.registerDelegates(sparseArrayCompat);
    }

    private final void setUpAccessibilityAfterScreenState() {
        RecyclerView recyclerView = this.sectionsContent;
        if (recyclerView != null) {
            recyclerView.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.sdui.view.Template45PageFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    Template45PageFragment.setUpAccessibilityAfterScreenState$lambda$4(this.f$0);
                }
            }, 250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpAccessibilityAfterScreenState$lambda$4(Template45PageFragment template45PageFragment) {
        RecyclerView recyclerView;
        if (template45PageFragment.isStackPresentation || (recyclerView = template45PageFragment.sectionsContent) == null) {
            return;
        }
        if ((recyclerView != null ? recyclerView.getChildAt(0) : null) != null) {
            RecyclerView recyclerView2 = template45PageFragment.sectionsContent;
            View childAt = recyclerView2 != null ? recyclerView2.getChildAt(0) : null;
            if (childAt != null) {
                template45PageFragment.focusOnViewForAccessibility(childAt, 0L);
            }
        }
    }

    private final void setupCloseButton() {
        TextView textView;
        TextView textView2 = this.btnClose;
        if (textView2 != null) {
            textView2.setVisibility(0);
            focusOnViewForAccessibility(textView2, 250L);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.sdui.view.Template45PageFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onBackPressed();
                }
            });
            if (this.isStackPresentation || (textView = this.btnClose) == null) {
                return;
            }
            textView.setText(getString(R$string.peptasia_left_arrow_icon));
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.app.navigation.BackPressHandler
    public void onBackPressed() {
        FragmentManager supportFragmentManager;
        super.onBackPressed();
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.popBackStack();
        }
        getViewModel().onBackPressed();
    }

    private final void setupRecyclerView() {
        RecyclerView recyclerView = this.sectionsContent;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            RecyclerView.Adapter adapter = this.contentAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                adapter = null;
            }
            recyclerView.setAdapter(adapter);
        }
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener, com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onClickEvent(int actionEventId, Object action) {
        getViewModel().handleAction(action instanceof Template414 ? (Template414) action : null);
    }

    /* JADX INFO: compiled from: Template45PageFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template45PageFragment$Companion;", "", "<init>", "()V", "ARG_PRESENTATION", "", "buildCustomAnimation", "Lcom/disney/wdpro/aligator/NavigationEntry$CustomAnimations;", "presentation", "buildArguments", "Landroid/os/Bundle;", "newInstance", "Lcom/go/disney/disneycruise/sdui/view/Template45PageFragment;", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavigationEntry.CustomAnimations buildCustomAnimation(String presentation) {
            if (Intrinsics.areEqual(presentation, "stack")) {
                return DclFragment.getStackCustomAnimations();
            }
            return Intrinsics.areEqual(presentation, "stepToRight") ? DclFragment.getStepToRightCustomAnimations() : DclFragment.getStackCustomAnimations();
        }

        public final Bundle buildArguments(String presentation) {
            Bundle bundle = new Bundle();
            bundle.putString("presentation", presentation);
            return bundle;
        }

        public final Template45PageFragment newInstance(String presentation) {
            Template45PageFragment template45PageFragment = new Template45PageFragment();
            template45PageFragment.setArguments(buildArguments(presentation));
            return template45PageFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(String presentation) {
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(newInstance(presentation)).withContainerId(R$id.fragment_container).withAnimations(buildCustomAnimation(presentation)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
