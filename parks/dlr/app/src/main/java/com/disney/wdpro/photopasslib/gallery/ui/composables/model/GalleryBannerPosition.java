package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;", "", "<init>", "(Ljava/lang/String;I)V", "TOP_LEFT", "TOP_CENTER", "TOP_RIGHT", "BOTTOM_LEFT", "BOTTOM_CENTER", "BOTTOM_RIGHT", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum GalleryBannerPosition {
    TOP_LEFT,
    TOP_CENTER,
    TOP_RIGHT,
    BOTTOM_LEFT,
    BOTTOM_CENTER,
    BOTTOM_RIGHT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition$Companion;", "", "<init>", "()V", "from", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;", "value", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @NotNull
        public final GalleryBannerPosition from(@Nullable String value) {
            if (value != null) {
                switch (value.hashCode()) {
                    case -1682792238:
                        if (value.equals("bottomLeft")) {
                            return GalleryBannerPosition.BOTTOM_LEFT;
                        }
                        break;
                    case -1140120836:
                        if (value.equals("topLeft")) {
                            return GalleryBannerPosition.TOP_LEFT;
                        }
                        break;
                    case -978346553:
                        if (value.equals("topRight")) {
                            return GalleryBannerPosition.TOP_RIGHT;
                        }
                        break;
                    case -696883702:
                        if (value.equals("topCenter")) {
                            return GalleryBannerPosition.TOP_CENTER;
                        }
                        break;
                    case -621290831:
                        if (value.equals("bottomRight")) {
                            return GalleryBannerPosition.BOTTOM_RIGHT;
                        }
                        break;
                    case 1781909088:
                        if (value.equals("bottomCenter")) {
                            return GalleryBannerPosition.BOTTOM_CENTER;
                        }
                        break;
                }
            }
            return GalleryBannerPosition.TOP_LEFT;
        }

        private Companion() {
        }
    }

    @NotNull
    public static EnumEntries<GalleryBannerPosition> getEntries() {
        return $ENTRIES;
    }
}
