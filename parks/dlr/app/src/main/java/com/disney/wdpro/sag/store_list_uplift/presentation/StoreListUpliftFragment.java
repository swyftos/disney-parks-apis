package com.disney.wdpro.sag.store_list_uplift.presentation;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.compose.ui.platform.x2;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u;
import androidx.lifecycle.z0;
import c1.a6;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.sag.bag.MyBagFragment;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment;
import com.disney.wdpro.sag.common.OnBackButtonPressedListener;
import com.disney.wdpro.sag.common.components.FullScreenErrorKt;
import com.disney.wdpro.sag.common.components.FullScreenErrorModel;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.sag.purchases.PastPurchasesFragment;
import com.disney.wdpro.sag.store_list_uplift.di.StoreListUpliftModule;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpAction;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpItemModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreClickEvent;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreenKt;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreenModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListTestTags;
import com.disney.wdpro.sag.tutorial.ScanAndGoTutorialActivity;
import com.disney.wdpro.sag.tutorial.model.TutorialLaunchSource;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import g3.g0;
import java.util.Map;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.i0;
import n1.m;
import n1.v4;
import n1.w;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;
import zm0.h0;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 02\u00020\u00012\u00020\u0002:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004R\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010&\u001a\u0004\u0018\u00010%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R.\u0010.\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020, -*\n\u0012\u0004\u0012\u00020,\u0018\u00010+0+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063²\u0006\f\u00102\u001a\u0002018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftFragment;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseFragment;", "Lcom/disney/wdpro/sag/common/OnBackButtonPressedListener;", "<init>", "()V", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel$StoreListUpliftEvent;", "event", "", "handleStoreListEvent", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel$StoreListUpliftEvent;)V", "goBackToPreviousScreen", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onBackPressed", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel;", "viewModel", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel;", "getViewModel", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel;", "setViewModel", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftViewModel;)V", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "getFullScreenLoader", "()Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "Lg/c;", "", "", "kotlin.jvm.PlatformType", "locationPermissionLauncher", "Lg/c;", "Companion", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUiState;", "uiState", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreListUpliftFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreListUpliftFragment.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftFragment\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,234:1\n1282#2,6:235\n1282#2,6:318\n1282#2,6:324\n1282#2,6:330\n1282#2,6:336\n1282#2,6:342\n70#3:241\n67#3,9:242\n70#3:278\n68#3,8:279\n77#3:317\n77#3:351\n80#4,6:251\n87#4,3:266\n90#4,2:275\n80#4,6:287\n87#4,3:302\n90#4,2:311\n94#4:316\n94#4:350\n391#5,9:257\n400#5:277\n391#5,9:293\n400#5,3:313\n401#5,2:348\n4360#6,6:269\n4360#6,6:305\n85#7:352\n1#8:353\n*S KotlinDebug\n*F\n+ 1 StoreListUpliftFragment.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftFragment\n*L\n90#1:235,6\n106#1:318,6\n110#1:324,6\n113#1:330,6\n136#1:336,6\n146#1:342,6\n90#1:241\n90#1:242,9\n93#1:278\n93#1:279,8\n93#1:317\n90#1:351\n90#1:251,6\n90#1:266,3\n90#1:275,2\n93#1:287,6\n93#1:302,3\n93#1:311,2\n93#1:316\n90#1:350\n90#1:257,9\n90#1:277\n93#1:293,9\n93#1:313,3\n90#1:348,2\n90#1:269,6\n93#1:305,6\n85#1:352\n*E\n"})
public final class StoreListUpliftFragment extends ScanAndGoBaseFragment implements OnBackButtonPressedListener {

    @NotNull
    private static final String TAG = "STORE_LIST_UPLIFT";

    @Nullable
    private final FullScreenLoaderDialogFragment fullScreenLoader;

    @NotNull
    private final g.c<String[]> locationPermissionLauncher;

    @Inject
    public StoreListUpliftViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/StoreListUpliftFragment$Companion;", "", "<init>", "()V", "TAG", "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new StoreListUpliftFragment()).p(StoreListUpliftFragment.TAG).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NeedHelpAction.values().length];
            try {
                iArr[NeedHelpAction.PURCHASE_HISTORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NeedHelpAction.VIEW_TUTORIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NeedHelpAction.LEARN_MORE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftFragment$onViewCreated$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftFragment$onViewCreated$1", f = "StoreListUpliftFragment.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftFragment$onViewCreated$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
        @DebugMetadata(c = "com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftFragment$onViewCreated$1$1", f = "StoreListUpliftFragment.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
        static final class C00061 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ StoreListUpliftFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00061(StoreListUpliftFragment storeListUpliftFragment, Continuation<? super C00061> continuation) {
                super(2, continuation);
                this.this$0 = storeListUpliftFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00061(this.this$0, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    h0<StoreListUpliftViewModel.StoreListUpliftEvent> events = this.this$0.getViewModel().getEvents();
                    final StoreListUpliftFragment storeListUpliftFragment = this.this$0;
                    zm0.j jVar = new zm0.j() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftFragment.onViewCreated.1.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((StoreListUpliftViewModel.StoreListUpliftEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final Object emit(StoreListUpliftViewModel.StoreListUpliftEvent storeListUpliftEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                            storeListUpliftFragment.handleStoreListEvent(storeListUpliftEvent);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (events.collect(jVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StoreListUpliftFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e0 viewLifecycleOwner = StoreListUpliftFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                u.b bVar = u.b.STARTED;
                C00061 c00061 = new C00061(StoreListUpliftFragment.this, null);
                this.label = 1;
                if (z0.b(viewLifecycleOwner, bVar, c00061, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public StoreListUpliftFragment() {
        g.c<String[]> cVarRegisterForActivityResult = registerForActivityResult(new h.g(), new g.a() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.c
            public final void a(Object obj) {
                StoreListUpliftFragment.locationPermissionLauncher$lambda$0(this.a, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.locationPermissionLauncher = cVarRegisterForActivityResult;
    }

    private final void goBackToPreviousScreen() {
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleStoreListEvent(StoreListUpliftViewModel.StoreListUpliftEvent event) throws NoWhenBranchMatchedException {
        if (event instanceof StoreListUpliftViewModel.StoreListUpliftEvent.NavigateToMyBag) {
            getNavigator().o(MyBagFragment.Companion.createNavigationEntry$default(MyBagFragment.INSTANCE, true, ((StoreListUpliftViewModel.StoreListUpliftEvent.NavigateToMyBag) event).getStoreId(), true, false, null, null, false, true, 120, null));
            return;
        }
        if (!(event instanceof StoreListUpliftViewModel.StoreListUpliftEvent.NavigateToTutorial)) {
            throw new NoWhenBranchMatchedException();
        }
        com.disney.wdpro.aligator.c navigator = getNavigator();
        ScanAndGoTutorialActivity.Companion companion = ScanAndGoTutorialActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        navigator.o(companion.createNavigationEntry(contextRequireContext, TutorialLaunchSource.STORE_LIST));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void locationPermissionLauncher$lambda$0(StoreListUpliftFragment storeListUpliftFragment, Map map) {
        Intrinsics.checkNotNullParameter(map, "it");
        storeListUpliftFragment.getViewModel().loadStores$scan_and_go_lib_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreateView$lambda$0$0(final StoreListUpliftFragment storeListUpliftFragment, final ComposeView composeView, m mVar, int i) throws NoWhenBranchMatchedException {
        m mVar2 = mVar;
        if (mVar2.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(948873191, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftFragment.onCreateView.<anonymous>.<anonymous> (StoreListUpliftFragment.kt:84)");
            }
            v4 v4VarA = w5.a.a(storeListUpliftFragment.getViewModel().getUiState(), (e0) null, (u.b) null, (CoroutineContext) null, mVar2, 0, 7);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            Object objN = mVar2.N();
            m.a aVar2 = m.a;
            if (objN == aVar2.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.g
                    public final Object invoke(Object obj) {
                        return StoreListUpliftFragment.onCreateView$lambda$0$0$1$0((g0) obj);
                    }
                };
                mVar2.G(objN);
            }
            androidx.compose.ui.e eVarF = g3.u.f(aVar, false, (Function1) objN, 1, (Object) null);
            b2.e.a aVar3 = b2.e.a;
            d0 d0VarI = q.i(aVar3.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarF);
            z2.g.a aVar4 = z2.g.k0;
            Function0 function0A = aVar4.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            m mVarA = z4.a(mVar2);
            z4.b(mVarA, d0VarI, aVar4.e());
            z4.b(mVarA, i0VarF, aVar4.g());
            Function2 function2B = aVar4.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar4.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            StoreListUiState storeListUiStateOnCreateView$lambda$0$0$0 = onCreateView$lambda$0$0$0(v4VarA);
            if (storeListUiStateOnCreateView$lambda$0$0$0 instanceof StoreListUiState.Loading) {
                mVar2.s(-1500868066);
                androidx.compose.ui.e eVarA = x2.a(i3.f(aVar, 0.0f, 1, (Object) null), StoreListTestTags.LOADING_INDICATOR);
                d0 d0VarI2 = q.i(aVar3.e(), false);
                int iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                i0 i0VarF2 = mVar2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar2, eVarA);
                Function0 function0A2 = aVar4.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A2);
                } else {
                    mVar2.g();
                }
                m mVarA2 = z4.a(mVar2);
                z4.b(mVarA2, d0VarI2, aVar4.e());
                z4.b(mVarA2, i0VarF2, aVar4.g());
                Function2 function2B2 = aVar4.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE2, aVar4.f());
                a6.e((androidx.compose.ui.e) null, xp.a.c(), 0.0f, 0L, 0, mVar, 0, 29);
                mVar2 = mVar;
                mVar2.i();
                mVar2.q();
            } else if (storeListUiStateOnCreateView$lambda$0$0$0 instanceof StoreListUiState.Content) {
                mVar2.s(-1500307989);
                StoreListScreenModel screenModel = ((StoreListUiState.Content) storeListUiStateOnCreateView$lambda$0$0$0).getScreenModel();
                boolean zP = mVar2.P(storeListUpliftFragment);
                Object objN2 = mVar2.N();
                if (zP || objN2 == aVar2.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.h
                        public final Object invoke() {
                            return StoreListUpliftFragment.onCreateView$lambda$0$0$2$1$0(this.a);
                        }
                    };
                    mVar2.G(objN2);
                }
                Function0 function0 = (Function0) objN2;
                boolean zP2 = mVar2.P(storeListUpliftFragment);
                Object objN3 = mVar2.N();
                if (zP2 || objN3 == aVar2.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.i
                        public final Object invoke(Object obj) {
                            return StoreListUpliftFragment.onCreateView$lambda$0$0$2$2$0(this.a, (StoreClickEvent) obj);
                        }
                    };
                    mVar2.G(objN3);
                }
                Function1 function1 = (Function1) objN3;
                boolean zP3 = mVar2.P(storeListUpliftFragment) | mVar2.P(composeView);
                Object objN4 = mVar2.N();
                if (zP3 || objN4 == aVar2.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.j
                        public final Object invoke(Object obj) {
                            return StoreListUpliftFragment.onCreateView$lambda$0$0$2$3$0(this.a, composeView, (NeedHelpItemModel) obj);
                        }
                    };
                    mVar2.G(objN4);
                }
                Function1 function2 = (Function1) objN4;
                boolean zP4 = mVar2.P(storeListUpliftFragment);
                Object objN5 = mVar2.N();
                if (zP4 || objN5 == aVar2.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.k
                        public final Object invoke(Object obj) {
                            return StoreListUpliftFragment.onCreateView$lambda$0$0$2$4$0(this.a, ((Boolean) obj).booleanValue());
                        }
                    };
                    mVar2.G(objN5);
                }
                StoreListScreenKt.StoreListScreen(null, screenModel, function0, function1, function2, (Function1) objN5, mVar2, 0, 1);
                mVar2.q();
            } else {
                if (!(storeListUiStateOnCreateView$lambda$0$0$0 instanceof StoreListUiState.Error)) {
                    mVar2.s(-1156793640);
                    mVar2.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar2.s(-1498041579);
                androidx.compose.ui.e eVarA2 = x2.a(aVar, StoreListTestTags.ERROR_SCREEN);
                FullScreenErrorModel errorModel = ((StoreListUiState.Error) storeListUiStateOnCreateView$lambda$0$0$0).getErrorModel();
                boolean zP5 = mVar2.P(storeListUpliftFragment);
                Object objN6 = mVar2.N();
                if (zP5 || objN6 == aVar2.a()) {
                    objN6 = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.l
                        public final Object invoke() {
                            return StoreListUpliftFragment.onCreateView$lambda$0$0$2$5$0(this.a);
                        }
                    };
                    mVar2.G(objN6);
                }
                FullScreenErrorKt.FullScreenError(errorModel, (Function0) objN6, eVarA2, mVar2, 384, 0);
                mVar2.q();
            }
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2.n();
        }
        return Unit.INSTANCE;
    }

    private static final StoreListUiState onCreateView$lambda$0$0$0(v4<? extends StoreListUiState> v4Var) {
        return (StoreListUiState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$1$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.e0.a(g0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$2$1$0(StoreListUpliftFragment storeListUpliftFragment) {
        storeListUpliftFragment.getViewModel().recordCloseBegin();
        storeListUpliftFragment.goBackToPreviousScreen();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$2$2$0(StoreListUpliftFragment storeListUpliftFragment, StoreClickEvent storeClickEvent) {
        Intrinsics.checkNotNullParameter(storeClickEvent, "event");
        storeListUpliftFragment.getViewModel().onStoreSelected(storeClickEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreateView$lambda$0$0$2$3$0(final StoreListUpliftFragment storeListUpliftFragment, ComposeView composeView, NeedHelpItemModel needHelpItemModel) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(needHelpItemModel, ScanAndGoApiPathConstants.PATH_ITEM);
        int i = WhenMappings.$EnumSwitchMapping$0[needHelpItemModel.getAction().ordinal()];
        if (i == 1) {
            storeListUpliftFragment.getViewModel().handlePurchaseHistoryAnalytics();
            storeListUpliftFragment.navigate(PastPurchasesFragment.Companion.createNavigationEntry$default(PastPurchasesFragment.INSTANCE, false, 1, null), true, new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.a
                public final Object invoke() {
                    return StoreListUpliftFragment.onCreateView$lambda$0$0$2$3$0$0(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.d
                public final Object invoke() {
                    return StoreListUpliftFragment.onCreateView$lambda$0$0$2$3$0$1(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.e
                public final Object invoke() {
                    return StoreListUpliftFragment.onCreateView$lambda$0$0$2$3$0$2(this.a);
                }
            }, new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.f
                public final Object invoke() {
                    return StoreListUpliftFragment.onCreateView$lambda$0$0$2$3$0$3(this.a);
                }
            });
        } else if (i == 2) {
            storeListUpliftFragment.getViewModel().launchTutorial();
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            String deeplink = needHelpItemModel.getDeeplink();
            if (deeplink != null) {
                com.disney.wdpro.fnb.commons.util.h.f(composeView.getContext(), deeplink);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$2$3$0$0(StoreListUpliftFragment storeListUpliftFragment) {
        storeListUpliftFragment.getViewModel().recordPastOrdersSecondaryLoginSuccess();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$2$3$0$1(StoreListUpliftFragment storeListUpliftFragment) {
        storeListUpliftFragment.getViewModel().recordPastOrdersSecondaryLoginFailure();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$2$3$0$2(StoreListUpliftFragment storeListUpliftFragment) {
        storeListUpliftFragment.getViewModel().recordPastOrdersSecondaryLoginBegin();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$2$3$0$3(StoreListUpliftFragment storeListUpliftFragment) {
        storeListUpliftFragment.getViewModel().recordPastOrdersSecondaryLoginCancel();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$2$4$0(StoreListUpliftFragment storeListUpliftFragment, boolean z) {
        storeListUpliftFragment.getViewModel().onExpandCollapseToggled(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$2$5$0(StoreListUpliftFragment storeListUpliftFragment) {
        r activity = storeListUpliftFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    @Nullable
    public FullScreenLoaderDialogFragment getFullScreenLoader() {
        return this.fullScreenLoader;
    }

    @NotNull
    public final StoreListUpliftViewModel getViewModel() {
        StoreListUpliftViewModel storeListUpliftViewModel = this.viewModel;
        if (storeListUpliftViewModel != null) {
            return storeListUpliftViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        getScanAndGoComponent().storeListUpliftSubcomponentBuilder().storeListUpliftModule(new StoreListUpliftModule(this)).build().inject(this);
    }

    @Override // com.disney.wdpro.sag.common.OnBackButtonPressedListener
    public void onBackPressed() {
        getViewModel().recordCloseBegin();
        goBackToPreviousScreen();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setViewCompositionStrategy(f3.d.b);
        composeView.setContent(v.c(948873191, true, new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.b
            public final Object invoke(Object obj, Object obj2) {
                return StoreListUpliftFragment.onCreateView$lambda$0$0(this.a, composeView, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    public void onPause() {
        getViewModel().onPause$scan_and_go_lib_release();
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        getViewModel().onResume$scan_and_go_lib_release();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getHeaderManager().hideActionBarHeaderNoAnimation();
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(f0.a(viewLifecycleOwner), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        Context context = getContext();
        if (context == null || !com.disney.wdpro.fnb.commons.util.h.c(context, "android.permission.ACCESS_FINE_LOCATION")) {
            this.locationPermissionLauncher.a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
        } else {
            getViewModel().loadStores$scan_and_go_lib_release();
        }
    }

    public final void setViewModel(@NotNull StoreListUpliftViewModel storeListUpliftViewModel) {
        Intrinsics.checkNotNullParameter(storeListUpliftViewModel, "<set-?>");
        this.viewModel = storeListUpliftViewModel;
    }
}
