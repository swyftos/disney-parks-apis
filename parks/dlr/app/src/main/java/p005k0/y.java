package p005k0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lk0/x;", "", "key", "", "lastKnownIndex", "a", "(Lk0/x;Ljava/lang/Object;I)I", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y {
    public static final int a(@NotNull x xVar, @Nullable Object obj, int i6) {
        int iB;
        return (obj == null || xVar.getItemCount() == 0 || (i6 < xVar.getItemCount() && Intrinsics.areEqual(obj, xVar.c(i6))) || (iB = xVar.b(obj)) == -1) ? i6 : iB;
    }
}
