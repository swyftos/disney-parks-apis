package io.heap.core.identifier.google;

import android.content.Context;
import cm0.b;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import io.heap.core.identifier.AdvertiserIdRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lio/heap/core/identifier/google/GoogleAdvertiserIdRetriever;", "Lio/heap/core/identifier/AdvertiserIdRetriever;", "<init>", "()V", "Landroid/content/Context;", "context", Utils.Str.EMPTY_STRING, "getAdvertiserId", "(Landroid/content/Context;)Ljava/lang/String;", "a", "ad-id-google_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class GoogleAdvertiserIdRetriever implements AdvertiserIdRetriever {
    @Override // io.heap.core.identifier.AdvertiserIdRetriever
    @Nullable
    public String getAdvertiserId(@NotNull Context context) {
        String id;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            id = AdvertisingIdClient.getAdvertisingIdInfo(context).getId();
        } catch (Exception e) {
            b.h(b.a, "Failed to retrieve advertiser ID. Returning null.", null, e, 2, null);
            id = null;
        }
        if (Intrinsics.areEqual(id, "00000000-0000-0000-0000-000000000000")) {
            b.b(b.a, "Ad ID is 00000000-0000-0000-0000-000000000000. This happens on API level 33 when the com.google.android.gms.permission.AD_ID permission is not declared. It is also possible the user has set limitAdTrackingEnabled to true.", null, null, 6, null);
        }
        return id;
    }
}
