package com.disney.wdpro.photopasslib.gallery.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.activity.y0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.photopass.services.configuration.PhotoPassFilterOptions;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.model.Association;
import com.disney.wdpro.photopass.services.model.filter.PhotoPassFilterLocation;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.PhotoPassPlusNavigation;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.ui.filter.model.PhotoPassFilterSort;
import com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpActivity;
import com.disney.wdpro.photopasslib.gallery.ui.model.ElementTransitionData;
import com.disney.wdpro.photopasslib.ui.PhotoPassEntries;
import com.disney.wdpro.photopasslib.ui.activities.PhotoPassLinkingHubActivity;
import com.disney.wdpro.photopasslib.ui.pushNotification.PushPhotoPassContent;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.util.PhotoPassEdgeToEdgeExt;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWall;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallActivity;
import com.disney.wdpro.photopasslib.vpw.PhotoPassVPWConfirmationDialog;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 y2\u00020\u00012\u00020\u0002:\u0001yB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JU\u0010\u001d\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u0019\u0010\"\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010 H\u0014¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u0004J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b%\u0010\tJ\u000f\u0010&\u001a\u00020\u0007H\u0014¢\u0006\u0004\b&\u0010\u0004J)\u0010-\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0004J\u0017\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u00020'H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0007H\u0016¢\u0006\u0004\b4\u0010\u0004J\u0017\u00106\u001a\u00020\u00072\u0006\u00105\u001a\u00020)H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00072\u0006\u00108\u001a\u00020)H\u0016¢\u0006\u0004\b9\u00107J\u000f\u0010:\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010\u0004J!\u0010>\u001a\u00020\u00072\u0006\u0010<\u001a\u00020;2\b\u0010=\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010C\u001a\u00020\u00072\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020)H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0007H\u0016¢\u0006\u0004\bE\u0010\u0004J\u001d\u0010I\u001a\u00020\u00072\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0FH\u0016¢\u0006\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010N\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010P\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u00101\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010x¨\u0006z"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivity;", "Lcom/disney/wdpro/support/activities/d;", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivityActions;", "<init>", "()V", "Landroid/content/Intent;", "intentData", "", "processIntentResult", "(Landroid/content/Intent;)V", "intent", "processPaywallActions", "processLinkedPhotos", "processPurchasedPhotos", "processVirtualPreviewWall", "processLinkedTicketsPasses", "processExpirationExtension", "Lcom/disney/wdpro/photopasslib/ui/PhotoPassEntries;", "getFlowEntry", "(Landroid/content/Intent;)Lcom/disney/wdpro/photopasslib/ui/PhotoPassEntries;", "Lcom/disney/wdpro/photopasslib/ui/pushNotification/PushPhotoPassContent;", "getPhotoPassPushData", "(Landroid/content/Intent;)Lcom/disney/wdpro/photopasslib/ui/pushNotification/PushPhotoPassContent;", "Lkotlin/Function0;", "linking", "purchase", "vpw", "ticketsPasses", "expirationExtension", "processEntries", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "setupSharedElementCallback", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "fixErrorBannerContentDescription", "onNewIntent", "onDestroy", "Lcom/disney/wdpro/commons/f;", "detailFragment", "", "mediaItemId", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/ElementTransitionData;", "elementTransitionData", "navigateToDetailView", "(Lcom/disney/wdpro/commons/f;Ljava/lang/String;Lcom/disney/wdpro/photopasslib/gallery/ui/model/ElementTransitionData;)V", "showFilterAndSortModal", "navigateToLinkPhotos", "galleryFragment", "navigateToAttractionPreviewWall", "(Lcom/disney/wdpro/commons/f;)V", "navigateToMissingPhotosSupport", "deeplink", "navigateToDeepLinkFromActivity", "(Ljava/lang/String;)V", "url", "navigateUrlFromActivity", "navigateBack", "", "resultCode", "data", "onActivityReenter", "(ILandroid/content/Intent;)V", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "analytics", "trackState", "sendAnalytics", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/lang/String;)V", "navigateToPurchaseFlowFromEmptyGallery", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "attractions", "navigateToVPWConfirmationDialog", "(Ljava/util/List;)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragmentActions;", "galleryFragmentActions", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragmentActions;", "photoPassFlow", "Lcom/disney/wdpro/photopasslib/ui/PhotoPassEntries;", "extensionSuccessMessage", "Ljava/lang/String;", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment;", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment;", "Lcom/disney/wdpro/photopasslib/gallery/ui/GallerySharedElementTransitionHelper;", "sharedElementTransitionHelper", "Lcom/disney/wdpro/photopasslib/gallery/ui/GallerySharedElementTransitionHelper;", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;", "galleryViewModel$delegate", "Lkotlin/Lazy;", "getGalleryViewModel", "()Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;", "galleryViewModel", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photoPassConfig", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "getPhotoPassConfig", "()Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "setPhotoPassConfig", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;)V", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "photoPassSecretConfig", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "getPhotoPassSecretConfig", "()Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "setPhotoPassSecretConfig", "(Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;)V", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nGalleryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryActivity.kt\ncom/disney/wdpro/photopasslib/gallery/ui/GalleryActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n+ 4 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 5 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$3\n*L\n1#1,396:1\n1#2:397\n623#3,4:398\n623#3,4:402\n41#4,3:406\n44#4:410\n41#5:409\n*S KotlinDebug\n*F\n+ 1 GalleryActivity.kt\ncom/disney/wdpro/photopasslib/gallery/ui/GalleryActivity\n*L\n320#1:398,4\n336#1:402,4\n80#1:406,3\n80#1:410\n80#1:409\n*E\n"})
public final class GalleryActivity extends com.disney.wdpro.support.activities.d implements GalleryActivityActions {

    @Inject
    public com.disney.wdpro.analytics.k analyticsHelper;

    @Nullable
    private String extensionSuccessMessage;
    private GalleryFragment galleryFragment;
    private GalleryFragmentActions galleryFragmentActions;

    /* JADX INFO: renamed from: galleryViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy galleryViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.a
        public final Object invoke() {
            return GalleryActivity.galleryViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public PhotoPassConfig photoPassConfig;

    @Nullable
    private PhotoPassEntries photoPassFlow;

    @Inject
    public PhotoPassSecretConfig photoPassSecretConfig;
    private GallerySharedElementTransitionHelper sharedElementTransitionHelper;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "codeFlow", "Lcom/disney/wdpro/photopasslib/ui/PhotoPassEntries;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) GalleryActivity.class);
            intent.addFlags(67108864);
            intent.addFlags(536870912);
            return intent;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull PhotoPassEntries codeFlow) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(codeFlow, "codeFlow");
            Intent intentCreateIntent = createIntent(context);
            intentCreateIntent.putExtra(PhotoPassExtensionsUtils.PHOTO_PASS_FLOW, codeFlow);
            return intentCreateIntent;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoPassEntries.values().length];
            try {
                iArr[PhotoPassEntries.LINKING_FLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPassEntries.PURCHASE_FLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPassEntries.VIRTUAL_PREVIEW_WALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotoPassEntries.TICKETS_PASSES_FLOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PhotoPassEntries.EXTENSION_SCREEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GalleryViewModel galleryViewModel_delegate$lambda$0(GalleryActivity galleryActivity) {
        return (GalleryViewModel) v1.f(galleryActivity, galleryActivity.getViewModelFactory()).a(GalleryViewModel.class);
    }

    private final PhotoPassEntries getFlowEntry(Intent intent) {
        Serializable serializableExtra = intent.getSerializableExtra(PhotoPassExtensionsUtils.PHOTO_PASS_FLOW);
        if (serializableExtra != null) {
            return (PhotoPassEntries) serializableExtra;
        }
        return null;
    }

    private final GalleryViewModel getGalleryViewModel() {
        return (GalleryViewModel) this.galleryViewModel.getValue();
    }

    private final PushPhotoPassContent getPhotoPassPushData(Intent intent) {
        Bundle extras = intent.getExtras();
        com.disney.wdpro.ref_unify_messaging.model.b bVar = (com.disney.wdpro.ref_unify_messaging.model.b) (extras != null ? extras.getSerializable("push_notification_data") : null);
        if (bVar != null) {
            try {
                PushPhotoPassContent pushPhotoPassContent = (PushPhotoPassContent) GsonInstrumentation.fromJson(new Gson(), bVar.d(), PushPhotoPassContent.class);
                if (pushPhotoPassContent != null) {
                    return pushPhotoPassContent;
                }
            } catch (JsonSyntaxException e) {
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder();
                sb.append("JsonSyntaxException: ");
                sb.append(message);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecyclerView onCreate$lambda$1(GalleryActivity galleryActivity) {
        Fragment fragment = galleryActivity.galleryFragment;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryFragment");
            fragment = null;
        }
        View view = fragment.getView();
        if (view != null) {
            return view.findViewById(R.id.galleryRecyclerView);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$2() {
        return GalleryFragment.INSTANCE.getCurrentGuestMediaIdForTransition$photopass_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3(GalleryActivity galleryActivity) {
        GalleryFragmentActions galleryFragmentActions = galleryActivity.galleryFragmentActions;
        if (galleryFragmentActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryFragmentActions");
            galleryFragmentActions = null;
        }
        galleryFragmentActions.scrollToPosition();
        return Unit.INSTANCE;
    }

    private final void processEntries(Function0<Unit> linking, Function0<Unit> purchase, Function0<Unit> vpw, Function0<Unit> ticketsPasses, Function0<Unit> expirationExtension) {
        PhotoPassEntries photoPassEntries = this.photoPassFlow;
        int i = photoPassEntries == null ? -1 : WhenMappings.$EnumSwitchMapping$0[photoPassEntries.ordinal()];
        if (i == 1) {
            linking.invoke();
            return;
        }
        if (i == 2) {
            purchase.invoke();
            return;
        }
        if (i == 3) {
            vpw.invoke();
        } else if (i == 4) {
            ticketsPasses.invoke();
        } else {
            if (i != 5) {
                return;
            }
            expirationExtension.invoke();
        }
    }

    private final void processExpirationExtension(Intent intent) {
        this.extensionSuccessMessage = intent.getStringExtra(PhotoPassExtensionsUtils.EXTENSION_SUCCESS_MESSAGE);
        GalleryFragmentActions galleryFragmentActions = this.galleryFragmentActions;
        if (galleryFragmentActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryFragmentActions");
            galleryFragmentActions = null;
        }
        galleryFragmentActions.processExpirationExtension(this.extensionSuccessMessage);
    }

    private final void processIntentResult(final Intent intentData) {
        this.photoPassFlow = getFlowEntry(intentData);
        processEntries(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.b
            public final Object invoke() {
                return GalleryActivity.processIntentResult$lambda$0(this.a, intentData);
            }
        }, new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.c
            public final Object invoke() {
                return GalleryActivity.processIntentResult$lambda$1(this.a, intentData);
            }
        }, new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.d
            public final Object invoke() {
                return GalleryActivity.processIntentResult$lambda$2(this.a, intentData);
            }
        }, new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.e
            public final Object invoke() {
                return GalleryActivity.processIntentResult$lambda$3(this.a, intentData);
            }
        }, new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.f
            public final Object invoke() {
                return GalleryActivity.processIntentResult$lambda$4(this.a, intentData);
            }
        });
        PushPhotoPassContent photoPassPushData = getPhotoPassPushData(intentData);
        if (photoPassPushData != null) {
            GalleryFragmentActions galleryFragmentActions = this.galleryFragmentActions;
            if (galleryFragmentActions == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galleryFragmentActions");
                galleryFragmentActions = null;
            }
            galleryFragmentActions.showPushContent(photoPassPushData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processIntentResult$lambda$0(GalleryActivity galleryActivity, Intent intent) {
        galleryActivity.processLinkedPhotos(intent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processIntentResult$lambda$1(GalleryActivity galleryActivity, Intent intent) {
        galleryActivity.processPaywallActions(intent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processIntentResult$lambda$2(GalleryActivity galleryActivity, Intent intent) {
        galleryActivity.processVirtualPreviewWall(intent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processIntentResult$lambda$3(GalleryActivity galleryActivity, Intent intent) {
        galleryActivity.processLinkedTicketsPasses(intent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processIntentResult$lambda$4(GalleryActivity galleryActivity, Intent intent) {
        galleryActivity.processExpirationExtension(intent);
        return Unit.INSTANCE;
    }

    private final void processLinkedPhotos(Intent intent) {
        Serializable serializableExtra;
        String photo_pass_link_result = PhotoPassLinkingHubActivity.INSTANCE.getPHOTO_PASS_LINK_RESULT();
        GalleryFragmentActions galleryFragmentActions = null;
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra(photo_pass_link_result, Association.class);
        } else {
            Serializable serializableExtra2 = intent.getSerializableExtra(photo_pass_link_result);
            if (!(serializableExtra2 instanceof Association)) {
                serializableExtra2 = null;
            }
            serializableExtra = (Association) serializableExtra2;
        }
        if (((Association) serializableExtra) != null) {
            GalleryFragmentActions galleryFragmentActions2 = this.galleryFragmentActions;
            if (galleryFragmentActions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galleryFragmentActions");
            } else {
                galleryFragmentActions = galleryFragmentActions2;
            }
            galleryFragmentActions.processLinkedPhotos();
        }
    }

    private final void processLinkedTicketsPasses(Intent intent) {
        Object serializableExtra;
        PhotoPassLinkingHubActivity.Companion companion = PhotoPassLinkingHubActivity.INSTANCE;
        String photo_pass_linked_tickets_passes = companion.getPHOTO_PASS_LINKED_TICKETS_PASSES();
        GalleryFragmentActions galleryFragmentActions = null;
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra(photo_pass_linked_tickets_passes, Boolean.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra(photo_pass_linked_tickets_passes);
            if (!(serializableExtra2 instanceof Boolean)) {
                serializableExtra2 = null;
            }
            serializableExtra = (Boolean) serializableExtra2;
        }
        Boolean bool = (Boolean) serializableExtra;
        String stringExtra = intent.getStringExtra(companion.getPHOTO_PASS_TICKETS_PASSES_SUCCESS_MESSAGE());
        if (bool == null || !bool.booleanValue() || stringExtra == null) {
            return;
        }
        GalleryFragmentActions galleryFragmentActions2 = this.galleryFragmentActions;
        if (galleryFragmentActions2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryFragmentActions");
        } else {
            galleryFragmentActions = galleryFragmentActions2;
        }
        galleryFragmentActions.processLinkedTicketsPasses(stringExtra);
    }

    private final void processPaywallActions(Intent intent) {
        if (!intent.getBooleanExtra(PhotoPassExtensionsUtils.PAYWALL_SHOW_LINK_SUCCESSFUL, false)) {
            processPurchasedPhotos(intent);
            return;
        }
        GalleryFragmentActions galleryFragmentActions = this.galleryFragmentActions;
        if (galleryFragmentActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryFragmentActions");
            galleryFragmentActions = null;
        }
        GalleryFragmentActions.processLinkedTicketsPasses$default(galleryFragmentActions, null, 1, null);
    }

    private final void processPurchasedPhotos(Intent intent) {
        GalleryFragmentActions galleryFragmentActions = this.galleryFragmentActions;
        if (galleryFragmentActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryFragmentActions");
            galleryFragmentActions = null;
        }
        galleryFragmentActions.processPurchasedPhotos();
    }

    private final void processVirtualPreviewWall(Intent intent) {
        GalleryFragmentActions galleryFragmentActions = this.galleryFragmentActions;
        if (galleryFragmentActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryFragmentActions");
            galleryFragmentActions = null;
        }
        galleryFragmentActions.processVirtualPreviewWall();
    }

    private final void setupSharedElementCallback() {
        GallerySharedElementTransitionHelper gallerySharedElementTransitionHelper = this.sharedElementTransitionHelper;
        if (gallerySharedElementTransitionHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedElementTransitionHelper");
            gallerySharedElementTransitionHelper = null;
        }
        gallerySharedElementTransitionHelper.setupExitSharedElementCallback();
    }

    public final void fixErrorBannerContentDescription() {
        getSupportFragmentManager().t1(new FragmentManager.m() { // from class: com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity.fixErrorBannerContentDescription.1
            public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
                View viewFindViewById;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, savedInstanceState);
                if (!(f instanceof ErrorBannerFragment) || (viewFindViewById = v.findViewById(R.id.banner_content)) == null) {
                    return;
                }
                viewFindViewById.setContentDescription(StringsKt.replace(viewFindViewById.getContentDescription().toString(), "ERROR", "", true));
            }
        }, true);
    }

    @NotNull
    public final com.disney.wdpro.analytics.k getAnalyticsHelper() {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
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
    public final PhotoPassSecretConfig getPhotoPassSecretConfig() {
        PhotoPassSecretConfig photoPassSecretConfig = this.photoPassSecretConfig;
        if (photoPassSecretConfig != null) {
            return photoPassSecretConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoPassSecretConfig");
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
    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions
    public void navigateBack() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions
    public void navigateToAttractionPreviewWall(@NotNull com.disney.wdpro.commons.f galleryFragment) {
        Intrinsics.checkNotNullParameter(galleryFragment, "galleryFragment");
        if (galleryFragment.isAdded()) {
            ((com.disney.wdpro.commons.d) this).navigator.w(AttractionPreviewWallActivity.INSTANCE.createIntent(this)).r(galleryFragment).v(AttractionPreviewWallActivity.ATTRACTION_PREVIEW_WALL_REQUEST_CODE).withAnimations(new com.disney.wdpro.support.anim.d()).navigate();
        }
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions
    public void navigateToDeepLinkFromActivity(@NotNull String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        PhotoPassExtensionsUtils.navigateToDeepLink(cVar, deeplink);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions
    public void navigateToDetailView(@NotNull com.disney.wdpro.commons.f detailFragment, @NotNull String mediaItemId, @Nullable ElementTransitionData elementTransitionData) {
        Intrinsics.checkNotNullParameter(detailFragment, "detailFragment");
        Intrinsics.checkNotNullParameter(mediaItemId, "mediaItemId");
        if (detailFragment.isAdded()) {
            IntentNavigationEntry.b bVarW = ((com.disney.wdpro.commons.d) this).navigator.w(PhotoPassDetailViewActivity.INSTANCE.createIntent(this, mediaItemId)).r(detailFragment).v(PhotoPassDetailViewActivity.DETAIL_ACTIVITY_REQUEST_CODE).w(com.disney.wdpro.aligator.d.STACK);
            if (elementTransitionData != null) {
                bVarW.x(elementTransitionData.getElementId(), elementTransitionData.getTransitionName());
            }
            bVarW.navigate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions
    public void navigateToLinkPhotos() {
        ((com.disney.wdpro.commons.d) this).navigator.w(PhotoPassLinkingHubActivity.INSTANCE.createIntent(this)).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new com.disney.wdpro.support.anim.d()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions
    public void navigateToMissingPhotosSupport() {
        ((com.disney.wdpro.commons.d) this).navigator.w(PhotoPassMissingPhotosHelpActivity.INSTANCE.createIntent(this)).w(com.disney.wdpro.aligator.d.STACK).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions
    public void navigateToPurchaseFlowFromEmptyGallery() {
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        PhotoPassPlusNavigation photoPassPlusNavigation = getPhotoPassConfig().getPhotoPassPlusNavigation();
        Companion companion = INSTANCE;
        cVar.o(photoPassPlusNavigation.getPurchaseFlowEmptyGalleryNavigationEntry(companion.createIntent(this, PhotoPassEntries.PURCHASE_FLOW), PhotoPassLinkingHubActivity.INSTANCE.createIntent(this), companion.createIntent(this), PhotoPassExtensionsUtils.PURCHASE_REQUEST_CODE));
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions
    public void navigateToVPWConfirmationDialog(@NotNull List<AttractionPreviewWall> attractions) {
        Intrinsics.checkNotNullParameter(attractions, "attractions");
        if (getSupportFragmentManager().Z0()) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).navigator.u(PhotoPassVPWConfirmationDialog.INSTANCE.newInstance(attractions)).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions
    public void navigateUrlFromActivity(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityReenter(int resultCode, @Nullable Intent data) {
        GallerySharedElementTransitionHelper gallerySharedElementTransitionHelper = this.sharedElementTransitionHelper;
        if (gallerySharedElementTransitionHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedElementTransitionHelper");
            gallerySharedElementTransitionHelper = null;
        }
        gallerySharedElementTransitionHelper.handleActivityReenter();
        super/*android.app.Activity*/.onActivityReenter(resultCode, data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        Bundle bundle = new Bundle();
        Intent intent = getIntent();
        if (intent != null) {
            this.photoPassFlow = getFlowEntry(intent);
            this.extensionSuccessMessage = intent.getStringExtra(PhotoPassExtensionsUtils.EXTENSION_SUCCESS_MESSAGE);
            bundle.putSerializable(PhotoPassExtensionsUtils.PHOTO_PASS_FLOW, this.photoPassFlow);
            bundle.putSerializable(PhotoPassExtensionsUtils.PHOTO_PUSH_NOTIFICATION, getPhotoPassPushData(intent));
            bundle.putBoolean(PhotoPassExtensionsUtils.PAYWALL_SHOW_LINK_SUCCESSFUL, intent.getBooleanExtra(PhotoPassExtensionsUtils.PAYWALL_SHOW_LINK_SUCCESSFUL, false));
            bundle.putString(PhotoPassExtensionsUtils.EXTENSION_SUCCESS_MESSAGE, this.extensionSuccessMessage);
        }
        GalleryFragment galleryFragmentNewInstance = GalleryFragment.INSTANCE.newInstance(bundle, this);
        this.galleryFragment = galleryFragmentNewInstance;
        GalleryFragment galleryFragment = null;
        if (galleryFragmentNewInstance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryFragment");
            galleryFragmentNewInstance = null;
        }
        this.galleryFragmentActions = galleryFragmentNewInstance;
        this.sharedElementTransitionHelper = new GallerySharedElementTransitionHelper(this, androidx.lifecycle.f0.a(this), new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.g
            public final Object invoke() {
                return GalleryActivity.onCreate$lambda$1(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.h
            public final Object invoke() {
                return GalleryActivity.onCreate$lambda$2();
            }
        }, new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.i
            public final Object invoke() {
                return GalleryActivity.onCreate$lambda$3(this.a);
            }
        });
        EdgeToEdge.c(this, (y0) null, (y0) null, 3, (Object) null);
        PhotoPassEdgeToEdgeExt.INSTANCE.applyEdgeToEdgeInsets(this);
        setupSharedElementCallback();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        GalleryFragment galleryFragment2 = this.galleryFragment;
        if (galleryFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryFragment");
        } else {
            galleryFragment = galleryFragment2;
        }
        com.disney.wdpro.photopasscommons.ext.q.c(cVar, galleryFragment);
        if (PhotoPassExtensionsUtils.isSecureDetailViewEnabled(getPhotoPassSecretConfig())) {
            getWindow().addFlags(8192);
        }
        if (com.disney.wdpro.photopasscommons.ext.b.b(this)) {
            fixErrorBannerContentDescription();
        }
    }

    protected void onDestroy() {
        GallerySharedElementTransitionHelper gallerySharedElementTransitionHelper = this.sharedElementTransitionHelper;
        if (gallerySharedElementTransitionHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedElementTransitionHelper");
            gallerySharedElementTransitionHelper = null;
        }
        gallerySharedElementTransitionHelper.cleanup();
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    protected void onNewIntent(@NotNull Intent intentData) {
        Intrinsics.checkNotNullParameter(intentData, "intentData");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intentData);
        intentData.putExtra(PhotoPassExtensionsUtils.PAYWALL_SHOW_LINK_SUCCESSFUL, intentData.getBooleanExtra(PhotoPassExtensionsUtils.PAYWALL_SHOW_LINK_SUCCESSFUL, false));
        processIntentResult(intentData);
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions
    public void sendAnalytics(@NotNull CBAnalytics analytics, @NotNull String trackState) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(trackState, "trackState");
        com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a(analytics.getAction()).a(analytics.getData()).d();
        getAnalyticsHelper().l(mVarD);
        getAnalyticsHelper().d(trackState, GalleryActivity.class.getSimpleName(), mVarD.b());
    }

    public final void setAnalyticsHelper(@NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }

    public final void setPhotoPassConfig(@NotNull PhotoPassConfig photoPassConfig) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "<set-?>");
        this.photoPassConfig = photoPassConfig;
    }

    public final void setPhotoPassSecretConfig(@NotNull PhotoPassSecretConfig photoPassSecretConfig) {
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "<set-?>");
        this.photoPassSecretConfig = photoPassSecretConfig;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions
    public void showFilterAndSortModal() {
        List<PhotoPassFilterLocation> listListOf;
        PhotoPassFilterOptions photoPassFilterOptions = (PhotoPassFilterOptions) getGalleryViewModel().getCurrentFilterOptions().getValue();
        GalleryViewModel galleryViewModel = getGalleryViewModel();
        Boolean showNewestFirst = photoPassFilterOptions.getShowNewestFirst();
        galleryViewModel.selectFilterSort(showNewestFirst != null ? showNewestFirst.booleanValue() : true ? PhotoPassFilterSort.NEWEST_FIRST : PhotoPassFilterSort.OLDEST_FIRST);
        GalleryViewModel galleryViewModel2 = getGalleryViewModel();
        List locations = photoPassFilterOptions.getLocations();
        boolean z = false;
        if (locations != null && (!locations.isEmpty())) {
            z = true;
        }
        if (!z || (listListOf = photoPassFilterOptions.getLocations()) == null) {
            listListOf = CollectionsKt.listOf(PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION());
        }
        galleryViewModel2.selectFilterLocations(listListOf);
        getGalleryViewModel().handleSortAndFilterDrawerVisibility(true);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull PhotoPassEntries photoPassEntries) {
        return INSTANCE.createIntent(context, photoPassEntries);
    }
}
