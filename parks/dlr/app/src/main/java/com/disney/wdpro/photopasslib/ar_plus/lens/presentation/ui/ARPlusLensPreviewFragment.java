package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensPreviewNavigation;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.lal.common.presentation.ui.AutomatedModal;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBanner;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerView;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.util.PhotoPassEdgeToEdgeExt;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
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
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 q2\u00020\u0001:\u0001qB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0003J\u0019\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J-\u0010)\u001a\u0004\u0018\u00010\u00042\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020!H\u0016¢\u0006\u0004\b.\u0010$J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0003J\u000f\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\u0003J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0003J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\u0003J\u000f\u00103\u001a\u00020\u0018H\u0016¢\u0006\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001d\u0010W\u001a\u0004\u0018\u00010Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010>\u001a\u0004\bU\u0010VR\u001d\u0010Z\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010>\u001a\u0004\bY\u00104R\u001b\u0010]\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010>\u001a\u0004\b\\\u00104R\u001d\u0010`\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010>\u001a\u0004\b_\u00104R\u001d\u0010c\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010>\u001a\u0004\bb\u00104R\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u0016\u0010i\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010GR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010jR\u0016\u0010p\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010G¨\u0006r"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/view/View;", "view", "", "setUpView", "(Landroid/view/View;)V", "setUpAccessibility", "setUpListeners", "setUpObserver", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensPreviewNavigation;", "navigation", "onNavigationEvent", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensPreviewNavigation;)V", "saveMediaFile", "deleteTemporaryFile", "setupMediaIfNeeded", "setUpVideoPreview", "setUpImagePreview", "setUpPlayerErrorListener", "releaseMediaIfNeeded", "showErrorBanner", "", "message", "showConfirmModal", "(Ljava/lang/String;)V", "showSavedFileConfirmation", "sendAnalyticsSharePhoto", "sendAnalyticsSavePhoto", "sendScreenStateAnalytics", "processTempFile", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onStart", "onResume", "onStop", "onDestroy", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensPreviewViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensPreviewViewModel;", "viewModel", "Landroidx/media3/ui/PlayerView;", "videoPreview", "Landroidx/media3/ui/PlayerView;", "Landroid/widget/ImageView;", "imagePreview", "Landroid/widget/ImageView;", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "", "playerWindowIndex", "I", "", "playerPosition", "J", "Landroid/net/Uri;", "exportedMediaUri", "Landroid/net/Uri;", "previewFileUri$delegate", "getPreviewFileUri", "()Landroid/net/Uri;", "previewFileUri", "previewFileType$delegate", "getPreviewFileType", "previewFileType", "previewFileName$delegate", "getPreviewFileName", "previewFileName", "previewFileDate$delegate", "getPreviewFileDate", "previewFileDate", "previewFileLensId$delegate", "getPreviewFileLensId", "previewFileLensId", "", "previewFileSaved", "Z", "previewFileShared", "Landroidx/constraintlayout/widget/ConstraintLayout;", "saveButton", "Landroidx/constraintlayout/widget/ConstraintLayout;", "saveButtonImage", "Landroid/widget/TextView;", "saveButtonText", "Landroid/widget/TextView;", "shareButton", "exitButton", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusLensPreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLensPreviewFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 4 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n+ 5 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n*L\n1#1,421:1\n1#2:422\n23#3,3:423\n26#3:427\n23#4:426\n631#5,4:428\n*S KotlinDebug\n*F\n+ 1 ARPlusLensPreviewFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewFragment\n*L\n78#1:423,3\n78#1:427\n78#1:426\n88#1:428,4\n*E\n"})
public final class ARPlusLensPreviewFragment extends com.disney.wdpro.commons.f {

    @NotNull
    private static final String BUNDLE_ARG_EXPORTED_MEDIA_URI = "exported_media_uri";

    @NotNull
    private static final String BUNDLE_ARG_PLAYER_POSITION = "camera_facing_front";

    @NotNull
    private static final String BUNDLE_ARG_PLAYER_WINDOW_INDEX = "player_window_index";
    private static final float PHOTO_THUMBNAIL_MULTIPLIER = 0.5f;

    @NotNull
    private static final String PREVIEW_FRAGMENT_USER_AGENT = "camera-kit-sample";
    private ImageView exitButton;

    @Nullable
    private Uri exportedMediaUri;
    private ImageView imagePreview;

    @Nullable
    private ExoPlayer player;
    private long playerPosition;
    private int playerWindowIndex;
    private boolean previewFileSaved;
    private boolean previewFileShared;
    private ConstraintLayout saveButton;
    private ImageView saveButtonImage;
    private TextView saveButtonText;
    private ConstraintLayout shareButton;
    private PlayerView videoPreview;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.u0
        public final Object invoke() {
            return ARPlusLensPreviewFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: previewFileUri$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy previewFileUri = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.v0
        public final Object invoke() {
            return ARPlusLensPreviewFragment.previewFileUri_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: previewFileType$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy previewFileType = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.w0
        public final Object invoke() {
            return ARPlusLensPreviewFragment.previewFileType_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: previewFileName$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy previewFileName = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.x0
        public final Object invoke() {
            return ARPlusLensPreviewFragment.previewFileName_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: previewFileDate$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy previewFileDate = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.y0
        public final Object invoke() {
            return ARPlusLensPreviewFragment.previewFileDate_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: previewFileLensId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy previewFileLensId = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.z0
        public final Object invoke() {
            return ARPlusLensPreviewFragment.previewFileLensId_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewFragment$Companion;", "", "<init>", "()V", "BUNDLE_ARG_PLAYER_WINDOW_INDEX", "", "BUNDLE_ARG_PLAYER_POSITION", "BUNDLE_ARG_EXPORTED_MEDIA_URI", "PREVIEW_FRAGMENT_USER_AGENT", "PHOTO_THUMBNAIL_MULTIPLIER", "", "newInstance", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nARPlusLensPreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLensPreviewFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,421:1\n1#2:422\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ARPlusLensPreviewFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            ARPlusLensPreviewFragment aRPlusLensPreviewFragment = new ARPlusLensPreviewFragment();
            aRPlusLensPreviewFragment.setArguments(params);
            return aRPlusLensPreviewFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewFragment$setUpObserver$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ARPlusLensPreviewNavigation, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, ARPlusLensPreviewFragment.class, "onNavigationEvent", "onNavigationEvent(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensPreviewNavigation;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ARPlusLensPreviewNavigation) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ARPlusLensPreviewNavigation aRPlusLensPreviewNavigation) {
            Intrinsics.checkNotNullParameter(aRPlusLensPreviewNavigation, "p0");
            ((ARPlusLensPreviewFragment) ((CallableReference) this).receiver).onNavigationEvent(aRPlusLensPreviewNavigation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteTemporaryFile() {
        getViewModel().deleteTemporaryFile();
    }

    private final String getPreviewFileDate() {
        return (String) this.previewFileDate.getValue();
    }

    private final String getPreviewFileLensId() {
        return (String) this.previewFileLensId.getValue();
    }

    private final String getPreviewFileName() {
        return (String) this.previewFileName.getValue();
    }

    private final String getPreviewFileType() {
        return (String) this.previewFileType.getValue();
    }

    private final Uri getPreviewFileUri() {
        return (Uri) this.previewFileUri.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ARPlusLensPreviewViewModel getViewModel() {
        return (ARPlusLensPreviewViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onNavigationEvent(ARPlusLensPreviewNavigation navigation) {
        if (navigation instanceof ARPlusLensPreviewNavigation.ShowError) {
            showErrorBanner();
        } else if (navigation instanceof ARPlusLensPreviewNavigation.ShowConfirmationFileSaved) {
            showSavedFileConfirmation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String previewFileDate_delegate$lambda$0(ARPlusLensPreviewFragment aRPlusLensPreviewFragment) {
        Bundle arguments = aRPlusLensPreviewFragment.getArguments();
        if (arguments != null) {
            return arguments.getString(ARPlusLensPreviewActivity.PREVIEW_FILE_DATE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String previewFileLensId_delegate$lambda$0(ARPlusLensPreviewFragment aRPlusLensPreviewFragment) {
        Bundle arguments = aRPlusLensPreviewFragment.getArguments();
        if (arguments != null) {
            return arguments.getString(ARPlusLensPreviewActivity.PREVIEW_FILE_LENS_ID);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String previewFileName_delegate$lambda$0(ARPlusLensPreviewFragment aRPlusLensPreviewFragment) {
        String string;
        Bundle arguments = aRPlusLensPreviewFragment.getArguments();
        return (arguments == null || (string = arguments.getString(ARPlusLensPreviewActivity.PREVIEW_FILE_NAME)) == null) ? PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(aRPlusLensPreviewFragment.getString(R.string.ar_plus_entitlement_gating_photopass_lenses)) : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String previewFileType_delegate$lambda$0(ARPlusLensPreviewFragment aRPlusLensPreviewFragment) {
        Bundle arguments = aRPlusLensPreviewFragment.getArguments();
        if (arguments != null) {
            return arguments.getString(ARPlusLensPreviewActivity.PREVIEW_FILE_TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri previewFileUri_delegate$lambda$0(ARPlusLensPreviewFragment aRPlusLensPreviewFragment) {
        Parcelable parcelable;
        Bundle arguments = aRPlusLensPreviewFragment.getArguments();
        if (arguments == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) arguments.getParcelable(ARPlusLensPreviewActivity.PREVIEW_FILE, Uri.class);
        } else {
            Parcelable parcelable2 = arguments.getParcelable(ARPlusLensPreviewActivity.PREVIEW_FILE);
            parcelable = (Uri) (parcelable2 instanceof Uri ? parcelable2 : null);
        }
        return (Uri) parcelable;
    }

    private final void processTempFile() {
        String path;
        Uri previewFileUri = getPreviewFileUri();
        if (previewFileUri != null && (path = previewFileUri.getPath()) != null) {
            getViewModel().initFlow(path);
            return;
        }
        com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
        com.disney.wdpro.photopasscommons.ext.q.b(oVar, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.nr_ar_plus_no_file_preview)), (Throwable) null, 2, (Object) null);
    }

    private final void releaseMediaIfNeeded() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            this.playerWindowIndex = exoPlayer.getCurrentMediaItemIndex();
            this.playerPosition = exoPlayer.getCurrentPosition();
            exoPlayer.release();
            PlayerView playerView = this.videoPreview;
            if (playerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoPreview");
                playerView = null;
            }
            playerView.setPlayer((e6.z) null);
            this.player = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveMediaFile() {
        String previewFileType = getPreviewFileType();
        if (previewFileType != null) {
            getViewModel().saveMediaFile(previewFileType, getPreviewFileName());
            sendAnalyticsSavePhoto();
            this.previewFileSaved = true;
        }
    }

    private final void sendAnalyticsSavePhoto() {
        com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.ACTION_AR_PLUS_SAVE_PHOTO).a(MapsKt.mapOf(TuplesKt.to("link.category", "PhotoPassARplusCamera"))).d();
        ((com.disney.wdpro.commons.f) this).analyticsHelper.l(mVarD);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS, ARPlusLensPreviewFragment.class.getSimpleName(), mVarD.b());
    }

    private final void sendAnalyticsSharePhoto() {
        com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.ACTION_AR_PLUS_SHARE_PHOTO).a(MapsKt.mapOf(TuplesKt.to("link.category", "PhotoPassARplusCamera"))).d();
        ((com.disney.wdpro.commons.f) this).analyticsHelper.l(mVarD);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS, ARPlusLensPreviewFragment.class.getSimpleName(), mVarD.b());
    }

    private final void sendScreenStateAnalytics() {
        PlayerView playerView = this.videoPreview;
        if (playerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPreview");
            playerView = null;
        }
        e6.z player = playerView.getPlayer();
        Long lValueOf = player != null ? Long.valueOf(player.getDuration()) : null;
        Long l = (lValueOf == null || lValueOf.longValue() != -9223372036854775807L) ? lValueOf : null;
        long jLongValue = l != null ? l.longValue() : 0L;
        ARPlusLensPreviewViewModel viewModel = getViewModel();
        int i = Intrinsics.areEqual(getPreviewFileType(), PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4) ? (int) jLongValue : 0;
        String previewFileType = getPreviewFileType();
        String str = previewFileType == null ? "" : previewFileType;
        String previewFileDate = getPreviewFileDate();
        String str2 = previewFileDate == null ? "" : previewFileDate;
        String previewFileLensId = getPreviewFileLensId();
        viewModel.sendScreenStateAnalytics(i, str, str2, previewFileLensId == null ? "" : previewFileLensId, this.previewFileSaved, this.previewFileShared);
    }

    private final void setUpAccessibility() {
        String previewFileType = getPreviewFileType();
        View view = null;
        if (Intrinsics.areEqual(previewFileType, PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4)) {
            View view2 = this.videoPreview;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoPreview");
            } else {
                view = view2;
            }
            view.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_preview_video_recorded_accessibility)));
            return;
        }
        if (Intrinsics.areEqual(previewFileType, PhotoPassExtensionsUtils.MIME_TYPE_IMAGE_JPEG)) {
            View view3 = this.imagePreview;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imagePreview");
            } else {
                view = view3;
            }
            view.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_preview_photo_taken_accessibility)));
        }
    }

    private final void setUpImagePreview() {
        ImageView imageView = this.imagePreview;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imagePreview");
            imageView = null;
        }
        imageView.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.q0
            @Override // java.lang.Runnable
            public final void run() {
                ARPlusLensPreviewFragment.setUpImagePreview$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpImagePreview$lambda$0(final ARPlusLensPreviewFragment aRPlusLensPreviewFragment) {
        com.bumptech.glide.j jVarC = com.bumptech.glide.b.v(aRPlusLensPreviewFragment).k(aRPlusLensPreviewFragment.getPreviewFileUri()).R0(0.5f).F0(new com.bumptech.glide.request.h<Drawable>() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewFragment$setUpImagePreview$1$1
            public boolean onLoadFailed(zg.q e, Object model, ph.j<Drawable> target, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(target, "target");
                this.this$0.getViewModel().navigateBack();
                return false;
            }

            public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, ph.j jVar, xg.a aVar, boolean z) {
                return onResourceReady((Drawable) obj, obj2, (ph.j<Drawable>) jVar, aVar, z);
            }

            public boolean onResourceReady(Drawable resource, Object model, ph.j<Drawable> target, xg.a dataSource, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                this.this$0.startPostponedEnterTransition();
                ImageView imageView = this.this$0.imagePreview;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imagePreview");
                    imageView = null;
                }
                imageView.setBackgroundColor(PhotoPassExtensionsUtils.QR_DEFAULT_FILLED_COLOR);
                return false;
            }
        }).c();
        ImageView imageView = aRPlusLensPreviewFragment.imagePreview;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imagePreview");
            imageView = null;
        }
        jVarC.D0(imageView);
    }

    private final void setUpListeners() {
        ImageView imageView = this.exitButton;
        View view = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitButton");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ARPlusLensPreviewFragment.setUpListeners$lambda$0(this.a, view2);
            }
        });
        View view2 = this.saveButton;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.saveMediaFile();
            }
        });
        View view3 = this.shareButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareButton");
        } else {
            view = view3;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ARPlusLensPreviewFragment.setUpListeners$lambda$2(this.a, view4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$0(ARPlusLensPreviewFragment aRPlusLensPreviewFragment, View view) {
        aRPlusLensPreviewFragment.deleteTemporaryFile();
        aRPlusLensPreviewFragment.getViewModel().navigateBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpListeners$lambda$2(ARPlusLensPreviewFragment aRPlusLensPreviewFragment, View view) {
        String previewFileType = aRPlusLensPreviewFragment.getPreviewFileType();
        if (previewFileType != null) {
            aRPlusLensPreviewFragment.getViewModel().createSortIntent(previewFileType);
            aRPlusLensPreviewFragment.sendAnalyticsSharePhoto();
            aRPlusLensPreviewFragment.previewFileShared = true;
        }
    }

    private final void setUpObserver() {
        com.disney.wdpro.photopasscommons.ext.d.b(this, getViewModel().getPreviewNavigation(), new AnonymousClass1(this));
    }

    private final void setUpPlayerErrorListener() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.i(new e6.z.d() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewFragment.setUpPlayerErrorListener.1
                public /* bridge */ /* synthetic */ void onAudioAttributesChanged(e6.c cVar) {
                    super.onAudioAttributesChanged(cVar);
                }

                public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
                    super.onAudioSessionIdChanged(i);
                }

                public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(e6.z.b bVar) {
                    super.onAvailableCommandsChanged(bVar);
                }

                public /* bridge */ /* synthetic */ void onCues(g6.c cVar) {
                    super.onCues(cVar);
                }

                public /* bridge */ /* synthetic */ void onDeviceInfoChanged(e6.k kVar) {
                    super.onDeviceInfoChanged(kVar);
                }

                public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
                    super.onDeviceVolumeChanged(i, z);
                }

                public /* bridge */ /* synthetic */ void onEvents(e6.z zVar, e6.z.c cVar) {
                    super.onEvents(zVar, cVar);
                }

                public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
                    super.onIsLoadingChanged(z);
                }

                public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
                    super.onIsPlayingChanged(z);
                }

                @Deprecated
                public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
                    super.onLoadingChanged(z);
                }

                public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
                    super.onMaxSeekToPreviousPositionChanged(j);
                }

                public /* bridge */ /* synthetic */ void onMediaItemTransition(e6.r rVar, int i) {
                    super.onMediaItemTransition(rVar, i);
                }

                public /* bridge */ /* synthetic */ void onMediaMetadataChanged(e6.t tVar) {
                    super.onMediaMetadataChanged(tVar);
                }

                public /* bridge */ /* synthetic */ void onMetadata(e6.u uVar) {
                    super.onMetadata(uVar);
                }

                public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
                    super.onPlayWhenReadyChanged(z, i);
                }

                public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(e6.y yVar) {
                    super.onPlaybackParametersChanged(yVar);
                }

                public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
                    super.onPlaybackStateChanged(i);
                }

                public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
                    super.onPlaybackSuppressionReasonChanged(i);
                }

                public void onPlayerError(e6.x error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    ARPlusLensPreviewFragment.this.deleteTemporaryFile();
                    ARPlusLensPreviewFragment.this.getViewModel().navigateBack();
                }

                public /* bridge */ /* synthetic */ void onPlayerErrorChanged(e6.x xVar) {
                    super.onPlayerErrorChanged(xVar);
                }

                @Deprecated
                public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
                    super.onPlayerStateChanged(z, i);
                }

                public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(e6.t tVar) {
                    super.onPlaylistMetadataChanged(tVar);
                }

                @Deprecated
                public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
                    super.onPositionDiscontinuity(i);
                }

                public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
                    super.onRenderedFirstFrame();
                }

                public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
                    super.onRepeatModeChanged(i);
                }

                public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
                    super.onSeekBackIncrementChanged(j);
                }

                public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
                    super.onSeekForwardIncrementChanged(j);
                }

                public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
                    super.onShuffleModeEnabledChanged(z);
                }

                public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
                    super.onSkipSilenceEnabledChanged(z);
                }

                public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
                    super.onSurfaceSizeChanged(i, i2);
                }

                public /* bridge */ /* synthetic */ void onTimelineChanged(e6.d0 d0Var, int i) {
                    super.onTimelineChanged(d0Var, i);
                }

                public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(e6.g0 g0Var) {
                    super.onTrackSelectionParametersChanged(g0Var);
                }

                public /* bridge */ /* synthetic */ void onTracksChanged(e6.h0 h0Var) {
                    super.onTracksChanged(h0Var);
                }

                public /* bridge */ /* synthetic */ void onVideoSizeChanged(e6.m0 m0Var) {
                    super.onVideoSizeChanged(m0Var);
                }

                public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
                    super.onVolumeChanged(f);
                }

                @Deprecated
                public /* bridge */ /* synthetic */ void onCues(List list) {
                    super.onCues(list);
                }

                public /* bridge */ /* synthetic */ void onPositionDiscontinuity(e6.z.e eVar, e6.z.e eVar2, int i) {
                    super.onPositionDiscontinuity(eVar, eVar2, i);
                }
            });
        }
    }

    private final void setUpVideoPreview() {
        Uri previewFileUri = getPreviewFileUri();
        if (previewFileUri == null) {
            showErrorBanner();
            return;
        }
        ExoPlayer exoPlayerH = new ExoPlayer.b(requireContext()).h();
        Intrinsics.checkNotNullExpressionValue(exoPlayerH, "build(...)");
        PlayerView playerView = this.videoPreview;
        if (playerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPreview");
            playerView = null;
        }
        playerView.setPlayer(exoPlayerH);
        final b7.w0 w0VarJ = new b7.w0.b(new j6.k.a(requireContext())).j(e6.r.b(previewFileUri));
        Intrinsics.checkNotNullExpressionValue(w0VarJ, "createMediaSource(...)");
        w0VarJ.e(new Handler(Looper.getMainLooper()), new b7.l0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewFragment$setUpVideoPreview$1$1$1
            public /* bridge */ /* synthetic */ void onDownstreamFormatChanged(int i, b7.d0.b bVar, b7.b0 b0Var) {
                super.onDownstreamFormatChanged(i, bVar, b0Var);
            }

            public /* bridge */ /* synthetic */ void onLoadCanceled(int i, b7.d0.b bVar, b7.y yVar, b7.b0 b0Var) {
                super.onLoadCanceled(i, bVar, yVar, b0Var);
            }

            public void onLoadCompleted(int windowIndex, b7.d0.b mediaPeriodId, b7.y loadEventInfo, b7.b0 mediaLoadData) {
                Intrinsics.checkNotNullParameter(loadEventInfo, "loadEventInfo");
                Intrinsics.checkNotNullParameter(mediaLoadData, "mediaLoadData");
                w0VarJ.q(this);
                this.startPostponedEnterTransition();
            }

            public void onLoadError(int windowIndex, b7.d0.b mediaPeriodId, b7.y loadEventInfo, b7.b0 mediaLoadData, IOException error, boolean wasCanceled) {
                Intrinsics.checkNotNullParameter(loadEventInfo, "loadEventInfo");
                Intrinsics.checkNotNullParameter(mediaLoadData, "mediaLoadData");
                Intrinsics.checkNotNullParameter(error, "error");
                w0VarJ.q(this);
                ((com.disney.wdpro.commons.f) this).childNavigator.j();
            }

            public /* bridge */ /* synthetic */ void onLoadStarted(int i, b7.d0.b bVar, b7.y yVar, b7.b0 b0Var, int i2) {
                super.onLoadStarted(i, bVar, yVar, b0Var, i2);
            }

            public /* bridge */ /* synthetic */ void onUpstreamDiscarded(int i, b7.d0.b bVar, b7.b0 b0Var) {
                super.onUpstreamDiscarded(i, bVar, b0Var);
            }
        });
        exoPlayerH.i(new e6.z.d() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewFragment$setUpVideoPreview$1$1$2
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(e6.c cVar) {
                super.onAudioAttributesChanged(cVar);
            }

            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
                super.onAudioSessionIdChanged(i);
            }

            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(e6.z.b bVar) {
                super.onAvailableCommandsChanged(bVar);
            }

            public /* bridge */ /* synthetic */ void onCues(g6.c cVar) {
                super.onCues(cVar);
            }

            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(e6.k kVar) {
                super.onDeviceInfoChanged(kVar);
            }

            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
                super.onDeviceVolumeChanged(i, z);
            }

            public /* bridge */ /* synthetic */ void onEvents(e6.z zVar, e6.z.c cVar) {
                super.onEvents(zVar, cVar);
            }

            public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
                super.onIsLoadingChanged(z);
            }

            public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
                super.onIsPlayingChanged(z);
            }

            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
                super.onLoadingChanged(z);
            }

            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
                super.onMaxSeekToPreviousPositionChanged(j);
            }

            public /* bridge */ /* synthetic */ void onMediaItemTransition(e6.r rVar, int i) {
                super.onMediaItemTransition(rVar, i);
            }

            public /* bridge */ /* synthetic */ void onMediaMetadataChanged(e6.t tVar) {
                super.onMediaMetadataChanged(tVar);
            }

            public /* bridge */ /* synthetic */ void onMetadata(e6.u uVar) {
                super.onMetadata(uVar);
            }

            public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
                super.onPlayWhenReadyChanged(z, i);
            }

            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(e6.y yVar) {
                super.onPlaybackParametersChanged(yVar);
            }

            public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
                super.onPlaybackStateChanged(i);
            }

            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
                super.onPlaybackSuppressionReasonChanged(i);
            }

            public /* bridge */ /* synthetic */ void onPlayerError(e6.x xVar) {
                super.onPlayerError(xVar);
            }

            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(e6.x xVar) {
                super.onPlayerErrorChanged(xVar);
            }

            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
                super.onPlayerStateChanged(z, i);
            }

            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(e6.t tVar) {
                super.onPlaylistMetadataChanged(tVar);
            }

            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
                super.onPositionDiscontinuity(i);
            }

            public void onRenderedFirstFrame() {
                super.onRenderedFirstFrame();
                View view = this.this$0.videoPreview;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoPreview");
                    view = null;
                }
                view.setBackgroundColor(PhotoPassExtensionsUtils.QR_DEFAULT_FILLED_COLOR);
            }

            public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
                super.onRepeatModeChanged(i);
            }

            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
                super.onSeekBackIncrementChanged(j);
            }

            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
                super.onSeekForwardIncrementChanged(j);
            }

            public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
                super.onShuffleModeEnabledChanged(z);
            }

            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
                super.onSkipSilenceEnabledChanged(z);
            }

            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
                super.onSurfaceSizeChanged(i, i2);
            }

            public /* bridge */ /* synthetic */ void onTimelineChanged(e6.d0 d0Var, int i) {
                super.onTimelineChanged(d0Var, i);
            }

            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(e6.g0 g0Var) {
                super.onTrackSelectionParametersChanged(g0Var);
            }

            public /* bridge */ /* synthetic */ void onTracksChanged(e6.h0 h0Var) {
                super.onTracksChanged(h0Var);
            }

            public /* bridge */ /* synthetic */ void onVideoSizeChanged(e6.m0 m0Var) {
                super.onVideoSizeChanged(m0Var);
            }

            public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
                super.onVolumeChanged(f);
            }

            @Deprecated
            public /* bridge */ /* synthetic */ void onCues(List list) {
                super.onCues(list);
            }

            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(e6.z.e eVar, e6.z.e eVar2, int i) {
                super.onPositionDiscontinuity(eVar, eVar2, i);
            }
        });
        exoPlayerH.setRepeatMode(2);
        exoPlayerH.setPlayWhenReady(true);
        exoPlayerH.seekTo(this.playerWindowIndex, this.playerPosition);
        exoPlayerH.a(w0VarJ, false);
        exoPlayerH.prepare();
        this.player = exoPlayerH;
        setUpPlayerErrorListener();
    }

    private final void setUpView(View view) {
        PlayerView playerViewFindViewById = view.findViewById(R.id.ar_plus_video_preview);
        Intrinsics.checkNotNullExpressionValue(playerViewFindViewById, "findViewById(...)");
        this.videoPreview = playerViewFindViewById;
        View viewFindViewById = view.findViewById(R.id.ar_plus_image_preview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.imagePreview = (ImageView) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.ar_plus_preview_save_button);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.saveButton = constraintLayoutFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.ar_plus_preview_save_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.saveButtonImage = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.ar_plus_preview_save_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.saveButtonText = (TextView) viewFindViewById3;
        ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(R.id.ar_plus_preview_share_button);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.shareButton = constraintLayoutFindViewById2;
        View viewFindViewById4 = view.findViewById(R.id.ar_plus_preview_exit_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.exitButton = imageView;
        PhotoPassEdgeToEdgeExt photoPassEdgeToEdgeExt = PhotoPassEdgeToEdgeExt.INSTANCE;
        View view2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitButton");
            imageView = null;
        }
        photoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsTopView(imageView);
        View view3 = this.saveButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
            view3 = null;
        }
        photoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsBottomView(view3);
        View view4 = this.shareButton;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareButton");
        } else {
            view2 = view4;
        }
        photoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsBottomView(view2);
    }

    private final void setupMediaIfNeeded() {
        if (this.player == null && Intrinsics.areEqual(getPreviewFileType(), PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4)) {
            setUpVideoPreview();
        } else if (Intrinsics.areEqual(getPreviewFileType(), PhotoPassExtensionsUtils.MIME_TYPE_IMAGE_JPEG)) {
            setUpImagePreview();
        }
    }

    private final void showConfirmModal(String message) {
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            AutomatedModal.Companion.makeText$default(AutomatedModal.INSTANCE, activity, message, 0, null, R.drawable.lal_bg_midnight_blue_cc, 8, null).show();
        }
    }

    private final void showErrorBanner() {
        View view = getView();
        if (view != null) {
            PhotoPassBanner.INSTANCE.make(view).setMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.lal_generic_processing_error))).setBannerType(PhotoPassBannerView.PhotoPassBannerType.LEGACY).show();
        }
    }

    private final void showSavedFileConfirmation() {
        showConfirmModal(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.media_save_confirm)));
        ImageView imageView = this.saveButtonImage;
        View view = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButtonImage");
            imageView = null;
        }
        imageView.setImageDrawable(j.a.b(requireContext(), R.drawable.ic_downloaded_icon));
        TextView textView = this.saveButtonText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButtonText");
            textView = null;
        }
        textView.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_preview_saved_button_text)));
        View view2 = this.saveButton;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveButton");
        } else {
            view = view2;
        }
        view.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.ar_plus_preview_saved_text_accessibility)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ARPlusLensPreviewViewModel viewModel_delegate$lambda$0(ARPlusLensPreviewFragment aRPlusLensPreviewFragment) {
        androidx.fragment.app.r rVarRequireActivity = aRPlusLensPreviewFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (ARPlusLensPreviewViewModel) v1.f(rVarRequireActivity, aRPlusLensPreviewFragment.getViewModelFactory()).a(ARPlusLensPreviewViewModel.class);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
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

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        if (PhotoPassExtensionsUtils.isSDK33OrAbove()) {
            processTempFile();
        } else {
            com.disney.wdpro.support.permissions.a0 a0Var = new com.disney.wdpro.support.permissions.a0();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (a0Var.l(contextRequireContext, jm.f.STORAGE)) {
                processTempFile();
            } else {
                requireActivity().finish();
            }
        }
        if (savedInstanceState != null) {
            this.playerWindowIndex = savedInstanceState.getInt(BUNDLE_ARG_PLAYER_WINDOW_INDEX, 0);
            this.playerPosition = savedInstanceState.getLong(BUNDLE_ARG_PLAYER_POSITION, 0L);
            String string = savedInstanceState.getString(BUNDLE_ARG_EXPORTED_MEDIA_URI);
            this.exportedMediaUri = string != null ? Uri.parse(string) : null;
        }
        postponeEnterTransition();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_ar_plus_lens_preview_fragment, container, false);
    }

    public void onDestroy() {
        deleteTemporaryFile();
        releaseMediaIfNeeded();
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    public void onResume() {
        super.onResume();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.play();
        }
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Uri uri = this.exportedMediaUri;
        if (uri != null) {
            outState.putString(BUNDLE_ARG_EXPORTED_MEDIA_URI, uri.toString());
        }
        outState.putInt(BUNDLE_ARG_PLAYER_WINDOW_INDEX, this.playerWindowIndex);
        outState.putLong(BUNDLE_ARG_PLAYER_POSITION, this.playerPosition);
        super.onSaveInstanceState(outState);
    }

    public void onStart() {
        setupMediaIfNeeded();
        super.onStart();
    }

    public void onStop() {
        super.onStop();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
        sendScreenStateAnalytics();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        setUpView(view);
        setUpListeners();
        setUpObserver();
        setUpAccessibility();
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
