package com.go.disney.disneycruise.sdui.view;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.SparseArrayCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.app.navigation.SystemBarScrims;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.ButtonsLayoutViewDA;
import com.go.disney.disneycruise.common.adapter.CardCarouselDA;
import com.go.disney.disneycruise.common.adapter.CardTitleSubtitleViewDA;
import com.go.disney.disneycruise.common.adapter.CategorySeeAllDA;
import com.go.disney.disneycruise.common.adapter.CenteredTitleTextDA;
import com.go.disney.disneycruise.common.adapter.CommonCtaDA;
import com.go.disney.disneycruise.common.adapter.CommonGridDA;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorDA;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorFixedSpacingDA;
import com.go.disney.disneycruise.common.adapter.CommonImageViewDA;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import com.go.disney.disneycruise.common.adapter.FeaturedContentCardDA;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.GroupedListViewDA;
import com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA;
import com.go.disney.disneycruise.common.adapter.IconTextDA;
import com.go.disney.disneycruise.common.adapter.InlineVideoPlayerDA;
import com.go.disney.disneycruise.common.adapter.InlineVideoPlayerWithPaddingDA;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewDA;
import com.go.disney.disneycruise.common.adapter.MusterDrillTitleStatusDescriptionDA;
import com.go.disney.disneycruise.common.adapter.MusterMoreInfoDA;
import com.go.disney.disneycruise.common.adapter.MusterStationDescriptionCardDA;
import com.go.disney.disneycruise.common.adapter.NavigationButtonDA;
import com.go.disney.disneycruise.common.adapter.RichTextViewDA;
import com.go.disney.disneycruise.common.adapter.SmallCardDA;
import com.go.disney.disneycruise.common.adapter.TitleBulletListDA;
import com.go.disney.disneycruise.common.adapter.TitleDA;
import com.go.disney.disneycruise.common.adapter.VideoHeaderDA;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.home.bookables.adapter.BookableSectionDelegate;
import com.go.disney.disneycruise.home.bookables.adapter.BookableTileDelegate;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.sdui.viewmodel.GenericServiceDrivenViewModel;
import com.go.disney.disneycruise.sdui.viewmodel.GenericServiceDrivenViewModelFactory;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.ViewType;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: GenericServiceDrivenFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u0000 K2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001KB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J&\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010(\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010)\u001a\u00020\u001dH\u0002J\b\u0010*\u001a\u00020\u000eH\u0016J\b\u0010+\u001a\u00020\u001dH\u0016J\u0012\u0010,\u001a\u00020\u001d2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J\b\u0010/\u001a\u00020\u001dH\u0002J\b\u00100\u001a\u00020\u001dH\u0002J\b\u00101\u001a\u00020\u001dH\u0016J\b\u00102\u001a\u00020\u001dH\u0016J\b\u00103\u001a\u00020\u001dH\u0002J\b\u00104\u001a\u00020\u001dH\u0002J0\u00105\u001a\u00020\u001d2\b\b\u0003\u00106\u001a\u00020\u00122\b\b\u0003\u00107\u001a\u00020\u00122\b\b\u0003\u00108\u001a\u00020\u00122\b\b\u0003\u00109\u001a\u00020\u0012H\u0016J\u0012\u0010:\u001a\u00020\u001d2\b\b\u0001\u0010;\u001a\u00020\u0012H\u0016J\u0012\u0010<\u001a\u00020\u001d2\b\b\u0001\u0010=\u001a\u00020\u0012H\u0016J\u0012\u0010>\u001a\u00020\u001d2\b\b\u0001\u0010?\u001a\u00020\u0012H\u0002J\b\u0010@\u001a\u00020\u001dH\u0002J\b\u0010A\u001a\u00020\u001dH\u0002J\b\u0010B\u001a\u00020\u001dH\u0002J\u001a\u0010C\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020\u00122\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u0012\u0010G\u001a\u00020\u001d2\b\u0010H\u001a\u0004\u0018\u00010IH\u0016J\u001a\u0010J\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020\u00122\b\u0010E\u001a\u0004\u0018\u00010FH\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateCarouselEventListener;", "<init>", "()V", "contentAdapter", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;", "getContentAdapter", "()Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;", "setContentAdapter", "(Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;)V", "viewModel", "Lcom/go/disney/disneycruise/sdui/viewmodel/GenericServiceDrivenViewModel;", "isStackPresentation", "", "mPreviousStatusBarColor", "", "Ljava/lang/Integer;", "mPreviousSystemUiVisibility", "listContent", "Landroidx/recyclerview/widget/RecyclerView;", "btnClose", "Landroid/widget/TextView;", "navigationObserver", "Landroidx/lifecycle/Observer;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onActivityCreated", "observeTheme", "provideViewModel", "observeViewModels", "handleScreenState", "screenState", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;", "setUpAccessibilityAfterScreenState", "setupCloseButton", "onBackPressed", "onDestroy", "resetStatusBar", "setupRecyclerView", "setBottomPadding", "paddingTop", "paddingStart", "paddingEnd", "paddingBottom", "setBackArrow", "arrowColor", "setBackgroundColor", "bgColor", "setStatusBarColor", "statusBarColor", "setStatusBarLightMode", "setStatusBarDarkMode", "observeNavigationLiveData", "onClickEvent", "actionEventId", OnBoardMetricsAnalyticsConstants.ACTION, "", "onHyperlinkClicked", "url", "", "onItemVisibleEvent", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class GenericServiceDrivenFragment extends DclFragment implements DelegateClickEventListener, OnHyperlinkClickListener, DelegateCarouselEventListener {
    public static final String ARG_JSON = "jsonContent";
    public static final String ARG_PRESENTATION = "presentation";
    private TextView btnClose;
    public GenericServiceDrivenAdapter contentAdapter;
    private boolean isStackPresentation;
    private RecyclerView listContent;
    private Integer mPreviousStatusBarColor;
    private Integer mPreviousSystemUiVisibility;
    private final Observer<NavigationEntry<?>> navigationObserver = new Observer() { // from class: com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment$$ExternalSyntheticLambda2
        public final void onChanged(Object obj) {
            GenericServiceDrivenFragment.navigationObserver$lambda$0(this.f$0, (NavigationEntry) obj);
        }
    };
    private GenericServiceDrivenViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry(String str, String str2) {
        return INSTANCE.getNavigationEntry(str, str2);
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(String url) {
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onItemVisibleEvent(int actionEventId, Object action) {
    }

    public final GenericServiceDrivenAdapter getContentAdapter() {
        GenericServiceDrivenAdapter genericServiceDrivenAdapter = this.contentAdapter;
        if (genericServiceDrivenAdapter != null) {
            return genericServiceDrivenAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        return null;
    }

    public final void setContentAdapter(GenericServiceDrivenAdapter genericServiceDrivenAdapter) {
        Intrinsics.checkNotNullParameter(genericServiceDrivenAdapter, "<set-?>");
        this.contentAdapter = genericServiceDrivenAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigationObserver$lambda$0(GenericServiceDrivenFragment genericServiceDrivenFragment, NavigationEntry navigationEntry) {
        DclBaseActivity activity = genericServiceDrivenFragment.getActivity();
        if (!(activity instanceof DclBaseActivity) || navigationEntry == null) {
            return;
        }
        activity.navigate(null, navigationEntry);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentAdapter(new GenericServiceDrivenAdapter());
        SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat = new SparseArrayCompat<>(0, 1, (DefaultConstructorMarker) null);
        sparseArrayCompat.put(ViewType.EMPTY_SPACE.ordinal(), new BlankSpaceDelegate());
        sparseArrayCompat.put(ViewType.SHIP_ANIMATION_HEADER.ordinal(), new HeaderHomeSectionDA(getContentAdapter()));
        sparseArrayCompat.put(ViewType.BOOKABLE_SECTION_DASHBOARD.ordinal(), new BookableSectionDelegate(getContentAdapter()));
        sparseArrayCompat.put(120, new CommonCtaDA());
        sparseArrayCompat.put(142, new InlineVideoPlayerDA(this));
        sparseArrayCompat.put(171, new SmallCardDA(this));
        sparseArrayCompat.put(106, new CommonLottieViewDA(getContentAdapter()));
        sparseArrayCompat.put(117, new CardTitleSubtitleViewDA());
        sparseArrayCompat.put(125, new CommonImageViewDA());
        sparseArrayCompat.put(ViewType.BOOKABLE_TILE_ITEM.ordinal(), new BookableTileDelegate());
        sparseArrayCompat.put(156, new CommonHorizontalSeparatorDA());
        sparseArrayCompat.put(157, new CommonHorizontalSeparatorFixedSpacingDA());
        sparseArrayCompat.put(101, new FeaturedListItemCtaDA(null, 1, null));
        sparseArrayCompat.put(100, new ListItemCtaDA(getContentAdapter(), null, 2, null));
        sparseArrayCompat.put(135, new MusterStationDescriptionCardDA(this));
        sparseArrayCompat.put(136, new MusterDrillTitleStatusDescriptionDA());
        sparseArrayCompat.put(118, new BlankSpaceDelegate());
        sparseArrayCompat.put(141, new MusterMoreInfoDA());
        sparseArrayCompat.put(149, new TitleBulletListDA());
        sparseArrayCompat.put(155, new CommonGridDA(sparseArrayCompat));
        sparseArrayCompat.put(158, new RichTextViewDA(this, null, 2, null));
        sparseArrayCompat.put(165, new TitleDA());
        sparseArrayCompat.put(164, new CategorySeeAllDA(this));
        sparseArrayCompat.put(163, new FeaturedContentCardDA(this));
        sparseArrayCompat.put(162, new CardCarouselDA(this));
        sparseArrayCompat.put(168, new NavigationButtonDA(this));
        sparseArrayCompat.put(176, new VideoHeaderDA(this));
        sparseArrayCompat.put(182, new GroupedListViewDA());
        sparseArrayCompat.put(183, new IconTextDA());
        sparseArrayCompat.put(131, new MessageWithIconViewDA());
        sparseArrayCompat.put(186, new InlineVideoPlayerWithPaddingDA(this));
        sparseArrayCompat.put(131, new MessageWithIconViewDA());
        sparseArrayCompat.put(127, new ButtonsLayoutViewDA(this));
        sparseArrayCompat.put(190, new CenteredTitleTextDA());
        getContentAdapter().registerDelegates(sparseArrayCompat);
        this.viewModel = provideViewModel();
        Bundle arguments = getArguments();
        this.isStackPresentation = Intrinsics.areEqual("stack", arguments != null ? arguments.getString("presentation") : null);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.fragment_generic_service_driven, container, false);
        this.listContent = viewInflate.findViewById(R$id.listContent);
        this.btnClose = (TextView) viewInflate.findViewById(R$id.btnClose);
        return viewInflate;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment$$ExternalSyntheticLambda4
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return GenericServiceDrivenFragment.onViewCreated$lambda$2(this.f$0, view2, windowInsetsCompat);
            }
        });
        TraceFieldInterface activity = getActivity();
        TraceFieldInterface traceFieldInterface = activity instanceof DclBaseActivity ? (DclBaseActivity) activity : null;
        if (traceFieldInterface == null || (numValueOf = SystemBarScrims.getStatusBarScrimColor(traceFieldInterface)) == null) {
            DclBaseActivity activity2 = getActivity();
            numValueOf = activity2 != null ? Integer.valueOf(activity2.getStatusBarColor()) : null;
        }
        this.mPreviousStatusBarColor = numValueOf;
        DclBaseActivity activity3 = getActivity();
        this.mPreviousSystemUiVisibility = activity3 != null ? Integer.valueOf(activity3.getSystemUiVisibility()) : null;
        setupCloseButton();
        setupRecyclerView();
        observeNavigationLiveData();
        observeTheme();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onViewCreated$lambda$2(GenericServiceDrivenFragment genericServiceDrivenFragment, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        RecyclerView recyclerView = genericServiceDrivenFragment.listContent;
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), insets.top, recyclerView.getPaddingRight(), insets.bottom);
            recyclerView.setClipToPadding(false);
        }
        return WindowInsetsCompat.CONSUMED;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        observeViewModels();
        GenericServiceDrivenViewModel genericServiceDrivenViewModel = this.viewModel;
        if (genericServiceDrivenViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            genericServiceDrivenViewModel = null;
        }
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get(ARG_JSON) : null;
        genericServiceDrivenViewModel.init(obj instanceof String ? (String) obj : null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment$observeTheme$1, reason: invalid class name */
    /* JADX INFO: compiled from: GenericServiceDrivenFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment$observeTheme$1", f = "GenericServiceDrivenFragment.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GenericServiceDrivenFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment$observeTheme$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: GenericServiceDrivenFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment$observeTheme$1$1", f = "GenericServiceDrivenFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00501 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ GenericServiceDrivenFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00501(GenericServiceDrivenFragment genericServiceDrivenFragment, Continuation<? super C00501> continuation) {
                super(2, continuation);
                this.this$0 = genericServiceDrivenFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00501 c00501 = new C00501(this.this$0, continuation);
                c00501.L$0 = obj;
                return c00501;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String str = (String) this.L$0;
                if (str != null) {
                    GenericServiceDrivenFragment genericServiceDrivenFragment = this.this$0;
                    if (Intrinsics.areEqual(str, "default")) {
                        genericServiceDrivenFragment.setBackgroundColor(R.color.white);
                        genericServiceDrivenFragment.setStatusBarColor(R$color.snowball_blue_dark);
                        genericServiceDrivenFragment.setStatusBarDarkMode();
                    } else if (Intrinsics.areEqual(str, "greyBackground")) {
                        genericServiceDrivenFragment.setBackgroundColor(R$color.generic_list_background_grey);
                        genericServiceDrivenFragment.setStatusBarColor(R.color.white);
                        genericServiceDrivenFragment.setStatusBarLightMode();
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GenericServiceDrivenViewModel genericServiceDrivenViewModel = GenericServiceDrivenFragment.this.viewModel;
                if (genericServiceDrivenViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    genericServiceDrivenViewModel = null;
                }
                Flow<String> theme = genericServiceDrivenViewModel.getTheme();
                C00501 c00501 = new C00501(GenericServiceDrivenFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(theme, c00501, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void observeTheme() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new AnonymousClass1(null));
    }

    public GenericServiceDrivenViewModel provideViewModel() {
        return (GenericServiceDrivenViewModel) ViewModelProviders.of(this, new GenericServiceDrivenViewModelFactory()).get(GenericServiceDrivenViewModel.class);
    }

    public void observeViewModels() {
        GenericServiceDrivenViewModel genericServiceDrivenViewModel = this.viewModel;
        if (genericServiceDrivenViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            genericServiceDrivenViewModel = null;
        }
        genericServiceDrivenViewModel.getScreenStateLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                this.f$0.handleScreenState((GenericServiceDrivenScreenState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenState(GenericServiceDrivenScreenState screenState) {
        if (screenState != null) {
            if (screenState instanceof GenericServiceDrivenScreenState.Loading) {
                getContentAdapter().setData(((GenericServiceDrivenScreenState.Loading) screenState).getSections());
                showContentLoadingDialog(R$string.loading_ellipsis);
            } else if (screenState instanceof GenericServiceDrivenScreenState.Success) {
                getContentAdapter().setData(((GenericServiceDrivenScreenState.Success) screenState).getSections());
                hideContentLoadingDialog();
                setUpAccessibilityAfterScreenState();
            } else if (screenState instanceof GenericServiceDrivenScreenState.Error) {
                getContentAdapter().setData(((GenericServiceDrivenScreenState.Error) screenState).getSections());
                hideContentLoadingDialog();
                showGeneralServiceErrorBanner();
            }
        }
    }

    private final void setUpAccessibilityAfterScreenState() {
        RecyclerView recyclerView = this.listContent;
        if (recyclerView != null) {
            recyclerView.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    GenericServiceDrivenFragment.setUpAccessibilityAfterScreenState$lambda$5(this.f$0);
                }
            }, 250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpAccessibilityAfterScreenState$lambda$5(GenericServiceDrivenFragment genericServiceDrivenFragment) {
        if (genericServiceDrivenFragment.isStackPresentation) {
            return;
        }
        RecyclerView recyclerView = genericServiceDrivenFragment.listContent;
        if ((recyclerView != null ? recyclerView.getChildAt(0) : null) != null) {
            RecyclerView recyclerView2 = genericServiceDrivenFragment.listContent;
            genericServiceDrivenFragment.focusOnViewForAccessibility(recyclerView2 != null ? recyclerView2.getChildAt(0) : null, 0L);
        }
    }

    private final void setupCloseButton() {
        if (this.isStackPresentation) {
            TextView textView = this.btnClose;
            if (textView != null) {
                textView.setVisibility(0);
                focusOnViewForAccessibility(textView, 250L);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.onBackPressed();
                    }
                });
                return;
            }
            return;
        }
        TextView textView2 = this.btnClose;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.app.navigation.BackPressHandler
    public void onBackPressed() {
        super.onBackPressed();
        GenericServiceDrivenViewModel genericServiceDrivenViewModel = this.viewModel;
        if (genericServiceDrivenViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            genericServiceDrivenViewModel = null;
        }
        genericServiceDrivenViewModel.onBackPressed();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroy() {
        super.onDestroy();
        resetStatusBar();
    }

    private final void resetStatusBar() {
        Integer num = this.mPreviousStatusBarColor;
        if (num != null) {
            int iIntValue = num.intValue();
            TraceFieldInterface activity = getActivity();
            TraceFieldInterface traceFieldInterface = activity instanceof DclBaseActivity ? (DclBaseActivity) activity : null;
            if (traceFieldInterface != null) {
                SystemBarScrims.applyEdgeToEdgeSystemBarScrims((Activity) traceFieldInterface, iIntValue, -16777216);
            }
        }
        Integer num2 = this.mPreviousSystemUiVisibility;
        if (num2 != null) {
            if (num2.intValue() == 0) {
                setStatusBarDarkMode();
            } else {
                setStatusBarLightMode();
            }
        }
    }

    private final void setupRecyclerView() {
        RecyclerView recyclerView = this.listContent;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.setAdapter(getContentAdapter());
        }
    }

    public static /* synthetic */ void setBottomPadding$default(GenericServiceDrivenFragment genericServiceDrivenFragment, int i, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBottomPadding");
        }
        if ((i5 & 1) != 0) {
            i = 0;
        }
        if ((i5 & 2) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        genericServiceDrivenFragment.setBottomPadding(i, i2, i3, i4);
    }

    public void setBottomPadding(int paddingTop, int paddingStart, int paddingEnd, int paddingBottom) {
        RecyclerView recyclerView = this.listContent;
        if (recyclerView != null) {
            recyclerView.setClipToPadding(false);
        }
        RecyclerView recyclerView2 = this.listContent;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(paddingStart, paddingTop, paddingEnd, paddingBottom);
        }
    }

    public void setBackArrow(int arrowColor) {
        TextView textView = this.btnClose;
        if (textView != null) {
            textView.setVisibility(0);
            focusOnViewForAccessibility(textView, 250L);
            textView.setText(getString(R$string.peptasia_left_arrow_icon));
            textView.setContentDescription(textView.getContext().getString(R$string.accessibility_back_button));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GenericServiceDrivenFragment.setBackArrow$lambda$12$lambda$11(this.f$0, view);
                }
            });
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), arrowColor));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBackArrow$lambda$12$lambda$11(GenericServiceDrivenFragment genericServiceDrivenFragment, View view) {
        FragmentManager supportFragmentManager;
        FragmentActivity activity = genericServiceDrivenFragment.getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        supportFragmentManager.popBackStack();
    }

    public void setBackgroundColor(int bgColor) {
        RecyclerView recyclerView;
        Context context = getContext();
        if (context == null || (recyclerView = this.listContent) == null) {
            return;
        }
        recyclerView.setBackgroundColor(ContextCompat.getColor(context, bgColor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatusBarColor(int statusBarColor) {
        TraceFieldInterface activity = getActivity();
        TraceFieldInterface traceFieldInterface = activity instanceof DclBaseActivity ? (DclBaseActivity) activity : null;
        if (traceFieldInterface == null) {
            return;
        }
        SystemBarScrims.applyEdgeToEdgeSystemBarScrims((Activity) traceFieldInterface, ContextCompat.getColor(requireContext(), statusBarColor), -16777216);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatusBarLightMode() {
        DclBaseActivity activity = getActivity();
        if (activity != null) {
            activity.setLightStatusBarMode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatusBarDarkMode() {
        DclBaseActivity activity = getActivity();
        if (activity != null) {
            activity.setDarkStatusBarMode();
        }
    }

    private final void observeNavigationLiveData() {
        GenericServiceDrivenViewModel genericServiceDrivenViewModel = this.viewModel;
        if (genericServiceDrivenViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            genericServiceDrivenViewModel = null;
        }
        genericServiceDrivenViewModel.getNavigationEntryLiveData().observe(getViewLifecycleOwner(), this.navigationObserver);
    }

    /* JADX INFO: compiled from: GenericServiceDrivenFragment.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005J \u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenFragment$Companion;", "", "<init>", "()V", "ARG_JSON", "", "ARG_PRESENTATION", "buildCustomAnimation", "Lcom/disney/wdpro/aligator/NavigationEntry$CustomAnimations;", "presentation", "buildArguments", "Landroid/os/Bundle;", GenericServiceDrivenFragment.ARG_JSON, "newInstance", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenFragment;", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavigationEntry.CustomAnimations buildCustomAnimation(String presentation) {
            if (Intrinsics.areEqual(presentation, "stack")) {
                return new NavigationEntry.CustomAnimations(R.anim.pull_up_from_bottom, R.anim.do_nothing);
            }
            if (Intrinsics.areEqual(presentation, "stepToRight")) {
                return new NavigationEntry.CustomAnimations(R.anim.slide_in_from_right, R.anim.slide_out_to_left, R.anim.slide_in_from_left, R.anim.slide_out_to_right);
            }
            return null;
        }

        public final Bundle buildArguments(String jsonContent, String presentation) {
            Intrinsics.checkNotNullParameter(jsonContent, GenericServiceDrivenFragment.ARG_JSON);
            Bundle bundle = new Bundle();
            bundle.putString(GenericServiceDrivenFragment.ARG_JSON, jsonContent);
            bundle.putString("presentation", presentation);
            return bundle;
        }

        public static /* synthetic */ GenericServiceDrivenFragment newInstance$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            return companion.newInstance(str, str2);
        }

        public final GenericServiceDrivenFragment newInstance(String jsonContent, String presentation) {
            Intrinsics.checkNotNullParameter(jsonContent, GenericServiceDrivenFragment.ARG_JSON);
            GenericServiceDrivenFragment genericServiceDrivenFragment = new GenericServiceDrivenFragment();
            genericServiceDrivenFragment.setArguments(buildArguments(jsonContent, presentation));
            return genericServiceDrivenFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(String jsonContent, String presentation) {
            Intrinsics.checkNotNullParameter(jsonContent, GenericServiceDrivenFragment.ARG_JSON);
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(newInstance(jsonContent, presentation)).withContainerId(R$id.fragment_container).withAnimations(buildCustomAnimation(presentation)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener, com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onClickEvent(int actionEventId, Object action) {
        if (action instanceof ActionEvent) {
            GenericServiceDrivenViewModel genericServiceDrivenViewModel = this.viewModel;
            if (genericServiceDrivenViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                genericServiceDrivenViewModel = null;
            }
            genericServiceDrivenViewModel.onActionEvent((ActionEvent) action);
        }
    }
}
