package com.disney.wdpro.mmdp.foundation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.MmdpFoundationActivity;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.KotlinExtKt;
import com.disney.wdpro.mmdp.common.loader.MmdpInScreenLoaderFragment;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelExtensionsKt;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.di.header.HeaderActivitySubComponent;
import com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider;
import com.disney.wdpro.mmdp.di.header.MmdpActivityModule;
import com.disney.wdpro.mmdp.di.header.MmdpActivitySubComponent;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.landing.ui.MmdpLandingFragment;
import com.disney.wdpro.mmdp.learnmore.MmdpLearnMoreFragment;
import com.disney.wdpro.mmdp.manage.MmdpManagePassesFragment;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\"\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010)H\u0014J\b\u0010*\u001a\u00020!H\u0002J\u0012\u0010+\u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\u001c\u0010,\u001a\u00020!2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013j\u0002`\u00168\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001b\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u00060"}, d2 = {"Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowActivity;", "Lcom/disney/wdpro/mmdp/common/MmdpFoundationActivity;", "Lcom/disney/wdpro/mmdp/di/header/MmdpActivityComponentProvider;", "<init>", "()V", "activitySubComponent", "Lcom/disney/wdpro/mmdp/di/header/MmdpActivitySubComponent;", "getActivitySubComponent", "()Lcom/disney/wdpro/mmdp/di/header/MmdpActivitySubComponent;", "setActivitySubComponent", "(Lcom/disney/wdpro/mmdp/di/header/MmdpActivitySubComponent;)V", "viewModelFactory", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel;", "getViewModelFactory$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "setViewModelFactory$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;)V", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/common/typealisases/MmdpErrorBannerFactory;", "getBannerFactory$mmdp_lib_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$mmdp_lib_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "foundationFlowViewModel", "getFoundationFlowViewModel", "()Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel;", "foundationFlowViewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "initSnowballHeader", "subscribeToDataUpdates", "handleFoundationFlowStates", "state", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowViewModel$FoundationFlowState;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpFoundationFlowActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpFoundationFlowActivity.kt\ncom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowActivity\n+ 2 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt$getViewModel$2\n*L\n1#1,125:1\n41#2,2:126\n29#2:128\n43#2:129\n19#2,3:130\n22#2:134\n19#3:133\n*S KotlinDebug\n*F\n+ 1 MmdpFoundationFlowActivity.kt\ncom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowActivity\n*L\n79#1:126,2\n79#1:128\n79#1:129\n46#1:130,3\n46#1:134\n46#1:133\n*E\n"})
public final class MmdpFoundationFlowActivity extends MmdpFoundationActivity implements MmdpActivityComponentProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public MmdpActivitySubComponent activitySubComponent;

    @Inject
    public BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory;

    /* JADX INFO: renamed from: foundationFlowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy foundationFlowViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.mmdp.foundation.b
        public final Object invoke() {
            return MmdpFoundationFlowActivity.foundationFlowViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public ViewModelFactory<MmdpFoundationFlowViewModel> viewModelFactory;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) MmdpFoundationFlowActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.FOUNDATION);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MmdpFoundationFlowViewModel foundationFlowViewModel_delegate$lambda$0(MmdpFoundationFlowActivity mmdpFoundationFlowActivity) {
        return (MmdpFoundationFlowViewModel) v1.f(mmdpFoundationFlowActivity, mmdpFoundationFlowActivity.getViewModelFactory$mmdp_lib_release()).a(MmdpFoundationFlowViewModel.class);
    }

    private final MmdpFoundationFlowViewModel getFoundationFlowViewModel() {
        return (MmdpFoundationFlowViewModel) this.foundationFlowViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleFoundationFlowStates(MmdpFoundationFlowViewModel.FoundationFlowState state, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        if (state != null) {
            if (state instanceof MmdpFoundationFlowViewModel.FoundationFlowState.EnrollmentIneligibleState) {
                if (savedInstanceState == null) {
                    ((com.disney.wdpro.commons.d) this).navigator.o(MmdpLearnMoreFragment.INSTANCE.createNavigationEntry(true));
                    return;
                }
                return;
            }
            if (state instanceof MmdpFoundationFlowViewModel.FoundationFlowState.ExistingPassesState) {
                if (savedInstanceState == null) {
                    ((com.disney.wdpro.commons.d) this).navigator.o(MmdpManagePassesFragment.INSTANCE.createNavigationEntry(((MmdpFoundationFlowViewModel.FoundationFlowState.ExistingPassesState) state).getGuestPassesDetail()));
                }
            } else if (state instanceof MmdpFoundationFlowViewModel.FoundationFlowState.NoPassesState) {
                if (savedInstanceState == null) {
                    ((com.disney.wdpro.commons.d) this).navigator.o(MmdpLandingFragment.INSTANCE.createNavigationEntry(false, false));
                }
            } else if (!(state instanceof MmdpFoundationFlowViewModel.FoundationFlowState.ErrorLoadingDataState)) {
                if (!(state instanceof MmdpFoundationFlowViewModel.FoundationFlowState.DigitalPassDisabled)) {
                    throw new NoWhenBranchMatchedException();
                }
                finish();
            } else {
                Fragment fragmentO0 = getSupportFragmentManager().o0(MmdpInScreenLoaderFragment.TAG);
                if (fragmentO0 != null) {
                    getSupportFragmentManager().r().u(fragmentO0).k();
                }
                getBannerFactory$mmdp_lib_release().showBannerForMessageType(new MmdpUiErrors.General(false, 1, null), new Function1() { // from class: com.disney.wdpro.mmdp.foundation.a
                    public final Object invoke(Object obj) {
                        return MmdpFoundationFlowActivity.handleFoundationFlowStates$lambda$0$1(this.a, (BannerAction) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleFoundationFlowStates$lambda$0$1(MmdpFoundationFlowActivity mmdpFoundationFlowActivity, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "it");
        if (bannerAction instanceof BannerAction.Dismiss) {
            mmdpFoundationFlowActivity.finish();
        }
        return Unit.INSTANCE;
    }

    private final void initSnowballHeader() {
        getSnowballHeader().setHeaderTitle(getResources().getString(R.string.mmdp_landing_foundation_header_title));
        getSnowballHeader().setImportantForAccessibility(2);
        getSnowballHeader().getHeaderViewTitle().setContentDescription("");
        getSnowballHeader().show();
    }

    private final void subscribeToDataUpdates(final Bundle savedInstanceState) {
        r0<MmdpFoundationFlowViewModel.FoundationFlowState> foundationFlowActionsLiveData = getFoundationFlowViewModel().getFoundationFlowActionsLiveData();
        ViewModelExtensionsKt.unObserve(this, foundationFlowActionsLiveData);
        foundationFlowActionsLiveData.observe(this, new s0() { // from class: com.disney.wdpro.mmdp.foundation.MmdpFoundationFlowActivity$subscribeToDataUpdates$$inlined$reObserve$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                this.this$0.handleFoundationFlowStates((MmdpFoundationFlowViewModel.FoundationFlowState) t, savedInstanceState);
            }
        });
        getFoundationFlowViewModel().loadDigitalPassData();
    }

    @Override // com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider
    @NotNull
    public MmdpActivitySubComponent getActivitySubComponent() {
        MmdpActivitySubComponent mmdpActivitySubComponent = this.activitySubComponent;
        if (mmdpActivitySubComponent != null) {
            return mmdpActivitySubComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activitySubComponent");
        return null;
    }

    @NotNull
    public final BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> getBannerFactory$mmdp_lib_release() {
        BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final ViewModelFactory<MmdpFoundationFlowViewModel> getViewModelFactory$mmdp_lib_release() {
        ViewModelFactory<MmdpFoundationFlowViewModel> viewModelFactory = this.viewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpFoundationActivity
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 701 && resultCode == -1) {
            ((com.disney.wdpro.commons.d) this).navigator.o(MmdpInScreenLoaderFragment.INSTANCE.createNavigationEntry());
            getFoundationFlowViewModel().loadDigitalPassData();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpFoundationActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        HeaderActivitySubComponent headerActivitySubComponent = getHeaderActivitySubComponent();
        c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        MmdpActivitySubComponent mmdpActivitySubComponentPlus = headerActivitySubComponent.plus(new MmdpActivityModule(this, cVar));
        mmdpActivitySubComponentPlus.inject(this);
        setActivitySubComponent(mmdpActivitySubComponentPlus);
        if (savedInstanceState == null) {
            initSnowballHeader();
            ((com.disney.wdpro.commons.d) this).navigator.o(MmdpInScreenLoaderFragment.INSTANCE.createNavigationEntry());
            subscribeToDataUpdates(savedInstanceState);
        }
    }

    @Override // com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider
    public void setActivitySubComponent(@NotNull MmdpActivitySubComponent mmdpActivitySubComponent) {
        Intrinsics.checkNotNullParameter(mmdpActivitySubComponent, "<set-?>");
        this.activitySubComponent = mmdpActivitySubComponent;
    }

    public final void setBannerFactory$mmdp_lib_release(@NotNull BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setViewModelFactory$mmdp_lib_release(@NotNull ViewModelFactory<MmdpFoundationFlowViewModel> viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }
}
