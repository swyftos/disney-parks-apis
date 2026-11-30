package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensPreviewNavigation;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import java.io.File;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\"\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\u001d\u0010'\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010&R\u001b\u0010*\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010&R\u001d\u0010-\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001a\u001a\u0004\b,\u0010&R\u001b\u00100\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001a\u001a\u0004\b/\u0010&¨\u00062"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "", "setUpView", "setUpObserver", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensPreviewNavigation;", "navigation", "onNavigationEvent", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensPreviewNavigation;)V", "navigateBack", "sendAnalyticsBackScreen", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensPreviewViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensPreviewViewModel;", "viewModel", "Landroid/net/Uri;", "file$delegate", "getFile", "()Landroid/net/Uri;", "file", "", "type$delegate", "getType", "()Ljava/lang/String;", "type", "name$delegate", "getName", "name", "date$delegate", "getDate", "date", "lensId$delegate", "getLensId", ARPlusLensActivity.LENS_ID, "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusLensPreviewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLensPreviewActivity.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewActivity\n+ 2 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$3\n+ 4 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n*L\n1#1,117:1\n41#2,3:118\n44#2:122\n41#3:121\n631#4,4:123\n*S KotlinDebug\n*F\n+ 1 ARPlusLensPreviewActivity.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewActivity\n*L\n37#1:118,3\n37#1:122\n37#1:121\n39#1:123,4\n*E\n"})
public final class ARPlusLensPreviewActivity extends com.disney.wdpro.support.activities.f {

    @NotNull
    public static final String PREVIEW_FILE = "preview_file";

    @NotNull
    public static final String PREVIEW_FILE_DATE = "preview_date";

    @NotNull
    public static final String PREVIEW_FILE_LENS_ID = "preview_lens_id";

    @NotNull
    public static final String PREVIEW_FILE_NAME = "preview_file_name";

    @NotNull
    public static final String PREVIEW_FILE_TYPE = "preview_file_type";

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.k0
        public final Object invoke() {
            return ARPlusLensPreviewActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: file$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy file = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.l0
        public final Object invoke() {
            return ARPlusLensPreviewActivity.file_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: type$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy type = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.m0
        public final Object invoke() {
            return ARPlusLensPreviewActivity.type_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: name$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy name = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.n0
        public final Object invoke() {
            return ARPlusLensPreviewActivity.name_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: date$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy date = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.o0
        public final Object invoke() {
            return ARPlusLensPreviewActivity.date_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: lensId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lensId = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.p0
        public final Object invoke() {
            return ARPlusLensPreviewActivity.lensId_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewActivity$Companion;", "", "<init>", "()V", "PREVIEW_FILE", "", "PREVIEW_FILE_TYPE", "PREVIEW_FILE_NAME", "PREVIEW_FILE_DATE", "PREVIEW_FILE_LENS_ID", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "file", "Ljava/io/File;", PhotoPassNewRelic.DownloadMetrics.MIME_TYPE, "fileName", "date", ARPlusLensActivity.LENS_ID, "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull File file, @NotNull String mimeType, @Nullable String fileName, @NotNull String date, @NotNull String lensId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(mimeType, PhotoPassNewRelic.DownloadMetrics.MIME_TYPE);
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
            Intent intent = new Intent(context, (Class<?>) ARPlusLensPreviewActivity.class);
            intent.putExtra(ARPlusLensPreviewActivity.PREVIEW_FILE, Uri.fromFile(file));
            intent.putExtra(ARPlusLensPreviewActivity.PREVIEW_FILE_TYPE, mimeType);
            intent.putExtra(ARPlusLensPreviewActivity.PREVIEW_FILE_NAME, fileName);
            intent.putExtra(ARPlusLensPreviewActivity.PREVIEW_FILE_DATE, date);
            intent.putExtra(ARPlusLensPreviewActivity.PREVIEW_FILE_LENS_ID, lensId);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.addFlags(67108864);
            intent.addFlags(536870912);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewActivity$setUpObserver$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ARPlusLensPreviewNavigation, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, ARPlusLensPreviewActivity.class, "onNavigationEvent", "onNavigationEvent(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensPreviewNavigation;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ARPlusLensPreviewNavigation) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ARPlusLensPreviewNavigation aRPlusLensPreviewNavigation) {
            Intrinsics.checkNotNullParameter(aRPlusLensPreviewNavigation, "p0");
            ((ARPlusLensPreviewActivity) ((CallableReference) this).receiver).onNavigationEvent(aRPlusLensPreviewNavigation);
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull File file, @NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4) {
        return INSTANCE.createIntent(context, file, str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String date_delegate$lambda$0(ARPlusLensPreviewActivity aRPlusLensPreviewActivity) {
        Bundle extras = aRPlusLensPreviewActivity.getIntent().getExtras();
        if (extras != null) {
            return extras.getString(PREVIEW_FILE_DATE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Uri file_delegate$lambda$0(ARPlusLensPreviewActivity aRPlusLensPreviewActivity) {
        Parcelable parcelable;
        Bundle extras = aRPlusLensPreviewActivity.getIntent().getExtras();
        if (extras == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) extras.getParcelable(PREVIEW_FILE, Uri.class);
        } else {
            Parcelable parcelable2 = extras.getParcelable(PREVIEW_FILE);
            parcelable = (Uri) (parcelable2 instanceof Uri ? parcelable2 : null);
        }
        return (Uri) parcelable;
    }

    private final String getDate() {
        return (String) this.date.getValue();
    }

    private final Uri getFile() {
        return (Uri) this.file.getValue();
    }

    private final String getLensId() {
        return (String) this.lensId.getValue();
    }

    private final String getName() {
        return (String) this.name.getValue();
    }

    private final String getType() {
        return (String) this.type.getValue();
    }

    private final ARPlusLensPreviewViewModel getViewModel() {
        return (ARPlusLensPreviewViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String lensId_delegate$lambda$0(ARPlusLensPreviewActivity aRPlusLensPreviewActivity) {
        String string;
        Bundle extras = aRPlusLensPreviewActivity.getIntent().getExtras();
        return (extras == null || (string = extras.getString(PREVIEW_FILE_LENS_ID)) == null) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String name_delegate$lambda$0(ARPlusLensPreviewActivity aRPlusLensPreviewActivity) {
        String string;
        Bundle extras = aRPlusLensPreviewActivity.getIntent().getExtras();
        return (extras == null || (string = extras.getString(PREVIEW_FILE_NAME)) == null) ? PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(aRPlusLensPreviewActivity.getString(R.string.ar_plus_entitlement_gating_photopass_lenses)) : string;
    }

    private final void navigateBack() {
        sendAnalyticsBackScreen();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onNavigationEvent(ARPlusLensPreviewNavigation navigation) {
        if (navigation instanceof ARPlusLensPreviewNavigation.NavigateBack) {
            navigateBack();
        } else if (navigation instanceof ARPlusLensPreviewNavigation.ShowShareIntent) {
            startActivity(((ARPlusLensPreviewNavigation.ShowShareIntent) navigation).getIntent());
        }
    }

    private final void sendAnalyticsBackScreen() {
        com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.ACTION_AR_PLUS_BACK).a(MapsKt.mapOf(TuplesKt.to("link.category", "PhotoPassARplusCamera"))).d();
        ((com.disney.wdpro.commons.d) this).analyticsHelper.l(mVarD);
        ((com.disney.wdpro.commons.d) this).analyticsHelper.d(AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS, ARPlusLensPreviewActivity.class.getSimpleName(), mVarD.b());
    }

    private final void setUpObserver() {
        com.disney.wdpro.photopasscommons.ext.d.b(this, getViewModel().getPreviewNavigation(), new AnonymousClass1(this));
    }

    private final void setUpView() {
        View viewFindViewById = findViewById(R.id.toolbar_container);
        if (viewFindViewById != null) {
            com.disney.wdpro.photopasscommons.ext.r.d(viewFindViewById, false, 0L, 3, (Object) null);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(PREVIEW_FILE, getFile());
        bundle.putString(PREVIEW_FILE_TYPE, getType());
        bundle.putString(PREVIEW_FILE_NAME, getName());
        bundle.putString(PREVIEW_FILE_DATE, getDate());
        bundle.putString(PREVIEW_FILE_LENS_ID, getLensId());
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        com.disney.wdpro.photopasscommons.ext.q.c(cVar, ARPlusLensPreviewFragment.INSTANCE.newInstance(bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String type_delegate$lambda$0(ARPlusLensPreviewActivity aRPlusLensPreviewActivity) {
        Bundle extras = aRPlusLensPreviewActivity.getIntent().getExtras();
        if (extras != null) {
            return extras.getString(PREVIEW_FILE_TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ARPlusLensPreviewViewModel viewModel_delegate$lambda$0(ARPlusLensPreviewActivity aRPlusLensPreviewActivity) {
        return (ARPlusLensPreviewViewModel) v1.f(aRPlusLensPreviewActivity, aRPlusLensPreviewActivity.getViewModelFactory()).a(ARPlusLensPreviewViewModel.class);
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
        EdgeToEdge.c(this, (androidx.activity.y0) null, (androidx.activity.y0) null, 3, (Object) null);
        setUpView();
        setUpObserver();
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
