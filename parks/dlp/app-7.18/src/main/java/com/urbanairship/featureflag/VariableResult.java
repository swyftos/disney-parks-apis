package com.urbanairship.featureflag;

import com.urbanairship.json.JsonMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class VariableResult {
    private final JsonMap data;
    private final JsonMap reportingMetadata;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VariableResult)) {
            return false;
        }
        VariableResult variableResult = (VariableResult) obj;
        return Intrinsics.areEqual(this.data, variableResult.data) && Intrinsics.areEqual(this.reportingMetadata, variableResult.reportingMetadata);
    }

    public int hashCode() {
        JsonMap jsonMap = this.data;
        int iHashCode = (jsonMap == null ? 0 : jsonMap.hashCode()) * 31;
        JsonMap jsonMap2 = this.reportingMetadata;
        return iHashCode + (jsonMap2 != null ? jsonMap2.hashCode() : 0);
    }

    public String toString() {
        return "VariableResult(data=" + this.data + ", reportingMetadata=" + this.reportingMetadata + ')';
    }

    public VariableResult(JsonMap jsonMap, JsonMap jsonMap2) {
        this.data = jsonMap;
        this.reportingMetadata = jsonMap2;
    }

    public final JsonMap getData() {
        return this.data;
    }

    public final JsonMap getReportingMetadata() {
        return this.reportingMetadata;
    }
}
