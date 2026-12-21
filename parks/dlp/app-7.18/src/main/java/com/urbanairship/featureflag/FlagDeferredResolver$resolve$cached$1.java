package com.urbanairship.featureflag;

import com.urbanairship.json.JsonValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
/* synthetic */ class FlagDeferredResolver$resolve$cached$1 extends FunctionReferenceImpl implements Function1 {
    FlagDeferredResolver$resolve$cached$1(Object obj) {
        super(1, obj, DeferredFlag.Companion.class, "fromJson", "fromJson(Lcom/urbanairship/json/JsonValue;)Lcom/urbanairship/featureflag/DeferredFlag;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final DeferredFlag invoke(JsonValue p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((DeferredFlag.Companion) this.receiver).fromJson(p0);
    }
}
