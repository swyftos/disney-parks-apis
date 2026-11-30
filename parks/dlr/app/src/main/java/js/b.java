package js;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Ljs/b;", "Ljs/a;", "Lcom/disney/wdpro/hawkeye/headless/nfc/b;", "nfcReaderManager", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/nfc/b;)V", "Ljs/a$a;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/nfc/b;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.nfc.b nfcReaderManager;

    public b(@NotNull com.disney.wdpro.hawkeye.headless.nfc.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "nfcReaderManager");
        this.nfcReaderManager = bVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // js.a
    @Nullable
    public Object a(@NotNull Continuation<? super a.AbstractC0090a> continuation) throws NoWhenBranchMatchedException {
        com.disney.wdpro.hawkeye.headless.nfc.b.c cVarA = this.nfcReaderManager.a();
        if (cVarA instanceof com.disney.wdpro.hawkeye.headless.nfc.b.c.Success) {
            return new a.AbstractC0090a.Success(((com.disney.wdpro.hawkeye.headless.nfc.b.c.Success) cVarA).getScanner().e());
        }
        if (cVarA instanceof com.disney.wdpro.hawkeye.headless.nfc.b.c.Failure) {
            return new a.AbstractC0090a.Failure(((com.disney.wdpro.hawkeye.headless.nfc.b.c.Failure) cVarA).getError());
        }
        throw new NoWhenBranchMatchedException();
    }
}
