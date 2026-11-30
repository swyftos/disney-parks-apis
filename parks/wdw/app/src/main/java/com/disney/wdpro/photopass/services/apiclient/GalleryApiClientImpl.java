package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.configuration.PhotoPassFilterOptions;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.dto.GalleryApiClientResponse;
import com.disney.wdpro.photopass.services.model.Encounter;
import com.disney.wdpro.photopass.services.model.GalleryModel;
import com.disney.wdpro.photopass.services.model.MediaData;
import com.disney.wdpro.photopass.services.model.MediaItem;
import com.disney.wdpro.photopass.services.model.MetadataInfo;
import com.disney.wdpro.photopass.services.model.PhotopassGalleryBannerType;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001f\u001a\u00020\u001e2\n\u0010\u001d\u001a\u00060\u001bR\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u0004\u0018\u00010$2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b%\u0010&J'\u0010'\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b'\u0010\u0015J'\u0010(\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b(\u0010\u0015J\u000f\u0010)\u001a\u00020\u0001H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0001H\u0016¢\u0006\u0004\b+\u0010*R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010/R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClientImpl;", "Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClient;", "Lcom/disney/wdpro/httpclient/x;", "oauthApiClient", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "urlProvider", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "ppServicesConfig", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "oauthManager", "Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "formatHelper", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;)V", "", "pageSize", "encounterPageSize", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;", "filterOptions", "Lcom/disney/wdpro/photopass/services/model/GalleryModel;", "guestMediaRequest", "(IILcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;)Lcom/disney/wdpro/photopass/services/model/GalleryModel;", "Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$EncounterResponse;", "encounterResponse", "Lcom/disney/wdpro/photopass/services/model/Encounter;", "transformEncounter", "(Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$EncounterResponse;)Lcom/disney/wdpro/photopass/services/model/Encounter;", "Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$MediaItemResponse;", "Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse;", "mediaItemResponse", "Lcom/disney/wdpro/photopass/services/model/MediaItem;", "transformMediaItem", "(Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$MediaItemResponse;)Lcom/disney/wdpro/photopass/services/model/MediaItem;", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$MediaFileResponse;", "mediaFileOptional", "Lcom/disney/wdpro/photopass/services/model/MediaData;", "parseMediaFileOptional", "(Lcom/google/common/base/p;)Lcom/disney/wdpro/photopass/services/model/MediaData;", "fetchDashboardMedia", "fetchGuestMedia", "preload", "()Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClient;", "noCache", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "photopass-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGalleryApiClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryApiClientImpl.kt\ncom/disney/wdpro/photopass/services/apiclient/GalleryApiClientImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n1563#2:161\n1634#2,3:162\n1563#2:165\n1634#2,3:166\n*S KotlinDebug\n*F\n+ 1 GalleryApiClientImpl.kt\ncom/disney/wdpro/photopass/services/apiclient/GalleryApiClientImpl\n*L\n109#1:161\n109#1:162,3\n125#1:165\n125#1:166,3\n*E\n"})
public final class GalleryApiClientImpl implements GalleryApiClient {

    @NotNull
    private PhotoPassFormatHelper formatHelper;

    @NotNull
    private x oauthApiClient;

    @NotNull
    private AuthenticationManager oauthManager;

    @NotNull
    private PhotoPassServicesConfig ppServicesConfig;

    @NotNull
    private PhotoPassURLProvider urlProvider;

    @Inject
    public GalleryApiClientImpl(@NotNull x xVar, @NotNull PhotoPassURLProvider photoPassURLProvider, @NotNull PhotoPassServicesConfig photoPassServicesConfig, @NotNull AuthenticationManager authenticationManager, @NotNull PhotoPassFormatHelper photoPassFormatHelper) {
        Intrinsics.checkNotNullParameter(xVar, "oauthApiClient");
        Intrinsics.checkNotNullParameter(photoPassURLProvider, "urlProvider");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "ppServicesConfig");
        Intrinsics.checkNotNullParameter(authenticationManager, "oauthManager");
        Intrinsics.checkNotNullParameter(photoPassFormatHelper, "formatHelper");
        this.oauthApiClient = xVar;
        this.urlProvider = photoPassURLProvider;
        this.ppServicesConfig = photoPassServicesConfig;
        this.oauthManager = authenticationManager;
        this.formatHelper = photoPassFormatHelper;
    }

    private final GalleryModel guestMediaRequest(int pageSize, int encounterPageSize, PhotoPassFilterOptions filterOptions) {
        PhotopassGalleryBannerType photopassGalleryBannerTypeFromId;
        MetadataInfo metadataInfo;
        MetadataInfo metadataInfo2 = null;
        l.d dVarD = x.a.d(this.oauthApiClient.c(this.urlProvider.getPhotoPassV2ServiceUrl(), GalleryApiClientResponse.class), (List) null, 1, (Object) null);
        dVarD.d();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(PhotoPassConstants.CONVERSATION_ID_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dVarD.t(PhotoPassConstants.CONVERSATION_ID, str);
        dVarD.t(PhotoPassConstants.ACCEPT_LANGUAGE, Locale.getDefault().toString());
        dVarD.t(PhotoPassConstants.APP_IDENTIFIER, this.ppServicesConfig.getParkAffiliation().getAppId());
        dVarD.t(PhotoPassConstants.PAGE_SIZE, String.valueOf(pageSize));
        dVarD.t(PhotoPassConstants.ENCOUNTER_SIZE, String.valueOf(encounterPageSize));
        dVarD.f(PhotoPassConstants.MEDIA_GUEST_PREFIX);
        if (filterOptions.getDashboardFilter()) {
            dVarD.f(PhotoPassConstants.DASHBOARD_FILTER);
        }
        dVarD.f(this.ppServicesConfig.getParkAffiliation().getPark());
        String str2 = String.format("%s", Arrays.copyOf(new Object[]{j0.f(this.oauthManager.getUserSwid())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        dVarD.f(str2);
        if (!StringsKt.isBlank(filterOptions.getOnlyMine())) {
            String str3 = String.format("%s", Arrays.copyOf(new Object[]{j0.f(filterOptions.getOnlyMine())}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            dVarD.f(str3);
        }
        dVarD.y(new h.a(new i()));
        e0 e0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        List listEmptyList = CollectionsKt.emptyList();
        e0VarI.d();
        if (e0VarI.d() == 200) {
            GalleryApiClientResponse galleryApiClientResponse = (GalleryApiClientResponse) e0VarI.c();
            if (galleryApiClientResponse.getMetadataResponse().d()) {
                GalleryApiClientResponse.MetadataResponse metadataResponseC = galleryApiClientResponse.getMetadataResponse().c();
                metadataInfo = new MetadataInfo(metadataResponseC.getResorts(), metadataResponseC.getParks(), metadataResponseC.getEncounters(), metadataResponseC.getLastCapture(), metadataResponseC.getHasOwnedMedia());
            } else {
                metadataInfo = null;
            }
            if (galleryApiClientResponse.getGuestMediaResponse().d()) {
                List<GalleryApiClientResponse.EncounterResponse> encounters = galleryApiClientResponse.getGuestMediaResponse().c().getEncounters();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(encounters, 10));
                Iterator<T> it = encounters.iterator();
                while (it.hasNext()) {
                    arrayList.add(transformEncounter((GalleryApiClientResponse.EncounterResponse) it.next()));
                }
                listEmptyList = arrayList;
            }
            photopassGalleryBannerTypeFromId = galleryApiClientResponse.getGuestAdsResponse().d() ? PhotopassGalleryBannerType.INSTANCE.fromId(galleryApiClientResponse.getGuestAdsResponse().c().getEntitlementBannerType()) : null;
            metadataInfo2 = metadataInfo;
        } else {
            photopassGalleryBannerTypeFromId = null;
        }
        return new GalleryModel(listEmptyList, metadataInfo2, photopassGalleryBannerTypeFromId);
    }

    private final MediaData parseMediaFileOptional(p<GalleryApiClientResponse.MediaFileResponse> mediaFileOptional) {
        if (!mediaFileOptional.d()) {
            return null;
        }
        GalleryApiClientResponse.MediaFileResponse mediaFileResponseC = mediaFileOptional.c();
        String uri = mediaFileResponseC.getUri();
        String strC = mediaFileResponseC.getAnalyticsUri().d() ? mediaFileResponseC.getAnalyticsUri().c() : "";
        Intrinsics.checkNotNull(strC);
        return new MediaData(uri, strC, mediaFileResponseC.getWidth(), mediaFileResponseC.getHeight(), mediaFileResponseC.getRenditionType());
    }

    private final Encounter transformEncounter(GalleryApiClientResponse.EncounterResponse encounterResponse) {
        String origPark = encounterResponse.getOrigPark();
        String encounterName = encounterResponse.getEncounterName();
        String encounterId = encounterResponse.getEncounterId();
        String park = encounterResponse.getPark();
        String resort = encounterResponse.getResort();
        String attraction = encounterResponse.getAttraction();
        String strC = encounterResponse.getAttractionId().d() ? encounterResponse.getAttractionId().c() : "";
        Intrinsics.checkNotNull(strC);
        int encounterCount = encounterResponse.getEncounterCount();
        List<GalleryApiClientResponse.MediaItemResponse> mediaList = encounterResponse.getMediaList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(mediaList, 10));
        Iterator<T> it = mediaList.iterator();
        while (it.hasNext()) {
            arrayList.add(transformMediaItem((GalleryApiClientResponse.MediaItemResponse) it.next()));
        }
        return new Encounter(origPark, encounterName, encounterId, park, resort, attraction, strC, encounterCount, arrayList);
    }

    private final MediaItem transformMediaItem(GalleryApiClientResponse.MediaItemResponse mediaItemResponse) {
        return new MediaItem(mediaItemResponse.getMediaId(), mediaItemResponse.getGuestMediaId(), mediaItemResponse.getMediaCategory(), mediaItemResponse.getMediaType(), mediaItemResponse.getMimeType(), this.formatHelper.applyInputDateFormat(mediaItemResponse.getCaptureDate()), this.formatHelper.applyInputDateFormat(mediaItemResponse.getExpirationDate()), mediaItemResponse.getGuestEntitledToMedia(), mediaItemResponse.getSubjects(), parseMediaFileOptional(mediaItemResponse.getMediaThumbResponse()), parseMediaFileOptional(mediaItemResponse.getMediaMediumResponse()), parseMediaFileOptional(mediaItemResponse.getMediaBaseResponse()), parseMediaFileOptional(mediaItemResponse.getArtCardThumbResponse()), parseMediaFileOptional(mediaItemResponse.getArtCardMediumResponse()));
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.GalleryApiClient
    @NotNull
    public GalleryModel fetchDashboardMedia(int pageSize, int encounterPageSize, @NotNull PhotoPassFilterOptions filterOptions) {
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        return guestMediaRequest(pageSize, encounterPageSize, filterOptions);
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.GalleryApiClient
    @NotNull
    public GalleryModel fetchGuestMedia(int pageSize, int encounterPageSize, @NotNull PhotoPassFilterOptions filterOptions) {
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        return guestMediaRequest(pageSize, encounterPageSize, filterOptions);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public GalleryApiClient m176noCache() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public GalleryApiClient m177preload() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }
}
