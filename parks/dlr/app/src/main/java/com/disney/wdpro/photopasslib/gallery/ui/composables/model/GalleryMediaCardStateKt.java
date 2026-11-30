package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"toGalleryMediaCardState", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryMediaCardState;", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "imageNumber", "", "totalImages", "accessibilityFormat", "", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class GalleryMediaCardStateKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaType.values().length];
            try {
                iArr[MediaType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final GalleryMediaCardState toGalleryMediaCardState(@NotNull MediaItemUI mediaItemUI, int i, int i2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(mediaItemUI, "<this>");
        Intrinsics.checkNotNullParameter(str, "accessibilityFormat");
        MediaType mediaType = mediaItemUI.getMediaType();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        Pair pair = iArr[mediaType.ordinal()] == 1 ? TuplesKt.to(Integer.valueOf(mediaItemUI.getArtCardMediumWidth()), Integer.valueOf(mediaItemUI.getArtCardMediumHeight())) : TuplesKt.to(Integer.valueOf(mediaItemUI.getMediaMediumWidth()), Integer.valueOf(mediaItemUI.getMediaMediumHeight()));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        String videoThumbnailUrl = iArr[mediaItemUI.getMediaType().ordinal()] == 1 ? mediaItemUI.getVideoThumbnailUrl() : mediaItemUI.getMediaMediumUrl();
        float f = (iIntValue <= 0 || iIntValue2 <= 0) ? 1.0f : iIntValue / iIntValue2;
        String guestMediaId = mediaItemUI.getGuestMediaId();
        MediaType mediaType2 = mediaItemUI.getMediaType();
        boolean guestEntitledToMedia = mediaItemUI.getGuestEntitledToMedia();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(str, Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), mediaItemUI.getPark()}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return new GalleryMediaCardState(guestMediaId, mediaType2, videoThumbnailUrl, f, guestEntitledToMedia, str2);
    }
}
