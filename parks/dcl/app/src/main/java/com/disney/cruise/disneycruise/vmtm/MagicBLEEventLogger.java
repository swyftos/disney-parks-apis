package com.disney.cruise.disneycruise.vmtm;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MagicBLEEventLogger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u001a\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u000e\u001a\u00020\tJ\u0006\u0010\u000f\u001a\u00020\tJ\u0006\u0010\u0010\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\tJ\u0006\u0010\u0014\u001a\u00020\tJ\u0006\u0010\u0015\u001a\u00020\tJ\u0006\u0010\u0016\u001a\u00020\tJ\u0006\u0010\u0017\u001a\u00020\tJ\u0006\u0010\u0018\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/cruise/disneycruise/vmtm/MagicBLEEventLogger;", "", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "getCurrentTimestamp", "", "logCustomMagicBLEEvent", "", "message", "logPermissionEvent", "granted", "", "logBroadcastStoppedEvent", "logTokensFetchedAndStored", "logTokenListSaved", "logTokensFetchError", "errorMessage", "logPermissionRequestInitiated", "logUserAcceptedPermissions", "logUserRejectedPermissions", "logMagicBLEFlowStarted", "logBroadcastStoppedAfterReset", "logFlowClosed", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMagicBLEEventLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagicBLEEventLogger.kt\ncom/disney/cruise/disneycruise/vmtm/MagicBLEEventLogger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public final class MagicBLEEventLogger {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public MagicBLEEventLogger(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }

    private final String getCurrentTimestamp() {
        return String.valueOf(System.currentTimeMillis());
    }

    public final void logCustomMagicBLEEvent(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.appMetricsHelper.recordCustomEvent("MagicBLE_DCL", "MagicBLE.HandleMagicBLEFlow.MagicBLE_DCL", MapsKt.mapOf(TuplesKt.to("message", message), TuplesKt.to("module", "HandleMagicBLEFlow"), TuplesKt.to("eventTypeName", "MagicBLE_DCL"), TuplesKt.to("eventTimestamp", getCurrentTimestamp())));
    }

    public static /* synthetic */ void logPermissionEvent$default(MagicBLEEventLogger magicBLEEventLogger, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        magicBLEEventLogger.logPermissionEvent(z, str);
    }

    public final void logPermissionEvent(boolean granted, String message) {
        String str = granted ? "Permission_Accepted" : "Permission_Rejected";
        String eventName = MagicBLEConstants.INSTANCE.getEventName(str);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("eventTypeName", str), TuplesKt.to("module", str), TuplesKt.to("didUserAcceptBLEFlow", String.valueOf(granted)), TuplesKt.to("eventTimestamp", getCurrentTimestamp()));
        if (message != null) {
            mapMutableMapOf.put("message", message);
        }
        this.appMetricsHelper.recordCustomEvent("DCL_Mobile_MagicBLE", eventName, mapMutableMapOf);
    }

    public final void logBroadcastStoppedEvent() {
        this.appMetricsHelper.recordCustomEvent("DCL_Mobile_MagicBLE", MagicBLEConstants.INSTANCE.getEventName("Broadcast_Stopped"), MapsKt.mapOf(TuplesKt.to("eventTypeName", "Broadcast_Stopped"), TuplesKt.to("module", "Broadcast_Stopped"), TuplesKt.to("eventTimestamp", getCurrentTimestamp())));
    }

    public final void logTokensFetchedAndStored() {
        this.appMetricsHelper.recordCustomEvent("DCL_Mobile_MagicBLE", MagicBLEConstants.INSTANCE.getEventName("Tokens_Fetched_And_Store_Event"), MapsKt.mapOf(TuplesKt.to("eventTypeName", "Tokens_Fetched_And_Store_Event"), TuplesKt.to("module", "Tokens_Fetched_And_Store_Event"), TuplesKt.to("eventTimestamp", getCurrentTimestamp())));
    }

    public final void logTokenListSaved() {
        this.appMetricsHelper.recordCustomEvent("DCL_Mobile_MagicBLE", MagicBLEConstants.INSTANCE.getEventName("Token_List_Saved"), MapsKt.mapOf(TuplesKt.to("eventTypeName", "Token_List_Saved"), TuplesKt.to("module", "Token_List_Saved"), TuplesKt.to("eventTimestamp", getCurrentTimestamp())));
    }

    public final void logTokensFetchError(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.appMetricsHelper.recordCustomEvent("DCL_Mobile_MagicBLE", MagicBLEConstants.INSTANCE.getEventName("Tokens_Fetched_Event_Error"), MapsKt.mapOf(TuplesKt.to("eventTypeName", "Tokens_Fetched_Event_Error"), TuplesKt.to("module", "Token Management"), TuplesKt.to("message", errorMessage), TuplesKt.to("eventTimestamp", getCurrentTimestamp())));
    }

    public final void logPermissionRequestInitiated() {
        logCustomMagicBLEEvent("Permission request initiated");
    }

    public final void logUserAcceptedPermissions() {
        logCustomMagicBLEEvent("User accepted permissions");
    }

    public final void logUserRejectedPermissions() {
        logCustomMagicBLEEvent("User rejected permissions");
    }

    public final void logMagicBLEFlowStarted() {
        logCustomMagicBLEEvent("MagicBLE flow started");
    }

    public final void logBroadcastStoppedAfterReset() {
        logCustomMagicBLEEvent("Broadcast stopped after reset");
    }

    public final void logFlowClosed() {
        logPermissionEvent$default(this, false, null, 2, null);
        logCustomMagicBLEEvent("Flow closed by user");
    }
}
