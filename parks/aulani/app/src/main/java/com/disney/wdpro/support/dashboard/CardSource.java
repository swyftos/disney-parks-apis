package com.disney.wdpro.support.dashboard;

import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardSource.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardSource;", "", "getMinAppVersion", "", "newConstraints", "Lcom/disney/wdpro/support/dashboard/Constraints;", "onRefreshRequested", "", "writer", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "onStopRefresh", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface CardSource {
    String getMinAppVersion(Constraints newConstraints);

    void onRefreshRequested(CardsWriter writer, Constraints newConstraints);

    void onStopRefresh();

    /* JADX INFO: compiled from: CardSource.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void onStopRefresh(CardSource cardSource) {
        }

        public static String getMinAppVersion(CardSource cardSource, Constraints constraints) {
            Intrinsics.checkNotNullParameter(constraints, "newConstraints");
            return SessionDescription.SUPPORTED_SDP_VERSION;
        }
    }
}
