package com.disney.ore_self_encode_plugin.domain;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.id.android.Guest;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfEncodeEvents.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0004\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0006\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0007\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\b\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\t\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\n\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u000b\"\u000e\u0010\f\u001a\u00020\u0002X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0002X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0002X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0002X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0002X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0002X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"toMap", "", "", "Lcom/disney/ore_self_encode_plugin/domain/EncodeMediaErrorEvent;", "Lcom/disney/ore_self_encode_plugin/domain/EncodingSuccessEvent;", "", "Lcom/disney/ore_self_encode_plugin/domain/BandNotAssociatedEvent;", "Lcom/disney/ore_self_encode_plugin/domain/RetrieveTrackInfoEvent;", "Lcom/disney/ore_self_encode_plugin/domain/EncodingStatusEvent;", "Lcom/disney/ore_self_encode_plugin/domain/AndroidNFCNotEnabledErrorEvent;", "Lcom/disney/ore_self_encode_plugin/domain/ServerErrorEvent;", "Lcom/disney/ore_self_encode_plugin/domain/RecordDiagnosticLogEvent;", "MANUFACTURER_ID_ATTRIBUTE", "MEDIA_PRODUCT_ID_ATTRIBUTE", "VISUAL_ID_ATTRIBUTE", "ENCODE_STATUS_ATTRIBUTE", "ERROR_MESSAGE_ATTRIBUTE", "ERROR_TYPE", "ore_self_encode_plugin_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class SelfEncodeEventsKt {
    public static final String ENCODE_STATUS_ATTRIBUTE = "encodeStatus";
    public static final String ERROR_MESSAGE_ATTRIBUTE = "errorMessage";
    public static final String ERROR_TYPE = "errorType";
    public static final String MANUFACTURER_ID_ATTRIBUTE = "muId";
    public static final String MEDIA_PRODUCT_ID_ATTRIBUTE = "mediaProductId";
    public static final String VISUAL_ID_ATTRIBUTE = "visualId";

    public static final Map<String, String> toMap(EncodeMediaErrorEvent encodeMediaErrorEvent) {
        Intrinsics.checkNotNullParameter(encodeMediaErrorEvent, "<this>");
        return MapsKt.mapOf(TuplesKt.to("action", encodeMediaErrorEvent.getAction().getType()));
    }

    public static final Map<String, String> toMap(EncodingSuccessEvent encodingSuccessEvent) {
        Intrinsics.checkNotNullParameter(encodingSuccessEvent, "<this>");
        return MapsKt.mapOf(TuplesKt.to("action", encodingSuccessEvent.getAction().getType()));
    }

    public static final Map<String, Object> toMap(BandNotAssociatedEvent bandNotAssociatedEvent) {
        Intrinsics.checkNotNullParameter(bandNotAssociatedEvent, "<this>");
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("action", bandNotAssociatedEvent.getAction().getType()), TuplesKt.to(Guest.DATA, MapsKt.mapOf(TuplesKt.to(VISUAL_ID_ATTRIBUTE, bandNotAssociatedEvent.getData().getVisualId())))});
    }

    public static final Map<String, Object> toMap(RetrieveTrackInfoEvent retrieveTrackInfoEvent) {
        Intrinsics.checkNotNullParameter(retrieveTrackInfoEvent, "<this>");
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("action", retrieveTrackInfoEvent.getAction().getType()), TuplesKt.to(Guest.DATA, MapsKt.mapOf(TuplesKt.to("manufactureUid", retrieveTrackInfoEvent.getData().getManufactureUid())))});
    }

    public static final Map<String, Object> toMap(EncodingStatusEvent encodingStatusEvent) {
        Intrinsics.checkNotNullParameter(encodingStatusEvent, "<this>");
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("action", encodingStatusEvent.getAction().getType()), TuplesKt.to(Guest.DATA, MapsKt.mapOf(new Pair[]{TuplesKt.to("manufactureUid", encodingStatusEvent.getData().getManufactureUid()), TuplesKt.to(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, encodingStatusEvent.getData().getStatus())}))});
    }

    public static final Map<String, String> toMap(AndroidNFCNotEnabledErrorEvent androidNFCNotEnabledErrorEvent) {
        Intrinsics.checkNotNullParameter(androidNFCNotEnabledErrorEvent, "<this>");
        return MapsKt.mapOf(TuplesKt.to("action", androidNFCNotEnabledErrorEvent.getAction().getType()));
    }

    public static final Map<String, String> toMap(ServerErrorEvent serverErrorEvent) {
        Intrinsics.checkNotNullParameter(serverErrorEvent, "<this>");
        return MapsKt.mapOf(TuplesKt.to("action", serverErrorEvent.getAction().getType()));
    }

    public static final Map<String, Object> toMap(RecordDiagnosticLogEvent recordDiagnosticLogEvent) {
        Intrinsics.checkNotNullParameter(recordDiagnosticLogEvent, "<this>");
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("action", recordDiagnosticLogEvent.getAction().getType()), TuplesKt.to(Guest.DATA, MapsKt.mapOf(new Pair[]{TuplesKt.to("logEventName", recordDiagnosticLogEvent.getData().getLogEventName()), TuplesKt.to("logData", recordDiagnosticLogEvent.getData().getLogData())}))});
    }
}
