package com.urbanairship.automation.engine;

import com.urbanairship.automation.deferred.DeferredScheduleResult;
import com.urbanairship.json.JsonValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
/* synthetic */ class AutomationPreparer$prepareDeferred$result$1 extends FunctionReferenceImpl implements Function1 {
    AutomationPreparer$prepareDeferred$result$1(Object obj) {
        super(1, obj, DeferredScheduleResult.Companion.class, "fromJson", "fromJson(Lcom/urbanairship/json/JsonValue;)Lcom/urbanairship/automation/deferred/DeferredScheduleResult;", 0);
    }

    public final DeferredScheduleResult invoke(JsonValue jsonValue) {
        Intrinsics.checkNotNullParameter(jsonValue, "p0");
        return ((DeferredScheduleResult.Companion) ((CallableReference) this).receiver).fromJson(jsonValue);
    }
}
