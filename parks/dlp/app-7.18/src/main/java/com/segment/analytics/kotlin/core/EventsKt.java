package com.segment.analytics.kotlin.core;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007*\n\u0010\b\"\u00020\u00052\u00020\u0005*\n\u0010\t\"\u00020\u00052\u00020\u0005*\n\u0010\n\"\u00020\u00052\u00020\u0005*\n\u0010\u000b\"\u00020\u00052\u00020\u0005¨\u0006\f"}, d2 = {"emptyJsonArray", "Lkotlinx/serialization/json/JsonArray;", "getEmptyJsonArray", "()Lkotlinx/serialization/json/JsonArray;", "emptyJsonObject", "Lkotlinx/serialization/json/JsonObject;", "getEmptyJsonObject", "()Lkotlinx/serialization/json/JsonObject;", "AnalyticsContext", "Integrations", "Properties", "Traits", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EventsKt {
    private static final JsonObject emptyJsonObject = new JsonObject(MapsKt.emptyMap());
    private static final JsonArray emptyJsonArray = new JsonArray(CollectionsKt.emptyList());

    @NotNull
    public static final JsonObject getEmptyJsonObject() {
        return emptyJsonObject;
    }

    @NotNull
    public static final JsonArray getEmptyJsonArray() {
        return emptyJsonArray;
    }
}
