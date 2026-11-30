package com.disney.wdpro.photopasslib.ui.cells.storybookbanner;

import com.disney.wdpro.photopass.services.dto.CBGalleryBanner;
import com.disney.wdpro.photopass.services.dto.CBPhotopassBanners;
import com.disney.wdpro.photopass.services.model.PhotopassGalleryBannerType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"}, d2 = {"getDocumentContent", "Lcom/disney/wdpro/photopasslib/ui/cells/storybookbanner/GalleryBanner;", "Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType;", "bannersContent", "Lcom/disney/wdpro/photopass/services/dto/CBPhotopassBanners;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGalleryBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryBanner.kt\ncom/disney/wdpro/photopasslib/ui/cells/storybookbanner/GalleryBannerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
public final class GalleryBannerKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotopassGalleryBannerType.values().length];
            try {
                iArr[PhotopassGalleryBannerType.AP_ADD_ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotopassGalleryBannerType.EZPRINTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotopassGalleryBannerType.ACTIVATION_GUIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PhotopassGalleryBannerType.MEMORY_MAKER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public static final GalleryBanner getDocumentContent(@NotNull PhotopassGalleryBannerType photopassGalleryBannerType, @Nullable CBPhotopassBanners cBPhotopassBanners) throws NoWhenBranchMatchedException {
        CBGalleryBanner apAddOn;
        CBGalleryBanner ezprints;
        CBGalleryBanner activationGuidance;
        CBGalleryBanner memoryMaker;
        Intrinsics.checkNotNullParameter(photopassGalleryBannerType, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[photopassGalleryBannerType.ordinal()];
        if (i == 1) {
            if (cBPhotopassBanners == null || (apAddOn = cBPhotopassBanners.getApAddOn()) == null) {
                return null;
            }
            return new GalleryBanner(apAddOn);
        }
        if (i == 2) {
            if (cBPhotopassBanners == null || (ezprints = cBPhotopassBanners.getEzprints()) == null) {
                return null;
            }
            return new GalleryBanner(ezprints);
        }
        if (i == 3) {
            if (cBPhotopassBanners == null || (activationGuidance = cBPhotopassBanners.getActivationGuidance()) == null) {
                return null;
            }
            return new GalleryBanner(activationGuidance);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (cBPhotopassBanners == null || (memoryMaker = cBPhotopassBanners.getMemoryMaker()) == null) {
            return null;
        }
        return new GalleryBanner(memoryMaker);
    }
}
