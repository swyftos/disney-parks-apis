package com.disney.wdpro.ma.support.core.extensions;

import com.coroutines.InMobileRootLogCallback;
import com.disney.wdpro.commons.x;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commons/x;", "Ljava/time/LocalDate;", "toLocalDate", "(Lcom/disney/wdpro/commons/x;)Ljava/time/LocalDate;", "Ljava/time/LocalDateTime;", "toLocalDateTime", "(Lcom/disney/wdpro/commons/x;)Ljava/time/LocalDateTime;", "toLocalDateTimeWithMillis", "ma-core_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class TimeExtensionsKt {
    public static final LocalDate toLocalDate(x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        LocalDate localDateNow = LocalDate.now(ZoneId.of(xVar.t().getID()));
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return localDateNow;
    }

    public static final LocalDateTime toLocalDateTime(x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        LocalDateTime localDateTimeWithNano = LocalDateTime.now(ZoneId.of(xVar.t().getID())).withNano(0);
        Intrinsics.checkNotNullExpressionValue(localDateTimeWithNano, "withNano(...)");
        return localDateTimeWithNano;
    }

    public static final LocalDateTime toLocalDateTimeWithMillis(x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        LocalDateTime localDateTimeNow = LocalDateTime.now(ZoneId.of(xVar.t().getID()));
        Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
        return localDateTimeNow;
    }
}
