package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "AP_ADD_ON", "EZPRINTS", "ACTIVATION_GUIDE", "MEMORY_MAKER", "Companion", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public enum PhotopassGalleryBannerType {
    AP_ADD_ON("ap-add-on"),
    EZPRINTS("ezprints"),
    ACTIVATION_GUIDE("activation-guidance"),
    MEMORY_MAKER("memory-maker");


    @NotNull
    private final String id;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType$Companion;", "", "<init>", "()V", "fromId", "Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType;", "id", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    @SourceDebugExtension({"SMAP\nGalleryModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryModel.kt\ncom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,85:1\n1227#2,2:86\n*S KotlinDebug\n*F\n+ 1 GalleryModel.kt\ncom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType$Companion\n*L\n81#1:86,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PhotopassGalleryBannerType fromId(@NotNull String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            for (PhotopassGalleryBannerType photopassGalleryBannerType : PhotopassGalleryBannerType.values()) {
                if (Intrinsics.areEqual(photopassGalleryBannerType.id, id)) {
                    return photopassGalleryBannerType;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }

        private Companion() {
        }
    }

    PhotopassGalleryBannerType(String str) {
        this.id = str;
    }

    @NotNull
    public static EnumEntries<PhotopassGalleryBannerType> getEntries() {
        return $ENTRIES;
    }
}
