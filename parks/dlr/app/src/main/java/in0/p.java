package in0;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin0/g;", "Lin0/n;", "timeZone", "Lin0/j;", "a", "(Lin0/g;Lin0/n;)Lin0/j;", "kotlinx-datetime"}, k = RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, mv = {1, RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, 1}, xi = 48, xs = "kotlinx/datetime/TimeZoneKt")
final /* synthetic */ class p {
    @NotNull
    public static final j a(@NotNull g gVar, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(nVar, "timeZone");
        try {
            return new j(LocalDateTime.ofInstant(gVar.getValue(), nVar.getZoneId()));
        } catch (DateTimeException e) {
            throw new b(e);
        }
    }
}
