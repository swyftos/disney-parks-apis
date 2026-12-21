package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.common.model.Analytics;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DisneyUnchartedAdventureLearnMoreTypeConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u0014\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/db/DisneyUnchartedAdventureLearnMoreTypeConverter;", "", "<init>", "()V", "fromString", "Lcom/google/gson/JsonElement;", "value", "", "fromJsonElement", "jsonElement", "fromAnalytics", "analytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "stringToAnalytics", "analyticsString", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nDisneyUnchartedAdventureLearnMoreTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUnchartedAdventureLearnMoreTypeConverter.kt\ncom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/db/DisneyUnchartedAdventureLearnMoreTypeConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class DisneyUnchartedAdventureLearnMoreTypeConverter {
    public final JsonElement fromString(String value) {
        if (value == null) {
            return null;
        }
        return (JsonElement) GsonInstrumentation.fromJson(new Gson(), value, JsonElement.class);
    }

    public final String fromJsonElement(JsonElement jsonElement) {
        if (jsonElement == null) {
            return "";
        }
        return GsonInstrumentation.toJson(new Gson(), jsonElement);
    }

    public final String fromAnalytics(Analytics analytics) {
        if (analytics != null) {
            return GsonInstrumentation.toJson(new Gson(), analytics);
        }
        return null;
    }

    public final Analytics stringToAnalytics(String analyticsString) {
        if (analyticsString != null) {
            return (Analytics) GsonInstrumentation.fromJson(new Gson(), analyticsString, Analytics.class);
        }
        return null;
    }
}
