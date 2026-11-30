package com.disney.wdpro.recommender.core.extensions;

import com.disney.wdpro.commons.x;
import in0.g;
import in0.j;
import in0.n;
import in0.o;
import java.time.LocalDate;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ljava/util/Date;", "Lcom/disney/wdpro/commons/x;", "time", "Ljava/time/LocalDate;", "toLocalDate", "(Ljava/util/Date;Lcom/disney/wdpro/commons/x;)Ljava/time/LocalDate;", "referenceTime", "Lin0/j;", "toLocalDateTime", "(Ljava/util/Date;Lcom/disney/wdpro/commons/x;)Lin0/j;", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DateExtensionsKt {
    @NotNull
    public static final LocalDate toLocalDate(@NotNull Date date, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(xVar, "time");
        LocalDate localDate = date.toInstant().atZone(xVar.F().toZoneId()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    @NotNull
    public static final j toLocalDateTime(@NotNull Date date, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(xVar, "referenceTime");
        g gVarB = g.Companion.b(date.getTime());
        n.a aVar = n.Companion;
        String id = xVar.F().getID();
        Intrinsics.checkNotNullExpressionValue(id, "getID(...)");
        return o.a(gVarB, aVar.b(id));
    }
}
