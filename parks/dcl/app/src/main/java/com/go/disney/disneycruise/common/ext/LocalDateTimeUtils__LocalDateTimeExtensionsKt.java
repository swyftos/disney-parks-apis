package com.go.disney.disneycruise.common.ext;

import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalDateTimeExtensions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002¨\u0006\b"}, d2 = {"isWithin", "", "Ljava/time/LocalDateTime;", "amount", "", "unit", "Ljava/time/temporal/ChronoUnit;", "of", "dcl-commons_release"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "com/go/disney/disneycruise/common/ext/LocalDateTimeUtils")
final /* synthetic */ class LocalDateTimeUtils__LocalDateTimeExtensionsKt {
    public static final boolean isWithin(LocalDateTime localDateTime, long j, ChronoUnit unit, LocalDateTime of) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(of, "of");
        return of.compareTo((ChronoLocalDateTime<?>) localDateTime.minus(j, (TemporalUnit) unit)) >= 0 && of.compareTo((ChronoLocalDateTime<?>) localDateTime.plus(j, (TemporalUnit) unit)) <= 0;
    }
}
