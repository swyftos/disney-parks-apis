package com.disney.wdpro.photopasslib.ui.pushNotification;

import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000f\u001a\u00020\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/pushNotification/PushPhotoPassContent;", "Ljava/io/Serializable;", "<init>", "()V", "encounterId", "", "getEncounterId", "()Ljava/lang/String;", PhotoPassNewRelic.DownloadMetrics.MEDIA_ID, "getMediaId", PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID, "getGuestMediaId", "imageURL", "openDetailScreen", "", "hasToOpenDetailScreen", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PushPhotoPassContent implements Serializable {
    public static final int $stable = 0;

    @Nullable
    private final String encounterId;

    @Nullable
    private final String guestMediaId;

    @Nullable
    private final String imageURL;

    @Nullable
    private final String mediaId;
    private final boolean openDetailScreen;

    @Nullable
    public final String getEncounterId() {
        return this.encounterId;
    }

    @Nullable
    public final String getGuestMediaId() {
        return this.guestMediaId;
    }

    @Nullable
    public final String getMediaId() {
        return this.mediaId;
    }

    /* JADX INFO: renamed from: hasToOpenDetailScreen, reason: from getter */
    public final boolean getOpenDetailScreen() {
        return this.openDetailScreen;
    }
}
