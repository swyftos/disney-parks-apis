package com.disney.wdpro.photopasslib.ui.dashboard;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.photopass.services.apiclient.GalleryApiClient;
import com.disney.wdpro.photopass.services.apiclient.PreviewWallApiClient;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.model.Encounter;
import com.disney.wdpro.photopass.services.model.MediaData;
import com.disney.wdpro.photopass.services.model.MediaItem;
import com.disney.wdpro.photopass.services.model.PreviewWall;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import com.disney.wdpro.photopasscommons.ext.e;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassDashboardCard;
import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassVPWBadge;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.ARPlusPreviewAnalytics;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.util.FaceDetectionHelper;
import com.squareup.picasso.MemoryPolicy;
import com.squareup.picasso.Picasso;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\f\u0010\u001a\u001a\u00020\u0017*\u00020\u001bH\u0002J\f\u0010\u001c\u001a\u00020\u0017*\u00020\u001bH\u0002J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010\"\u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManagerImpl;", "Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManager;", "galleryApiClient", "Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClient;", "previewWallApiClient", "Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClient;", "servicesConfig", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "photoPassFormatHelper", "Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "photoPassSecretConfig", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "context", "Landroid/content/Context;", "<init>", "(Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClient;Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClient;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;Landroid/content/Context;)V", "fetchPhotoPassDashboardCard", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassDashboardCard;", "fetchPhotoPassVPWBadge", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassVPWBadge;", "fetchCroppedPhotoPassDashboardImage", "", "cardUrlImage", "getFirstGalleryMedia", "getCaptureDateFormatted", "Lcom/disney/wdpro/photopass/services/model/MediaItem;", "getMediaTypeUrl", "getVPWQuantityCopy", "photoCount", "", "getFaceCroppedCardImage", "Landroid/graphics/Bitmap;", "bitmap", "blurBitmap", "", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassDashboardManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassDashboardManagerImpl.kt\ncom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1869#2,2:176\n1#3:178\n*S KotlinDebug\n*F\n+ 1 PhotoPassDashboardManagerImpl.kt\ncom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManagerImpl\n*L\n66#1:176,2\n*E\n"})
public final class PhotoPassDashboardManagerImpl implements PhotoPassDashboardManager {
    public static final int DASHBOARD_BITMAP_HEIGHT = 300;
    public static final float DASHBOARD_BLUR_RADIUS = 8.0f;
    public static final int DASHBOARD_PORTRAIT_WIDTH = 900;

    @NotNull
    private final Context context;

    @NotNull
    private GalleryApiClient galleryApiClient;

    @NotNull
    private final PhotoPassFormatHelper photoPassFormatHelper;

    @NotNull
    private final PhotoPassSecretConfig photoPassSecretConfig;

    @NotNull
    private PreviewWallApiClient previewWallApiClient;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private PhotoPassServicesConfig servicesConfig;
    public static final int $stable = 8;

    @Inject
    public PhotoPassDashboardManagerImpl(@NotNull GalleryApiClient galleryApiClient, @NotNull PreviewWallApiClient previewWallApiClient, @NotNull PhotoPassServicesConfig photoPassServicesConfig, @NotNull PhotoPassFormatHelper photoPassFormatHelper, @NotNull RemoteConfiguration remoteConfiguration, @NotNull PhotoPassSecretConfig photoPassSecretConfig, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(galleryApiClient, "galleryApiClient");
        Intrinsics.checkNotNullParameter(previewWallApiClient, "previewWallApiClient");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "servicesConfig");
        Intrinsics.checkNotNullParameter(photoPassFormatHelper, "photoPassFormatHelper");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "photoPassSecretConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        this.galleryApiClient = galleryApiClient;
        this.previewWallApiClient = previewWallApiClient;
        this.servicesConfig = photoPassServicesConfig;
        this.photoPassFormatHelper = photoPassFormatHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.photoPassSecretConfig = photoPassSecretConfig;
        this.context = context;
    }

    private final void blurBitmap(Bitmap bitmap) {
        RenderScript renderScriptCreate = RenderScript.create(this.context);
        Intrinsics.checkNotNullExpressionValue(renderScriptCreate, "create(...)");
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
        Intrinsics.checkNotNullExpressionValue(allocationCreateFromBitmap, "createFromBitmap(...)");
        Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        Intrinsics.checkNotNullExpressionValue(scriptIntrinsicBlurCreate, "create(...)");
        scriptIntrinsicBlurCreate.setRadius(8.0f);
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        allocationCreateTyped.copyTo(bitmap);
    }

    private final String getCaptureDateFormatted(MediaItem mediaItem) {
        PhotoPassFormatHelper photoPassFormatHelper = this.photoPassFormatHelper;
        Date captureDate = mediaItem.getCaptureDate();
        if (captureDate == null) {
            captureDate = new Date();
        }
        return photoPassFormatHelper.applyDisplayDateFormat(captureDate);
    }

    private final Bitmap getFaceCroppedCardImage(Bitmap bitmap) {
        return new FaceDetectionHelper().getCroppedThumbnailWithFaces(bitmap, new FaceDetectionHelper().findTotalFaceCenter(bitmap, this.context), 2);
    }

    private final PhotoPassDashboardCard getFirstGalleryMedia() {
        Object next;
        List encounters = this.galleryApiClient.fetchDashboardMedia(1, -1, PhotoPassExtensionsUtils.dashboardFilterOptions(this.servicesConfig.getParkAffiliation())).getEncounters();
        if (!encounters.isEmpty()) {
            Encounter encounter = (Encounter) CollectionsKt.first(encounters);
            if (!encounter.getMediaList().isEmpty()) {
                Iterator it = encounter.getMediaList().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((MediaItem) next).getMediaType(), "PICTURE"));
                MediaItem mediaItem = (MediaItem) next;
                if (mediaItem == null) {
                    mediaItem = (MediaItem) CollectionsKt.first(encounter.getMediaList());
                }
                return new PhotoPassDashboardCard(encounter.getEncounterName(), getCaptureDateFormatted(mediaItem), getMediaTypeUrl(mediaItem), mediaItem.getMediaType(), mediaItem.getGuestEntitledToMedia());
            }
        }
        return new PhotoPassDashboardCard(null, null, null, null, false, 31, null);
    }

    private final String getMediaTypeUrl(MediaItem mediaItem) {
        String uri;
        String uri2;
        if (Intrinsics.areEqual(mediaItem.getMediaType(), ARPlusPreviewAnalytics.CAPTURE_TYPE_AR_PLUS_VIDEO)) {
            MediaData artCardMedium = mediaItem.getArtCardMedium();
            return (artCardMedium == null || (uri2 = artCardMedium.getUri()) == null) ? "" : uri2;
        }
        MediaData mediaMedium = mediaItem.getMediaMedium();
        return (mediaMedium == null || (uri = mediaMedium.getUri()) == null) ? "" : uri;
    }

    private final String getVPWQuantityCopy(int photoCount) {
        if (photoCount == 0) {
            return "";
        }
        return (1 > photoCount || photoCount >= 10) ? PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getResources().getString(R.string.apw_banner_badge_copy_10_or_more)) : String.valueOf(photoCount);
    }

    @Override // com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManager
    @NotNull
    public String fetchCroppedPhotoPassDashboardImage(@NotNull String cardUrlImage) {
        Intrinsics.checkNotNullParameter(cardUrlImage, "cardUrlImage");
        Bitmap bitmap = Picasso.get().load(cardUrlImage).memoryPolicy(MemoryPolicy.NO_STORE, new MemoryPolicy[0]).get();
        String mediaType = getFirstGalleryMedia().getMediaType();
        if (Intrinsics.areEqual(mediaType, ARPlusPreviewAnalytics.CAPTURE_TYPE_AR_PLUS_VIDEO)) {
            Intrinsics.checkNotNull(bitmap);
            return e.a(bitmap);
        }
        Intrinsics.checkNotNull(bitmap);
        Bitmap faceCroppedCardImage = getFaceCroppedCardImage(bitmap);
        if (bitmap.getWidth() >= 900 || !Intrinsics.areEqual(mediaType, "PICTURE")) {
            return e.a(faceCroppedCardImage);
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(faceCroppedCardImage, faceCroppedCardImage.getWidth() / 2, faceCroppedCardImage.getHeight() / 2, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        int width = faceCroppedCardImage.getWidth();
        Bitmap.Config config = faceCroppedCardImage.getConfig();
        Intrinsics.checkNotNull(config);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, DASHBOARD_BITMAP_HEIGHT, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        blurBitmap(faceCroppedCardImage);
        canvas.drawColor(PhotoPassExtensionsUtils.QR_DEFAULT_FILLED_COLOR);
        canvas.drawBitmap(faceCroppedCardImage, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmapCreateScaledBitmap, faceCroppedCardImage.getWidth() / 4, 0.0f, (Paint) null);
        bitmap.recycle();
        bitmapCreateScaledBitmap.recycle();
        faceCroppedCardImage.recycle();
        return e.a(bitmapCreateBitmap);
    }

    @Override // com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManager
    @NotNull
    public PhotoPassDashboardCard fetchPhotoPassDashboardCard() {
        return getFirstGalleryMedia();
    }

    @Override // com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManager
    @NotNull
    public PhotoPassVPWBadge fetchPhotoPassVPWBadge() {
        if (PhotoPassExtensionsUtils.isVPWEnabled(this.photoPassSecretConfig, this.remoteConfiguration) && this.servicesConfig.getParkAffiliation() == PhotoPassPark.WDW) {
            List listFetchPreviewWall = this.previewWallApiClient.fetchPreviewWall();
            Iterator it = listFetchPreviewWall.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((PreviewWall) it.next()).getPreviewWallMedia().size();
            }
            if (size > 0) {
                String vPWQuantityCopy = getVPWQuantityCopy(size);
                return new PhotoPassVPWBadge(size, vPWQuantityCopy, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getResources().getQuantityString(R.plurals.apw_banner_dashboard_copy_plurals, size)), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(this.context.getResources().getQuantityString(R.plurals.apw_more_screen_copy_plurals, size), vPWQuantityCopy), ((PreviewWall) listFetchPreviewWall.get(0)).getStockImageUri());
            }
        }
        return new PhotoPassVPWBadge(0, null, null, null, null, 31, null);
    }
}
