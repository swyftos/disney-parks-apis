package com.amplitude.core.utilities.http;

import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.utilities.JSONUtilKt;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001eJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006$"}, d2 = {"Lcom/amplitude/core/utilities/http/BadRequestResponse;", "Lcom/amplitude/core/utilities/http/AnalyticsResponse;", "response", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "error", "", "getError", "()Ljava/lang/String;", "eventsWithInvalidFields", "", "", "getEventsWithInvalidFields", "()Ljava/util/Set;", "setEventsWithInvalidFields", "(Ljava/util/Set;)V", "eventsWithMissingFields", "getEventsWithMissingFields", "setEventsWithMissingFields", "silencedDevices", "getSilencedDevices", "setSilencedDevices", "silencedEvents", "getSilencedEvents", "setSilencedEvents", "status", "Lcom/amplitude/core/utilities/http/HttpStatus;", "getStatus", "()Lcom/amplitude/core/utilities/http/HttpStatus;", "getEventIndicesToDrop", "", "isEventSilenced", "", DatabaseConstants.EVENT_FIELD, "Lcom/amplitude/core/events/BaseEvent;", "isInvalidApiKeyResponse", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BadRequestResponse implements AnalyticsResponse {
    private final String error;
    private Set eventsWithInvalidFields;
    private Set eventsWithMissingFields;
    private Set silencedDevices;
    private Set silencedEvents;
    private final HttpStatus status;

    public BadRequestResponse(@NotNull JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "response");
        this.status = HttpStatus.BAD_REQUEST;
        this.error = JSONUtilKt.getStringWithDefault(jSONObject, "error", "");
        this.eventsWithInvalidFields = SetsKt.emptySet();
        this.eventsWithMissingFields = SetsKt.emptySet();
        this.silencedEvents = SetsKt.emptySet();
        this.silencedDevices = SetsKt.emptySet();
        if (jSONObject.has("events_with_invalid_fields")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("events_with_invalid_fields");
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "response.getJSONObject(\"…nts_with_invalid_fields\")");
            this.eventsWithInvalidFields = JSONUtilKt.collectIndices(jSONObject2);
        }
        if (jSONObject.has("events_with_missing_fields")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("events_with_missing_fields");
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "response.getJSONObject(\"…nts_with_missing_fields\")");
            this.eventsWithMissingFields = JSONUtilKt.collectIndices(jSONObject3);
        }
        if (jSONObject.has("silenced_devices")) {
            Object jSONArray = jSONObject.getJSONArray("silenced_devices");
            Intrinsics.checkNotNullExpressionValue(jSONArray, "response.getJSONArray(\"silenced_devices\")");
            Set set = CollectionsKt.toSet((Iterable) jSONArray);
            Intrinsics.checkNotNull(set, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            this.silencedDevices = set;
        }
        if (jSONObject.has("silenced_events")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("silenced_events");
            Intrinsics.checkNotNullExpressionValue(jSONArray2, "response.getJSONArray(\"silenced_events\")");
            this.silencedEvents = ArraysKt.toSet(JSONUtilKt.toIntArray(jSONArray2));
        }
    }

    @Override // com.amplitude.core.utilities.http.AnalyticsResponse
    @NotNull
    public HttpStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final Set<Integer> getEventsWithInvalidFields() {
        return this.eventsWithInvalidFields;
    }

    public final void setEventsWithInvalidFields(@NotNull Set<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.eventsWithInvalidFields = set;
    }

    @NotNull
    public final Set<Integer> getEventsWithMissingFields() {
        return this.eventsWithMissingFields;
    }

    public final void setEventsWithMissingFields(@NotNull Set<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.eventsWithMissingFields = set;
    }

    @NotNull
    public final Set<Integer> getSilencedEvents() {
        return this.silencedEvents;
    }

    public final void setSilencedEvents(@NotNull Set<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.silencedEvents = set;
    }

    @NotNull
    public final Set<String> getSilencedDevices() {
        return this.silencedDevices;
    }

    public final void setSilencedDevices(@NotNull Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.silencedDevices = set;
    }

    @NotNull
    public final Set<Integer> getEventIndicesToDrop() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.eventsWithInvalidFields);
        linkedHashSet.addAll(this.eventsWithMissingFields);
        linkedHashSet.addAll(this.silencedEvents);
        return linkedHashSet;
    }

    public final boolean isEventSilenced(@NotNull BaseEvent event) {
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        String deviceId = event.getDeviceId();
        if (deviceId != null) {
            return this.silencedDevices.contains(deviceId);
        }
        return false;
    }

    public final boolean isInvalidApiKeyResponse() {
        String lowerCase = this.error.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return StringsKt.contains$default(lowerCase, "invalid api key", false, 2, (Object) null);
    }
}
