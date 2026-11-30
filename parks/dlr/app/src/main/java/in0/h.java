package in0;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import java.time.DateTimeException;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin0/g;", "Lin0/n;", "zone", "Ljava/time/ZonedDateTime;", "a", "(Lin0/g;Lin0/n;)Ljava/time/ZonedDateTime;", "other", "Lin0/d;", "unit", "timeZone", "", "b", "(Lin0/g;Lin0/g;Lin0/d;Lin0/n;)J", "kotlinx-datetime"}, k = 2, mv = {1, RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, 1}, xi = 48)
@JvmName(name = "InstantJvmKt")
public final class h {
    private static final ZonedDateTime a(g gVar, n nVar) {
        try {
            ZonedDateTime zonedDateTimeAtZone = gVar.getValue().atZone(nVar.getZoneId());
            Intrinsics.checkNotNullExpressionValue(zonedDateTimeAtZone, "{\n    value.atZone(zone.zoneId)\n}");
            return zonedDateTimeAtZone;
        } catch (DateTimeException e) {
            throw new b(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long b(@NotNull g gVar, @NotNull g gVar2, @NotNull d dVar, @NotNull n nVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(gVar2, "other");
        Intrinsics.checkNotNullParameter(dVar, "unit");
        Intrinsics.checkNotNullParameter(nVar, "timeZone");
        try {
            ZonedDateTime zonedDateTimeA = a(gVar, nVar);
            ZonedDateTime zonedDateTimeA2 = a(gVar2, nVar);
            if (dVar instanceof d.c) {
                return i.a(gVar, gVar2, (d.c) dVar);
            }
            if (dVar instanceof d.b.C0123b) {
                return zonedDateTimeA.until(zonedDateTimeA2, ChronoUnit.DAYS) / ((long) ((d.b.C0123b) dVar).getDays());
            }
            if (dVar instanceof d.b.c) {
                return zonedDateTimeA.until(zonedDateTimeA2, ChronoUnit.MONTHS) / ((long) ((d.b.c) dVar).getMonths());
            }
            throw new NoWhenBranchMatchedException();
        } catch (ArithmeticException unused) {
            return gVar.getValue().compareTo(gVar2.getValue()) < 0 ? Long.MAX_VALUE : Long.MIN_VALUE;
        } catch (DateTimeException e) {
            throw new b(e);
        }
    }
}
