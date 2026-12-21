package com.urbanairship.automation.audiencecheck;

import com.urbanairship.json.JsonValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
/* synthetic */ class AdditionalAudienceCheckerResolver$doResolve$2 extends FunctionReferenceImpl implements Function1 {
    AdditionalAudienceCheckerResolver$doResolve$2(Object obj) {
        super(1, obj, AdditionalAudienceCheckApiClient.Result.Companion.class, "fromJson", "fromJson(Lcom/urbanairship/json/JsonValue;)Lcom/urbanairship/automation/audiencecheck/AdditionalAudienceCheckApiClient$Result;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final AdditionalAudienceCheckApiClient.Result invoke(JsonValue p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((AdditionalAudienceCheckApiClient.Result.Companion) this.receiver).fromJson(p0);
    }
}
