package com.urbanairship.featureflag;

import com.urbanairship.json.JsonValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
/* synthetic */ class FlagDeferredResolver$fetchFlag$result$1 extends FunctionReferenceImpl implements Function1 {
    FlagDeferredResolver$fetchFlag$result$1(Object obj) {
        super(1, obj, DeferredFlagInfo.Companion.class, "fromJson", "fromJson(Lcom/urbanairship/json/JsonValue;)Lcom/urbanairship/featureflag/DeferredFlagInfo;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final DeferredFlagInfo invoke(JsonValue p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((DeferredFlagInfo.Companion) this.receiver).fromJson(p0);
    }
}
