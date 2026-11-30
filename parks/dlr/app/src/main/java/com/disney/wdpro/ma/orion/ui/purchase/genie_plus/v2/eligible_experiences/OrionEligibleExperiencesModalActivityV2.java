package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.compose.ui.e;
import androidx.lifecycle.f0;
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalConfig;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesScreenState;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.di.OrionActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivityModule;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.navigation.OrionEligibleExperiencesNavData;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalBaseActivity;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import d.n;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import n1.m;
import n1.v4;
import n1.w;
import n1.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\u0016\u0010\u0019\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001e²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010 X\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\"X\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalActivityV2;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalBaseActivity;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "handleModalEvents", "it", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$EligibleExperiencesScreenEvent;", "onModalDismissed", OrionDeepLinkConstants.FINISH_KEY, "init", "parkIds", "", "", "Companion", "orion-ui_release", "uiState", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState;", "screenContentErrorState", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$ScreenContentError;"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionEligibleExperiencesModalActivityV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionEligibleExperiencesModalActivityV2.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalActivityV2\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,95:1\n9#2,4:96\n16#3,3:100\n19#3:104\n16#4:103\n1282#5,6:105\n85#6:111\n85#6:112\n*S KotlinDebug\n*F\n+ 1 OrionEligibleExperiencesModalActivityV2.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalActivityV2\n*L\n45#1:96,4\n33#1:100,3\n33#1:104\n33#1:103\n58#1:105,6\n52#1:111\n53#1:112\n*E\n"})
public final class OrionEligibleExperiencesModalActivityV2 extends DaggerOptionalBaseActivity {

    @NotNull
    private static final String ELIGIBLE_EXPERIENCES_NAV_DATA = "ELIGIBLE_EXPERIENCES_NAV_DATA";

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.a
        public final Object invoke() {
            return OrionEligibleExperiencesModalActivityV2.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionEligibleExperiencesModalViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalActivityV2$Companion;", "", "<init>", "()V", OrionEligibleExperiencesModalActivityV2.ELIGIBLE_EXPERIENCES_NAV_DATA, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "navData", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/navigation/OrionEligibleExperiencesNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionEligibleExperiencesNavData navData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(navData, "navData");
            Intent intent = new Intent(context, (Class<?>) OrionEligibleExperiencesModalActivityV2.class);
            intent.putExtra(OrionEligibleExperiencesModalActivityV2.ELIGIBLE_EXPERIENCES_NAV_DATA, navData);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalActivityV2$onCreate$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$EligibleExperiencesScreenEvent;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalActivityV2$onCreate$2", f = "OrionEligibleExperiencesModalActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<OrionEligibleExperiencesModalViewModel.EligibleExperiencesScreenEvent, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = OrionEligibleExperiencesModalActivityV2.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(OrionEligibleExperiencesModalViewModel.EligibleExperiencesScreenEvent eligibleExperiencesScreenEvent, Continuation<? super Unit> continuation) {
            return create(eligibleExperiencesScreenEvent, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            OrionEligibleExperiencesModalViewModel.EligibleExperiencesScreenEvent eligibleExperiencesScreenEvent = (OrionEligibleExperiencesModalViewModel.EligibleExperiencesScreenEvent) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionEligibleExperiencesModalActivityV2.this.handleModalEvents(eligibleExperiencesScreenEvent);
            return Unit.INSTANCE;
        }
    }

    private final OrionEligibleExperiencesModalViewModel getViewModel() {
        return (OrionEligibleExperiencesModalViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleModalEvents(OrionEligibleExperiencesModalViewModel.EligibleExperiencesScreenEvent it) throws NoWhenBranchMatchedException {
        if (!Intrinsics.areEqual(it, OrionEligibleExperiencesModalViewModel.EligibleExperiencesScreenEvent.CloseModalEvent.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        finish();
    }

    private final void init(List<String> parkIds) {
        getViewModel().initialize(parkIds);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(OrionEligibleExperiencesModalActivityV2 orionEligibleExperiencesModalActivityV2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(999132605, i, -1, "com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalActivityV2.onCreate.<anonymous> (OrionEligibleExperiencesModalActivityV2.kt:51)");
            }
            v4 v4VarD = w1.c.d(orionEligibleExperiencesModalActivityV2.getViewModel().getUiStateLiveData(), mVar, 0);
            OrionEligibleExperiencesModalViewModel.ScreenContentError screenContentErrorOnCreate$lambda$1$1 = onCreate$lambda$1$1(w1.c.d(orionEligibleExperiencesModalActivityV2.getViewModel().getScreenContentErrorLiveData(), mVar, 0));
            if (screenContentErrorOnCreate$lambda$1$1 == null) {
                mVar.s(1036281511);
            } else {
                mVar.s(1036281512);
                MAErrorBannerComposableKt.MAErrorBannerComposable(screenContentErrorOnCreate$lambda$1$1.getBannerConfig(), (e) null, mVar, MABannerConfig.$stable, 2);
            }
            mVar.q();
            OrionEligibleExperiencesScreenState orionEligibleExperiencesScreenStateOnCreate$lambda$1$0 = onCreate$lambda$1$0(v4VarD);
            if (orionEligibleExperiencesScreenStateOnCreate$lambda$1$0 == null) {
                mVar.s(1036396893);
                mVar.q();
            } else {
                mVar.s(1036396894);
                boolean zP = mVar.P(orionEligibleExperiencesModalActivityV2);
                Object objN = mVar.N();
                if (zP || objN == m.a.a()) {
                    objN = new OrionEligibleExperiencesModalActivityV2$onCreate$3$2$1$1(orionEligibleExperiencesModalActivityV2);
                    mVar.G(objN);
                }
                OrionEligibleExperiencesModalComposableKt.OrionEligibleExperiencesModalComposable((e) null, orionEligibleExperiencesScreenStateOnCreate$lambda$1$0, (KFunction) objN, (OrionEligibleExperiencesModalConfig) null, mVar, OrionEligibleExperiencesScreenState.$stable << 3, 9);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final OrionEligibleExperiencesScreenState onCreate$lambda$1$0(v4<? extends OrionEligibleExperiencesScreenState> v4Var) {
        return (OrionEligibleExperiencesScreenState) v4Var.getValue();
    }

    private static final OrionEligibleExperiencesModalViewModel.ScreenContentError onCreate$lambda$1$1(v4<OrionEligibleExperiencesModalViewModel.ScreenContentError> v4Var) {
        return (OrionEligibleExperiencesModalViewModel.ScreenContentError) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onModalDismissed() {
        getViewModel().onModalDismissed();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionEligibleExperiencesModalViewModel viewModel_delegate$lambda$0(OrionEligibleExperiencesModalActivityV2 orionEligibleExperiencesModalActivityV2) {
        return (OrionEligibleExperiencesModalViewModel) v1.f(orionEligibleExperiencesModalActivityV2, orionEligibleExperiencesModalActivityV2.getViewModelFactory$orion_ui_release()).a(OrionEligibleExperiencesModalViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        int i = R.anim.do_nothing;
        overridePendingTransition(i, i);
    }

    @NotNull
    public final MAViewModelFactory<OrionEligibleExperiencesModalViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionEligibleExperiencesModalViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super/*com.disney.wdpro.commons.d*/.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionActivitySubComponent activitySubComponent = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent();
        com.disney.wdpro.aligator.c cVar = ((d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        activitySubComponent.plus(new OrionGeniePlusV2PurchaseActivityModule(this, cVar)).getEligibleExperiencesActivitySubcomponent().inject(this);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(ELIGIBLE_EXPERIENCES_NAV_DATA, OrionEligibleExperiencesNavData.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(ELIGIBLE_EXPERIENCES_NAV_DATA);
            if (!(parcelableExtra instanceof OrionEligibleExperiencesNavData)) {
                parcelableExtra = null;
            }
            parcelable = (OrionEligibleExperiencesNavData) parcelableExtra;
        }
        OrionEligibleExperiencesNavData orionEligibleExperiencesNavData = (OrionEligibleExperiencesNavData) parcelable;
        if (orionEligibleExperiencesNavData != null) {
            init(orionEligibleExperiencesNavData.getParkIds());
        }
        k.P(k.U(getViewModel().getEventsFlow(), new AnonymousClass2(null)), f0.a(this));
        n.b(this, (y) null, v.c(999132605, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.b
            public final Object invoke(Object obj, Object obj2) {
                return OrionEligibleExperiencesModalActivityV2.onCreate$lambda$1(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }), 1, (Object) null);
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionEligibleExperiencesModalViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
