package nv;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnv/m;", "", "", hy.c.PRODUCT_ID, "Lhu/g;", "mbPlusInfo", "<init>", "(Ljava/lang/String;Lhu/g;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lhu/g;", "a", "()Lhu/g;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m {
    public static final int $stable = 0;

    @NotNull
    private final hu.g mbPlusInfo;

    @NotNull
    private final String productId;

    public m(@NotNull String str, @NotNull hu.g gVar) {
        Intrinsics.checkNotNullParameter(str, hy.c.PRODUCT_ID);
        Intrinsics.checkNotNullParameter(gVar, "mbPlusInfo");
        this.productId = str;
        this.mbPlusInfo = gVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final hu.g getMbPlusInfo() {
        return this.mbPlusInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }
}
