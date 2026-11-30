package com.disney.wdpro.photopasslib.activation.manager;

import com.disney.wdpro.photopass.services.apiclient.EntitlementApiClient;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBActivationDocument;
import com.disney.wdpro.photopass.services.dto.CBEntitlementDTO;
import com.disney.wdpro.photopass.services.dto.CBItemsDTO;
import com.disney.wdpro.photopass.services.model.Activation;
import com.disney.wdpro.photopass.services.model.Entitlement;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.domain.EntitlementStatus;
import com.disney.wdpro.photopasslib.domain.EntitlementType;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryDataHolder;
import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00140\u001a2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManagerImpl;", "Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;", "Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClient;", "entitlementApiClient", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "galleryDataHolder", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;", "activationDocument", "<init>", "(Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClient;Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;)V", "Lcom/disney/wdpro/photopass/services/model/Entitlement;", "entitlement", "Lcom/disney/wdpro/photopass/services/dto/CBItemsDTO;", "cbItemsDTO", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "transformToEntitlementUI", "(Lcom/disney/wdpro/photopass/services/model/Entitlement;Lcom/disney/wdpro/photopass/services/dto/CBItemsDTO;)Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;", "cacheAction", "", "makeEntitlementRequest", "(Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Ljava/util/List;", "Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;", "getCBEntitlementDTO", "(Lcom/disney/wdpro/photopass/services/model/Entitlement;Lcom/disney/wdpro/photopass/services/dto/CBItemsDTO;)Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "fetchEntitlements", "(Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Lcom/disney/wdpro/photopasscommons/ext/m;", "", "entitlementId", "Ljava/util/Date;", "startDate", "Lcom/disney/wdpro/photopass/services/model/Activation;", "activateEntitlement", "(Ljava/lang/String;Ljava/util/Date;)Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClient;", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "", "DELAY_IN_SECONDS", "J", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEntitlementManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementManagerImpl.kt\ncom/disney/wdpro/photopasslib/activation/manager/EntitlementManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1563#2:112\n1634#2,3:113\n1#3:116\n*S KotlinDebug\n*F\n+ 1 EntitlementManagerImpl.kt\ncom/disney/wdpro/photopasslib/activation/manager/EntitlementManagerImpl\n*L\n37#1:112\n37#1:113,3\n*E\n"})
public final class EntitlementManagerImpl implements EntitlementManager {
    public static final int $stable = 8;
    private final long DELAY_IN_SECONDS;

    @NotNull
    private CBPhotoPassDocumentRepository<CBActivationDocument> activationDocument;

    @NotNull
    private final EntitlementApiClient entitlementApiClient;

    @NotNull
    private GalleryDataHolder galleryDataHolder;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoPassCacheRequestAction.values().length];
            try {
                iArr[PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPassCacheRequestAction.USE_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public EntitlementManagerImpl(@NotNull EntitlementApiClient entitlementApiClient, @NotNull GalleryDataHolder galleryDataHolder, @NotNull CBPhotoPassDocumentRepository<CBActivationDocument> cBPhotoPassDocumentRepository) {
        Intrinsics.checkNotNullParameter(entitlementApiClient, "entitlementApiClient");
        Intrinsics.checkNotNullParameter(galleryDataHolder, "galleryDataHolder");
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "activationDocument");
        this.entitlementApiClient = entitlementApiClient;
        this.galleryDataHolder = galleryDataHolder;
        this.activationDocument = cBPhotoPassDocumentRepository;
        this.DELAY_IN_SECONDS = 3L;
    }

    private final CBEntitlementDTO getCBEntitlementDTO(Entitlement entitlement, CBItemsDTO cBItemsDTO) {
        EntitlementType type = EntitlementType.INSTANCE.getType(entitlement.getEntitlementType());
        if (!type.isSupported()) {
            return null;
        }
        if (type.isOneDayWDWMemoryMaker()) {
            return cBItemsDTO.getWdwMMOneDay();
        }
        if (type.isPreArrivalMemoryMaker()) {
            return cBItemsDTO.getWdwMMThirtyDayAdv();
        }
        if (type.isMemoryMaker()) {
            return cBItemsDTO.getWdwMMThirtyDay();
        }
        if (type.isOneDayDLRMemoryMaker()) {
            return cBItemsDTO.getDlrPPOneDay();
        }
        if (type.isOneWeekDLRMemoryMaker()) {
            return cBItemsDTO.getDlrPPOneWeek();
        }
        if (type.isDLR()) {
            return cBItemsDTO.getDlrUnknown();
        }
        if (type.isWDW()) {
            return cBItemsDTO.getWdwUnknown();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<Entitlement> makeEntitlementRequest(PhotoPassCacheRequestAction cacheAction) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[cacheAction.ordinal()];
        if (i == 1) {
            return ((EntitlementApiClient) this.entitlementApiClient.noCache()).fetchEntitlements();
        }
        if (i == 2) {
            return this.entitlementApiClient.fetchEntitlements();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final EntitlementUI transformToEntitlementUI(Entitlement entitlement, CBItemsDTO cbItemsDTO) {
        return new EntitlementUI(entitlement.getEntitlementId(), EntitlementType.INSTANCE.getType(entitlement.getEntitlementType()), entitlement.getPurchaseDateTime(), entitlement.getCaptureDate(), entitlement.getStartDateTime(), entitlement.getEndDateTime(), entitlement.getGuestTypeOnEntitlement(), EntitlementStatus.INSTANCE.getStatus(entitlement.getStatus()), cbItemsDTO != null ? getCBEntitlementDTO(entitlement, cbItemsDTO) : null);
    }

    @Override // com.disney.wdpro.photopasslib.activation.manager.EntitlementManager
    @NotNull
    public m<Activation> activateEntitlement(@NotNull String entitlementId, @Nullable Date startDate) {
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        try {
            Activation activationActivateEntitlement = startDate != null ? this.entitlementApiClient.activateEntitlement(entitlementId, startDate) : this.entitlementApiClient.activateEntitlement(entitlementId);
            Thread.sleep(TimeUnit.SECONDS.toMillis(this.DELAY_IN_SECONDS));
            return new m.c(activationActivateEntitlement);
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }

    @Override // com.disney.wdpro.photopasslib.activation.manager.EntitlementManager
    @NotNull
    public m<List<EntitlementUI>> fetchEntitlements(@NotNull PhotoPassCacheRequestAction cacheAction) {
        Intrinsics.checkNotNullParameter(cacheAction, "cacheAction");
        try {
            CBActivationDocument document = this.activationDocument.getDocument();
            List<Entitlement> listMakeEntitlementRequest = makeEntitlementRequest(cacheAction);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMakeEntitlementRequest, 10));
            Iterator<T> it = listMakeEntitlementRequest.iterator();
            while (it.hasNext()) {
                arrayList.add(transformToEntitlementUI((Entitlement) it.next(), document != null ? document.getItems() : null));
            }
            this.galleryDataHolder.setEntitlementsHolder(arrayList);
            this.galleryDataHolder.setCbActivationDTO(document != null ? document.getActivation() : null);
            return new m.c(arrayList);
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }
}
