package com.disney.wdpro.photopasslib.ezprint.ui;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.compose.entry.ComposeScreenEntryPointKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizesImpl;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizesKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.viewer.PhotoPassEzPrintScreenKt;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import n1.h0;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import n1.x2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u0006;²\u0006\u0012\u0010:\u001a\b\u0012\u0004\u0012\u00020\b098\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/photopasslib/ezprint/ui/EzPrintActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "", "setUpComposeContent", "onCancelClick", "onBackClick", "", "eid", "onContinueClick", "(Ljava/lang/String;)V", "onError", "getTermsAndConditionsLink", "()Ljava/lang/String;", "action", "trackAction", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "urlProvider", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "getUrlProvider", "()Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "setUrlProvider", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;)V", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "photoPassServicesConfig", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "getPhotoPassServicesConfig", "()Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "setPhotoPassServicesConfig", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;)V", "Lcom/disney/wdpro/photopasslib/ezprint/ui/EZPrintsUrlViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopasslib/ezprint/ui/EZPrintsUrlViewModel;", "viewModel", "Companion", "Lcom/disney/wdpro/photopasscommons/ext/m;", "uiState", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEzPrintActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EzPrintActivity.kt\ncom/disney/wdpro/photopasslib/ezprint/ui/EzPrintActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 4 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$3\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,150:1\n1#2:151\n41#3,3:152\n44#3:156\n41#4:155\n85#5:157\n1282#6,6:158\n1282#6,6:164\n1282#6,6:170\n1282#6,6:176\n*S KotlinDebug\n*F\n+ 1 EzPrintActivity.kt\ncom/disney/wdpro/photopasslib/ezprint/ui/EzPrintActivity\n*L\n53#1:152,3\n53#1:156\n53#1:155\n74#1:157\n81#1:158,6\n82#1:164,6\n83#1:170,6\n84#1:176,6\n*E\n"})
public final class EzPrintActivity extends f {

    @Inject
    public PhotoPassBannerHelper bannerHelper;

    @Inject
    public PhotoPassServicesConfig photoPassServicesConfig;

    @Inject
    public PhotoPassURLProvider urlProvider;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ezprint.ui.b
        public final Object invoke() {
            return EzPrintActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ezprint/ui/EzPrintActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) EzPrintActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoPassPark.values().length];
            try {
                iArr[PhotoPassPark.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPassPark.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getTermsAndConditionsLink() {
        int i = WhenMappings.$EnumSwitchMapping$0[getPhotoPassServicesConfig().getParkAffiliation().ordinal()];
        if (i != 1) {
            return i != 2 ? "" : PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.pp_ezprint_pp_terms_conditions_wdw_link));
        }
        return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.pp_ezprint_pp_terms_conditions_dlr_link));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EZPrintsUrlViewModel getViewModel() {
        return (EZPrintsUrlViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBackClick() {
        trackAction("Back");
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCancelClick() {
        trackAction(AnalyticsTrackActions.TRACK_EZPRINTS_CANCEL_CTA);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onContinueClick(String eid) {
        String str;
        String photoPassEzPrintsUrl = getUrlProvider().getPhotoPassEzPrintsUrl();
        if (photoPassEzPrintsUrl != null) {
            str = photoPassEzPrintsUrl + "?eid=" + eid;
        } else {
            str = null;
        }
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        trackAction(AnalyticsTrackActions.TRACK_EZPRINTS_CONTINUE_CTA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onError() {
        getBannerHelper().showErrorBannerListener(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.apw_media_selection_dismissing_error)), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.photopasslib.ezprint.ui.EzPrintActivity.onError.1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                EzPrintActivity.this.getViewModel().retry();
            }
        }, this, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setUpComposeContent() {
        View composeView = new ComposeView(this, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setViewCompositionStrategy(f3.d.b);
        composeView.setContent(v.c(1350780269, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ezprint.ui.d
            public final Object invoke(Object obj, Object obj2) {
                return EzPrintActivity.setUpComposeContent$lambda$0$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        ((FrameLayout) findViewById(R.id.fragment_container)).addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpComposeContent$lambda$0$0(final EzPrintActivity ezPrintActivity, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1350780269, i, -1, "com.disney.wdpro.photopasslib.ezprint.ui.EzPrintActivity.setUpComposeContent.<anonymous>.<anonymous> (EzPrintActivity.kt:72)");
            }
            ComposeScreenEntryPointKt.ComposeEntryPoint(v.e(279496626, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ezprint.ui.a
                public final Object invoke(Object obj, Object obj2) {
                    return EzPrintActivity.setUpComposeContent$lambda$0$0$0(this.a, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpComposeContent$lambda$0$0$0(final EzPrintActivity ezPrintActivity, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(279496626, i, -1, "com.disney.wdpro.photopasslib.ezprint.ui.EzPrintActivity.setUpComposeContent.<anonymous>.<anonymous>.<anonymous> (EzPrintActivity.kt:73)");
            }
            final v4 v4VarA = j4.a(ezPrintActivity.getViewModel().getEzPrintsUrlState(), (CoroutineContext) null, mVar, 0, 1);
            h0.c(PhotoPassFontSizesKt.getLocalPhotoPassFontSizes().d(PhotoPassFontSizesImpl.INSTANCE), v.e(-87725326, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ezprint.ui.c
                public final Object invoke(Object obj, Object obj2) {
                    return EzPrintActivity.setUpComposeContent$lambda$0$0$0$1(this.a, v4VarA, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final com.disney.wdpro.photopasscommons.ext.m<String> setUpComposeContent$lambda$0$0$0$0(v4<? extends com.disney.wdpro.photopasscommons.ext.m<String>> v4Var) {
        return (com.disney.wdpro.photopasscommons.ext.m) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setUpComposeContent$lambda$0$0$0$1(EzPrintActivity ezPrintActivity, v4 v4Var, m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-87725326, i, -1, "com.disney.wdpro.photopasslib.ezprint.ui.EzPrintActivity.setUpComposeContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EzPrintActivity.kt:77)");
            }
            com.disney.wdpro.photopasscommons.ext.m<String> upComposeContent$lambda$0$0$0$0 = setUpComposeContent$lambda$0$0$0$0(v4Var);
            String termsAndConditionsLink = ezPrintActivity.getTermsAndConditionsLink();
            boolean zP = mVar.P(ezPrintActivity);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new EzPrintActivity$setUpComposeContent$composeView$1$1$1$1$1$1(ezPrintActivity);
                mVar.G(objN);
            }
            Function0 function0 = (KFunction) objN;
            boolean zP2 = mVar.P(ezPrintActivity);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == m.a.a()) {
                objN2 = new EzPrintActivity$setUpComposeContent$composeView$1$1$1$1$2$1(ezPrintActivity);
                mVar.G(objN2);
            }
            Function1 function1 = (KFunction) objN2;
            boolean zP3 = mVar.P(ezPrintActivity);
            Object objN3 = mVar.N();
            if (zP3 || objN3 == m.a.a()) {
                objN3 = new EzPrintActivity$setUpComposeContent$composeView$1$1$1$1$3$1(ezPrintActivity);
                mVar.G(objN3);
            }
            Function0 function2 = (KFunction) objN3;
            boolean zP4 = mVar.P(ezPrintActivity);
            Object objN4 = mVar.N();
            if (zP4 || objN4 == m.a.a()) {
                objN4 = new EzPrintActivity$setUpComposeContent$composeView$1$1$1$1$4$1(ezPrintActivity);
                mVar.G(objN4);
            }
            PhotoPassEzPrintScreenKt.PhotoPassEzPrintScreen(upComposeContent$lambda$0$0$0$0, termsAndConditionsLink, function0, function1, function2, (KFunction) objN4, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private final void trackAction(String action) {
        ((com.disney.wdpro.commons.d) this).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(action).c("link.category", AnalyticsTrackActions.EZPRINTS_CATEGORY).d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EZPrintsUrlViewModel viewModel_delegate$lambda$0(EzPrintActivity ezPrintActivity) {
        return (EZPrintsUrlViewModel) v1.f(ezPrintActivity, ezPrintActivity.getViewModelFactory()).a(EZPrintsUrlViewModel.class);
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
    public final PhotoPassServicesConfig getPhotoPassServicesConfig() {
        PhotoPassServicesConfig photoPassServicesConfig = this.photoPassServicesConfig;
        if (photoPassServicesConfig != null) {
            return photoPassServicesConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoPassServicesConfig");
        return null;
    }

    @NotNull
    public final PhotoPassURLProvider getUrlProvider() {
        PhotoPassURLProvider photoPassURLProvider = this.urlProvider;
        if (photoPassURLProvider != null) {
            return photoPassURLProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("urlProvider");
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

    public void onBackPressed() {
        super.onBackPressed();
        trackAction("Back");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) application).getPhotoPassComponent().inject(this);
        getStackComponent().hideHeaderNoAnimation();
        getViewModel().initEID();
        setUpComposeContent();
    }

    public final void setBannerHelper(@NotNull PhotoPassBannerHelper photoPassBannerHelper) {
        Intrinsics.checkNotNullParameter(photoPassBannerHelper, "<set-?>");
        this.bannerHelper = photoPassBannerHelper;
    }

    public final void setPhotoPassServicesConfig(@NotNull PhotoPassServicesConfig photoPassServicesConfig) {
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "<set-?>");
        this.photoPassServicesConfig = photoPassServicesConfig;
    }

    public final void setUrlProvider(@NotNull PhotoPassURLProvider photoPassURLProvider) {
        Intrinsics.checkNotNullParameter(photoPassURLProvider, "<set-?>");
        this.urlProvider = photoPassURLProvider;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
