package com.disney.wdpro.ma.orion.ui.before_we_get_started;

import android.R;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.compose.ui.e;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposableKt;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.di.OrionPamBWGSModule;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.compose.helper.ExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalBaseActivity;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import d.n;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.v4;
import n1.w;
import n1.y;
import n1.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001b\u0010 \u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'²\u0006\f\u0010&\u001a\u00020%8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/OrionPamBWGSRouterActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalBaseActivity;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/OrionPamBWGSRouterViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "getScreenNavigationHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "setScreenNavigationHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/OrionPamBWGSRouterViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "Companion", "Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/OrionPamBWGSRouterViewModel$OrionPamBWGSRouterScreenState;", "uiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamBWGSRouterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamBWGSRouterActivity.kt\ncom/disney/wdpro/ma/orion/ui/before_we_get_started/OrionPamBWGSRouterActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,111:1\n9#2,4:112\n16#3,3:116\n19#3:120\n16#4:119\n1282#5,6:121\n85#6:127\n*S KotlinDebug\n*F\n+ 1 OrionPamBWGSRouterActivity.kt\ncom/disney/wdpro/ma/orion/ui/before_we_get_started/OrionPamBWGSRouterActivity\n*L\n51#1:112,4\n36#1:116,3\n36#1:120\n36#1:119\n68#1:121,6\n66#1:127\n*E\n"})
public final class OrionPamBWGSRouterActivity extends DaggerOptionalBaseActivity implements ScreenNavigationHelper {

    @NotNull
    private static final String ARG_URI = "ARG_URI";

    @NotNull
    private static final String LOADER_TAG = "OrionPamBWGSRouterLoader";

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;

    @Inject
    public ScreenNavigationHelper screenNavigationHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.before_we_get_started.a
        public final Object invoke() {
            return OrionPamBWGSRouterActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionPamBWGSRouterViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/OrionPamBWGSRouterActivity$Companion;", "", "<init>", "()V", "LOADER_TAG", "", OrionPamBWGSRouterActivity.ARG_URI, "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intent intent = new Intent(context, (Class<?>) OrionPamBWGSRouterActivity.class);
            intent.putExtra(OrionPamBWGSRouterActivity.ARG_URI, uri);
            return intent;
        }

        private Companion() {
        }
    }

    private final OrionPamBWGSRouterViewModel getViewModel() {
        return (OrionPamBWGSRouterViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onCreate$lambda$0(OrionPamBWGSRouterActivity orionPamBWGSRouterActivity, m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-231691763, i, -1, "com.disney.wdpro.ma.orion.ui.before_we_get_started.OrionPamBWGSRouterActivity.onCreate.<anonymous> (OrionPamBWGSRouterActivity.kt:65)");
            }
            v4 v4VarCollectAsStateLifecycleAware = ExtensionsKt.collectAsStateLifecycleAware(orionPamBWGSRouterActivity.getViewModel().getUiStateFlow(), null, mVar, 0, 1);
            OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState orionPamBWGSRouterScreenStateOnCreate$lambda$0$0 = onCreate$lambda$0$0(v4VarCollectAsStateLifecycleAware);
            boolean zChanged = mVar.changed(v4VarCollectAsStateLifecycleAware) | mVar.P(orionPamBWGSRouterActivity);
            Object objN = mVar.N();
            if (zChanged || objN == m.a.a()) {
                objN = new OrionPamBWGSRouterActivity$onCreate$1$1$1(orionPamBWGSRouterActivity, v4VarCollectAsStateLifecycleAware, null);
                mVar.G(objN);
            }
            z0.g(orionPamBWGSRouterScreenStateOnCreate$lambda$0$0, (Function2) objN, mVar, 0);
            OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState orionPamBWGSRouterScreenStateOnCreate$lambda$0$1 = onCreate$lambda$0$0(v4VarCollectAsStateLifecycleAware);
            if (orionPamBWGSRouterScreenStateOnCreate$lambda$0$1 instanceof OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState.INERetrieved) {
                mVar.s(-316481932);
                mVar.q();
                c navigator = orionPamBWGSRouterActivity.getScreenNavigationHelper().getNavigator();
                if (navigator != null) {
                    navigator.o(((OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState.INERetrieved) orionPamBWGSRouterScreenStateOnCreate$lambda$0$1).getIne());
                }
                orionPamBWGSRouterActivity.finish();
            } else if (orionPamBWGSRouterScreenStateOnCreate$lambda$0$1 instanceof OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState.Error) {
                mVar.s(-316295343);
                MAErrorBannerComposableKt.MAErrorBannerComposable(((OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState.Error) orionPamBWGSRouterScreenStateOnCreate$lambda$0$1).getBannerConfig(), (e) null, mVar, MABannerConfig.$stable, 2);
                mVar.q();
            } else {
                if (!Intrinsics.areEqual(orionPamBWGSRouterScreenStateOnCreate$lambda$0$1, OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState.Loading.INSTANCE)) {
                    mVar.s(682525881);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(-316167499);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState onCreate$lambda$0$0(v4<? extends OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState> v4Var) {
        return (OrionPamBWGSRouterViewModel.OrionPamBWGSRouterScreenState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionPamBWGSRouterViewModel viewModel_delegate$lambda$0(OrionPamBWGSRouterActivity orionPamBWGSRouterActivity) {
        return (OrionPamBWGSRouterViewModel) v1.f(orionPamBWGSRouterActivity, orionPamBWGSRouterActivity.getViewModelFactory$orion_ui_release()).a(OrionPamBWGSRouterViewModel.class);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @NotNull
    public c getNavigator() {
        c cVar = ((d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
    }

    @NotNull
    public final ScreenNavigationHelper getScreenNavigationHelper() {
        ScreenNavigationHelper screenNavigationHelper = this.screenNavigationHelper;
        if (screenNavigationHelper != null) {
            return screenNavigationHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenNavigationHelper");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionPamBWGSRouterViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionPamBWGSRouterViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void navigateOneStepBack() {
        super.navigateOneStepBack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super/*com.disney.wdpro.commons.d*/.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().getPamBWGSRouterActivitySubComponentBuilder().bwgsModule(new OrionPamBWGSModule(this)).build().inject(this);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(ARG_URI, Uri.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(ARG_URI);
            if (!(parcelableExtra instanceof Uri)) {
                parcelableExtra = null;
            }
            parcelable = (Uri) parcelableExtra;
        }
        getViewModel().initialize(this, (Uri) parcelable);
        ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView().findViewById(R.id.content);
        OrionVistaLoaderOverlay.Companion companion = OrionVistaLoaderOverlay.INSTANCE;
        Intrinsics.checkNotNull(viewGroup);
        this.loaderOverlay = OrionVistaLoaderOverlay.Companion.attachTo$default(companion, viewGroup, LOADER_TAG, OrionPamBWGSRouterActivity.class.getSimpleName(), null, null, 24, null);
        n.b(this, (y) null, v.c(-231691763, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.before_we_get_started.b
            public final Object invoke(Object obj, Object obj2) {
                return OrionPamBWGSRouterActivity.onCreate$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }), 1, (Object) null);
    }

    protected void onDestroy() {
        this.loaderOverlay = null;
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultCodeAndFinishContainingActivity(int i) {
        super.setResultCodeAndFinishContainingActivity(i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultOkAndFinishContainingActivity() {
        super.setResultOkAndFinishContainingActivity();
    }

    public final void setScreenNavigationHelper(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = screenNavigationHelper;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionPamBWGSRouterViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
