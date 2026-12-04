package com.urbanairship.automation.audiencecheck;

import com.urbanairship.json.JsonValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
/* synthetic */ class AdditionalAudienceCheckerResolver$doResolve$2 extends FunctionReferenceImpl implements Function1 {
    AdditionalAudienceCheckerResolver$doResolve$2(Object obj) {
        super(1, obj, AdditionalAudienceCheckApiClient.Result.Companion.class, "fromJson", "fromJson(Lcom/urbanairship/json/JsonValue;)Lcom/urbanairship/automation/audiencecheck/AdditionalAudienceCheckApiClient$Result;", 0);
    }

    public final AdditionalAudienceCheckApiClient.Result invoke(JsonValue jsonValue) {
        Intrinsics.checkNotNullParameter(jsonValue, "p0");
        return ((AdditionalAudienceCheckApiClient.Result.Companion) ((CallableReference) this).receiver).fromJson(jsonValue);
    }
}
