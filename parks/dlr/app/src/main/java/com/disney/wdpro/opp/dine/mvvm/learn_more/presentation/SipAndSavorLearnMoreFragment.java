package com.disney.wdpro.opp.dine.mvvm.learn_more.presentation;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.learn_more.di.SipAndSavorLearnMoreSubComponent;
import com.disney.wdpro.opp.dine.mvvm.learn_more.presentation.SipAndSavorLearnMoreFragment;
import com.disney.wdpro.opp.dine.mvvm.learn_more.presentation.components.SipAndSavorLearnMoreScreenKt;
import com.disney.wdpro.support.anim.e;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002('B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010&\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006+²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "<init>", "()V", "Landroid/content/Context;", "context", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/opp/dine/mvvm/learn_more/di/SipAndSavorLearnMoreSubComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/learn_more/di/SipAndSavorLearnMoreSubComponent;", "Lcom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreFragment$Listener;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreViewModel;", "viewModel", "Companion", "Listener", "Lcom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreViewModel$SipAndSavorState;", "model", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSipAndSavorLearnMoreFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SipAndSavorLearnMoreFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,77:1\n34#2,3:78\n37#2:82\n34#3:81\n85#4:83\n*S KotlinDebug\n*F\n+ 1 SipAndSavorLearnMoreFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreFragment\n*L\n35#1:78,3\n35#1:82\n35#1:81\n58#1:83\n*E\n"})
public final class SipAndSavorLearnMoreFragment extends MobileOrderBaseFragment {

    @Nullable
    private SipAndSavorLearnMoreSubComponent component;

    @Nullable
    private Listener listener;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: g30.a
        public final Object invoke() {
            return SipAndSavorLearnMoreFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<SipAndSavorLearnMoreViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "createFragmentNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final FragmentNavigationEntry createFragmentNavigationEntry() {
            return new FragmentNavigationEntry.b(new SipAndSavorLearnMoreFragment()).withAnimations(new e()).k();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "mobileOrderSipAndSavorSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/learn_more/di/SipAndSavorLearnMoreSubComponent;", "getMobileOrderSipAndSavorSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/learn_more/di/SipAndSavorLearnMoreSubComponent;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @Nullable
        SipAndSavorLearnMoreSubComponent getMobileOrderSipAndSavorSubComponent();
    }

    @JvmStatic
    @Nullable
    public static final FragmentNavigationEntry createFragmentNavigationEntry() {
        return INSTANCE.createFragmentNavigationEntry();
    }

    private final SipAndSavorLearnMoreViewModel getViewModel() {
        return (SipAndSavorLearnMoreViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0(SipAndSavorLearnMoreFragment sipAndSavorLearnMoreFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-149845644, i, -1, "com.disney.wdpro.opp.dine.mvvm.learn_more.presentation.SipAndSavorLearnMoreFragment.onCreateView.<anonymous>.<anonymous> (SipAndSavorLearnMoreFragment.kt:57)");
            }
            v4 v4VarA = j4.a(sipAndSavorLearnMoreFragment.getViewModel().getSipAndSavorState(), (CoroutineContext) null, mVar, 0, 1);
            OppActionsActivity oppActions = sipAndSavorLearnMoreFragment.getOppActions();
            if (oppActions != null) {
                oppActions.setHeaderTitle(onCreateView$lambda$0$0$0(v4VarA).getTitle());
            }
            SipAndSavorLearnMoreScreenKt.SipAndSavorLearnMoreScreen(onCreateView$lambda$0$0$0(v4VarA).getContentText(), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final SipAndSavorLearnMoreViewModel.SipAndSavorState onCreateView$lambda$0$0$0(v4<SipAndSavorLearnMoreViewModel.SipAndSavorState> v4Var) {
        return (SipAndSavorLearnMoreViewModel.SipAndSavorState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SipAndSavorLearnMoreViewModel viewModel_delegate$lambda$0(SipAndSavorLearnMoreFragment sipAndSavorLearnMoreFragment) {
        return (SipAndSavorLearnMoreViewModel) v1.d(sipAndSavorLearnMoreFragment, sipAndSavorLearnMoreFragment.getViewModelFactory()).a(SipAndSavorLearnMoreViewModel.class);
    }

    @NotNull
    public final k<SipAndSavorLearnMoreViewModel> getViewModelFactory() {
        k<SipAndSavorLearnMoreViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        SipAndSavorLearnMoreSubComponent mobileOrderSipAndSavorSubComponent = listener != null ? listener.getMobileOrderSipAndSavorSubComponent() : null;
        this.component = mobileOrderSipAndSavorSubComponent;
        if (mobileOrderSipAndSavorSubComponent != null) {
            mobileOrderSipAndSavorSubComponent.inject(this);
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setContent(v.c(-149845644, true, new Function2() { // from class: g30.b
            public final Object invoke(Object obj, Object obj2) {
                return SipAndSavorLearnMoreFragment.onCreateView$lambda$0$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    public final void setViewModelFactory(@NotNull k<SipAndSavorLearnMoreViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
