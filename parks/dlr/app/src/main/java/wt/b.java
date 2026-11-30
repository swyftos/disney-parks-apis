package wt;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\"#\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"T", "Lwt/a;", "a", "(Lwt/a;)Ljava/lang/Object;", "data", "hawkeye-headless-result_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {
    @Nullable
    public static final <T> T a(@NotNull a<? extends T> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        a.Success success = aVar instanceof a.Success ? (a.Success) aVar : null;
        if (success != null) {
            return (T) success.a();
        }
        return null;
    }
}
