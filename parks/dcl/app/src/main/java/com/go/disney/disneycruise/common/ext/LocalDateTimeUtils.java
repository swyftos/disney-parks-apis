package com.go.disney.disneycruise.common.ext;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocalDateTimeExtensions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"com/go/disney/disneycruise/common/ext/LocalDateTimeUtils__LocalDateTimeExtensionsKt"}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class LocalDateTimeUtils {
    public static final boolean isWithin(LocalDateTime localDateTime, long j, ChronoUnit chronoUnit, LocalDateTime localDateTime2) {
        return LocalDateTimeUtils__LocalDateTimeExtensionsKt.isWithin(localDateTime, j, chronoUnit, localDateTime2);
    }
}
