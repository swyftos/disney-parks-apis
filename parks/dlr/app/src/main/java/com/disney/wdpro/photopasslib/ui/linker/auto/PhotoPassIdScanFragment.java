package com.disney.wdpro.photopasslib.ui.linker.auto;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.model.Association;
import com.disney.wdpro.photopasscommons.ext.g;
import com.disney.wdpro.photopasscommons.ext.i;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.databinding.PhotoPassIdAutoScanBinding;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkViewModel;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkingHubActions;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import com.disney.wdpro.scanner.zxing.client.CaptureFragment;
import com.disney.wdpro.scanner.zxing.client.camera.FrontLightMode;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.permissions.s;
import com.disney.wdpro.support.permissions.z;
import com.disney.wdpro.support.views.GlueTextView;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u0096\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u0096\u0001\u0097\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\b2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u000eJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\u0012J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u0012J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\u0005J-\u0010)\u001a\u00020\b2\b\b\u0001\u0010&\u001a\u00020\u00132\b\b\u0001\u0010'\u001a\u00020\u00132\b\b\u0003\u0010(\u001a\u00020\u0013H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010\u000eJ\u0017\u0010-\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010\nJ\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u0005J\u000f\u0010/\u001a\u00020\u000fH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\b2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u00020\b2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108J+\u0010>\u001a\u00020=2\u0006\u0010:\u001a\u0002092\b\u0010<\u001a\u0004\u0018\u00010;2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00020\b2\u0006\u0010@\u001a\u00020=2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\bH\u0016¢\u0006\u0004\bC\u0010\u0005J\u000f\u0010D\u001a\u00020\bH\u0016¢\u0006\u0004\bD\u0010\u0005J\u000f\u0010E\u001a\u00020\bH\u0016¢\u0006\u0004\bE\u0010\u0005J\u0017\u0010G\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u000fH\u0016¢\u0006\u0004\bG\u0010\u0012J-\u0010M\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u00132\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000b0I2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\b2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\b2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bS\u0010RJ\u0017\u0010T\u001a\u00020\b2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bT\u0010RJ#\u0010X\u001a\u00020\b2\b\u0010V\u001a\u0004\u0018\u00010U2\b\u0010W\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\bH\u0016¢\u0006\u0004\bZ\u0010\u0005J\u0019\u0010]\u001a\u00020\b2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u000bH\u0016¢\u0006\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020v8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0014\u0010|\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u0010~\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u008b\u0001\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\u007fR\u0019\u0010\u008c\u0001\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008a\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0094\u0001¨\u0006\u0098\u0001"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/auto/PhotoPassIdScanFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/ScanCallback;", "Lcom/disney/wdpro/support/permissions/s;", "<init>", "()V", "Lcom/disney/wdpro/photopass/services/model/Association;", "association", "", "navigateToGallery", "(Lcom/disney/wdpro/photopass/services/model/Association;)V", "", "errorMessage", "showErrorView", "(Ljava/lang/String;)V", "", "show", "showLoader", "(Z)V", "", "message", "showScanErrorMessageAndRestartScan", "(I)V", "startScan", "showScannerOverlay", "Landroid/graphics/Bitmap;", "bitmap", "showScannedBarcode", "(Landroid/graphics/Bitmap;)V", "code", "validateAndLinkPhotoPassCode", "validateAndLinkQRCode", "visibleToUser", "setupScanConfig", "firstTime", "handlePermissionsLogic", "updateUIPermissionsGranted", "updateUIPermissionsDenied", "color", "text", "newPaddingTop", "setScannerHintStyle", "(III)V", "photoPassId", "makeScanIdRequest", "navigateToGalleryWithLoader", "observableAssociationIdLiveData", "requestPermission", "()Z", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "isVisibleToUser", "setUserVisibleHint", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Ljm/f;", ARPlusLensActivity.PERMISSION_PARAM_ID, "granted", "(Ljm/f;)V", "denied", "deniedPermanently", "Lcom/google/zxing/r;", "scanResult", "barcode", "onScanSuccess", "(Lcom/google/zxing/r;Landroid/graphics/Bitmap;)V", "onScanTimeOut", "", "e", "onScanError", "(Ljava/lang/Throwable;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "servicesConfig", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "getServicesConfig", "()Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "setServicesConfig", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopasslib/databinding/PhotoPassIdAutoScanBinding;", "binding$delegate", "Lcom/disney/wdpro/photopasscommons/ext/i;", "getBinding", "()Lcom/disney/wdpro/photopasslib/databinding/PhotoPassIdAutoScanBinding;", "binding", "photoPassIdCodeRegex", "Ljava/lang/String;", "requestCamera", "I", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkViewModel;", "linkViewModel", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkViewModel;", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubActions;", "linkingHubListener", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubActions;", "Lcom/disney/wdpro/scanner/zxing/client/CaptureFragment;", "captureFragment", "Lcom/disney/wdpro/scanner/zxing/client/CaptureFragment;", "scanViewVisible", "Z", "CAMERA_REQUEST_CODE", "permissionRequested", "Ljm/f;", "firstTimePermission", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "currentPark", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "Landroid/widget/TextView;", "scanText", "Landroid/widget/TextView;", "secondaryScanText", "Companion", "ScanEntryType", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassIdScanFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassIdScanFragment.kt\ncom/disney/wdpro/photopasslib/ui/linker/auto/PhotoPassIdScanFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,455:1\n1#2:456\n*E\n"})
public final class PhotoPassIdScanFragment extends f implements ScanCallback, s {

    @NotNull
    public static final String SCAN_ENTRY_TYPE = "scan_entry_type";

    @Inject
    public PhotoPassBannerHelper bannerHelper;

    @Nullable
    private CaptureFragment captureFragment;
    private PhotoPassPark currentPark;
    private boolean firstTimePermission;
    private PhotoPassLinkViewModel linkViewModel;
    private PhotoPassLinkingHubActions linkingHubListener;
    private final int requestCamera;
    private TextView scanText;
    private boolean scanViewVisible;
    private TextView secondaryScanText;

    @Inject
    public PhotoPassConfig servicesConfig;

    @Inject
    public u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PhotoPassIdScanFragment.class, "binding", "getBinding()Lcom/disney/wdpro/photopasslib/databinding/PhotoPassIdAutoScanBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final i binding = g.b(this, PhotoPassIdScanFragment$binding$2.INSTANCE);

    @NotNull
    private final String photoPassIdCodeRegex = "([A-Z0-9]{16})";
    private final int CAMERA_REQUEST_CODE = Constants.MILLIS_PER_SECOND;

    @NotNull
    private jm.f permissionRequested = jm.f.CAMERA;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/auto/PhotoPassIdScanFragment$Companion;", "", "<init>", "()V", "SCAN_ENTRY_TYPE", "", "newInstance", "Lcom/disney/wdpro/photopasslib/ui/linker/auto/PhotoPassIdScanFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PhotoPassIdScanFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            PhotoPassIdScanFragment photoPassIdScanFragment = new PhotoPassIdScanFragment();
            photoPassIdScanFragment.setArguments(params);
            return photoPassIdScanFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/auto/PhotoPassIdScanFragment$ScanEntryType;", "", "<init>", "(Ljava/lang/String;I)V", "SCAN_ENTRY", "LAL_SCAN_ENTRY", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ScanEntryType {
        SCAN_ENTRY,
        LAL_SCAN_ENTRY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ScanEntryType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.google.zxing.a.values().length];
            try {
                iArr[com.google.zxing.a.DATA_MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.google.zxing.a.QR_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final PhotoPassIdAutoScanBinding getBinding() {
        return (PhotoPassIdAutoScanBinding) this.binding.c(this, $$delegatedProperties[0]);
    }

    private final void handlePermissionsLogic(boolean firstTime) {
        if (firstTime) {
            requestPermission();
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (jm.g.e(contextRequireContext, this.permissionRequested)) {
            granted(this.permissionRequested);
        } else if (jm.g.d(this, this.permissionRequested)) {
            denied(this.permissionRequested);
        }
    }

    private final void makeScanIdRequest(String photoPassId) {
        showLoader(true);
        PhotoPassLinkViewModel photoPassLinkViewModel = this.linkViewModel;
        if (photoPassLinkViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkViewModel");
            photoPassLinkViewModel = null;
        }
        photoPassLinkViewModel.associateId(photoPassId);
    }

    private final void navigateToGallery(Association association) {
        PhotoPassLinkingHubActions photoPassLinkingHubActions = this.linkingHubListener;
        if (photoPassLinkingHubActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingHubListener");
            photoPassLinkingHubActions = null;
        }
        photoPassLinkingHubActions.navigateToGallery(association);
    }

    private final void navigateToGalleryWithLoader(Association association) {
        showLoader(false);
        navigateToGallery(association);
    }

    @JvmStatic
    @NotNull
    public static final PhotoPassIdScanFragment newInstance(@NotNull Bundle bundle) {
        return INSTANCE.newInstance(bundle);
    }

    private final void observableAssociationIdLiveData() {
        PhotoPassLinkViewModel photoPassLinkViewModel = this.linkViewModel;
        PhotoPassLinkViewModel photoPassLinkViewModel2 = null;
        if (photoPassLinkViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkViewModel");
            photoPassLinkViewModel = null;
        }
        photoPassLinkViewModel.getAssociationSuccessLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.photopasslib.ui.linker.auto.a
            public final void onChanged(Object obj) {
                PhotoPassIdScanFragment.observableAssociationIdLiveData$lambda$0(this.a, (Pair) obj);
            }
        });
        PhotoPassLinkViewModel photoPassLinkViewModel3 = this.linkViewModel;
        if (photoPassLinkViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkViewModel");
        } else {
            photoPassLinkViewModel2 = photoPassLinkViewModel3;
        }
        photoPassLinkViewModel2.getAssociationErrorLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.photopasslib.ui.linker.auto.b
            public final void onChanged(Object obj) {
                PhotoPassIdScanFragment.observableAssociationIdLiveData$lambda$1(this.a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableAssociationIdLiveData$lambda$0(final PhotoPassIdScanFragment photoPassIdScanFragment, final Pair pair) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.ui.linker.auto.d
            @Override // java.lang.Runnable
            public final void run() {
                PhotoPassIdScanFragment.observableAssociationIdLiveData$lambda$0$0(this.a, pair);
            }
        }, PhotoPassExtensionsUtils.LINKING_DELAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableAssociationIdLiveData$lambda$0$0(PhotoPassIdScanFragment photoPassIdScanFragment, Pair pair) {
        photoPassIdScanFragment.navigateToGalleryWithLoader((Association) pair.getFirst());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableAssociationIdLiveData$lambda$1(PhotoPassIdScanFragment photoPassIdScanFragment, String str) {
        photoPassIdScanFragment.showLoader(false);
        photoPassIdScanFragment.showErrorView(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean requestPermission() {
        return z.i(this, this.CAMERA_REQUEST_CODE, this, new jm.f[]{this.permissionRequested});
    }

    private final void setScannerHintStyle(int color, int text, int newPaddingTop) {
        GlueTextView glueTextView = getBinding().scannerHintText;
        glueTextView.setVisibility(0);
        glueTextView.setTextColor(h.d(glueTextView.getResources(), color, (Resources.Theme) null));
        glueTextView.setText(text);
        glueTextView.setPadding(glueTextView.getPaddingLeft(), (int) glueTextView.getResources().getDimension(newPaddingTop), glueTextView.getPaddingRight(), glueTextView.getPaddingBottom());
    }

    static /* synthetic */ void setScannerHintStyle$default(PhotoPassIdScanFragment photoPassIdScanFragment, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = R.dimen.photopass_scan_no_padding;
        }
        photoPassIdScanFragment.setScannerHintStyle(i, i2, i3);
    }

    private final void setupScanConfig(boolean visibleToUser) {
        if (visibleToUser) {
            getBinding().scannerFragmentContainer.setVisibility(0);
            return;
        }
        getBinding().scannerFragmentContainer.setVisibility(8);
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.onPause();
        }
    }

    private final void showErrorView(String errorMessage) {
        if (errorMessage != null) {
            showScanErrorMessageAndRestartScan(errorMessage);
        } else {
            showScanErrorMessageAndRestartScan(R.string.pp_link_error);
        }
    }

    private final void showLoader(boolean show) {
        if (getView() != null) {
            if (show) {
                getBinding().addingPhotoPassCardAutoView.photoCardScanLoader.u();
            } else {
                getBinding().addingPhotoPassCardAutoView.photoCardScanLoader.stop();
            }
            getBinding().addingPhotoPassCardAutoView.addPhotoCardScanMessageContainer.setVisibility(show ? 0 : 8);
        }
    }

    private final void showScanErrorMessageAndRestartScan(int message) {
        String string = getString(message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showScanErrorMessageAndRestartScan(string);
    }

    private final void showScannedBarcode(Bitmap bitmap) {
        ImageView imageView = getBinding().scannedSnapshot;
        imageView.setVisibility(0);
        imageView.setImageBitmap(bitmap);
        getBinding().scannerHintText.setVisibility(4);
    }

    private final void showScannerOverlay() {
        ImageView imageView = getBinding().scannedSnapshot;
        imageView.setImageBitmap(null);
        imageView.setImageResource(android.R.color.transparent);
        imageView.setVisibility(4);
        getBinding().scannerHintText.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startScan() {
        showScannerOverlay();
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.onResume();
        }
    }

    private final void updateUIPermissionsDenied() {
        setScannerHintStyle$default(this, R.color.banner_dark_blue, R.string.scanner_hint_nocamera_permission, 0, 4, null);
        getBinding().scannerEnablePermissions.setVisibility(0);
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.setScanCallback((ScanCallback) null);
        }
        setupScanConfig(this.scanViewVisible);
    }

    private final void updateUIPermissionsGranted() {
        setScannerHintStyle(R.color.pp_white, R.string.scanner_hint, R.dimen.photopass_scan_view_center_text_padding);
        getBinding().scannerEnablePermissions.setVisibility(4);
        setupScanConfig(true);
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.setScanCallback(this);
        }
        startScan();
    }

    private final void validateAndLinkPhotoPassCode(String code) {
        if (new Regex(this.photoPassIdCodeRegex).matches(code)) {
            makeScanIdRequest(code);
        } else {
            showScanErrorMessageAndRestartScan(R.string.pp_link_invalid_code);
        }
    }

    private final void validateAndLinkQRCode(String code) {
        if (new Regex("([A-Z]{1})([0-9]{7})").matches(code) || new Regex("([A-Z0-9]{16})").matches(code)) {
            makeScanIdRequest(code);
        } else {
            showScanErrorMessageAndRestartScan(R.string.pp_link_invalid_code);
        }
    }

    public void denied(@NotNull jm.f permission) {
        Intrinsics.checkNotNullParameter(permission, ARPlusLensActivity.PERMISSION_PARAM_ID);
        updateUIPermissionsDenied();
    }

    public void deniedPermanently(@NotNull jm.f permission) {
        Intrinsics.checkNotNullParameter(permission, ARPlusLensActivity.PERMISSION_PARAM_ID);
        updateUIPermissionsDenied();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsTrackActions.LINKING;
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
    public final PhotoPassConfig getServicesConfig() {
        PhotoPassConfig photoPassConfig = this.servicesConfig;
        if (photoPassConfig != null) {
            return photoPassConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("servicesConfig");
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

    public void granted(@NotNull jm.f permission) {
        Intrinsics.checkNotNullParameter(permission, ARPlusLensActivity.PERMISSION_PARAM_ID);
        updateUIPermissionsGranted();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.linkingHubListener = (PhotoPassLinkingHubActions) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        r activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) application).getPhotoPassComponent().inject(this);
        this.currentPark = getServicesConfig().getParkAffiliation();
        this.firstTimePermission = true;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.photo_pass_id_auto_scan, container, false);
        if (savedInstanceState == null) {
            CaptureFragment captureFragmentNewInstance = CaptureFragment.newInstance();
            this.captureFragment = captureFragmentNewInstance;
            if (captureFragmentNewInstance == null || (bundle = captureFragmentNewInstance.getArguments()) == null) {
                bundle = new Bundle();
            }
            CaptureFragment captureFragment = this.captureFragment;
            if (captureFragment != null) {
                bundle.putBoolean("preferences_decode_Data_Matrix", true);
                bundle.putBoolean("preferences_decode_QR", true);
                bundle.putSerializable("preferences_front_light_mode", FrontLightMode.OFF.toString());
                captureFragment.setArguments(bundle);
            }
            CaptureFragment captureFragment2 = this.captureFragment;
            if (captureFragment2 != null) {
                getChildFragmentManager().r().b(R.id.scannerFragmentContainer, captureFragment2).k();
            }
        } else {
            CaptureFragment captureFragmentN0 = getChildFragmentManager().n0(R.id.scannerFragmentContainer);
            Intrinsics.checkNotNull(captureFragmentN0, "null cannot be cast to non-null type com.disney.wdpro.scanner.zxing.client.CaptureFragment");
            this.captureFragment = captureFragmentN0;
        }
        CaptureFragment captureFragment3 = this.captureFragment;
        if (captureFragment3 != null) {
            captureFragment3.setScanCallback((ScanCallback) null);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.setScanCallback((ScanCallback) null);
        }
    }

    public void onPause() {
        super.onPause();
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.onPause();
        }
    }

    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == this.CAMERA_REQUEST_CODE) {
            com.disney.wdpro.support.permissions.r rVarBuildPermissionsDialogInfo = PhotoPassExtensionsUtils.buildPermissionsDialogInfo("", PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photo_pass_permission_denied_camera_message)), this.permissionRequested);
            k kVar = ((f) this).analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
            z.m(this, permissions, grantResults, rVarBuildPermissionsDialogInfo, kVar, this);
        }
    }

    public void onResume() {
        super.onResume();
        if (this.scanViewVisible) {
            boolean z = this.firstTimePermission;
            if (z) {
                handlePermissionsLogic(z);
                this.firstTimePermission = false;
            } else {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                if (jm.g.e(contextRequireContext, this.permissionRequested)) {
                    granted(this.permissionRequested);
                } else {
                    denied(this.permissionRequested);
                }
            }
        }
        HashMap map = new HashMap();
        map.put(AnalyticsTrackActions.ENTRY_METHOD, AnalyticsTrackActions.LINKING_ENTRY_METHOD_SCAN);
        ((f) this).analyticsHelper.d(AnalyticsTrackActions.LINKING, PhotoPassIdScanFragment.class.getSimpleName(), map);
    }

    public void onScanError(@Nullable Throwable e) {
        showScanErrorMessageAndRestartScan(R.string.pp_link_error);
    }

    public void onScanSuccess(@Nullable com.google.zxing.r scanResult, @Nullable Bitmap barcode) {
        if (barcode == null || scanResult == null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(String.format("Invalid scanResult [%s] or barcode [%s]", Arrays.copyOf(new Object[]{scanResult, barcode}, 2)), "format(...)");
            showScanErrorMessageAndRestartScan(R.string.pp_link_error);
            return;
        }
        com.google.zxing.a aVarB = scanResult.b();
        int i = aVarB == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aVarB.ordinal()];
        if (i == 1) {
            showScannedBarcode(barcode);
            String strF = scanResult.f();
            Intrinsics.checkNotNullExpressionValue(strF, "getText(...)");
            validateAndLinkPhotoPassCode(strF);
            return;
        }
        if (i != 2) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(String.format("Unsupported scannedFormat: %s", Arrays.copyOf(new Object[]{scanResult.b()}, 1)), "format(...)");
            showScanErrorMessageAndRestartScan(R.string.pp_link_error);
        } else {
            showScannedBarcode(barcode);
            String strF2 = scanResult.f();
            Intrinsics.checkNotNullExpressionValue(strF2, "getText(...)");
            validateAndLinkQRCode(strF2);
        }
    }

    public void onScanTimeOut() {
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.resumeDecoding();
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R.id.scanText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.scanText = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.secondaryScanText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.secondaryScanText = (TextView) viewFindViewById2;
        PhotoPassPark photoPassPark = this.currentPark;
        TextView textView2 = null;
        if (photoPassPark == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentPark");
            photoPassPark = null;
        }
        if (photoPassPark == PhotoPassPark.DLR) {
            TextView textView3 = this.scanText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanText");
                textView3 = null;
            }
            textView3.setText(getString(R.string.mobile_linking_scan_content_dlr));
            TextView textView4 = this.secondaryScanText;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("secondaryScanText");
                textView = null;
            } else {
                textView = textView4;
            }
            com.disney.wdpro.photopasscommons.ext.r.g(textView, false, 0L, 3, (Object) null);
        } else {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable(SCAN_ENTRY_TYPE) : null;
            if (serializable == ScanEntryType.SCAN_ENTRY) {
                TextView textView5 = this.scanText;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scanText");
                } else {
                    textView2 = textView5;
                }
                textView2.setText(getString(R.string.mobile_linking_scan_content_wdw));
            } else if (serializable == ScanEntryType.LAL_SCAN_ENTRY) {
                TextView textView6 = this.scanText;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scanText");
                } else {
                    textView2 = textView6;
                }
                textView2.setText(getString(R.string.mobile_linking_scan_content));
            }
        }
        getBinding().scannerEnablePermissions.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ui.linker.auto.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.requestPermission();
            }
        });
        getBinding().addingPhotoPassCardAutoView.photoCardScanLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, (com.disney.wdpro.support.radial_spinner.i) null, com.disney.wdpro.support.radial_spinner.h.MEDIUM, (com.disney.wdpro.support.radial_spinner.f) null, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, ProfilePreference.UPDATE_PROFILE_REQUEST_CODE, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("Loader", PhotoPassIdScanFragment.class.getSimpleName(), t.c.PHOTOPASS, (t.b) null, (Map) null, 24, (DefaultConstructorMarker) null));
        this.linkViewModel = (PhotoPassLinkViewModel) v1.d(this, getViewModelFactory()).a(PhotoPassLinkViewModel.class);
        observableAssociationIdLiveData();
    }

    public final void setBannerHelper(@NotNull PhotoPassBannerHelper photoPassBannerHelper) {
        Intrinsics.checkNotNullParameter(photoPassBannerHelper, "<set-?>");
        this.bannerHelper = photoPassBannerHelper;
    }

    public final void setServicesConfig(@NotNull PhotoPassConfig photoPassConfig) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "<set-?>");
        this.servicesConfig = photoPassConfig;
    }

    public void setUserVisibleHint(boolean isVisibleToUser) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(isVisibleToUser);
        this.scanViewVisible = isVisibleToUser;
        if (getView() != null) {
            if (this.scanViewVisible) {
                handlePermissionsLogic(this.firstTimePermission);
                this.firstTimePermission = false;
                return;
            }
            getBannerHelper().dismissCurrentBanner();
            CaptureFragment captureFragment = this.captureFragment;
            if (captureFragment != null) {
                captureFragment.onPause();
            }
        }
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    private final void showScanErrorMessageAndRestartScan(String message) {
        r activity = getActivity();
        if (activity != null) {
            PhotoPassBannerHelper.showErrorBannerListener$default(getBannerHelper(), message, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.photopasslib.ui.linker.auto.PhotoPassIdScanFragment$showScanErrorMessageAndRestartScan$1$1
                public void onErrorBannerDismiss(String tag) {
                    if (this.this$0.scanViewVisible) {
                        this.this$0.startScan();
                    }
                }

                public void onErrorBannerRetry(String tag) {
                }
            }, activity, false, 8, null);
        }
    }
}
