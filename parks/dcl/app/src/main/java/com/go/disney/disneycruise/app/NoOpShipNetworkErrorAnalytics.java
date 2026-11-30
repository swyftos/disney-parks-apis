package com.go.disney.disneycruise.app;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoOpShipNetworkErrorAnalytics.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J \u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/app/NoOpShipNetworkErrorAnalytics;", "Lcom/go/disney/disneycruise/app/ShipNetworkErrorAnalytics;", "<init>", "()V", "trackWrongShipNetworkScreen", "", "title", "", "message", "connectedShipName", "trackChangeShipNetworkTap", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
