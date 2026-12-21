package com.disney.cruise.disneycruise.feature.more.view;

import android.content.ComponentCallbacks2;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.collection.SparseArrayCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.feature.more.di.MoreScreenComponent;
import com.disney.cruise.disneycruise.feature.more.di.MoreScreenComponentProvider;
import com.disney.cruise.disneycruise.feature.more.viewmodel.MoreScreenViewModel;
import com.disney.cruise.disneycruise.views.DeactivatedMinorDialog;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.CardTitleSubtitleViewDA;
import com.go.disney.disneycruise.common.adapter.CommonCtaDA;
import com.go.disney.disneycruise.common.adapter.CommonGridDA;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorDA;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorFixedSpacingDA;
import com.go.disney.disneycruise.common.adapter.CommonImageViewDA;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.MessageWithIconFullScreenViewDA;
import com.go.disney.disneycruise.common.adapter.MusterDrillTitleStatusDescriptionDA;
import com.go.disney.disneycruise.common.adapter.MusterMoreInfoDA;
import com.go.disney.disneycruise.common.adapter.MusterStationDescriptionCardDA;
import com.go.disney.disneycruise.common.adapter.TitleBulletListDA;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.ext.IntUtils;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.ext.ViewModelExtensionsKt;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.view.ChatIconBaymaxView;
import com.go.disney.disneycruise.common.view.PrimaryHeader;
import com.go.disney.disneycruise.home.bookables.adapter.BookableSectionDelegate;
import com.go.disney.disneycruise.home.bookables.adapter.BookableTileDelegate;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenAdapter;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenScreenState;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.go.disney.disneycruise.widget.adapter.ViewType;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MoreScreenFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 a2\u00020\u00012\u00020\u0002:\u0001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0019\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u0004J\u0019\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J-\u0010-\u001a\u0004\u0018\u00010\u00052\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0004J\u0017\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u00020%H\u0016¢\u0006\u0004\b4\u0010(J\u0019\u00105\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b5\u0010(J\u000f\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b6\u0010\u0004J!\u0010:\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00132\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0007¢\u0006\u0004\b<\u0010\u0004R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010AR\u0016\u0010C\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010AR(\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001b\u0010P\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001e\u0010S\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030R0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006b"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/more/view/MoreScreenFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "()V", "Landroid/view/View;", "view", "", "applyMoreTopInset", "(Landroid/view/View;)V", "initNavigationLiveData", "", "isDeactivated", "handleGuestDeactivatedState", "(Ljava/lang/Boolean;)V", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;", "screenState", "handleScreenState", "(Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;)V", "", "marginTop", "setRecyclerViewMarginTop", "(I)V", "hideLoader", "showLoader", "setUpAccessibilityAfterScreenState", "setupRecyclerView", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "header", "setUpHeader", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;)V", "isHeaderVisible", "setHeaderVisibility", "(Z)V", "isChatIconVisible", "setChatIconVisibility", "initChatFlow", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "outState", "onSaveInstanceState", "onViewStateRestored", "onDestroy", "actionEventId", "", "action", "onClickEvent", "(ILjava/lang/Object;)V", "setTextAccessibilityFocus", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;", "contentAdapter", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenAdapter;", "isStackPresentation", "Z", "playLottieAnimation", "chatbotDeeplinkPressed", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/disney/cruise/disneycruise/feature/more/viewmodel/MoreScreenViewModel;", "moreViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getMoreViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setMoreViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "moreViewModel$delegate", "Lkotlin/Lazy;", "getMoreViewModel", "()Lcom/disney/cruise/disneycruise/feature/more/viewmodel/MoreScreenViewModel;", "moreViewModel", "Landroidx/lifecycle/Observer;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationStateObserver", "Landroidx/lifecycle/Observer;", "Landroidx/recyclerview/widget/RecyclerView;", "moreRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/FrameLayout;", "loaderContainer", "Landroid/widget/FrameLayout;", "Lcom/go/disney/disneycruise/common/view/PrimaryHeader;", "morePrimaryHeader", "Lcom/go/disney/disneycruise/common/view/PrimaryHeader;", "Lcom/go/disney/disneycruise/common/view/ChatIconBaymaxView;", "moreChatIcon", "Lcom/go/disney/disneycruise/common/view/ChatIconBaymaxView;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMoreScreenFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreScreenFragment.kt\ncom/disney/cruise/disneycruise/feature/more/view/MoreScreenFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,389:1\n39#2,2:390\n27#2:392\n41#2:393\n39#2,2:394\n27#2:396\n41#2:397\n11#2,3:398\n14#2:402\n11#3:401\n*S KotlinDebug\n*F\n+ 1 MoreScreenFragment.kt\ncom/disney/cruise/disneycruise/feature/more/view/MoreScreenFragment\n*L\n151#1:390,2\n151#1:392\n151#1:393\n152#1:394,2\n152#1:396\n152#1:397\n62#1:398,3\n62#1:402\n62#1:401\n*E\n"})
public final class MoreScreenFragment extends DclFragment implements DelegateClickEventListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean chatbotDeeplinkPressed;
    private GenericServiceDrivenAdapter contentAdapter;
    private boolean isStackPresentation;
    private FrameLayout loaderContainer;
    private ChatIconBaymaxView moreChatIcon;
    private PrimaryHeader morePrimaryHeader;
    private RecyclerView moreRecyclerView;

    @Inject
    public DclViewModelFactory<MoreScreenViewModel> moreViewModelFactory;
    private boolean playLottieAnimation = true;

    /* JADX INFO: renamed from: moreViewModel$delegate, reason: from kotlin metadata */
    private final Lazy moreViewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.disney.cruise.disneycruise.feature.more.view.MoreScreenFragment$$ExternalSyntheticLambda1
        public final Object invoke() {
            return MoreScreenFragment.moreViewModel_delegate$lambda$0(this.f$0);
        }
    });
    private final Observer<NavigationEntry<?>> navigationStateObserver = new Observer() { // from class: com.disney.cruise.disneycruise.feature.more.view.MoreScreenFragment$$ExternalSyntheticLambda2
        public final void onChanged(Object obj) {
            MoreScreenFragment.navigationStateObserver$lambda$1(this.f$0, (NavigationEntry) obj);
        }
    };

    public final DclViewModelFactory<MoreScreenViewModel> getMoreViewModelFactory() {
        DclViewModelFactory<MoreScreenViewModel> dclViewModelFactory = this.moreViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("moreViewModelFactory");
        return null;
    }

    private final MoreScreenViewModel getMoreViewModel() {
        return (MoreScreenViewModel) this.moreViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MoreScreenViewModel moreViewModel_delegate$lambda$0(MoreScreenFragment moreScreenFragment) {
        return (MoreScreenViewModel) ViewModelProviders.of(moreScreenFragment, moreScreenFragment.getMoreViewModelFactory()).get(MoreScreenViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigationStateObserver$lambda$1(MoreScreenFragment moreScreenFragment, NavigationEntry navigationEntry) {
        DclBaseActivity activity = moreScreenFragment.getActivity();
        if (activity instanceof DclBaseActivity) {
            activity.navigate((String) null, navigationEntry);
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        MoreScreenComponent moreScreenComponent;
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        ComponentCallbacks2 application = activity != null ? activity.getApplication() : null;
        MoreScreenComponentProvider moreScreenComponentProvider = application instanceof MoreScreenComponentProvider ? (MoreScreenComponentProvider) application : null;
        if (moreScreenComponentProvider != null && (moreScreenComponent = moreScreenComponentProvider.getMoreScreenComponent()) != null) {
            moreScreenComponent.inject(this);
        }
        this.contentAdapter = new GenericServiceDrivenAdapter();
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat(0, 1, (DefaultConstructorMarker) null);
        sparseArrayCompat.put(ViewType.EMPTY_SPACE.ordinal(), new BlankSpaceDelegate());
        int iOrdinal = ViewType.SHIP_ANIMATION_HEADER.ordinal();
        HeaderHomeSectionDA.OnInteractionListener onInteractionListener = this.contentAdapter;
        if (onInteractionListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            onInteractionListener = null;
        }
        sparseArrayCompat.put(iOrdinal, new HeaderHomeSectionDA(onInteractionListener));
        int iOrdinal2 = ViewType.BOOKABLE_SECTION_DASHBOARD.ordinal();
        BookableTileDelegate.OnBookableTileClickListener onBookableTileClickListener = this.contentAdapter;
        if (onBookableTileClickListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            onBookableTileClickListener = null;
        }
        sparseArrayCompat.put(iOrdinal2, new BookableSectionDelegate(onBookableTileClickListener));
        sparseArrayCompat.put(ViewType.BOOKABLE_TILE_ITEM.ordinal(), new BookableTileDelegate());
        sparseArrayCompat.put(120, new CommonCtaDA());
        CommonLottieViewDA.CloseButtonListener closeButtonListener = this.contentAdapter;
        if (closeButtonListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            closeButtonListener = null;
        }
        sparseArrayCompat.put(106, new CommonLottieViewDA(closeButtonListener));
        sparseArrayCompat.put(117, new CardTitleSubtitleViewDA());
        sparseArrayCompat.put(125, new CommonImageViewDA());
        sparseArrayCompat.put(156, new CommonHorizontalSeparatorDA());
        sparseArrayCompat.put(157, new CommonHorizontalSeparatorFixedSpacingDA());
        sparseArrayCompat.put(C4Constants.HttpError.SWITCH_PROTOCOL, new FeaturedListItemCtaDA(this));
        ListItemCtaDA.ActionsListener actionsListener = this.contentAdapter;
        if (actionsListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            actionsListener = null;
        }
        sparseArrayCompat.put(100, new ListItemCtaDA(actionsListener, this));
        sparseArrayCompat.put(135, new MusterStationDescriptionCardDA(this));
        sparseArrayCompat.put(136, new MusterDrillTitleStatusDescriptionDA());
        sparseArrayCompat.put(118, new BlankSpaceDelegate());
        sparseArrayCompat.put(141, new MusterMoreInfoDA());
        sparseArrayCompat.put(149, new TitleBulletListDA());
        sparseArrayCompat.put(155, new CommonGridDA(sparseArrayCompat));
        sparseArrayCompat.put(143, new MessageWithIconFullScreenViewDA());
        GenericServiceDrivenAdapter genericServiceDrivenAdapter = this.contentAdapter;
        if (genericServiceDrivenAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            genericServiceDrivenAdapter = null;
        }
        genericServiceDrivenAdapter.registerDelegates(sparseArrayCompat);
        Bundle arguments = getArguments();
        this.isStackPresentation = Intrinsics.areEqual("stack", arguments != null ? arguments.getString("presentation") : null);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.view_more_screen, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.moreRecyclerView = view.findViewById(R$id.moreRecyclerView);
        this.loaderContainer = (FrameLayout) view.findViewById(R$id.loaderContainer);
        this.morePrimaryHeader = view.findViewById(R$id.morePrimaryHeader);
        this.moreChatIcon = view.findViewById(R$id.moreChatIcon);
        applyMoreTopInset(view);
        setupRecyclerView();
        LiveData<GenericServiceDrivenScreenState> screenStateLiveData = getMoreViewModel().getScreenStateLiveData();
        ViewModelExtensionsKt.unObserve(this, screenStateLiveData);
        screenStateLiveData.observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.more.view.MoreScreenFragment$onViewCreated$$inlined$reObserve$1
            public final void onChanged(T t) {
                this.$receiver$inlined.handleScreenState((GenericServiceDrivenScreenState) t);
            }
        });
        LiveData<Boolean> guestDeactivatedStateLiveData = getMoreViewModel().getGuestDeactivatedStateLiveData();
        ViewModelExtensionsKt.unObserve(this, guestDeactivatedStateLiveData);
        guestDeactivatedStateLiveData.observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.more.view.MoreScreenFragment$onViewCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.handleGuestDeactivatedState((Boolean) t);
            }
        });
        initNavigationLiveData();
    }

    private final void applyMoreTopInset(View view) {
        if (Build.VERSION.SDK_INT < 36) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.disney.cruise.disneycruise.feature.more.view.MoreScreenFragment$$ExternalSyntheticLambda0
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return MoreScreenFragment.applyMoreTopInset$lambda$3(view2, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat applyMoreTopInset$lambda$3(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), insets.top, view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }

    private final void initNavigationLiveData() {
        getMoreViewModel().getNavigationStateLiveData().observe(this, this.navigationStateObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleGuestDeactivatedState(Boolean isDeactivated) {
        if (isDeactivated == null || !isDeactivated.booleanValue()) {
            return;
        }
        DeactivatedMinorDialog.show(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenState(GenericServiceDrivenScreenState screenState) {
        if (screenState != null) {
            GenericBaseRecyclerViewAdapter genericBaseRecyclerViewAdapter = null;
            if (screenState instanceof GenericServiceDrivenScreenState.Loading) {
                GenericBaseRecyclerViewAdapter genericBaseRecyclerViewAdapter2 = this.contentAdapter;
                if (genericBaseRecyclerViewAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    genericBaseRecyclerViewAdapter = genericBaseRecyclerViewAdapter2;
                }
                genericBaseRecyclerViewAdapter.clearItemsAndNotify();
                showLoader();
                return;
            }
            if (screenState instanceof GenericServiceDrivenScreenState.Success) {
                hideLoader();
                GenericServiceDrivenScreenState.Success success = (GenericServiceDrivenScreenState.Success) screenState;
                setUpHeader(success.getHeader());
                setRecyclerViewMarginTop(200);
                GenericBaseRecyclerViewAdapter genericBaseRecyclerViewAdapter3 = this.contentAdapter;
                if (genericBaseRecyclerViewAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    genericBaseRecyclerViewAdapter = genericBaseRecyclerViewAdapter3;
                }
                genericBaseRecyclerViewAdapter.setData(success.getSections());
                setUpAccessibilityAfterScreenState();
                setChatIconVisibility(true);
                initChatFlow();
                return;
            }
            if (screenState instanceof GenericServiceDrivenScreenState.Error) {
                hideLoader();
                setHeaderVisibility(false);
                setChatIconVisibility(false);
                setRecyclerViewMarginTop(0);
                GenericBaseRecyclerViewAdapter genericBaseRecyclerViewAdapter4 = this.contentAdapter;
                if (genericBaseRecyclerViewAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    genericBaseRecyclerViewAdapter = genericBaseRecyclerViewAdapter4;
                }
                genericBaseRecyclerViewAdapter.setData(((GenericServiceDrivenScreenState.Error) screenState).getSections());
            }
        }
    }

    private final void setRecyclerViewMarginTop(int marginTop) {
        RecyclerView recyclerView = this.moreRecyclerView;
        ConstraintLayout.LayoutParams layoutParams = null;
        ViewGroup.LayoutParams layoutParams2 = recyclerView != null ? recyclerView.getLayoutParams() : null;
        ConstraintLayout.LayoutParams layoutParams3 = layoutParams2 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = IntUtils.convertPxToDp(marginTop);
            layoutParams = layoutParams3;
        }
        RecyclerView recyclerView2 = this.moreRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutParams(layoutParams);
        }
    }

    private final void hideLoader() {
        FrameLayout frameLayout = this.loaderContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    private final void showLoader() {
        FrameLayout frameLayout = this.loaderContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    public void onResume() {
        super.onResume();
        if (!this.chatbotDeeplinkPressed) {
            getMoreViewModel().fetchMoreScreenContent();
        } else {
            this.chatbotDeeplinkPressed = false;
        }
        if (((DclFragment) this).isFragmentViewCreated) {
            PrimaryHeader primaryHeader = this.morePrimaryHeader;
            Intrinsics.checkNotNull(primaryHeader);
            focusOnViewForAccessibility(primaryHeader, 250L);
        } else {
            ((DclFragment) this).isFragmentViewCreated = true;
        }
        if (this.playLottieAnimation) {
            PrimaryHeader primaryHeader2 = this.morePrimaryHeader;
            if (primaryHeader2 != null) {
                primaryHeader2.startLottieAnimation();
            }
            this.playLottieAnimation = false;
        }
    }

    public void onPause() {
        PrimaryHeader primaryHeader = this.morePrimaryHeader;
        if (primaryHeader != null) {
            primaryHeader.setLottieAnimationProgress(1.0f);
        }
        PrimaryHeader primaryHeader2 = this.morePrimaryHeader;
        if (primaryHeader2 != null) {
            primaryHeader2.cancelLottieAnimation();
        }
        super.onPause();
    }

    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*androidx.fragment.app.Fragment*/.onSaveInstanceState(outState);
        outState.putBoolean("STATE_PLAY_ANIMATION_KEY", this.playLottieAnimation);
    }

    public void onViewStateRestored(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            this.playLottieAnimation = savedInstanceState.getBoolean("STATE_PLAY_ANIMATION_KEY", false);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        ((DclFragment) this).isFragmentViewCreated = false;
    }

    private final void setUpAccessibilityAfterScreenState() {
        RecyclerView recyclerView = this.moreRecyclerView;
        if (recyclerView != null) {
            recyclerView.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.feature.more.view.MoreScreenFragment$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    MoreScreenFragment.setUpAccessibilityAfterScreenState$lambda$8(this.f$0);
                }
            }, 250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpAccessibilityAfterScreenState$lambda$8(MoreScreenFragment moreScreenFragment) {
        if (moreScreenFragment.isStackPresentation) {
            return;
        }
        RecyclerView recyclerView = moreScreenFragment.moreRecyclerView;
        if ((recyclerView != null ? recyclerView.getChildAt(0) : null) != null) {
            RecyclerView recyclerView2 = moreScreenFragment.moreRecyclerView;
            moreScreenFragment.focusOnViewForAccessibility(recyclerView2 != null ? recyclerView2.getChildAt(0) : null, 0L);
        }
    }

    private final void setupRecyclerView() {
        RecyclerView recyclerView = this.moreRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            RecyclerView.Adapter adapter = this.contentAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                adapter = null;
            }
            recyclerView.setAdapter(adapter);
            recyclerView.setImportantForAccessibility(2);
        }
    }

    private final void setUpHeader(Template210 header) {
        Media media;
        if (header != null && (media = header.getMedia()) != null) {
            setHeaderVisibility(true);
            PrimaryHeader primaryHeader = this.morePrimaryHeader;
            if (primaryHeader != null) {
                primaryHeader.setPlaceholder(R.drawable.ship_placeholder_4_by_3);
            }
            PrimaryHeader primaryHeader2 = this.morePrimaryHeader;
            if (primaryHeader2 != null) {
                primaryHeader2.setImageHeader(media);
            }
            PrimaryHeader primaryHeader3 = this.morePrimaryHeader;
            if (primaryHeader3 != null) {
                primaryHeader3.setContentDescription(header.getAccessibilityDescription());
            }
            PrimaryHeader primaryHeader4 = this.morePrimaryHeader;
            if (primaryHeader4 != null) {
                primaryHeader4.startLottieAnimation();
            }
            if (header.getTitle() != null && header.getSubtitle() != null) {
                PrimaryHeader primaryHeader5 = this.morePrimaryHeader;
                if (primaryHeader5 != null) {
                    primaryHeader5.setGreettingMessageVisibility(0);
                }
                PrimaryHeader primaryHeader6 = this.morePrimaryHeader;
                if (primaryHeader6 != null) {
                    String title = header.getTitle();
                    Intrinsics.checkNotNull(title);
                    primaryHeader6.setTitle(title);
                }
                PrimaryHeader primaryHeader7 = this.morePrimaryHeader;
                if (primaryHeader7 != null) {
                    String subtitle = header.getSubtitle();
                    Intrinsics.checkNotNull(subtitle);
                    primaryHeader7.setSubtitle(subtitle);
                }
            } else {
                PrimaryHeader primaryHeader8 = this.morePrimaryHeader;
                if (primaryHeader8 != null) {
                    primaryHeader8.setGreettingMessageVisibility(8);
                }
            }
        }
        setTextAccessibilityFocus();
        ChatIconBaymaxView chatIconBaymaxView = this.moreChatIcon;
        if (chatIconBaymaxView != null) {
            chatIconBaymaxView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.more.view.MoreScreenFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MoreScreenFragment.setUpHeader$lambda$11(this.f$0, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpHeader$lambda$11(MoreScreenFragment moreScreenFragment, View view) {
        moreScreenFragment.getMoreViewModel().trackMoreTapChatCtaAction();
        moreScreenFragment.getMoreViewModel().onChatSelected();
    }

    private final void setHeaderVisibility(boolean isHeaderVisible) {
        PrimaryHeader primaryHeader = this.morePrimaryHeader;
        if (primaryHeader != null) {
            primaryHeader.setVisibility(isHeaderVisible ? 0 : 8);
        }
    }

    private final void setChatIconVisibility(boolean isChatIconVisible) {
        ChatIconBaymaxView chatIconBaymaxView = this.moreChatIcon;
        if (chatIconBaymaxView != null) {
            chatIconBaymaxView.setVisibility(isChatIconVisible ? 0 : 8);
        }
    }

    private final void initChatFlow() {
        DclFoundationParentActivity dclFoundationParentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(dclFoundationParentActivityRequireActivity, "null cannot be cast to non-null type com.disney.cruise.disneycruise.activities.DclFoundationParentActivity");
        dclFoundationParentActivityRequireActivity.getChatViewModel().getChatNotificationCounterLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.feature.more.view.MoreScreenFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                MoreScreenFragment.initChatFlow$lambda$12(this.f$0, (Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initChatFlow$lambda$12(MoreScreenFragment moreScreenFragment, Integer num) {
        ChatIconBaymaxView chatIconBaymaxView;
        if (num == null || (chatIconBaymaxView = moreScreenFragment.moreChatIcon) == null) {
            return;
        }
        chatIconBaymaxView.setCounter(num.intValue());
    }

    /* JADX INFO: compiled from: MoreScreenFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/more/view/MoreScreenFragment$Companion;", "", "<init>", "()V", "", "presentation", "Lcom/disney/cruise/disneycruise/feature/more/view/MoreScreenFragment;", "newInstance", "(Ljava/lang/String;)Lcom/disney/cruise/disneycruise/feature/more/view/MoreScreenFragment;", "", "MARGIN_200", "I", "MARGIN_ZERO", "ARG_PRESENTATION", "Ljava/lang/String;", "STATE_PLAY_ANIMATION_KEY", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ MoreScreenFragment newInstance$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.newInstance(str);
        }

        public final MoreScreenFragment newInstance(String presentation) {
            MoreScreenFragment moreScreenFragment = new MoreScreenFragment();
            Bundle bundle = new Bundle();
            bundle.putString("presentation", presentation);
            moreScreenFragment.setArguments(bundle);
            return moreScreenFragment;
        }
    }

    public void onClickEvent(int actionEventId, Object action) {
        if (action instanceof Template414) {
            Template414 template414 = (Template414) action;
            String value = template414.getValue();
            this.chatbotDeeplinkPressed = value != null ? StringsKt.contains$default(value, "chat-bot", false, 2, (Object) null) : false;
            getMoreViewModel().onItemClicked(template414);
        }
    }

    public final void setTextAccessibilityFocus() {
        AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
        ChatIconBaymaxView chatIconBaymaxView = this.moreChatIcon;
        Intrinsics.checkNotNull(chatIconBaymaxView);
        accessibilityUtils.setAccessibilityFocus(chatIconBaymaxView, 500L, true);
    }
}
