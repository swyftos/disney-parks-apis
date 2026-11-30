package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/core/ids/AdvertisingIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "Lcom/inmobile/sse/core/InMobileStateManager;", "stateManager", "<init>", "(Lcom/inmobile/sse/core/InMobileStateManager;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/InMobileStateManager;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d0 extends jq0.d<String> {
    public static int i = 38;
    public static int j = 0;
    public static int k = 1;
    public static int l = 2;

    @NotNull
    private final j0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(@NotNull j0 j0Var) {
        super(a.b.a.g(), null, 2, null);
        Intrinsics.checkNotNullParameter(j0Var, "stateManager");
        this.h = j0Var;
    }

    public static int i() {
        return 68;
    }

    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super String> continuation) {
        j0 j0Var = this.h;
        int i2 = i;
        int i3 = k;
        int i4 = l;
        int i5 = ((i2 + i3) * i2) % i4;
        if (((i2 + i3) * i2) % i4 != 0) {
            if (((i3 + i2) * i2) % i4 != j) {
                i = 10;
                j = 37;
            }
            i = i();
            j = i();
        }
        if (i5 != j) {
            i = i();
            j = 32;
        }
        return j0Var.a().e();
    }
}
