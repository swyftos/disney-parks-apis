package h9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lq9/c;", "driver", ResidentOffersDataFactory.EMPTY_STRING, "fileName", "Lh9/c;", "b", "(Lq9/c;Ljava/lang/String;)Lh9/c;", ResidentOffersDataFactory.EMPTY_STRING, "maxNumOfReaders", "maxNumOfWriters", "a", "(Lq9/c;Ljava/lang/String;II)Lh9/c;", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i {
    @NotNull
    public static final c a(@NotNull q9.c cVar, @NotNull String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(cVar, "driver");
        Intrinsics.checkNotNullParameter(str, "fileName");
        return new h(cVar, str, i, i2);
    }

    @NotNull
    public static final c b(@NotNull q9.c cVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(cVar, "driver");
        Intrinsics.checkNotNullParameter(str, "fileName");
        return new h(cVar, str);
    }
}
