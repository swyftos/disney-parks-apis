package com.segment.analytics.kotlin.core.compat;

import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
/* synthetic */ class Builders$Companion$buildJsonObject$1 extends FunctionReferenceImpl implements Function1 {
    Builders$Companion$buildJsonObject$1(Object obj) {
        super(1, obj, Consumer.class, "accept", "accept(Ljava/lang/Object;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Builders.JsonObjectBuilder) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Builders.JsonObjectBuilder jsonObjectBuilder) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "p0");
        ((Consumer) ((CallableReference) this).receiver).accept(jsonObjectBuilder);
    }
}
