package in0;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import java.time.Instant;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin0/g;", "Ljava/time/Instant;", "a", "(Lin0/g;)Ljava/time/Instant;", "Lin0/n;", "Ljava/time/ZoneId;", "b", "(Lin0/n;)Ljava/time/ZoneId;", "kotlinx-datetime"}, k = 2, mv = {1, RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, 1}, xi = 48)
public final class a {
    @NotNull
    public static final Instant a(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        return gVar.getValue();
    }

    @NotNull
    public static final ZoneId b(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        return nVar.getZoneId();
    }
}
