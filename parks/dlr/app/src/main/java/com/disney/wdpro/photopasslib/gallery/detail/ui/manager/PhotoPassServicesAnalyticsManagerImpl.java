package com.disney.wdpro.photopasslib.gallery.detail.ui.manager;

import com.disney.wdpro.httpclient.y;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.p;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Future;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/manager/PhotoPassServicesAnalyticsManagerImpl;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/manager/PhotoPassServicesAnalyticsManager;", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "<init>", "(Lcom/disney/wdpro/httpclient/y;)V", "", "analyticsUri", "Ljava/util/concurrent/Future;", "", "sendMediumResolutionDownloadAnalytics", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/httpclient/y;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassServicesAnalyticsManagerImpl implements PhotoPassServicesAnalyticsManager {
    public static final int $stable = 8;

    @NotNull
    private final y httpApiClient;

    @Inject
    public PhotoPassServicesAnalyticsManagerImpl(@NotNull y yVar) {
        Intrinsics.checkNotNullParameter(yVar, "httpApiClient");
        this.httpApiClient = yVar;
    }

    @Override // com.disney.wdpro.photopasslib.gallery.detail.ui.manager.PhotoPassServicesAnalyticsManager
    @NotNull
    public Future<Unit> sendMediumResolutionDownloadAnalytics(@NotNull String analyticsUri) {
        Intrinsics.checkNotNullParameter(analyticsUri, "analyticsUri");
        try {
            y.a.d(this.httpApiClient.c(analyticsUri, Unit.class), (List) null, 1, (Object) null).i();
            p pVarE = i.e(Unit.INSTANCE);
            Intrinsics.checkNotNull(pVarE);
            return pVarE;
        } catch (IOException e) {
            p pVarD = i.d(e);
            Intrinsics.checkNotNull(pVarD);
            return pVarD;
        }
    }
}
