package kotlin;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lu8/o2;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "a", "Z", "()Z", "c", "(Z)V", "inclusive", "b", "d", "saveState", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean inclusive;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean saveState;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getInclusive() {
        return this.inclusive;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getSaveState() {
        return this.saveState;
    }

    public final void c(boolean z) {
        this.inclusive = z;
    }

    public final void d(boolean z) {
        this.saveState = z;
    }
}
