package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ld9/h1;", "previous", "Ld9/w;", "loadType", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/h1;Ld9/h1;Ld9/w;)Z", "paging-common_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class q {
    public static final boolean a(@NotNull h1 h1Var, @Nullable h1 h1Var2, @NotNull w wVar) {
        Intrinsics.checkNotNullParameter(h1Var, "<this>");
        Intrinsics.checkNotNullParameter(wVar, "loadType");
        if (h1Var2 == null) {
            return true;
        }
        if ((h1Var2 instanceof h1.b) && (h1Var instanceof h1.a)) {
            return true;
        }
        if ((h1Var instanceof h1.b) && (h1Var2 instanceof h1.a)) {
            return false;
        }
        return (h1Var.getOriginalPageOffsetFirst() == h1Var2.getOriginalPageOffsetFirst() && h1Var.getOriginalPageOffsetLast() == h1Var2.getOriginalPageOffsetLast() && h1Var2.e(wVar) <= h1Var.e(wVar)) ? false : true;
    }
}
