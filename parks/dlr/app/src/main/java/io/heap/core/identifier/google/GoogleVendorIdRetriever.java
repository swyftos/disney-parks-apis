package io.heap.core.identifier.google;

import android.content.Context;
import cm0.b;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Tasks;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import io.heap.core.identifier.VendorIdRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lio/heap/core/identifier/google/GoogleVendorIdRetriever;", "Lio/heap/core/identifier/VendorIdRetriever;", "()V", "getVendorId", Utils.Str.EMPTY_STRING, "context", "Landroid/content/Context;", "vendor-id-google_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class GoogleVendorIdRetriever implements VendorIdRetriever {
    @Override // io.heap.core.identifier.VendorIdRetriever
    @Nullable
    public String getVendorId(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppSetIdClient client = AppSet.getClient(context.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(client, "getClient(context.applicationContext)");
        try {
            Object objAwait = Tasks.await(client.getAppSetIdInfo());
            Intrinsics.checkNotNullExpressionValue(objAwait, "{\n            Tasks.awai…t.appSetIdInfo)\n        }");
            AppSetIdInfo appSetIdInfo = (AppSetIdInfo) objAwait;
            if (appSetIdInfo.getScope() == 2) {
                b.f(b.a, "Vendor (App Set) ID found with developer-level scope.", null, null, 6, null);
            } else {
                b.h(b.a, "Vendor (App Set) ID found with app-level scope.", null, null, 6, null);
            }
            return appSetIdInfo.getId();
        } catch (Exception e) {
            b.h(b.a, "Failed to retrieve vendor (App Set) ID. Returning null.", null, e, 2, null);
            return null;
        }
    }
}
