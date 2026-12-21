package com.go.disney.disneycruise.app;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoOpShipNetworkErrorAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J \u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/app/NoOpShipNetworkErrorAnalytics;", "Lcom/go/disney/disneycruise/app/ShipNetworkErrorAnalytics;", "<init>", "()V", "trackWrongShipNetworkScreen", "", "title", "", "message", "connectedShipName", "trackChangeShipNetworkTap", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class NoOpShipNetworkErrorAnalytics implements ShipNetworkErrorAnalytics {
    public static final NoOpShipNetworkErrorAnalytics INSTANCE = new NoOpShipNetworkErrorAnalytics();

    @Override // com.go.disney.disneycruise.app.ShipNetworkErrorAnalytics
    public void trackChangeShipNetworkTap(String title, String message, String connectedShipName) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(connectedShipName, "connectedShipName");
    }

    @Override // com.go.disney.disneycruise.app.ShipNetworkErrorAnalytics
    public void trackWrongShipNetworkScreen(String title, String message, String connectedShipName) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(connectedShipName, "connectedShipName");
    }

    private NoOpShipNetworkErrorAnalytics() {
    }
}
