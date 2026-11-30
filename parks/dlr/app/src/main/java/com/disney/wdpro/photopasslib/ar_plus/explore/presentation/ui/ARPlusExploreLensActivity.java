package com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.photopasscommons.ext.q;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model.ARPlusExploreLensNavigation;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusRestrictionsFragment;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusCameraScreenViewType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBanner;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerView;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\u0003R\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "", "setUpView", "setUpObservers", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensNavigation;", "navigation", "onNavigationEvent", "(Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensNavigation;)V", "showErrorBanner", "", ARPlusLensActivity.LENS_ID, "navigateToARPlusCamera", "(Ljava/lang/String;)V", "navigateToGenieLegalDisclosure", "deepLink", "navigateWithDeeplink", "url", "navigateToRestrictionsWithUrl", "navigateBack", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensViewModel;", "viewModel", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusExploreLensActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusExploreLensActivity.kt\ncom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensActivity\n+ 2 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$3\n*L\n1#1,120:1\n41#2,3:121\n44#2:125\n41#3:124\n*S KotlinDebug\n*F\n+ 1 ARPlusExploreLensActivity.kt\ncom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensActivity\n*L\n46#1:121,3\n46#1:125\n46#1:124\n*E\n"})
public final class ARPlusExploreLensActivity extends com.disney.wdpro.support.activities.f {

    @Inject
    public PhotoPassBannerHelper bannerHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.a
        public final Object invoke() {
            return ARPlusExploreLensActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ARPlusExploreLensActivity.class);
            intent.addFlags(536870912);
            intent.addFlags(131072);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensActivity$setUpObservers$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ARPlusExploreLensNavigation, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, ARPlusExploreLensActivity.class, "onNavigationEvent", "onNavigationEvent(Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensNavigation;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((ARPlusExploreLensNavigation) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(ARPlusExploreLensNavigation aRPlusExploreLensNavigation) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aRPlusExploreLensNavigation, "p0");
            ((ARPlusExploreLensActivity) ((CallableReference) this).receiver).onNavigationEvent(aRPlusExploreLensNavigation);
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    private final ARPlusExploreLensViewModel getViewModel() {
        return (ARPlusExploreLensViewModel) this.viewModel.getValue();
    }

    private final void navigateBack() {
        if (getSupportFragmentManager().x0() > 0) {
            getSupportFragmentManager().h1();
        } else {
            getOnBackPressedDispatcher().l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToARPlusCamera(String lensId) {
        ((com.disney.wdpro.commons.d) this).navigator.w(ARPlusLensActivity.INSTANCE.createIntent(this, null, lensId, ARPlusCameraScreenViewType.UNDEFINED)).withLoginCheck().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToGenieLegalDisclosure() {
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        q.d(cVar, ARPlusRestrictionsFragment.INSTANCE.newInstance(), new com.disney.wdpro.support.anim.e(), this, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToRestrictionsWithUrl(String url) {
        q.e(this, url);
    }

    private final void navigateWithDeeplink(String deepLink) {
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        PhotoPassExtensionsUtils.navigateToDeepLink(cVar, deepLink);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onNavigationEvent(ARPlusExploreLensNavigation navigation) throws NoWhenBranchMatchedException {
        if (navigation instanceof ARPlusExploreLensNavigation.NavigateToARPlusCamera) {
            navigateToARPlusCamera(((ARPlusExploreLensNavigation.NavigateToARPlusCamera) navigation).getLensId());
            return;
        }
        if (navigation instanceof ARPlusExploreLensNavigation.NavigateToGenieLegalDisclosure) {
            navigateToGenieLegalDisclosure();
            return;
        }
        if (navigation instanceof ARPlusExploreLensNavigation.NavigateWithDeeplink) {
            navigateWithDeeplink(((ARPlusExploreLensNavigation.NavigateWithDeeplink) navigation).getDeepLink());
            return;
        }
        if (navigation instanceof ARPlusExploreLensNavigation.NavigateToRestrictionsWithUrl) {
            navigateToRestrictionsWithUrl(((ARPlusExploreLensNavigation.NavigateToRestrictionsWithUrl) navigation).getUrl());
        } else if (navigation instanceof ARPlusExploreLensNavigation.NavigateBack) {
            navigateBack();
        } else {
            if (!(navigation instanceof ARPlusExploreLensNavigation.ShowErrorBanner)) {
                throw new NoWhenBranchMatchedException();
            }
            showErrorBanner();
        }
    }

    private final void setUpObservers() {
        com.disney.wdpro.photopasscommons.ext.d.b(this, getViewModel().getNavigation(), new AnonymousClass1(this));
    }

    private final void setUpView() {
        View viewFindViewById = findViewById(R.id.toolbar_container);
        if (viewFindViewById != null) {
            r.d(viewFindViewById, false, 0L, 3, (Object) null);
        }
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        q.c(cVar, ARPlusExploreLensFragment.INSTANCE.newInstance());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showErrorBanner() {
        PhotoPassBanner.Companion companion = PhotoPassBanner.INSTANCE;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        companion.make(decorView).setMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.lal_generic_processing_error))).setBannerType(PhotoPassBannerView.PhotoPassBannerType.LEGACY).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ARPlusExploreLensViewModel viewModel_delegate$lambda$0(ARPlusExploreLensActivity aRPlusExploreLensActivity) {
        return (ARPlusExploreLensViewModel) v1.f(aRPlusExploreLensActivity, aRPlusExploreLensActivity.getViewModelFactory()).a(ARPlusExploreLensViewModel.class);
    }

    @NotNull
    public final PhotoPassBannerHelper getBannerHelper() {
        PhotoPassBannerHelper photoPassBannerHelper = this.bannerHelper;
        if (photoPassBannerHelper != null) {
            return photoPassBannerHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        setUpView();
        setUpObservers();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        PhotoPassExtensionsUtils.fixEdgeToEdgeFlicker$default(this, 0, 1, null);
    }

    public final void setBannerHelper(@NotNull PhotoPassBannerHelper photoPassBannerHelper) {
        Intrinsics.checkNotNullParameter(photoPassBannerHelper, "<set-?>");
        this.bannerHelper = photoPassBannerHelper;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
