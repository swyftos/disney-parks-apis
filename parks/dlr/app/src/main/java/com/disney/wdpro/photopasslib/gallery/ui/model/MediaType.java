package com.disney.wdpro.photopasslib.gallery.ui.model;

import com.disney.wdpro.photopasslib.ui.util.ARPlusPreviewAnalytics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", "", "<init>", "(Ljava/lang/String;I)V", "PICTURE", ARPlusPreviewAnalytics.CAPTURE_TYPE_AR_PLUS_VIDEO, "INVALID", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum MediaType {
    PICTURE,
    VIDEO,
    INVALID;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType$Companion;", "", "<init>", "()V", "getType", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", "type", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MediaType getType(@NotNull String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (Intrinsics.areEqual(type, "PICTURE")) {
                return MediaType.PICTURE;
            }
            return Intrinsics.areEqual(type, ARPlusPreviewAnalytics.CAPTURE_TYPE_AR_PLUS_VIDEO) ? MediaType.VIDEO : MediaType.INVALID;
        }

        private Companion() {
        }
    }

    @NotNull
    public static EnumEntries<MediaType> getEntries() {
        return $ENTRIES;
    }
}
