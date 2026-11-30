package com.disney.wdpro.photopasslib.gallery.detail.ui;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.configuration.PhotoPassFilterOptions;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.dto.CBDetails;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBShutterfly;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManager;
import com.disney.wdpro.photopasslib.common.ui.PhotoPassModalUIState;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.gallery.manager.GalleryManager;
import com.disney.wdpro.photopasslib.gallery.ui.model.GalleryUIModel;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 S2\u00020\u0001:\u0001SBG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010 \u001a\u00020\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001aH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\"¢\u0006\u0004\b*\u0010%J\r\u0010+\u001a\u00020\u0017¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020-2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020&¢\u0006\u0004\b0\u0010(J\r\u00101\u001a\u00020&¢\u0006\u0004\b1\u0010(J\r\u00103\u001a\u000202¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010:R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010;R,\u0010>\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u0002020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u0002020<8\u0006¢\u0006\f\n\u0004\bA\u0010?\u001a\u0004\bB\u0010CR \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0D0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010?R\u0017\u0010G\u001a\u00020F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR)\u0010N\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0=0K8F¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0017\u0010P\u001a\b\u0012\u0004\u0012\u0002020K8F¢\u0006\u0006\u001a\u0004\bO\u0010MR\u001d\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0D0K8F¢\u0006\u0006\u001a\u0004\bQ\u0010M¨\u0006T"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailActivityViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManager;", "galleryManager", "Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;", "entitlementManager", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "servicesConfig", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBPhotopassGalleryScreenDocument;", "galleryScreenDocument", "<init>", "(Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManager;Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;)V", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;", "filterOptions", "Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;", "cacheAction", "", "executeMediaEntitlementsRequest", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/GalleryUIModel;", "galleryResponse", "", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "entitlementResponse", "processMediaEntitlementsResponse", "(Lcom/disney/wdpro/photopasscommons/ext/m;Lcom/disney/wdpro/photopasscommons/ext/m;)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", PhotoPassDetailViewActivity.MEDIA_ITEM_UI, "updateMediaMetaDataModal", "(Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;)V", "", "isMediaMetaDataModalVisible", "()Z", "mediaItem", "openMediaMetaDataModal", "dismissMediaMetaDataModal", "()V", "Lkotlinx/coroutines/f2;", "getGuestMediaEntitlements", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Lkotlinx/coroutines/f2;", "fetchEzPrintsToggle", "fetchShutterFlyToggle", "", "getShutterflyUrl", "()Ljava/lang/String;", "Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManager;", "Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Landroidx/lifecycle/r0;", "Lkotlin/Pair;", "_mediaEntitlementsSuccessLiveData", "Landroidx/lifecycle/r0;", "_mediaEntitlementsErrorLiveData", "mediaItemSelected", "getMediaItemSelected", "()Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState;", "_mediaMetaDataModalState", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mediaActivated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getMediaActivated", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/lifecycle/m0;", "getMediaEntitlementsSuccessLiveData", "()Landroidx/lifecycle/m0;", "mediaEntitlementsSuccessLiveData", "getMediaEntitlementsErrorLiveData", "mediaEntitlementsErrorLiveData", "getMediaMetaDataModalState", "mediaMetaDataModalState", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDetailActivityViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailActivityViewModel.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/DetailActivityViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public final class DetailActivityViewModel extends r1 {

    @NotNull
    public static final String DEFAULT_SHUTTERFLY_URL = "shutterfly://projects";

    @NotNull
    public static final String SHUTTERFLY_WEB_FALLBACK_URL = "https://www.shutterfly.com";

    @NotNull
    private final androidx.lifecycle.r0<String> _mediaEntitlementsErrorLiveData;

    @NotNull
    private final androidx.lifecycle.r0<Pair<GalleryUIModel, List<EntitlementUI>>> _mediaEntitlementsSuccessLiveData;

    @NotNull
    private final androidx.lifecycle.r0<PhotoPassModalUIState<MediaItemUI>> _mediaMetaDataModalState;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final EntitlementManager entitlementManager;

    @NotNull
    private final GalleryManager galleryManager;

    @NotNull
    private final CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> galleryScreenDocument;

    @NotNull
    private final AtomicBoolean mediaActivated;

    @NotNull
    private final androidx.lifecycle.r0<String> mediaItemSelected;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private PhotoPassServicesConfig servicesConfig;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoPassPark.values().length];
            try {
                iArr[PhotoPassPark.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPassPark.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.DetailActivityViewModel$executeMediaEntitlementsRequest$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.DetailActivityViewModel", f = "DetailActivityViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {ProfilePreference.SHOW_QR_REQUEST_CODE, ProfilePreference.SHOW_QR_REQUEST_CODE}, m = "executeMediaEntitlementsRequest", n = {"filterOptions", "cacheAction", "galleryMedia", PhotoPassDetailViewActivity.KEY_ENTITLEMENTS, "filterOptions", "cacheAction", "galleryMedia", PhotoPassDetailViewActivity.KEY_ENTITLEMENTS}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DetailActivityViewModel.this.executeMediaEntitlementsRequest(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.DetailActivityViewModel$getGuestMediaEntitlements$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.DetailActivityViewModel$getGuestMediaEntitlements$1", f = "DetailActivityViewModel.kt", i = {0}, l = {86}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class C00721 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
        final /* synthetic */ PhotoPassFilterOptions $filterOptions;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.DetailActivityViewModel$getGuestMediaEntitlements$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.DetailActivityViewModel$getGuestMediaEntitlements$1$1", f = "DetailActivityViewModel.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00191 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
            final /* synthetic */ PhotoPassFilterOptions $filterOptions;
            int label;
            final /* synthetic */ DetailActivityViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00191(DetailActivityViewModel detailActivityViewModel, PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00191> continuation) {
                super(2, continuation);
                this.this$0 = detailActivityViewModel;
                this.$filterOptions = photoPassFilterOptions;
                this.$cacheAction = photoPassCacheRequestAction;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00191(this.this$0, this.$filterOptions, this.$cacheAction, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DetailActivityViewModel detailActivityViewModel = this.this$0;
                    PhotoPassFilterOptions photoPassFilterOptions = this.$filterOptions;
                    PhotoPassCacheRequestAction photoPassCacheRequestAction = this.$cacheAction;
                    this.label = 1;
                    if (detailActivityViewModel.executeMediaEntitlementsRequest(photoPassFilterOptions, photoPassCacheRequestAction, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00721(PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00721> continuation) {
            super(2, continuation);
            this.$filterOptions = photoPassFilterOptions;
            this.$cacheAction = photoPassCacheRequestAction;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00721 c00721 = DetailActivityViewModel.this.new C00721(this.$filterOptions, this.$cacheAction, continuation);
            c00721.L$0 = obj;
            return c00721;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00191 c00191 = new C00191(DetailActivityViewModel.this, this.$filterOptions, this.$cacheAction, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (kotlinx.coroutines.i.g(coroutineContext, c00191, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DetailActivityViewModel(@NotNull GalleryManager galleryManager, @NotNull EntitlementManager entitlementManager, @NotNull PhotoPassServicesConfig photoPassServicesConfig, @NotNull CoroutineContext coroutineContext, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> cBPhotoPassDocumentRepository) {
        Intrinsics.checkNotNullParameter(galleryManager, "galleryManager");
        Intrinsics.checkNotNullParameter(entitlementManager, "entitlementManager");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "servicesConfig");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "galleryScreenDocument");
        this.galleryManager = galleryManager;
        this.entitlementManager = entitlementManager;
        this.servicesConfig = photoPassServicesConfig;
        this.coroutineContext = coroutineContext;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.galleryScreenDocument = cBPhotoPassDocumentRepository;
        this._mediaEntitlementsSuccessLiveData = new androidx.lifecycle.r0<>();
        this._mediaEntitlementsErrorLiveData = new androidx.lifecycle.r0<>();
        this.mediaItemSelected = new androidx.lifecycle.r0<>();
        this._mediaMetaDataModalState = new androidx.lifecycle.r0<>();
        this.mediaActivated = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeMediaEntitlementsRequest(PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        kotlinx.coroutines.w0 w0VarB;
        PhotoPassFilterOptions photoPassFilterOptions2;
        kotlinx.coroutines.w0 w0Var;
        DetailActivityViewModel detailActivityViewModel;
        com.disney.wdpro.photopasscommons.ext.m<GalleryUIModel> mVar;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            w0VarB = kotlinx.coroutines.i.b(s1.a(this), this.coroutineContext, (kotlinx.coroutines.r0) null, new DetailActivityViewModel$executeMediaEntitlementsRequest$galleryMedia$1(this, photoPassFilterOptions, photoPassCacheRequestAction, null), 2, (Object) null);
            kotlinx.coroutines.w0 w0VarB2 = kotlinx.coroutines.i.b(s1.a(this), this.coroutineContext, (kotlinx.coroutines.r0) null, new DetailActivityViewModel$executeMediaEntitlementsRequest$entitlements$1(this, photoPassCacheRequestAction, null), 2, (Object) null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(photoPassFilterOptions);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(photoPassCacheRequestAction);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
            anonymousClass1.L$3 = w0VarB2;
            anonymousClass1.L$4 = this;
            anonymousClass1.label = 1;
            Object objAwait = w0VarB.await(anonymousClass1);
            if (objAwait != coroutine_suspended) {
                photoPassFilterOptions2 = photoPassFilterOptions;
                w0Var = w0VarB2;
                obj = objAwait;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (DetailActivityViewModel) anonymousClass1.L$4;
            w0Var = (kotlinx.coroutines.w0) anonymousClass1.L$3;
            kotlinx.coroutines.w0 w0Var2 = (kotlinx.coroutines.w0) anonymousClass1.L$2;
            PhotoPassCacheRequestAction photoPassCacheRequestAction2 = (PhotoPassCacheRequestAction) anonymousClass1.L$1;
            photoPassFilterOptions2 = (PhotoPassFilterOptions) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            w0VarB = w0Var2;
            photoPassCacheRequestAction = photoPassCacheRequestAction2;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = (com.disney.wdpro.photopasscommons.ext.m) anonymousClass1.L$5;
            detailActivityViewModel = (DetailActivityViewModel) anonymousClass1.L$4;
            ResultKt.throwOnFailure(obj);
        }
        detailActivityViewModel.processMediaEntitlementsResponse(mVar, (com.disney.wdpro.photopasscommons.ext.m) obj);
        return Unit.INSTANCE;
        com.disney.wdpro.photopasscommons.ext.m<GalleryUIModel> mVar2 = (com.disney.wdpro.photopasscommons.ext.m) obj;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(photoPassFilterOptions2);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(photoPassCacheRequestAction);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(w0Var);
        anonymousClass1.L$4 = this;
        anonymousClass1.L$5 = mVar2;
        anonymousClass1.label = 2;
        Object objAwait2 = w0Var.await(anonymousClass1);
        if (objAwait2 != coroutine_suspended) {
            detailActivityViewModel = this;
            mVar = mVar2;
            obj = objAwait2;
            detailActivityViewModel.processMediaEntitlementsResponse(mVar, (com.disney.wdpro.photopasscommons.ext.m) obj);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public static /* synthetic */ f2 getGuestMediaEntitlements$default(DetailActivityViewModel detailActivityViewModel, PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, int i, Object obj) {
        if ((i & 1) != 0) {
            photoPassFilterOptions = PhotoPassExtensionsUtils.defaultFilterOptions(detailActivityViewModel.servicesConfig.getParkAffiliation());
        }
        if ((i & 2) != 0) {
            photoPassCacheRequestAction = PhotoPassCacheRequestAction.USE_CACHE;
        }
        return detailActivityViewModel.getGuestMediaEntitlements(photoPassFilterOptions, photoPassCacheRequestAction);
    }

    private final void processMediaEntitlementsResponse(com.disney.wdpro.photopasscommons.ext.m<GalleryUIModel> galleryResponse, com.disney.wdpro.photopasscommons.ext.m<? extends List<EntitlementUI>> entitlementResponse) {
        if ((galleryResponse instanceof com.disney.wdpro.photopasscommons.ext.m.c) && (entitlementResponse instanceof com.disney.wdpro.photopasscommons.ext.m.c)) {
            this._mediaEntitlementsSuccessLiveData.postValue(new Pair(((com.disney.wdpro.photopasscommons.ext.m.c) galleryResponse).a(), ((com.disney.wdpro.photopasscommons.ext.m.c) entitlementResponse).a()));
        } else if ((galleryResponse instanceof com.disney.wdpro.photopasscommons.ext.m.a) || (entitlementResponse instanceof com.disney.wdpro.photopasscommons.ext.m.a)) {
            this._mediaEntitlementsErrorLiveData.postValue("Error Gallery EntitlementsResponse");
        }
    }

    public final void dismissMediaMetaDataModal() {
        this._mediaMetaDataModalState.setValue(PhotoPassModalUIState.Hide.INSTANCE);
    }

    public final boolean fetchEzPrintsToggle() {
        String asString = RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForPhotoPassEZPrints");
        if (asString != null) {
            return this.appVersionUtils.b(asString, false);
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean fetchShutterFlyToggle() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.servicesConfig.getParkAffiliation().ordinal()];
        if (i == 1) {
            Boolean asBoolean = RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableShutterflyAndroidWDW");
            if (asBoolean != null) {
                return asBoolean.booleanValue();
            }
            return false;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Boolean asBoolean2 = RemoteConfigurationKt.getAsBoolean(this.remoteConfiguration, "enableShutterflyAndroidDLR");
        if (asBoolean2 != null) {
            return asBoolean2.booleanValue();
        }
        return false;
    }

    @NotNull
    public final f2 getGuestMediaEntitlements(@NotNull PhotoPassFilterOptions filterOptions, @NotNull PhotoPassCacheRequestAction cacheAction) {
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        Intrinsics.checkNotNullParameter(cacheAction, "cacheAction");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00721(filterOptions, cacheAction, null), 3, (Object) null);
    }

    @NotNull
    public final AtomicBoolean getMediaActivated() {
        return this.mediaActivated;
    }

    @NotNull
    public final androidx.lifecycle.m0<String> getMediaEntitlementsErrorLiveData() {
        return this._mediaEntitlementsErrorLiveData;
    }

    @NotNull
    public final androidx.lifecycle.m0<Pair<GalleryUIModel, List<EntitlementUI>>> getMediaEntitlementsSuccessLiveData() {
        return this._mediaEntitlementsSuccessLiveData;
    }

    @NotNull
    public final androidx.lifecycle.r0<String> getMediaItemSelected() {
        return this.mediaItemSelected;
    }

    @NotNull
    public final androidx.lifecycle.m0<PhotoPassModalUIState<MediaItemUI>> getMediaMetaDataModalState() {
        return this._mediaMetaDataModalState;
    }

    @NotNull
    public final String getShutterflyUrl() {
        CBDetails details;
        CBShutterfly shutterfly;
        String url;
        CBPhotopassGalleryScreenDocument document = this.galleryScreenDocument.getDocument();
        if (document == null || (details = document.getDetails()) == null || (shutterfly = details.getShutterfly()) == null || (url = shutterfly.getUrl()) == null) {
            return DEFAULT_SHUTTERFLY_URL;
        }
        if (url.length() <= 0) {
            url = null;
        }
        return url == null ? DEFAULT_SHUTTERFLY_URL : url;
    }

    public final boolean isMediaMetaDataModalVisible() {
        return this._mediaMetaDataModalState.getValue() instanceof PhotoPassModalUIState.Show;
    }

    public final void openMediaMetaDataModal(@NotNull MediaItemUI mediaItem) {
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        this._mediaMetaDataModalState.setValue(new PhotoPassModalUIState.Show(mediaItem));
    }

    public final void updateMediaMetaDataModal(@NotNull MediaItemUI mediaItemUI) {
        Intrinsics.checkNotNullParameter(mediaItemUI, PhotoPassDetailViewActivity.MEDIA_ITEM_UI);
        if (this._mediaMetaDataModalState.getValue() instanceof PhotoPassModalUIState.Show) {
            this._mediaMetaDataModalState.setValue(new PhotoPassModalUIState.Show(mediaItemUI));
        }
    }
}
