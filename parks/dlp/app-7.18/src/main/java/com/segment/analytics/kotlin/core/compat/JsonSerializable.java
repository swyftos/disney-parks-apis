package com.segment.analytics.kotlin.core.compat;

import kotlin.Metadata;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/segment/analytics/kotlin/core/compat/JsonSerializable;", "", "serialize", "Lkotlinx/serialization/json/JsonObject;", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface JsonSerializable {
    @NotNull
    JsonObject serialize();
}
