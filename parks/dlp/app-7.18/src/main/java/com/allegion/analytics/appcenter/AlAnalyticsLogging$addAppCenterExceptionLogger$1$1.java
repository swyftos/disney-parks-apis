package com.allegion.analytics.appcenter;

import com.allegion.logging.entry.IAlEntry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* synthetic */ class AlAnalyticsLogging$addAppCenterExceptionLogger$1$1 extends FunctionReferenceImpl implements Function1<IAlEntry, Unit> {
    AlAnalyticsLogging$addAppCenterExceptionLogger$1$1(Object obj) {
        super(1, obj, AlAppCenterExceptionLogger.class, "writeEntry", "writeEntry$Analytics_release(Lcom/allegion/logging/entry/IAlEntry;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((IAlEntry) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull IAlEntry iAlEntry) {
        Intrinsics.checkNotNullParameter(iAlEntry, "p0");
        AlAppCenterExceptionLogger.writeEntry$Analytics_release(iAlEntry);
    }
}
