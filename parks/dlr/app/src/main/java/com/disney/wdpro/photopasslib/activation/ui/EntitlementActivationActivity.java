package com.disney.wdpro.photopasslib.activation.ui;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.photopasslib.ActivationParams;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.PurchaseFlowEntitlement;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.domain.EntitlementStatus;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryDataHolder;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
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
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 L2\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010K\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u001d\u001a\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationActivity;", "Lcom/disney/wdpro/support/activities/d;", "<init>", "()V", "", "setUpObservers", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation;", "navigation", "onNavigationEvent", "(Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation;)V", "navigateBack", "finishActivationSuccessful", "navigateToPurchaseFlow", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "clickedEntitlement", "navigateToEntitlementActivation", "(Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;)V", "", "buildEntitlementDateMonthRange", "()Ljava/lang/String;", "message", "showBannerWithAction", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/photopasslib/ActivationParams;", "parameters$delegate", "Lkotlin/Lazy;", "getParameters", "()Lcom/disney/wdpro/photopasslib/ActivationParams;", "parameters", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "galleryDataHolder", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "getGalleryDataHolder", "()Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "setGalleryDataHolder", "(Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;)V", "Lcom/disney/wdpro/commons/x;", "appTimeZone", "Lcom/disney/wdpro/commons/x;", "getAppTimeZone", "()Lcom/disney/wdpro/commons/x;", "setAppTimeZone", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photoPassConfig", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "getPhotoPassConfig", "()Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "setPhotoPassConfig", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;)V", "Lcom/disney/wdpro/photopasslib/PurchaseFlowEntitlement;", "purchaseFlowEntitlement", "Lcom/disney/wdpro/photopasslib/PurchaseFlowEntitlement;", "Lcom/disney/wdpro/photopasslib/activation/ui/ActivationViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/disney/wdpro/photopasslib/activation/ui/ActivationViewModel;", "viewModel", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEntitlementActivationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementActivationActivity.kt\ncom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n+ 5 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 6 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$3\n*L\n1#1,175:1\n295#2,2:176\n1#3:178\n631#4,4:179\n41#5,3:183\n44#5:187\n41#6:186\n*S KotlinDebug\n*F\n+ 1 EntitlementActivationActivity.kt\ncom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationActivity\n*L\n134#1:176,2\n40#1:179,4\n61#1:183,3\n61#1:187\n61#1:186\n*E\n"})
public final class EntitlementActivationActivity extends com.disney.wdpro.support.activities.d {
    public static final int ACTIVATION_REQUEST_CODE = 1125;

    @NotNull
    public static final String DISPLAY_BUY_NEW_MEMORY_MAKER = "displayBuyNewMemoryMaker";

    @NotNull
    public static final String ENTITLEMENT_DATE_MONTH_RANGE = "entitlementDateMonthRange";

    @NotNull
    public static final String KEY_ENTITLEMENT_ITEMS = "entitlementParamsToActivate";

    @NotNull
    public static final String KEY_SINGLE_ENTITLEMENT_ITEM = "singleEntitlementParamToActivate";
    public static final int THIRTY_DAY_DATE_RANGE = 30;

    @Inject
    public com.disney.wdpro.commons.x appTimeZone;

    @Inject
    public PhotoPassBannerHelper bannerHelper;

    @Inject
    public GalleryDataHolder galleryDataHolder;

    @Inject
    public PhotoPassConfig photoPassConfig;

    @Nullable
    private PurchaseFlowEntitlement purchaseFlowEntitlement;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: parameters$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parameters = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.a
        public final Object invoke() {
            return EntitlementActivationActivity.parameters_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.b
        public final Object invoke() {
            return EntitlementActivationActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationActivity$Companion;", "", "<init>", "()V", "KEY_SINGLE_ENTITLEMENT_ITEM", "", "KEY_ENTITLEMENT_ITEMS", "ENTITLEMENT_DATE_MONTH_RANGE", "DISPLAY_BUY_NEW_MEMORY_MAKER", "ACTIVATION_REQUEST_CODE", "", "THIRTY_DAY_DATE_RANGE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "params", "Lcom/disney/wdpro/photopasslib/ActivationParams;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull ActivationParams params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intent intent = new Intent(context, (Class<?>) EntitlementActivationActivity.class);
            intent.putExtra(EntitlementActivationActivity.KEY_ENTITLEMENT_ITEMS, params);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.activation.ui.EntitlementActivationActivity$setUpObservers$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<EntitlementActivationNavigation, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, EntitlementActivationActivity.class, "onNavigationEvent", "onNavigationEvent(Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((EntitlementActivationNavigation) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(EntitlementActivationNavigation entitlementActivationNavigation) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(entitlementActivationNavigation, "p0");
            ((EntitlementActivationActivity) ((CallableReference) this).receiver).onNavigationEvent(entitlementActivationNavigation);
        }
    }

    private final String buildEntitlementDateMonthRange() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 30);
        String str = getAppTimeZone().E().format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull ActivationParams activationParams) {
        return INSTANCE.createIntent(context, activationParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void finishActivationSuccessful() {
        setResult(-1);
        finish();
    }

    private final ActivationParams getParameters() {
        return (ActivationParams) this.parameters.getValue();
    }

    private final ActivationViewModel getViewModel() {
        return (ActivationViewModel) this.viewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateBack() {
        if (getSupportFragmentManager().x0() > 0) {
            getSupportFragmentManager().h1();
        } else {
            finish();
        }
    }

    private final void navigateToEntitlementActivation(EntitlementUI clickedEntitlement) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(KEY_ENTITLEMENT_ITEMS, getParameters());
        bundle.putParcelable(KEY_SINGLE_ENTITLEMENT_ITEM, clickedEntitlement);
        bundle.putString(ENTITLEMENT_DATE_MONTH_RANGE, buildEntitlementDateMonthRange());
        bundle.putBoolean(DISPLAY_BUY_NEW_MEMORY_MAKER, false);
        ((com.disney.wdpro.commons.d) this).navigator.v(EntitlementSingleActivationFragment.INSTANCE.newInstance(bundle)).navigate();
    }

    private final void navigateToPurchaseFlow() {
        Object next;
        MediaItemUI mediaItem = getParameters().getMediaItem();
        Iterator<T> it = getGalleryDataHolder().getEntitlementsHolder().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EntitlementUI entitlementUI = (EntitlementUI) next;
            if (entitlementUI.getStatus() == EntitlementStatus.ACTIVE && entitlementUI.getEntitlementType().isMemoryMaker()) {
                break;
            }
        }
        boolean z = ((EntitlementUI) next) != null;
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        PurchaseFlowEntitlement purchaseFlowEntitlement = this.purchaseFlowEntitlement;
        cVar.o(purchaseFlowEntitlement != null ? purchaseFlowEntitlement.navigateToPurchaseEntitlement(mediaItem, PhotoPassExtensionsUtils.PURCHASE_REQUEST_CODE, z) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onNavigationEvent(EntitlementActivationNavigation navigation) throws NoWhenBranchMatchedException {
        if (navigation instanceof EntitlementActivationNavigation.NavigateBack) {
            navigateBack();
            return;
        }
        if (navigation instanceof EntitlementActivationNavigation.NavigateToFinishActivationSuccessful) {
            finishActivationSuccessful();
        } else if (navigation instanceof EntitlementActivationNavigation.NavigateToPurchaseFlow) {
            navigateToPurchaseFlow();
        } else {
            if (!(navigation instanceof EntitlementActivationNavigation.NavigateToEntitlementActivation)) {
                throw new NoWhenBranchMatchedException();
            }
            navigateToEntitlementActivation(((EntitlementActivationNavigation.NavigateToEntitlementActivation) navigation).getClickedEntitlement());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ActivationParams parameters_delegate$lambda$0(EntitlementActivationActivity entitlementActivationActivity) {
        Bundle extras;
        Parcelable parcelable;
        Intent intent = entitlementActivationActivity.getIntent();
        ActivationParams activationParams = null;
        activationParams = null;
        if (intent != null && (extras = intent.getExtras()) != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) extras.getParcelable(KEY_ENTITLEMENT_ITEMS, ActivationParams.class);
            } else {
                Parcelable parcelable2 = extras.getParcelable(KEY_ENTITLEMENT_ITEMS);
                parcelable = (ActivationParams) (parcelable2 instanceof ActivationParams ? parcelable2 : null);
            }
            activationParams = (ActivationParams) parcelable;
        }
        Intrinsics.checkNotNull(activationParams);
        return activationParams;
    }

    private final void setUpObservers() {
        com.disney.wdpro.photopasscommons.ext.d.b(this, getViewModel().getNavigation(), new AnonymousClass1(this));
    }

    private final void showBannerWithAction(String message) {
        getBannerHelper().showErrorBannerListener(message, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.photopasslib.activation.ui.EntitlementActivationActivity.showBannerWithAction.1
            public void onErrorBannerDismiss(String tag) {
                EntitlementActivationActivity.this.finish();
            }

            public void onErrorBannerRetry(String tag) {
            }
        }, this, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActivationViewModel viewModel_delegate$lambda$0(EntitlementActivationActivity entitlementActivationActivity) {
        return (ActivationViewModel) v1.f(entitlementActivationActivity, entitlementActivationActivity.getViewModelFactory()).a(ActivationViewModel.class);
    }

    @NotNull
    public final com.disney.wdpro.commons.x getAppTimeZone() {
        com.disney.wdpro.commons.x xVar = this.appTimeZone;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appTimeZone");
        return null;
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
    public final GalleryDataHolder getGalleryDataHolder() {
        GalleryDataHolder galleryDataHolder = this.galleryDataHolder;
        if (galleryDataHolder != null) {
            return galleryDataHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("galleryDataHolder");
        return null;
    }

    @NotNull
    public final PhotoPassConfig getPhotoPassConfig() {
        PhotoPassConfig photoPassConfig = this.photoPassConfig;
        if (photoPassConfig != null) {
            return photoPassConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoPassConfig");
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
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) application).getPhotoPassComponent().inject(this);
        com.disney.wdpro.photopasscommons.ext.r.d(getBottomBar(), false, 0L, 3, (Object) null);
        getViewModel().fetchActivationScreenInfo();
        String strBuildEntitlementDateMonthRange = buildEntitlementDateMonthRange();
        List<EntitlementUI> validEntitlements = PhotoPassExtensionsUtils.getValidEntitlements(getGalleryDataHolder().getEntitlementsHolder());
        Bundle bundle = new Bundle();
        bundle.putParcelable(KEY_ENTITLEMENT_ITEMS, getParameters());
        bundle.putString(ENTITLEMENT_DATE_MONTH_RANGE, strBuildEntitlementDateMonthRange);
        this.purchaseFlowEntitlement = getPhotoPassConfig().getEntitlementInfo();
        if (validEntitlements.size() > 1) {
            com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
            Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
            com.disney.wdpro.photopasscommons.ext.q.c(cVar, MultipleEntitlementActivationFragment.INSTANCE.newInstance(bundle));
        } else if (validEntitlements.size() == 1) {
            bundle.putParcelable(KEY_SINGLE_ENTITLEMENT_ITEM, validEntitlements.get(0));
            bundle.putBoolean(DISPLAY_BUY_NEW_MEMORY_MAKER, true);
            com.disney.wdpro.aligator.c cVar2 = ((com.disney.wdpro.commons.d) this).navigator;
            Intrinsics.checkNotNullExpressionValue(cVar2, "navigator");
            com.disney.wdpro.photopasscommons.ext.q.c(cVar2, EntitlementSingleActivationFragment.INSTANCE.newInstance(bundle));
        } else {
            showBannerWithAction(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.lal_generic_error)));
        }
        setUpObservers();
    }

    public final void setAppTimeZone(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.appTimeZone = xVar;
    }

    public final void setBannerHelper(@NotNull PhotoPassBannerHelper photoPassBannerHelper) {
        Intrinsics.checkNotNullParameter(photoPassBannerHelper, "<set-?>");
        this.bannerHelper = photoPassBannerHelper;
    }

    public final void setGalleryDataHolder(@NotNull GalleryDataHolder galleryDataHolder) {
        Intrinsics.checkNotNullParameter(galleryDataHolder, "<set-?>");
        this.galleryDataHolder = galleryDataHolder;
    }

    public final void setPhotoPassConfig(@NotNull PhotoPassConfig photoPassConfig) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "<set-?>");
        this.photoPassConfig = photoPassConfig;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
