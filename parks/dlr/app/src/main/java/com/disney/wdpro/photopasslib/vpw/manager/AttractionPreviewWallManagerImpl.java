package com.disney.wdpro.photopasslib.vpw.manager;

import com.disney.wdpro.photopass.services.apiclient.PreviewWallApiClient;
import com.disney.wdpro.photopass.services.model.PreviewWall;
import com.disney.wdpro.photopass.services.model.PreviewWallMedia;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWall;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallMedia;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001a0\u001d2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001d2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManagerImpl;", "Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;", "Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClient;", "attractionPreviewWallApiClient", "Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "photoPassFormatHelper", "<init>", "(Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClient;Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;)V", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "attractionPreviewWall", "Lcom/disney/wdpro/photopass/services/model/PreviewWall;", "transformToPreviewWallDTO", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;)Lcom/disney/wdpro/photopass/services/model/PreviewWall;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "attractionPreviewWallMedia", "Lcom/disney/wdpro/photopass/services/model/PreviewWallMedia;", "transformToPreviewWallMediaDTO", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;)Lcom/disney/wdpro/photopass/services/model/PreviewWallMedia;", "previewWall", "transformToPreviewWallUI", "(Lcom/disney/wdpro/photopass/services/model/PreviewWall;)Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "previewWallMedia", "transformToPreviewWallMediaUI", "(Lcom/disney/wdpro/photopass/services/model/PreviewWallMedia;)Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;", "cacheAction", "", "makeVPWRequest", "(Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Ljava/util/List;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "fetchPreviewWall", "(Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Lcom/disney/wdpro/photopasscommons/ext/m;", "guestPhotoSelections", "", "submitGuestPhotoSelections", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;)Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClient;", "Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttractionPreviewWallManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttractionPreviewWallManagerImpl.kt\ncom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1563#2:109\n1634#2,3:110\n1563#2:113\n1634#2,3:114\n1563#2:117\n1634#2,3:118\n*S KotlinDebug\n*F\n+ 1 AttractionPreviewWallManagerImpl.kt\ncom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManagerImpl\n*L\n30#1:109\n30#1:110,3\n56#1:113\n56#1:114,3\n79#1:117\n79#1:118,3\n*E\n"})
public final class AttractionPreviewWallManagerImpl implements AttractionPreviewWallManager {
    public static final int $stable = 8;

    @NotNull
    private final PreviewWallApiClient attractionPreviewWallApiClient;

    @NotNull
    private final PhotoPassFormatHelper photoPassFormatHelper;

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
    public AttractionPreviewWallManagerImpl(@NotNull PreviewWallApiClient previewWallApiClient, @NotNull PhotoPassFormatHelper photoPassFormatHelper) {
        Intrinsics.checkNotNullParameter(previewWallApiClient, "attractionPreviewWallApiClient");
        Intrinsics.checkNotNullParameter(photoPassFormatHelper, "photoPassFormatHelper");
        this.attractionPreviewWallApiClient = previewWallApiClient;
        this.photoPassFormatHelper = photoPassFormatHelper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<PreviewWall> makeVPWRequest(PhotoPassCacheRequestAction cacheAction) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[cacheAction.ordinal()];
        if (i == 1) {
            return ((PreviewWallApiClient) this.attractionPreviewWallApiClient.noCache()).fetchPreviewWall();
        }
        if (i == 2) {
            return this.attractionPreviewWallApiClient.fetchPreviewWall();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final PreviewWall transformToPreviewWallDTO(AttractionPreviewWall attractionPreviewWall) {
        String groupId = attractionPreviewWall.getGroupId();
        String park = attractionPreviewWall.getPark();
        String attraction = attractionPreviewWall.getAttraction();
        String stockImageUri = attractionPreviewWall.getStockImageUri();
        boolean hasVideo = attractionPreviewWall.getHasVideo();
        List<AttractionPreviewWallMedia> attractionPreviewWallMedia = attractionPreviewWall.getAttractionPreviewWallMedia();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(attractionPreviewWallMedia, 10));
        Iterator<T> it = attractionPreviewWallMedia.iterator();
        while (it.hasNext()) {
            arrayList.add(transformToPreviewWallMediaDTO((AttractionPreviewWallMedia) it.next()));
        }
        return new PreviewWall(groupId, park, attraction, stockImageUri, hasVideo, arrayList);
    }

    private final PreviewWallMedia transformToPreviewWallMediaDTO(AttractionPreviewWallMedia attractionPreviewWallMedia) {
        return new PreviewWallMedia(attractionPreviewWallMedia.getBundleId(), attractionPreviewWallMedia.isSelected(), attractionPreviewWallMedia.getCaptureDateService(), attractionPreviewWallMedia.getThumbUri(), attractionPreviewWallMedia.getMediumUri(), attractionPreviewWallMedia.getStatus());
    }

    private final AttractionPreviewWallMedia transformToPreviewWallMediaUI(PreviewWallMedia previewWallMedia) {
        String bundleId = previewWallMedia.getBundleId();
        boolean confirm = previewWallMedia.getConfirm();
        PhotoPassFormatHelper photoPassFormatHelper = this.photoPassFormatHelper;
        return new AttractionPreviewWallMedia(bundleId, confirm, photoPassFormatHelper.applyVPWDisplayDateFormat(photoPassFormatHelper.applyInputDateFormat(previewWallMedia.getCaptureDate())), previewWallMedia.getCaptureDate(), previewWallMedia.getThumbUri(), previewWallMedia.getMediumUri(), previewWallMedia.getStatus());
    }

    private final AttractionPreviewWall transformToPreviewWallUI(PreviewWall previewWall) {
        String groupId = previewWall.getGroupId();
        String park = previewWall.getPark();
        String attraction = previewWall.getAttraction();
        String stockImageUri = previewWall.getStockImageUri();
        AttractionPreviewWallStatus attractionPreviewWallStatus = AttractionPreviewWallStatus.ATTRACTION_PHOTOS_TO_BE_SELECTED;
        boolean hasVideo = previewWall.getHasVideo();
        List previewWallMedia = previewWall.getPreviewWallMedia();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(previewWallMedia, 10));
        Iterator it = previewWallMedia.iterator();
        while (it.hasNext()) {
            arrayList.add(transformToPreviewWallMediaUI((PreviewWallMedia) it.next()));
        }
        return new AttractionPreviewWall(groupId, park, attraction, stockImageUri, attractionPreviewWallStatus, hasVideo, arrayList);
    }

    @Override // com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager
    @NotNull
    public m<List<AttractionPreviewWall>> fetchPreviewWall(@NotNull PhotoPassCacheRequestAction cacheAction) {
        Intrinsics.checkNotNullParameter(cacheAction, "cacheAction");
        try {
            List<PreviewWall> listMakeVPWRequest = makeVPWRequest(cacheAction);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMakeVPWRequest, 10));
            Iterator<T> it = listMakeVPWRequest.iterator();
            while (it.hasNext()) {
                arrayList.add(transformToPreviewWallUI((PreviewWall) it.next()));
            }
            return new m.c(arrayList);
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }

    @Override // com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager
    @NotNull
    public m<Boolean> submitGuestPhotoSelections(@NotNull AttractionPreviewWall guestPhotoSelections) {
        Intrinsics.checkNotNullParameter(guestPhotoSelections, "guestPhotoSelections");
        try {
            return new m.c(Boolean.valueOf(this.attractionPreviewWallApiClient.submitGuestPhotoSelectionsPreviewWall(transformToPreviewWallDTO(guestPhotoSelections))));
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }
}
