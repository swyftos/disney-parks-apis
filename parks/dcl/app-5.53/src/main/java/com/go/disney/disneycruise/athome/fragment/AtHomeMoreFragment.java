package com.go.disney.disneycruise.athome.fragment;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.AtHomeComponent;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.di.AtHomeMoreFragmentModule;
import com.go.disney.disneycruise.athome.ewcs.EwcsFetchConsentTokenTriggerUseCase;
import com.go.disney.disneycruise.athome.ewcs.EwcsFetchTrigger;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.MagicBandHalfStackUIUtils;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeMoreViewModel;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.adapter.BorderedWhiteButtonDA;
import com.go.disney.disneycruise.common.adapter.BorderedWhiteButtonRM;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaRM;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.ListItemCtaRM;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.ext.ViewModelExtensionsKt;
import com.go.disney.disneycruise.common.model.MediaData;
import com.go.disney.disneycruise.common.view.PrimaryHeader;
import com.go.disney.disneycruise.more.MoreViewState;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.more.adapter.MoreScreenModelWrapper;
import com.go.disney.disneycruise.more.model.HeaderModel;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler.VirtualQueueJobServiceHelper;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: AtHomeMoreFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \\2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\\B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020#H\u0016J&\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001a\u00104\u001a\u00020%2\u0006\u00105\u001a\u00020/2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u00106\u001a\u00020%H\u0016J\b\u00107\u001a\u00020%H\u0016J\b\u00108\u001a\u00020%H\u0016J\b\u00109\u001a\u00020%H\u0016J\u0010\u0010:\u001a\u00020%2\u0006\u0010;\u001a\u00020'H\u0016J\u0012\u0010<\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010=\u001a\u00020%H\u0002J\b\u0010>\u001a\u00020%H\u0002J\u001c\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020#2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010BH\u0002J\u0010\u0010C\u001a\u00020%2\u0006\u00105\u001a\u00020/H\u0002J\u0012\u0010D\u001a\u00020%2\b\u0010A\u001a\u0004\u0018\u00010EH\u0002J\u0010\u0010F\u001a\u00020%2\u0006\u0010A\u001a\u00020GH\u0002J\u0010\u0010H\u001a\u00020%2\u0006\u0010A\u001a\u00020IH\u0002J\b\u0010J\u001a\u00020KH\u0002J\u0012\u0010L\u001a\u00020%2\b\u0010M\u001a\u0004\u0018\u00010NH\u0016J\u0010\u0010O\u001a\u00020%2\u0006\u0010P\u001a\u00020QH\u0016J\u0010\u0010R\u001a\u00020%2\u0006\u0010P\u001a\u00020SH\u0016J\b\u0010T\u001a\u00020%H\u0002J\b\u0010U\u001a\u00020%H\u0002J\b\u0010V\u001a\u00020%H\u0014J\b\u0010W\u001a\u00020#H\u0014J\u0010\u0010X\u001a\u00020%2\u0006\u0010Y\u001a\u00020ZH\u0016J\b\u0010[\u001a\u00020%H\u0016R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeMoreFragment;", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment;", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaDA$ActionsListener;", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaDA$ActionsListener;", "Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonDA$ActionsListener;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "<init>", "()V", "moreAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "getMoreAdapter", "()Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "setMoreAdapter", "(Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;)V", "moreViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMoreViewModel;", "getMoreViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setMoreViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "ewcsFetchConsentTokenTriggerUseCase", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchConsentTokenTriggerUseCase;", "getEwcsFetchConsentTokenTriggerUseCase", "()Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchConsentTokenTriggerUseCase;", "setEwcsFetchConsentTokenTriggerUseCase", "(Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchConsentTokenTriggerUseCase;)V", "ewcsScope", "Lkotlinx/coroutines/CoroutineScope;", "moreAtHomeViewModel", "getMoreAtHomeViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMoreViewModel;", "moreAtHomeViewModel$delegate", "Lkotlin/Lazy;", "playLottieAnimation", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onHiddenChanged", "hidden", "moreRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "morePrimaryHeader", "Lcom/go/disney/disneycruise/common/view/PrimaryHeader;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onStart", "onResume", "onPause", "trackState", "onSaveInstanceState", "outState", "onViewStateRestored", "showShopOnBoardDialog", "doLogOut", "setUpHeader", "isAuthenticated", "state", "Lcom/go/disney/disneycruise/more/adapter/MoreScreenModelWrapper;", "setUpView", "onMoreStateChanged", "Lcom/go/disney/disneycruise/more/MoreViewState;", "onAuthenticatedState", "Lcom/go/disney/disneycruise/more/MoreViewState$GuestAuthenticated;", "onUnauthenticatedState", "Lcom/go/disney/disneycruise/more/MoreViewState$GuestUnauthenticated;", "getLayoutId", "", "onHyperlinkClicked", "url", "", "onListItemCtaClicked", "item", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaRM;", "onFeaturedListItemCtaClicked", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaRM;", "showMagicBandHalfStack", "showAddReservation", "restoreViewsState", "autoUpdate", "onBorderedWhiteButtonClicked", "borderedWhiteButtonRM", "Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonRM;", "updateProfileUi", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAtHomeMoreFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeMoreFragment.kt\ncom/go/disney/disneycruise/athome/fragment/AtHomeMoreFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,289:1\n39#2,2:290\n27#2:292\n41#2:293\n11#2,3:295\n14#2:299\n1#3:294\n11#4:298\n*S KotlinDebug\n*F\n+ 1 AtHomeMoreFragment.kt\ncom/go/disney/disneycruise/athome/fragment/AtHomeMoreFragment\n*L\n109#1:290,2\n109#1:292\n109#1:293\n71#1:295,3\n71#1:299\n71#1:298\n*E\n"})
public final class AtHomeMoreFragment extends AtHomeBaseFragment implements ListItemCtaDA.ActionsListener, FeaturedListItemCtaDA.ActionsListener, BorderedWhiteButtonDA.ActionsListener, OnHyperlinkClickListener {
    public static final String CONFIRMATION_NUMBER = "confirmation number";
    public static final String STATE_PLAY_ANIMATION_KEY = "STATE_PLAY_ANIMATION_KEY";

    @Inject
    public EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase;

    @Inject
    public DclBaseAdapter moreAdapter;
    private PrimaryHeader morePrimaryHeader;
    private RecyclerView moreRecyclerView;

    @Inject
    public DclViewModelFactory<AtHomeMoreViewModel> moreViewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final CoroutineScope ewcsScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));

    /* JADX INFO: renamed from: moreAtHomeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy moreAtHomeViewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment$$ExternalSyntheticLambda4
        public final Object invoke() {
            return AtHomeMoreFragment.moreAtHomeViewModel_delegate$lambda$0(this.f$0);
        }
    });
    private boolean playLottieAnimation = true;

    @JvmStatic
    public static final AtHomeMoreFragment newInstance(Item item) {
        return INSTANCE.newInstance(item);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected boolean autoUpdate() {
        return true;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
    }

    public final DclBaseAdapter getMoreAdapter() {
        DclBaseAdapter dclBaseAdapter = this.moreAdapter;
        if (dclBaseAdapter != null) {
            return dclBaseAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("moreAdapter");
        return null;
    }

    public final void setMoreAdapter(DclBaseAdapter dclBaseAdapter) {
        Intrinsics.checkNotNullParameter(dclBaseAdapter, "<set-?>");
        this.moreAdapter = dclBaseAdapter;
    }

    public final DclViewModelFactory<AtHomeMoreViewModel> getMoreViewModelFactory() {
        DclViewModelFactory<AtHomeMoreViewModel> dclViewModelFactory = this.moreViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("moreViewModelFactory");
        return null;
    }

    public final void setMoreViewModelFactory(DclViewModelFactory<AtHomeMoreViewModel> dclViewModelFactory) {
        Intrinsics.checkNotNullParameter(dclViewModelFactory, "<set-?>");
        this.moreViewModelFactory = dclViewModelFactory;
    }

    public final EwcsFetchConsentTokenTriggerUseCase getEwcsFetchConsentTokenTriggerUseCase() {
        EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase = this.ewcsFetchConsentTokenTriggerUseCase;
        if (ewcsFetchConsentTokenTriggerUseCase != null) {
            return ewcsFetchConsentTokenTriggerUseCase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ewcsFetchConsentTokenTriggerUseCase");
        return null;
    }

    public final void setEwcsFetchConsentTokenTriggerUseCase(EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase) {
        Intrinsics.checkNotNullParameter(ewcsFetchConsentTokenTriggerUseCase, "<set-?>");
        this.ewcsFetchConsentTokenTriggerUseCase = ewcsFetchConsentTokenTriggerUseCase;
    }

    private final AtHomeMoreViewModel getMoreAtHomeViewModel() {
        return (AtHomeMoreViewModel) this.moreAtHomeViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtHomeMoreViewModel moreAtHomeViewModel_delegate$lambda$0(AtHomeMoreFragment atHomeMoreFragment) {
        return (AtHomeMoreViewModel) ViewModelProviders.of(atHomeMoreFragment, atHomeMoreFragment.getMoreViewModelFactory()).get(AtHomeMoreViewModel.class);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        AtHomeComponent atHomeComponent = ((AtHomeComponentProvider) application).getAtHomeComponent();
        AtHomeFoundationBaseActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity");
        atHomeComponent.plus(new AtHomeMoreFragmentModule(this, activity)).inject(this);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            PrimaryHeader primaryHeader = this.morePrimaryHeader;
            if (primaryHeader != null) {
                primaryHeader.pauseLottieAnimation();
                return;
            }
            return;
        }
        PrimaryHeader primaryHeader2 = this.morePrimaryHeader;
        if (primaryHeader2 != null) {
            primaryHeader2.startLottieAnimation();
        }
        BuildersKt.launch$default(this.ewcsScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment$onHiddenChanged$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeMoreFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment$onHiddenChanged$1", f = "AtHomeMoreFragment.kt", i = {}, l = {VirtualQueueJobServiceHelper.DEFAULT_DELAY}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeMoreFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase = AtHomeMoreFragment.this.getEwcsFetchConsentTokenTriggerUseCase();
                EwcsFetchTrigger ewcsFetchTrigger = EwcsFetchTrigger.MORE_SCREEN;
                this.label = 1;
                if (ewcsFetchConsentTokenTriggerUseCase.execute(ewcsFetchTrigger, this) == coroutine_suspended) {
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

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(getLayoutId(), container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUpView(view);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onStart() {
        super.onStart();
        LiveData<MoreViewState> moreStateLiveData$dcl_athome_release = getMoreAtHomeViewModel().getMoreStateLiveData$dcl_athome_release();
        ViewModelExtensionsKt.unObserve(this, moreStateLiveData$dcl_athome_release);
        moreStateLiveData$dcl_athome_release.observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment$onStart$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onMoreStateChanged((MoreViewState) t);
            }
        });
        getMoreAtHomeViewModel().startFlow();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment$onResume$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomeMoreFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment$onResume$1", f = "AtHomeMoreFragment.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    static final class C05011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05011(Continuation<? super C05011> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeMoreFragment.this.new C05011(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase = AtHomeMoreFragment.this.getEwcsFetchConsentTokenTriggerUseCase();
                EwcsFetchTrigger ewcsFetchTrigger = EwcsFetchTrigger.MORE_SCREEN;
                this.label = 1;
                if (ewcsFetchConsentTokenTriggerUseCase.execute(ewcsFetchTrigger, this) == coroutine_suspended) {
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

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        BuildersKt.launch$default(this.ewcsScope, (CoroutineContext) null, (CoroutineStart) null, new C05011(null), 3, (Object) null);
        if (this.playLottieAnimation) {
            PrimaryHeader primaryHeader = this.morePrimaryHeader;
            if (primaryHeader != null) {
                primaryHeader.startLottieAnimation();
            }
            this.playLottieAnimation = false;
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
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
        super.onSaveInstanceState(outState);
        outState.putBoolean(STATE_PLAY_ANIMATION_KEY, this.playLottieAnimation);
    }

    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            this.playLottieAnimation = savedInstanceState.getBoolean(STATE_PLAY_ANIMATION_KEY, false);
        }
    }

    private final void showShopOnBoardDialog() {
        AlertDialog.Builder negativeButton;
        Bundle arguments = getArguments();
        final Item item = (Item) (arguments != null ? arguments.getSerializable(Constants.SELECTED_ITEM) : null);
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        if (item != null && getMoreAtHomeViewModel().isEnableToCopyReservationNumber()) {
            negativeButton = builder.setCancelable(false).setTitle(R.string.start_shopping_dialog_title).setMessage(R.string.start_shopping_dialog_message).setPositiveButton(R.string.continue_btn, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    AtHomeMoreFragment.showShopOnBoardDialog$lambda$2(this.f$0, item, dialogInterface, i);
                }
            });
        } else {
            negativeButton = builder.setMessage(R.string.open_in_browser).setPositiveButton(com.disney.wdpro.R.string.dialog_button_ok, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    AtHomeMoreFragment.showShopOnBoardDialog$lambda$3(this.f$0, dialogInterface, i);
                }
            }).setNegativeButton(R$string.dcl_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    AtHomeMoreFragment.showShopOnBoardDialog$lambda$4(dialogInterface, i);
                }
            });
        }
        negativeButton.create();
        negativeButton.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showShopOnBoardDialog$lambda$2(AtHomeMoreFragment atHomeMoreFragment, Item item, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        Object systemService = atHomeMoreFragment.requireActivity().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(CONFIRMATION_NUMBER, item != null ? item.getConfirmationNumber() : null));
        atHomeMoreFragment.getMoreAtHomeViewModel().navigateToRoute("dcl://more/onboard_gifts");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showShopOnBoardDialog$lambda$3(AtHomeMoreFragment atHomeMoreFragment, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        atHomeMoreFragment.getMoreAtHomeViewModel().navigateToRoute("dcl://more/onboard_gifts");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showShopOnBoardDialog$lambda$4(DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doLogOut() {
        DclFoundationAtHomeActivity dclFoundationAtHomeActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(dclFoundationAtHomeActivityRequireActivity, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity");
        dclFoundationAtHomeActivityRequireActivity.cancelLoginCheckTask();
        getMoreAtHomeViewModel().doLogOut();
    }

    static /* synthetic */ void setUpHeader$default(AtHomeMoreFragment atHomeMoreFragment, boolean z, MoreScreenModelWrapper moreScreenModelWrapper, int i, Object obj) {
        if ((i & 2) != 0) {
            moreScreenModelWrapper = null;
        }
        atHomeMoreFragment.setUpHeader(z, moreScreenModelWrapper);
    }

    private final void setUpHeader(boolean isAuthenticated, MoreScreenModelWrapper state) {
        HeaderModel headerModelValues;
        String subtitle;
        PrimaryHeader primaryHeader;
        HeaderModel headerModelValues2;
        String title;
        PrimaryHeader primaryHeader2;
        MediaData mediaData = new MediaData(MediaData.MediaType.ANIMATION, "more_menu_animation_at_home.json");
        PrimaryHeader primaryHeader3 = this.morePrimaryHeader;
        if (primaryHeader3 != null) {
            primaryHeader3.setImageHeader(mediaData);
        }
        if (isAuthenticated) {
            PrimaryHeader primaryHeader4 = this.morePrimaryHeader;
            if (primaryHeader4 != null) {
                primaryHeader4.setGreettingMessageVisibility(0);
            }
            if (state != null && (headerModelValues2 = state.getHeaderModelValues()) != null && (title = headerModelValues2.getTitle()) != null && (primaryHeader2 = this.morePrimaryHeader) != null) {
                primaryHeader2.setTitle(title);
            }
            if (state == null || (headerModelValues = state.getHeaderModelValues()) == null || (subtitle = headerModelValues.getSubtitle()) == null || (primaryHeader = this.morePrimaryHeader) == null) {
                return;
            }
            primaryHeader.setSubtitle(subtitle);
            return;
        }
        PrimaryHeader primaryHeader5 = this.morePrimaryHeader;
        if (primaryHeader5 != null) {
            primaryHeader5.setGreettingMessageVisibility(8);
        }
    }

    private final void setUpView(View view) {
        this.moreRecyclerView = view.findViewById(R.id.moreRecyclerView);
        this.morePrimaryHeader = (PrimaryHeader) view.findViewById(R.id.morePrimaryHeader);
        RecyclerView recyclerView = this.moreRecyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(getMoreAdapter());
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMoreStateChanged(MoreViewState state) {
        if (state instanceof MoreViewState.GuestUnauthenticated) {
            onUnauthenticatedState((MoreViewState.GuestUnauthenticated) state);
        } else if (state instanceof MoreViewState.GuestAuthenticated) {
            onAuthenticatedState((MoreViewState.GuestAuthenticated) state);
        }
    }

    private final void onAuthenticatedState(MoreViewState.GuestAuthenticated state) {
        setUpHeader(true, state.getMoreScreenModelWrapper());
        getMoreAdapter().setItems(state.getMoreScreenModelWrapper().getListRecyclerViewType());
    }

    private final void onUnauthenticatedState(MoreViewState.GuestUnauthenticated state) {
        setUpHeader$default(this, false, null, 2, null);
        getMoreAdapter().setItems(state.getMoreScreenModelWrapper().getListRecyclerViewType());
    }

    private final int getLayoutId() {
        return R.layout.view_more_athome_screen;
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(String url) {
        Utils.openInBrowserDialog(url, requireContext());
    }

    @Override // com.go.disney.disneycruise.common.adapter.ListItemCtaDA.ActionsListener
    public void onListItemCtaClicked(ListItemCtaRM item) {
        Intrinsics.checkNotNullParameter(item, "item");
        getMoreAtHomeViewModel().onListItemCtaClicked(item.getPath());
    }

    @Override // com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaDA.ActionsListener
    public void onFeaturedListItemCtaClicked(FeaturedListItemCtaRM item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String path = item.getPath();
        if (path != null) {
            if (StringsKt.contains$default(path, "more/onboard_gifts", false, 2, (Object) null)) {
                showShopOnBoardDialog();
            }
            if (StringsKt.contains$default(path, "magic-bands/halfstack", false, 2, (Object) null)) {
                showMagicBandHalfStack();
            }
            if (StringsKt.contains$default(path, "more/add_reservation", false, 2, (Object) null)) {
                showAddReservation();
            }
        }
        getMoreAtHomeViewModel().onFeaturedListItemCtaClicked(item.getPath());
    }

    private final void showMagicBandHalfStack() {
        MagicBandHalfStackFragment.Companion companion = MagicBandHalfStackFragment.INSTANCE;
        MagicBandHalfStackUIUtils magicBandHalfStackUIUtils = MagicBandHalfStackUIUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MagicBandHalfStackFragment.Companion.newInstance$default(companion, 0, false, false, null, magicBandHalfStackUIUtils.getMagicBandHalfStackDto(contextRequireContext, "magic-bands/halfstack"), 15, null).show(getChildFragmentManager(), AtHomeMoreFragment.class.getSimpleName());
    }

    private final void showAddReservation() {
        DclFoundationAtHomeActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity");
        activity.deeplinkWith(Uri.parse("more/add_reservation"));
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void restoreViewsState() {
        getMoreAtHomeViewModel().startFlow();
    }

    @Override // com.go.disney.disneycruise.common.adapter.BorderedWhiteButtonDA.ActionsListener
    public void onBorderedWhiteButtonClicked(BorderedWhiteButtonRM borderedWhiteButtonRM) {
        Intrinsics.checkNotNullParameter(borderedWhiteButtonRM, "borderedWhiteButtonRM");
        getMoreAtHomeViewModel().trackMoreTapSignOut();
        showSignOutDialog(new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeMoreFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.doLogOut();
            }
        });
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void updateProfileUi() {
        getMoreAtHomeViewModel().startFlow();
    }

    /* JADX INFO: compiled from: AtHomeMoreFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeMoreFragment$Companion;", "", "<init>", "()V", AtHomeMoreFragment.STATE_PLAY_ANIMATION_KEY, "", "CONFIRMATION_NUMBER", "newInstance", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeMoreFragment;", "item", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final AtHomeMoreFragment newInstance(Item item) {
            AtHomeMoreFragment atHomeMoreFragment = new AtHomeMoreFragment();
            Bundle bundle = new Bundle();
            if (item != null) {
                bundle.putSerializable(Constants.SELECTED_ITEM, item);
            }
            atHomeMoreFragment.setArguments(bundle);
            return atHomeMoreFragment;
        }
    }
}
