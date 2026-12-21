package com.go.disney.disneycruise.common.ext;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocalDateTimeExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"com/go/disney/disneycruise/common/ext/LocalDateTimeUtils__LocalDateTimeExtensionsKt"}, k = 4, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class LocalDateTimeUtils {
    public static final boolean isWithin(LocalDateTime localDateTime, long j, ChronoUnit chronoUnit, LocalDateTime localDateTime2) {
        return LocalDateTimeUtils__LocalDateTimeExtensionsKt.isWithin(localDateTime, j, chronoUnit, localDateTime2);
    }
}
