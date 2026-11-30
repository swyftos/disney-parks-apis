package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.ARPlusConsentSheetDialogFragment;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensNavigation;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBrightnessTypes;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.util.PhotoPassEdgeToEdgeExt;
import java.io.File;
import java.io.Serializable;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "", "setUpView", "setUpObservers", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;", "navigation", "onNavigationEvent", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToPreview;", "preview", "navigateToPreview", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation$NavigateToPreview;)V", "navigateToConsent", "", "url", "navigateUrlFromActivity", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "onBackPressed", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensViewModel;", "viewModel", "permissionsID", "Ljava/lang/String;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusCameraScreenViewType;", "screenViewType", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusCameraScreenViewType;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusLensActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLensActivity.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensActivity\n+ 2 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 4 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$3\n*L\n1#1,177:1\n618#2,4:178\n41#3,3:182\n44#3:186\n41#4:185\n*S KotlinDebug\n*F\n+ 1 ARPlusLensActivity.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensActivity\n*L\n62#1:178,4\n46#1:182,3\n46#1:186\n46#1:185\n*E\n"})
public final class ARPlusLensActivity extends com.disney.wdpro.support.activities.f {

    @NotNull
    public static final String CONSENT_TAG = "consent";

    @NotNull
    public static final String LENS_ID = "lensId";

    @NotNull
    public static final String PERMISSION_PARAM_ID = "permission";

    @NotNull
    public static final String VIEW_TYPE = "viewType";

    @Nullable
    private String permissionsID;

    @Nullable
    private ARPlusCameraScreenViewType screenViewType;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.a
        public final Object invoke() {
            return ARPlusLensActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J2\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensActivity$Companion;", "", "<init>", "()V", "LENS_ID", "", "CONSENT_TAG", "PERMISSION_PARAM_ID", "VIEW_TYPE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "permissionsID", ARPlusLensActivity.LENS_ID, ARPlusLensActivity.VIEW_TYPE, "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusCameraScreenViewType;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, String str2, ARPlusCameraScreenViewType aRPlusCameraScreenViewType, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                aRPlusCameraScreenViewType = ARPlusCameraScreenViewType.CAROUSEL;
            }
            return companion.createIntent(context, str, str2, aRPlusCameraScreenViewType);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ARPlusLensActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String permissionsID, @Nullable String lensId, @Nullable ARPlusCameraScreenViewType viewType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ARPlusLensActivity.class);
            if (lensId != null && !StringsKt.isBlank(lensId)) {
                intent.putExtra(ARPlusLensActivity.LENS_ID, lensId);
            }
            intent.putExtra(ARPlusLensActivity.VIEW_TYPE, viewType);
            intent.putExtra(ARPlusLensActivity.PERMISSION_PARAM_ID, permissionsID);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.addFlags(536870912);
            intent.addFlags(131072);
            return intent;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity$setUpObservers$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ARPlusLensNavigation, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, ARPlusLensActivity.class, "onNavigationEvent", "onNavigationEvent(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensNavigation;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ARPlusLensNavigation) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ARPlusLensNavigation aRPlusLensNavigation) {
            Intrinsics.checkNotNullParameter(aRPlusLensNavigation, "p0");
            ((ARPlusLensActivity) ((CallableReference) this).receiver).onNavigationEvent(aRPlusLensNavigation);
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    private final ARPlusLensViewModel getViewModel() {
        return (ARPlusLensViewModel) this.viewModel.getValue();
    }

    private final void navigateToConsent() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.o0(CONSENT_TAG) == null) {
            ARPlusConsentSheetDialogFragment.INSTANCE.newInstance().show(supportFragmentManager, CONSENT_TAG);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToPreview(ARPlusLensNavigation.NavigateToPreview preview) {
        Date date = new Date();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        ARPlusLensPreviewActivity.Companion companion = ARPlusLensPreviewActivity.INSTANCE;
        File file = preview.getFile();
        String mimeType = preview.getMimeType();
        String fileName = preview.getFileName();
        String string = date.toInstant().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        cVar.w(companion.createIntent(this, file, mimeType, fileName, string, preview.getLensId())).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new com.disney.wdpro.support.anim.c()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateUrlFromActivity(String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onNavigationEvent(ARPlusLensNavigation navigation) {
        if (navigation instanceof ARPlusLensNavigation.NavigateToPreview) {
            navigateToPreview((ARPlusLensNavigation.NavigateToPreview) navigation);
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.NavigateToConsent) {
            navigateToConsent();
            return;
        }
        if (navigation instanceof ARPlusLensNavigation.NavigateToDeepLink) {
            com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
            Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
            PhotoPassExtensionsUtils.navigateToDeepLink(cVar, ((ARPlusLensNavigation.NavigateToDeepLink) navigation).getDeepLink());
        } else if (navigation instanceof ARPlusLensNavigation.NavigateToURL) {
            navigateUrlFromActivity(((ARPlusLensNavigation.NavigateToURL) navigation).getUrl());
        }
    }

    private final void setUpObservers() {
        com.disney.wdpro.photopasscommons.ext.d.b(this, getViewModel().getLensNavigation(), new AnonymousClass1(this));
    }

    private final void setUpView() {
        View viewFindViewById = findViewById(R.id.toolbar_container);
        if (viewFindViewById != null) {
            com.disney.wdpro.photopasscommons.ext.r.d(viewFindViewById, false, 0L, 3, (Object) null);
        }
        Bundle bundle = new Bundle();
        bundle.putString(PERMISSION_PARAM_ID, this.permissionsID);
        bundle.putSerializable(VIEW_TYPE, this.screenViewType);
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        com.disney.wdpro.photopasscommons.ext.q.c(cVar, ARPlusLensFragment.INSTANCE.newInstance(bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ARPlusLensViewModel viewModel_delegate$lambda$0(ARPlusLensActivity aRPlusLensActivity) {
        return (ARPlusLensViewModel) v1.f(aRPlusLensActivity, aRPlusLensActivity.getViewModelFactory()).a(ARPlusLensViewModel.class);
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
        getViewModel().navigateToBack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Object serializable;
        super.onCreate(savedInstanceState);
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String string = extras.getString(LENS_ID, "");
            Intrinsics.checkNotNull(string);
            if (!StringsKt.isBlank(string)) {
                ARPlusLensViewModel viewModel = getViewModel();
                String string2 = extras.getString(LENS_ID, "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                viewModel.setLensId(string2);
                getViewModel().setFromDeeplink(true);
            }
            this.permissionsID = extras.getString(PERMISSION_PARAM_ID);
            if (Build.VERSION.SDK_INT >= 33) {
                serializable = extras.getSerializable(VIEW_TYPE, ARPlusCameraScreenViewType.class);
            } else {
                Object serializable2 = extras.getSerializable(VIEW_TYPE);
                if (!(serializable2 instanceof ARPlusCameraScreenViewType)) {
                    serializable2 = null;
                }
                serializable = (ARPlusCameraScreenViewType) serializable2;
            }
            this.screenViewType = (ARPlusCameraScreenViewType) serializable;
        }
        PhotoPassExtensionsUtils.changeBrightness(this, PhotoPassBrightnessTypes.INCREASE);
        EdgeToEdge.c(this, (androidx.activity.y0) null, (androidx.activity.y0) null, 3, (Object) null);
        PhotoPassEdgeToEdgeExt.INSTANCE.setDarkStatusBars(this);
        setUpView();
        setUpObservers();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        if (intent.getStringExtra(LENS_ID) != null) {
            finish();
            startActivity(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        PhotoPassExtensionsUtils.changeBrightness(this, PhotoPassBrightnessTypes.RESTORE);
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable ARPlusCameraScreenViewType aRPlusCameraScreenViewType) {
        return INSTANCE.createIntent(context, str, str2, aRPlusCameraScreenViewType);
    }
}
