package ak;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class g8 implements v3 {

    @NotNull
    public final uk a;

    public g8(@NotNull uk ukVar) {
        Intrinsics.checkNotNullParameter(ukVar, "samplingMode");
        this.a = ukVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ak.v3
    @NotNull
    public final Pair<String, String> a() throws NoWhenBranchMatchedException {
        String str;
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            str = "5";
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            str = "7";
        }
        return TuplesKt.to("rt", str);
    }
}
