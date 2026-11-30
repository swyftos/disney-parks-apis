package com.disney.wdpro.photopasslib.gallery.detail.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.core.app.ActivityCompat;
import androidx.core.app.SharedElementCallback;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.t1;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.lifecycle.w1;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.photopasslib.ActivationParams;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.PurchaseFlowEntitlement;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.activation.ui.EntitlementActivationActivity;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.ezprint.ui.EzPrintActivity;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryDataHolder;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment;
import com.disney.wdpro.photopasslib.gallery.ui.model.GalleryUIModel;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.ui.view.PhotoPassMediaDetailPageTransformer;
import com.disney.wdpro.photopasslib.ui.view.VideoCardView;
import com.disney.wdpro.photopasslib.util.PhotoPassEdgeToEdgeExt;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u008b\u00012\u00020\u00012\u00020\u0002:\u0002\u008b\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u0019\u0010%\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010)\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b/\u0010&J\u000f\u00100\u001a\u00020\u0005H\u0014¢\u0006\u0004\b0\u0010\u0004J\u0017\u00102\u001a\u00020\u00052\u0006\u00101\u001a\u00020#H\u0014¢\u0006\u0004\b2\u0010&J)\u00107\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00122\b\u00106\u001a\u0004\u0018\u000105H\u0014¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00052\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0005H\u0016¢\u0006\u0004\b=\u0010\u0004J\u001f\u0010@\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\u00182\u0006\u0010?\u001a\u00020\u001cH\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0005H\u0016¢\u0006\u0004\bB\u0010\u0004J\u000f\u0010C\u001a\u00020\u0005H\u0016¢\u0006\u0004\bC\u0010\u0004J\u000f\u0010D\u001a\u00020\u0005H\u0017¢\u0006\u0004\bD\u0010\u0004J\u000f\u0010E\u001a\u00020\u0005H\u0016¢\u0006\u0004\bE\u0010\u0004R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010FR\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0016\u0010I\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010d\u001a\u00020c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u001b\u0010v\u001a\u00020q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020w8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bx\u0010s\u001a\u0004\by\u0010zR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010|R\u0016\u0010~\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008c\u0001"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailViewActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailActions;", "<init>", "()V", "", "setUpComposeViews", "Landroidx/activity/o0;", "getOnBackPressedCallback", "()Landroidx/activity/o0;", "", "message", "showBannerWithAction", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailViewFragmentAdapter;", "detailAdapter", "initViewPager", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailViewFragmentAdapter;)V", "", "currentPosition", "preloadAdjacentImages", "(I)V", "guestMediaIdSelected", "", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "mediaItems", "findMediaItemUIPosition", "(Ljava/lang/String;Ljava/util/List;)I", "", "flag", "setProgressWheelLoaderVisibility", "(Z)V", "initObservers", "finishWithError", "setSharedElementTransitionCallback", "Landroid/os/Bundle;", "savedInstanceState", "prepareReturnTransition", "(Landroid/os/Bundle;)V", "Lkotlin/Function0;", "action", "delayWithAction", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "isPortrait", "(Landroid/content/Context;)Z", "onCreate", "onPause", "outState", "onSaveInstanceState", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/photopasslib/ActivationParams;", "params", "navigateToActivation", "(Lcom/disney/wdpro/photopasslib/ActivationParams;)V", "navigateToEzPrint", PhotoPassDetailViewActivity.MEDIA_ITEM_UI, "multiDayAlreadyPurchase", "navigateToPurchaseFlow", "(Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;Z)V", "openMediaMetaDataModal", "finishAfterTransition", "onBackPressed", "dismissMediaMetaDataModal", "Ljava/util/List;", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", PhotoPassDetailViewActivity.KEY_ENTITLEMENTS, "clickedItem", "I", "Lcom/disney/wdpro/photopasslib/PurchaseFlowEntitlement;", "purchaseFlowEntitlement", "Lcom/disney/wdpro/photopasslib/PurchaseFlowEntitlement;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photoPassConfig", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "getPhotoPassConfig", "()Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "setPhotoPassConfig", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "galleryDataHolder", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "getGalleryDataHolder", "()Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "setGalleryDataHolder", "(Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;)V", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "photoPassSecretConfig", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "getPhotoPassSecretConfig", "()Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "setPhotoPassSecretConfig", "(Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;)V", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailActivityViewModel;", "detailActivityViewModel$delegate", "Lkotlin/Lazy;", "getDetailActivityViewModel", "()Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailActivityViewModel;", "detailActivityViewModel", "Lcom/disney/wdpro/photopasslib/ui/playback/PlayerViewModel;", "playerViewModel$delegate", "getPlayerViewModel$photopass_release", "()Lcom/disney/wdpro/photopasslib/ui/playback/PlayerViewModel;", "playerViewModel", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailViewFragmentAdapter;", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager2", "Landroidx/viewpager2/widget/ViewPager2;", "Landroid/widget/RelativeLayout;", "galleryProgressWheelLoader", "Landroid/widget/RelativeLayout;", "Landroidx/compose/ui/platform/ComposeView;", "metaDataComposeView", "Landroidx/compose/ui/platform/ComposeView;", "Landroid/widget/ImageView;", "transitionHelperView", "Landroid/widget/ImageView;", PhotoPassDetailViewActivity.KEY_PENDING_TRANSITION, "Z", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassDetailViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassDetailViewActivity.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailViewActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 7 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$3\n*L\n1#1,533:1\n70#2,11:534\n27#3:545\n1#4:546\n774#5:547\n865#5,2:548\n1869#5,2:550\n360#5,7:552\n41#6,3:559\n44#6:563\n41#7:562\n*S KotlinDebug\n*F\n+ 1 PhotoPassDetailViewActivity.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailViewActivity\n*L\n101#1:534,11\n146#1:545\n384#1:547\n384#1:548,2\n385#1:550,2\n400#1:552,7\n100#1:559,3\n100#1:563\n100#1:562\n*E\n"})
public final class PhotoPassDetailViewActivity extends com.disney.wdpro.support.activities.f implements PhotoPassDetailActions {
    public static final int CUSTOM_OFFSCREEN_PAGE_LIMIT = 2;
    public static final int DETAIL_ACTIVITY_ERROR_CODE = 1334;
    public static final int DETAIL_ACTIVITY_REQUEST_CODE = 1333;
    public static final int DETAIL_ACTIVITY_TRANSITION_CODE = 1335;

    @NotNull
    public static final String KEY_CURRENT_ITEM_POSITION = "currentItemPosition";

    @NotNull
    public static final String KEY_ENTITLEMENTS = "entitlements";

    @NotNull
    public static final String KEY_MEDIA_ITEM = "mediaItemList";

    @NotNull
    public static final String KEY_MEDIA_LIST_SIZE = "mediaItemsSize";

    @NotNull
    private static final String KEY_PENDING_TRANSITION = "pendingTransition";
    public static final int MEDIA_ITEM_DEFAULT_POSITION = 0;

    @NotNull
    public static final String MEDIA_ITEM_UI = "mediaItemUI";
    private static final long SHARED_ELEMENT_TRANSITION_DELAY = 300;

    @Inject
    public PhotoPassBannerHelper bannerHelper;
    private int clickedItem;
    private DetailViewFragmentAdapter detailAdapter;

    @Inject
    public GalleryDataHolder galleryDataHolder;
    private RelativeLayout galleryProgressWheelLoader;
    private ComposeView metaDataComposeView;
    private boolean pendingTransition;

    @Inject
    public PhotoPassConfig photoPassConfig;

    @Inject
    public PhotoPassSecretConfig photoPassSecretConfig;

    /* JADX INFO: renamed from: playerViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy playerViewModel;

    @Nullable
    private PurchaseFlowEntitlement purchaseFlowEntitlement;
    private ImageView transitionHelperView;

    @Inject
    public u1.c viewModelFactory;
    private ViewPager2 viewPager2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private List<MediaItemUI> mediaItems = CollectionsKt.emptyList();

    @NotNull
    private List<EntitlementUI> entitlements = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: detailActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy detailActivityViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.x0
        public final Object invoke() {
            return PhotoPassDetailViewActivity.detailActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailViewActivity$Companion;", "", "<init>", "()V", "DETAIL_ACTIVITY_REQUEST_CODE", "", "DETAIL_ACTIVITY_ERROR_CODE", "DETAIL_ACTIVITY_TRANSITION_CODE", "KEY_MEDIA_LIST_SIZE", "", "KEY_CURRENT_ITEM_POSITION", "KEY_MEDIA_ITEM", "KEY_ENTITLEMENTS", "CUSTOM_OFFSCREEN_PAGE_LIMIT", "MEDIA_ITEM_UI", "MEDIA_ITEM_DEFAULT_POSITION", "KEY_PENDING_TRANSITION", "SHARED_ELEMENT_TRANSITION_DELAY", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "mediaItemId", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull String mediaItemId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mediaItemId, "mediaItemId");
            Intent intent = new Intent(context, (Class<?>) PhotoPassDetailViewActivity.class);
            intent.putExtra(PhotoPassDetailViewActivity.MEDIA_ITEM_UI, mediaItemId);
            intent.addFlags(67108864);
            intent.addFlags(536870912);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity$delayWithAction$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity$delayWithAction$1", f = "PhotoPassDetailViewActivity.kt", i = {}, l = {517, 518}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $action;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity$delayWithAction$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity$delayWithAction$1$1", f = "PhotoPassDetailViewActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00261 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $action;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00261(Function0<Unit> function0, Continuation<? super C00261> continuation) {
                super(2, continuation);
                this.$action = function0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00261(this.$action, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$action.invoke();
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$action = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$action, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (kotlinx.coroutines.i.g(r6, r1, r5) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (z0.b(PhotoPassDetailViewActivity.SHARED_ELEMENT_TRANSITION_DELAY, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            p2 p2VarC = g1.c();
            C00261 c00261 = new C00261(this.$action, null);
            this.label = 2;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity$prepareReturnTransition$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailViewActivity$prepareReturnTransition$1", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "onPreDraw", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewTreeObserverOnPreDrawListenerC00751 implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserverOnPreDrawListenerC00751() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit onPreDraw$lambda$0(PhotoPassDetailViewActivity photoPassDetailViewActivity) {
            ActivityCompat.startPostponedEnterTransition(photoPassDetailViewActivity);
            return Unit.INSTANCE;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            PhotoPassDetailViewActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnPreDrawListener(this);
            if (PhotoPassDetailViewActivity.this.getRequestedOrientation() == 1 && PhotoPassDetailViewActivity.this.pendingTransition) {
                PhotoPassDetailViewActivity.this.pendingTransition = false;
                PhotoPassDetailViewActivity.this.delayWithAction(new PhotoPassDetailViewActivity$prepareReturnTransition$1$onPreDraw$1(PhotoPassDetailViewActivity.this));
            } else {
                final PhotoPassDetailViewActivity photoPassDetailViewActivity = PhotoPassDetailViewActivity.this;
                photoPassDetailViewActivity.delayWithAction(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.y0
                    public final Object invoke() {
                        return PhotoPassDetailViewActivity.ViewTreeObserverOnPreDrawListenerC00751.onPreDraw$lambda$0(photoPassDetailViewActivity);
                    }
                });
            }
            return true;
        }
    }

    public PhotoPassDetailViewActivity() {
        final Function0 function0 = null;
        this.playerViewModel = new t1(Reflection.getOrCreateKotlinClass(PlayerViewModel.class), new Function0<w1>() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity$special$$inlined$viewModels$default$2
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m229invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<u1.c>() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity$special$$inlined$viewModels$default$1
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m228invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity$special$$inlined$viewModels$default$3
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function1 = function0;
                return (function1 == null || (aVar = (z5.a) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar;
            }
        });
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull String str) {
        return INSTANCE.createIntent(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void delayWithAction(Function0<Unit> action) {
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), g1.b(), (kotlinx.coroutines.r0) null, new AnonymousClass1(action, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailActivityViewModel detailActivityViewModel_delegate$lambda$0(PhotoPassDetailViewActivity photoPassDetailViewActivity) {
        return (DetailActivityViewModel) v1.f(photoPassDetailViewActivity, photoPassDetailViewActivity.getViewModelFactory()).a(DetailActivityViewModel.class);
    }

    private final int findMediaItemUIPosition(String guestMediaIdSelected, List<MediaItemUI> mediaItems) {
        Iterator<MediaItemUI> it = mediaItems.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().getGuestMediaId(), guestMediaIdSelected)) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void finishWithError() {
        setResult(DETAIL_ACTIVITY_ERROR_CODE);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DetailActivityViewModel getDetailActivityViewModel() {
        return (DetailActivityViewModel) this.detailActivityViewModel.getValue();
    }

    private final androidx.activity.o0 getOnBackPressedCallback() {
        return new androidx.activity.o0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity.getOnBackPressedCallback.1
            {
                super(true);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity] */
            public void handleOnBackPressed() {
                ?? r0 = PhotoPassDetailViewActivity.this;
                if (r0.isPortrait(r0)) {
                    setEnabled(false);
                    PhotoPassDetailViewActivity.this.getOnBackPressedDispatcher().l();
                } else {
                    PhotoPassDetailViewActivity.this.setRequestedOrientation(1);
                    PhotoPassDetailViewActivity.this.pendingTransition = true;
                }
            }
        };
    }

    private final void initObservers() {
        getDetailActivityViewModel().getMediaEntitlementsSuccessLiveData().observe(this, new PhotoPassDetailViewActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.v0
            public final Object invoke(Object obj) {
                return PhotoPassDetailViewActivity.initObservers$lambda$0(this.a, (Pair) obj);
            }
        }));
        getDetailActivityViewModel().getMediaEntitlementsErrorLiveData().observe(this, new PhotoPassDetailViewActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.w0
            public final Object invoke(Object obj) {
                return PhotoPassDetailViewActivity.initObservers$lambda$1(this.a, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$0(PhotoPassDetailViewActivity photoPassDetailViewActivity, Pair pair) {
        photoPassDetailViewActivity.mediaItems = ((GalleryUIModel) pair.getFirst()).getMediaItems();
        photoPassDetailViewActivity.entitlements = (List) pair.getSecond();
        DetailViewFragmentAdapter detailViewFragmentAdapter = new DetailViewFragmentAdapter(photoPassDetailViewActivity, photoPassDetailViewActivity.mediaItems, photoPassDetailViewActivity.entitlements);
        photoPassDetailViewActivity.detailAdapter = detailViewFragmentAdapter;
        photoPassDetailViewActivity.initViewPager(detailViewFragmentAdapter);
        photoPassDetailViewActivity.setProgressWheelLoaderVisibility(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initObservers$lambda$1(PhotoPassDetailViewActivity photoPassDetailViewActivity, String str) {
        photoPassDetailViewActivity.setProgressWheelLoaderVisibility(false);
        DetailViewFragmentAdapter detailViewFragmentAdapter = new DetailViewFragmentAdapter(photoPassDetailViewActivity, photoPassDetailViewActivity.mediaItems, photoPassDetailViewActivity.entitlements);
        photoPassDetailViewActivity.detailAdapter = detailViewFragmentAdapter;
        photoPassDetailViewActivity.initViewPager(detailViewFragmentAdapter);
        photoPassDetailViewActivity.setResult(DETAIL_ACTIVITY_ERROR_CODE);
        photoPassDetailViewActivity.showBannerWithAction(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(photoPassDetailViewActivity.getString(R.string.pp_media_list_load_error_edge_case)));
        return Unit.INSTANCE;
    }

    private final void initViewPager(DetailViewFragmentAdapter detailAdapter) {
        int i = this.mediaItems.size() <= 2 ? -1 : 2;
        String str = (String) getDetailActivityViewModel().getMediaItemSelected().getValue();
        if (str != null) {
            this.clickedItem = findMediaItemUIPosition(str, this.mediaItems);
        }
        ViewPager2 viewPager2 = this.viewPager2;
        ViewPager2 viewPager3 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
            viewPager2 = null;
        }
        viewPager2.setAdapter(detailAdapter);
        viewPager2.setCurrentItem(this.clickedItem);
        viewPager2.setOffscreenPageLimit(i);
        viewPager2.j(new ViewPager2.i() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity$initViewPager$2$1
            public void onPageSelected(int newPosition) {
                boolean z = this.this$0.clickedItem != newPosition;
                this.this$0.clickedItem = newPosition;
                MediaItemUI mediaItemUI = (MediaItemUI) this.this$0.mediaItems.get(this.this$0.clickedItem);
                if (z) {
                    this.this$0.getPlayerViewModel$photopass_release().stop();
                }
                this.this$0.getPlayerViewModel$photopass_release().setActivePage(newPosition);
                this.this$0.getDetailActivityViewModel().getMediaItemSelected().setValue(mediaItemUI.getGuestMediaId());
                if (this.this$0.getDetailActivityViewModel().isMediaMetaDataModalVisible()) {
                    this.this$0.getDetailActivityViewModel().updateMediaMetaDataModal(mediaItemUI);
                }
                MediaType mediaType = mediaItemUI.getMediaType();
                MediaType mediaType2 = MediaType.PICTURE;
                ImageView imageView = null;
                if (mediaType == mediaType2) {
                    ImageView imageView2 = this.this$0.transitionHelperView;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("transitionHelperView");
                    } else {
                        imageView = imageView2;
                    }
                    PhotoPassExtensionsUtils.loadImageMediaWithGlide(imageView, mediaItemUI.getMediaMediumUrl(), mediaType2);
                } else {
                    ImageView imageView3 = this.this$0.transitionHelperView;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("transitionHelperView");
                    } else {
                        imageView = imageView3;
                    }
                    PhotoPassExtensionsUtils.loadImageMediaWithGlide(imageView, mediaItemUI.getVideoThumbnailUrl(), MediaType.VIDEO);
                }
                GalleryFragment.INSTANCE.setCurrentGuestMediaIdForTransition$photopass_release(mediaItemUI.getGuestMediaId());
                this.this$0.preloadAdjacentImages(newPosition);
            }
        });
        ViewPager2 viewPager4 = this.viewPager2;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
            viewPager4 = null;
        }
        viewPager4.m(this.clickedItem, false);
        ViewPager2 viewPager5 = this.viewPager2;
        if (viewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
        } else {
            viewPager3 = viewPager5;
        }
        viewPager3.setPageTransformer(new PhotoPassMediaDetailPageTransformer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isPortrait(Context context) {
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        return getRequestedOrientation() == 1 || (((WindowManager) systemService).getDefaultDisplay().getRotation() == 0 && getRequestedOrientation() == 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void preloadAdjacentImages(int currentPosition) {
        List listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(currentPosition - 1), Integer.valueOf(currentPosition + 1)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= 0 && iIntValue < this.mediaItems.size()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MediaItemUI mediaItemUI = this.mediaItems.get(((Number) it.next()).intValue());
            com.bumptech.glide.b.w(this).l(mediaItemUI.getMediaType() == MediaType.PICTURE ? mediaItemUI.getMediaMediumUrl() : mediaItemUI.getVideoThumbnailUrl()).g(zg.j.a).N0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void prepareReturnTransition(Bundle savedInstanceState) {
        if (savedInstanceState == null) {
            ActivityCompat.postponeEnterTransition(this);
        }
        this.pendingTransition = savedInstanceState != null ? savedInstanceState.getBoolean(KEY_PENDING_TRANSITION, false) : false;
        getWindow().getDecorView().getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC00751());
    }

    private final void setProgressWheelLoaderVisibility(boolean flag) {
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        RelativeLayout relativeLayout3 = this.galleryProgressWheelLoader;
        if (flag) {
            if (relativeLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galleryProgressWheelLoader");
                relativeLayout2 = null;
            } else {
                relativeLayout2 = relativeLayout3;
            }
            com.disney.wdpro.photopasscommons.ext.r.g(relativeLayout2, false, 0L, 3, (Object) null);
            return;
        }
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("galleryProgressWheelLoader");
            relativeLayout = null;
        } else {
            relativeLayout = relativeLayout3;
        }
        com.disney.wdpro.photopasscommons.ext.r.d(relativeLayout, false, 0L, 3, (Object) null);
    }

    private final void setSharedElementTransitionCallback() {
        ImageView imageView = this.transitionHelperView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionHelperView");
            imageView = null;
        }
        PhotoPassExtensionsUtils.loadImageMediaWithGlide(imageView, this.mediaItems.get(this.clickedItem).getMediaMediumUrl(), this.mediaItems.get(this.clickedItem).getMediaType());
        setEnterSharedElementCallback(new SharedElementCallback() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity.setSharedElementTransitionCallback.1
            public void onMapSharedElements(List<String> names, Map<String, View> sharedElements) {
                VideoCardView videoCardView;
                Bitmap bitmapFromVideoCard;
                Intrinsics.checkNotNullParameter(names, "names");
                Intrinsics.checkNotNullParameter(sharedElements, "sharedElements");
                FragmentManager supportFragmentManager = PhotoPassDetailViewActivity.this.getSupportFragmentManager();
                ViewPager2 viewPager2 = PhotoPassDetailViewActivity.this.viewPager2;
                ImageView imageView2 = null;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
                    viewPager2 = null;
                }
                Fragment fragmentO0 = supportFragmentManager.o0("f" + viewPager2.getCurrentItem());
                View view = fragmentO0 != null ? fragmentO0.getView() : null;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                View viewFindViewWithTag = viewGroup != null ? viewGroup.findViewWithTag(((MediaItemUI) PhotoPassDetailViewActivity.this.mediaItems.get(PhotoPassDetailViewActivity.this.clickedItem)).getGuestMediaId()) : null;
                if ((viewFindViewWithTag instanceof VideoCardView) && (bitmapFromVideoCard = (videoCardView = (VideoCardView) viewFindViewWithTag).getBitmapFromVideoCard()) != null) {
                    ImageView imageView3 = PhotoPassDetailViewActivity.this.transitionHelperView;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("transitionHelperView");
                        imageView3 = null;
                    }
                    PhotoPassExtensionsUtils.loadImageMediaWithGlide(imageView3, bitmapFromVideoCard, videoCardView.getWidth(), videoCardView.getHeight());
                }
                String str = names.get(0);
                ImageView imageView4 = PhotoPassDetailViewActivity.this.transitionHelperView;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("transitionHelperView");
                } else {
                    imageView2 = imageView4;
                }
                sharedElements.put(str, imageView2);
            }

            public void onSharedElementEnd(List<String> sharedElementNames, List<View> sharedElements, List<View> sharedElementSnapshots) {
                FragmentManager supportFragmentManager = PhotoPassDetailViewActivity.this.getSupportFragmentManager();
                ViewPager2 viewPager2 = PhotoPassDetailViewActivity.this.viewPager2;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
                    viewPager2 = null;
                }
                Fragment fragmentO0 = supportFragmentManager.o0("f" + viewPager2.getCurrentItem());
                View view = fragmentO0 != null ? fragmentO0.getView() : null;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                View viewFindViewWithTag = viewGroup != null ? viewGroup.findViewWithTag(((MediaItemUI) PhotoPassDetailViewActivity.this.mediaItems.get(PhotoPassDetailViewActivity.this.clickedItem)).getGuestMediaId()) : null;
                if (viewFindViewWithTag != null) {
                    com.disney.wdpro.photopasscommons.ext.r.g(viewFindViewWithTag, true, 0L, 2, (Object) null);
                }
            }

            public void onSharedElementStart(List<String> sharedElementNames, List<View> sharedElements, List<View> sharedElementSnapshots) {
                FragmentManager supportFragmentManager = PhotoPassDetailViewActivity.this.getSupportFragmentManager();
                ViewPager2 viewPager2 = PhotoPassDetailViewActivity.this.viewPager2;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
                    viewPager2 = null;
                }
                Fragment fragmentO0 = supportFragmentManager.o0("f" + viewPager2.getCurrentItem());
                View view = fragmentO0 != null ? fragmentO0.getView() : null;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                View viewFindViewWithTag = viewGroup != null ? viewGroup.findViewWithTag(((MediaItemUI) PhotoPassDetailViewActivity.this.mediaItems.get(PhotoPassDetailViewActivity.this.clickedItem)).getGuestMediaId()) : null;
                if (viewFindViewWithTag != null) {
                    com.disney.wdpro.photopasscommons.ext.r.d(viewFindViewWithTag, false, 0L, 3, (Object) null);
                }
            }
        });
    }

    private final void setUpComposeViews() {
        AbstractComposeView abstractComposeView = this.metaDataComposeView;
        if (abstractComposeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("metaDataComposeView");
            abstractComposeView = null;
        }
        abstractComposeView.setViewCompositionStrategy(f3.d.b);
        abstractComposeView.setContent(v1.v.c(1982062447, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.u0
            public final Object invoke(Object obj, Object obj2) {
                return PhotoPassDetailViewActivity.setUpComposeViews$lambda$0$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpComposeViews$lambda$0$0(final PhotoPassDetailViewActivity photoPassDetailViewActivity, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1982062447, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity.setUpComposeViews.<anonymous>.<anonymous> (PhotoPassDetailViewActivity.kt:223)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, v1.v.e(-1863106854, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.t0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassDetailViewActivity.setUpComposeViews$lambda$0$0$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpComposeViews$lambda$0$0$0(PhotoPassDetailViewActivity photoPassDetailViewActivity, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1863106854, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity.setUpComposeViews.<anonymous>.<anonymous>.<anonymous> (PhotoPassDetailViewActivity.kt:224)");
            }
            MediaDetailMetaDataScreenKt.MediaDetailMetaDataScreen(photoPassDetailViewActivity.getDetailActivityViewModel(), mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private final void showBannerWithAction(String message) {
        getBannerHelper().showErrorBannerListener(message, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity.showBannerWithAction.1
            public void onErrorBannerDismiss(String tag) {
                PhotoPassDetailViewActivity.this.finish();
            }

            public void onErrorBannerRetry(String tag) {
            }
        }, this, false);
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailActions
    public void dismissMediaMetaDataModal() {
        getDetailActivityViewModel().dismissMediaMetaDataModal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finishAfterTransition() {
        if (getDetailActivityViewModel().getMediaActivated().get()) {
            setResult(-1);
        } else {
            setResult(DETAIL_ACTIVITY_TRANSITION_CODE);
        }
        super/*android.app.Activity*/.finishAfterTransition();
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
    public final PhotoPassSecretConfig getPhotoPassSecretConfig() {
        PhotoPassSecretConfig photoPassSecretConfig = this.photoPassSecretConfig;
        if (photoPassSecretConfig != null) {
            return photoPassSecretConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoPassSecretConfig");
        return null;
    }

    @NotNull
    public final PlayerViewModel getPlayerViewModel$photopass_release() {
        return (PlayerViewModel) this.playerViewModel.getValue();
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
    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailActions
    public void navigateToActivation(@NotNull ActivationParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((com.disney.wdpro.commons.d) this).navigator.w(EntitlementActivationActivity.INSTANCE.createIntent(this, params)).v(EntitlementActivationActivity.ACTIVATION_REQUEST_CODE).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new com.disney.wdpro.support.anim.d()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailActions
    public void navigateToEzPrint() {
        ((com.disney.wdpro.commons.d) this).navigator.w(new Intent((Context) this, (Class<?>) EzPrintActivity.class)).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new com.disney.wdpro.support.anim.c()).navigate();
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailActions
    public void navigateToPurchaseFlow(@NotNull MediaItemUI mediaItemUI, boolean multiDayAlreadyPurchase) {
        Intrinsics.checkNotNullParameter(mediaItemUI, MEDIA_ITEM_UI);
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        PurchaseFlowEntitlement purchaseFlowEntitlement = this.purchaseFlowEntitlement;
        cVar.o(purchaseFlowEntitlement != null ? purchaseFlowEntitlement.navigateToPurchaseEntitlement(mediaItemUI, PhotoPassExtensionsUtils.PURCHASE_REQUEST_CODE, multiDayAlreadyPurchase) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (!(-1 == resultCode && requestCode == 1125) && (requestCode != 1010 || resultCode == 0)) {
            return;
        }
        setResult(-1);
        setProgressWheelLoaderVisibility(true);
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        getDetailActivityViewModel().getMediaActivated().set(true);
        DetailActivityViewModel.getGuestMediaEntitlements$default(getDetailActivityViewModel(), null, PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE, 1, null);
    }

    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        getOnBackPressedDispatcher().l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        getWindow().requestFeature(12);
        getWindow().requestFeature(13);
        super.onCreate(savedInstanceState);
        PhotoPassEdgeToEdgeExt.INSTANCE.setDarkStatusBars(this);
        PhotoPassExtensionsUtils.enableFullscreenOnLandscape(this);
        getWindow().getDecorView().setBackground(new ColorDrawable(androidx.core.content.a.getColor(this, R.color.pp_media_detail_background)));
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        getStackComponent().hideHeaderNoAnimation();
        setContentView(R.layout.detail_view_fragment);
        setTitle(com.disney.wdpro.support.util.b.r(this).t() ? PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.pp_detail_screen_accessibility_title)) : PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.title_action_bar)));
        if (!getGalleryDataHolder().mediaListHasItems()) {
            finishWithError();
            return;
        }
        this.mediaItems = getGalleryDataHolder().getMediaItemFilteredListHolder();
        this.entitlements = getGalleryDataHolder().getEntitlementsHolder();
        this.purchaseFlowEntitlement = getPhotoPassConfig().getEntitlementInfo();
        if (savedInstanceState != null) {
            getDetailActivityViewModel().getMediaItemSelected().setValue(savedInstanceState.getString(MEDIA_ITEM_UI));
        } else {
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                getDetailActivityViewModel().getMediaItemSelected().setValue(extras.getString(MEDIA_ITEM_UI));
            }
        }
        View viewFindViewById = findViewById(R.id.detail_view_loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.galleryProgressWheelLoader = (RelativeLayout) viewFindViewById;
        ViewPager2 viewPager2FindViewById = findViewById(R.id.detailViewPager);
        Intrinsics.checkNotNullExpressionValue(viewPager2FindViewById, "findViewById(...)");
        this.viewPager2 = viewPager2FindViewById;
        this.detailAdapter = new DetailViewFragmentAdapter(this, this.mediaItems, this.entitlements);
        ComposeView composeViewFindViewById = findViewById(R.id.metadata_compose_view);
        Intrinsics.checkNotNullExpressionValue(composeViewFindViewById, "findViewById(...)");
        this.metaDataComposeView = composeViewFindViewById;
        setUpComposeViews();
        View viewFindViewById2 = findViewById(R.id.transitionHelperView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.transitionHelperView = (ImageView) viewFindViewById2;
        initObservers();
        DetailViewFragmentAdapter detailViewFragmentAdapter = this.detailAdapter;
        if (detailViewFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailAdapter");
            detailViewFragmentAdapter = null;
        }
        initViewPager(detailViewFragmentAdapter);
        if (PhotoPassExtensionsUtils.isSecureDetailViewEnabled(getPhotoPassSecretConfig())) {
            getWindow().addFlags(8192);
        }
        setSharedElementTransitionCallback();
        prepareReturnTransition(savedInstanceState);
        getOnBackPressedDispatcher().g(this, getOnBackPressedCallback());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        if (isChangingConfigurations()) {
            getPlayerViewModel$photopass_release().setWasPlayingBeforeRotating(getPlayerViewModel$photopass_release().getPlayer().isPlaying());
        } else {
            getPlayerViewModel$photopass_release().pause();
        }
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(outState);
        Bundle bundle = outState.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        if (bundle != null) {
            bundle.remove("android:support:fragments");
        }
        String str = (String) getDetailActivityViewModel().getMediaItemSelected().getValue();
        if (str != null) {
            outState.putString(MEDIA_ITEM_UI, str);
        }
        outState.putBoolean(KEY_PENDING_TRANSITION, this.pendingTransition);
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailActions
    public void openMediaMetaDataModal() {
        List<MediaItemUI> list = this.mediaItems;
        ViewPager2 viewPager2 = this.viewPager2;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
            viewPager2 = null;
        }
        MediaItemUI mediaItemUI = (MediaItemUI) CollectionsKt.getOrNull(list, viewPager2.getCurrentItem());
        if (mediaItemUI != null) {
            getDetailActivityViewModel().openMediaMetaDataModal(mediaItemUI);
        }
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

    public final void setPhotoPassSecretConfig(@NotNull PhotoPassSecretConfig photoPassSecretConfig) {
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "<set-?>");
        this.photoPassSecretConfig = photoPassSecretConfig;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
