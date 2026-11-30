package x4;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po0.t;
import po0.y;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lva/a0;", "Ljava/lang/Runnable;", "Lna/t;", "processor", "Lna/y;", "token", ResidentOffersDataFactory.EMPTY_STRING, "stopInForeground", ResidentOffersDataFactory.EMPTY_STRING, "reason", "<init>", "(Lna/t;Lna/y;ZI)V", ResidentOffersDataFactory.EMPTY_STRING, "run", "()V", "a", "Lna/t;", "b", "Lna/y;", "c", "Z", "d", "I", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final t processor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final y token;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean stopInForeground;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int reason;

    public a0(@NotNull t tVar, @NotNull y yVar, boolean z, int i) {
        Intrinsics.checkNotNullParameter(tVar, "processor");
        Intrinsics.checkNotNullParameter(yVar, "token");
        this.processor = tVar;
        this.token = yVar;
        this.stopInForeground = z;
        this.reason = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zS = this.stopInForeground ? this.processor.s(this.token, this.reason) : this.processor.t(this.token, this.reason);
        androidx.p000work.a0.e().a(androidx.p000work.a0.i("StopWorkRunnable"), "StopWorkRunnable for " + this.token.getId().getWorkSpecId() + "; Processor.stopWork = " + zS);
    }
}
