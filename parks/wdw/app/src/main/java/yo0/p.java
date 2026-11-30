package yo0;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lyo0/g;", "Lyo0/n;", "timeZone", "Lyo0/j;", "a", "(Lyo0/g;Lyo0/n;)Lyo0/j;", "kotlinx-datetime"}, k = 5, mv = {1, 5, 1}, xi = 48, xs = "kotlinx/datetime/TimeZoneKt")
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
