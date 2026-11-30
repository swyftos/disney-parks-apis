package com.disney.wdpro.photopasslib.gallery.manager;

import com.disney.wdpro.photopass.services.apiclient.GalleryApiClient;
import com.disney.wdpro.photopass.services.configuration.PhotoPassFilterOptions;
import com.disney.wdpro.photopass.services.model.Encounter;
import com.disney.wdpro.photopass.services.model.GalleryModel;
import com.disney.wdpro.photopass.services.model.MediaData;
import com.disney.wdpro.photopass.services.model.MediaItem;
import com.disney.wdpro.photopass.services.model.MetadataInfo;
import com.disney.wdpro.photopass.services.model.filter.PhotoPassFilterLocation;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.gallery.business.PhotoPassGalleryInAppFiltering;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryDataHolder;
import com.disney.wdpro.photopasslib.gallery.ui.filter.model.PhotoPassFilterSort;
import com.disney.wdpro.photopasslib.gallery.ui.model.EncounterUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.GalleryUIModel;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import com.disney.wdpro.photopasslib.gallery.ui.model.MetadataUI;
import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J5\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010'J#\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00170(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00170(2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u00101R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u00102R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManagerImpl;", "Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManager;", "Lcom/disney/wdpro/photopasslib/gallery/business/PhotoPassGalleryInAppFiltering;", "Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClient;", "galleryApiClient", "Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "formatHelper", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "galleryDataHolder", "<init>", "(Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClient;Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;)V", "Lcom/disney/wdpro/photopass/services/model/Encounter;", "encounter", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/EncounterUI;", "transformToUI", "(Lcom/disney/wdpro/photopass/services/model/Encounter;)Lcom/disney/wdpro/photopasslib/gallery/ui/model/EncounterUI;", "Lcom/disney/wdpro/photopass/services/model/MediaItem;", "media", "", "name", "park", "encounterId", "attractionId", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "transformMediaItemToUI", "(Lcom/disney/wdpro/photopass/services/model/MediaItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "", "pageSize", "encounterPageSize", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;", "filterOptions", "Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;", "cacheAction", "Lcom/disney/wdpro/photopass/services/model/GalleryModel;", "guestMediaRequest", "(IILcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Lcom/disney/wdpro/photopass/services/model/GalleryModel;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/GalleryUIModel;", "fetchGuestMedia", "(IILcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Lcom/disney/wdpro/photopasscommons/ext/m;", "", "Lcom/disney/wdpro/photopass/services/model/filter/PhotoPassFilterLocation;", "locationsSelected", "filterByLocations", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/photopasslib/gallery/ui/filter/model/PhotoPassFilterSort;", "sort", "sortMedias", "(Lcom/disney/wdpro/photopasslib/gallery/ui/filter/model/PhotoPassFilterSort;)Ljava/util/List;", "Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClient;", "Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGalleryManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryManagerImpl.kt\ncom/disney/wdpro/photopasslib/gallery/manager/GalleryManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1563#2:162\n1634#2,3:163\n1869#2,2:166\n1563#2:168\n1634#2,3:169\n774#2:173\n865#2:174\n1761#2,3:175\n866#2:178\n1#3:172\n*S KotlinDebug\n*F\n+ 1 GalleryManagerImpl.kt\ncom/disney/wdpro/photopasslib/gallery/manager/GalleryManagerImpl\n*L\n49#1:162\n49#1:163,3\n50#1:166,2\n74#1:168\n74#1:169,3\n138#1:173\n138#1:174\n139#1:175,3\n138#1:178\n*E\n"})
public final class GalleryManagerImpl implements GalleryManager, PhotoPassGalleryInAppFiltering {
    public static final int $stable = 8;

    @NotNull
    private PhotoPassFormatHelper formatHelper;

    @NotNull
    private GalleryApiClient galleryApiClient;

    @NotNull
    private GalleryDataHolder galleryDataHolder;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
            int[] iArr2 = new int[PhotoPassFilterSort.values().length];
            try {
                iArr2[PhotoPassFilterSort.NEWEST_FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PhotoPassFilterSort.OLDEST_FIRST.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public GalleryManagerImpl(@NotNull GalleryApiClient galleryApiClient, @NotNull PhotoPassFormatHelper photoPassFormatHelper, @NotNull GalleryDataHolder galleryDataHolder) {
        Intrinsics.checkNotNullParameter(galleryApiClient, "galleryApiClient");
        Intrinsics.checkNotNullParameter(photoPassFormatHelper, "formatHelper");
        Intrinsics.checkNotNullParameter(galleryDataHolder, "galleryDataHolder");
        this.galleryApiClient = galleryApiClient;
        this.formatHelper = photoPassFormatHelper;
        this.galleryDataHolder = galleryDataHolder;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final GalleryModel guestMediaRequest(int pageSize, int encounterPageSize, PhotoPassFilterOptions filterOptions, PhotoPassCacheRequestAction cacheAction) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[cacheAction.ordinal()];
        if (i == 1) {
            return ((GalleryApiClient) this.galleryApiClient.noCache()).fetchGuestMedia(pageSize, encounterPageSize, filterOptions);
        }
        if (i == 2) {
            return this.galleryApiClient.fetchGuestMedia(pageSize, encounterPageSize, filterOptions);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final MediaItemUI transformMediaItemToUI(MediaItem media, String name, String park, String encounterId, String attractionId) {
        String analyticsUri;
        String uri;
        String uri2;
        String uri3;
        String uri4;
        Date captureDate = media.getCaptureDate();
        if (captureDate == null) {
            captureDate = new Date();
        }
        Date expirationDate = media.getExpirationDate();
        if (expirationDate == null) {
            expirationDate = new Date();
        }
        String mediaId = media.getMediaId();
        String guestMediaId = media.getGuestMediaId();
        String mediaCategory = media.getMediaCategory();
        MediaData mediaThumb = media.getMediaThumb();
        String str = (mediaThumb == null || (uri4 = mediaThumb.getUri()) == null) ? "" : uri4;
        MediaData mediaMedium = media.getMediaMedium();
        String str2 = (mediaMedium == null || (uri3 = mediaMedium.getUri()) == null) ? "" : uri3;
        MediaData mediaBase = media.getMediaBase();
        String str3 = (mediaBase == null || (uri2 = mediaBase.getUri()) == null) ? "" : uri2;
        MediaData mediaMedium2 = media.getMediaMedium();
        int width = mediaMedium2 != null ? mediaMedium2.getWidth() : 0;
        MediaData mediaMedium3 = media.getMediaMedium();
        int height = mediaMedium3 != null ? mediaMedium3.getHeight() : 0;
        MediaData artCardMedium = media.getArtCardMedium();
        int width2 = artCardMedium != null ? artCardMedium.getWidth() : 0;
        MediaData artCardMedium2 = media.getArtCardMedium();
        int height2 = artCardMedium2 != null ? artCardMedium2.getHeight() : 0;
        MediaData artCardMedium3 = media.getArtCardMedium();
        String str4 = (artCardMedium3 == null || (uri = artCardMedium3.getUri()) == null) ? "" : uri;
        MediaType type = MediaType.INSTANCE.getType(media.getMediaType());
        String mimeType = media.getMimeType();
        String str5 = mimeType == null ? "" : mimeType;
        String strApplyDisplayDateFormat = this.formatHelper.applyDisplayDateFormat(captureDate);
        String strApplyDisplayDateTimeFormat = this.formatHelper.applyDisplayDateTimeFormat(captureDate);
        String strApplyDisplayDateFormat2 = this.formatHelper.applyDisplayDateFormat(expirationDate);
        MediaData mediaMedium4 = media.getMediaMedium();
        return new MediaItemUI(name, encounterId, attractionId, park, mediaId, guestMediaId, mediaCategory, str, str2, str3, width, height, width2, height2, str4, type, str5, captureDate, expirationDate, strApplyDisplayDateFormat, strApplyDisplayDateTimeFormat, strApplyDisplayDateFormat2, (mediaMedium4 == null || (analyticsUri = mediaMedium4.getAnalyticsUri()) == null) ? "" : analyticsUri, media.getGuestEntitledToMedia());
    }

    private final EncounterUI transformToUI(Encounter encounter) {
        String encounterName = encounter.getEncounterName();
        String park = encounter.getPark();
        String resort = encounter.getResort();
        String encounterId = encounter.getEncounterId();
        List mediaList = encounter.getMediaList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(mediaList, 10));
        Iterator it = mediaList.iterator();
        while (it.hasNext()) {
            GalleryManagerImpl galleryManagerImpl = this;
            arrayList.add(galleryManagerImpl.transformMediaItemToUI((MediaItem) it.next(), encounter.getEncounterName(), encounter.getPark(), encounter.getEncounterId(), encounter.getAttractionId()));
            this = galleryManagerImpl;
        }
        return new EncounterUI(encounterName, park, resort, encounterId, arrayList);
    }

    @Override // com.disney.wdpro.photopasslib.gallery.manager.GalleryManager
    @NotNull
    public m<GalleryUIModel> fetchGuestMedia(int pageSize, int encounterPageSize, @NotNull PhotoPassFilterOptions filterOptions, @NotNull PhotoPassCacheRequestAction cacheAction) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        Intrinsics.checkNotNullParameter(cacheAction, "cacheAction");
        try {
            ArrayList arrayList = new ArrayList();
            GalleryModel galleryModelGuestMediaRequest = guestMediaRequest(pageSize, encounterPageSize, filterOptions, cacheAction);
            List encounters = galleryModelGuestMediaRequest.getEncounters();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(encounters, 10));
            Iterator it = encounters.iterator();
            while (it.hasNext()) {
                arrayList2.add(transformToUI((Encounter) it.next()));
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.addAll(((EncounterUI) it2.next()).getMediaUIList());
            }
            this.galleryDataHolder.setMediaItemListHolder(arrayList);
            MetadataInfo metadataInfo = galleryModelGuestMediaRequest.getMetadataInfo();
            if (metadataInfo == null || (listEmptyList = metadataInfo.getParks()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new m.c(new GalleryUIModel(arrayList2, arrayList, new MetadataUI(listEmptyList), galleryModelGuestMediaRequest.getBannerType()));
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }

    @Override // com.disney.wdpro.photopasslib.gallery.business.PhotoPassGalleryInAppFiltering
    @NotNull
    public List<MediaItemUI> filterByLocations(@NotNull List<PhotoPassFilterLocation> locationsSelected) {
        Object next;
        Intrinsics.checkNotNullParameter(locationsSelected, "locationsSelected");
        if (!locationsSelected.isEmpty()) {
            List<PhotoPassFilterLocation> list = locationsSelected;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                PhotoPassFilterLocation photoPassFilterLocation = (PhotoPassFilterLocation) next;
                if (Intrinsics.areEqual(photoPassFilterLocation.getId(), PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION().getId()) && photoPassFilterLocation.isSelected()) {
                    break;
                }
            }
            if (next == null) {
                List<MediaItemUI> mediaItemListHolder = this.galleryDataHolder.getMediaItemListHolder();
                ArrayList arrayList = new ArrayList();
                for (Object obj : mediaItemListHolder) {
                    MediaItemUI mediaItemUI = (MediaItemUI) obj;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(((PhotoPassFilterLocation) it2.next()).getId(), mediaItemUI.getPark())) {
                                arrayList.add(obj);
                                break;
                            }
                        }
                    }
                }
                this.galleryDataHolder.setMediaItemFilteredListHolder(arrayList);
                return arrayList;
            }
        }
        GalleryDataHolder galleryDataHolder = this.galleryDataHolder;
        galleryDataHolder.setMediaItemFilteredListHolder(galleryDataHolder.getMediaItemListHolder());
        return this.galleryDataHolder.getMediaItemListHolder();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.photopasslib.gallery.business.PhotoPassGalleryInAppFiltering
    @NotNull
    public List<MediaItemUI> sortMedias(@NotNull PhotoPassFilterSort sort) throws NoWhenBranchMatchedException {
        List<MediaItemUI> listSortedWith;
        Intrinsics.checkNotNullParameter(sort, "sort");
        int i = WhenMappings.$EnumSwitchMapping$1[sort.ordinal()];
        if (i == 1) {
            List<MediaItemUI> mediaItemFilteredListHolder = this.galleryDataHolder.getMediaItemFilteredListHolder();
            final Comparator comparator = new Comparator() { // from class: com.disney.wdpro.photopasslib.gallery.manager.GalleryManagerImpl$sortMedias$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((MediaItemUI) t2).getCaptureDate(), ((MediaItemUI) t).getCaptureDate());
                }
            };
            listSortedWith = CollectionsKt.sortedWith(mediaItemFilteredListHolder, new Comparator() { // from class: com.disney.wdpro.photopasslib.gallery.manager.GalleryManagerImpl$sortMedias$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((MediaItemUI) t).getGuestMediaId(), ((MediaItemUI) t2).getGuestMediaId());
                }
            });
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            List<MediaItemUI> mediaItemFilteredListHolder2 = this.galleryDataHolder.getMediaItemFilteredListHolder();
            final Comparator comparator2 = new Comparator() { // from class: com.disney.wdpro.photopasslib.gallery.manager.GalleryManagerImpl$sortMedias$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((MediaItemUI) t).getCaptureDate(), ((MediaItemUI) t2).getCaptureDate());
                }
            };
            listSortedWith = CollectionsKt.sortedWith(mediaItemFilteredListHolder2, new Comparator() { // from class: com.disney.wdpro.photopasslib.gallery.manager.GalleryManagerImpl$sortMedias$$inlined$thenBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator2.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((MediaItemUI) t).getGuestMediaId(), ((MediaItemUI) t2).getGuestMediaId());
                }
            });
        }
        this.galleryDataHolder.setMediaItemFilteredListHolder(listSortedWith);
        return listSortedWith;
    }
}
