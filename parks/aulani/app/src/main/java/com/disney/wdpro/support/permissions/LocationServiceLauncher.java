package com.disney.wdpro.support.permissions;

import android.content.Context;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import com.disney.wdpro.commons.permissions.ResultLauncher;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationServiceLauncher.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/permissions/LocationServiceLauncher;", "Lcom/disney/wdpro/commons/permissions/ResultLauncher;", "locationServiceLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/IntentSenderRequest;", "getLocationServiceLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface LocationServiceLauncher extends ResultLauncher {
    ActivityResultLauncher<IntentSenderRequest> getLocationServiceLauncher();

    /* JADX INFO: compiled from: LocationServiceLauncher.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static Context asContext(LocationServiceLauncher locationServiceLauncher) {
            return ResultLauncher.DefaultImpls.asContext(locationServiceLauncher);
        }
    }
}
