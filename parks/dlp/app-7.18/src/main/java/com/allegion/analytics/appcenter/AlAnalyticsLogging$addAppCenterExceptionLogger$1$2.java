package com.allegion.analytics.appcenter;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* synthetic */ class AlAnalyticsLogging$addAppCenterExceptionLogger$1$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    AlAnalyticsLogging$addAppCenterExceptionLogger$1$2(Object obj) {
        super(1, obj, AlAnalyticsLogging.class, "onUnexpectedError", "onUnexpectedError(Ljava/lang/Throwable;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        ((AlAnalyticsLogging) ((CallableReference) this).receiver).onUnexpectedError(th);
    }
}
