package D8;

/* JADX INFO: compiled from: WinningEntryRequestDetailStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class S extends r7.a<WinningEntryRequestDetail> {
    public final hc.a<R7.h> b;

    public S() {
        ((r7.a) this).a = new WinningEntryRequestDetail();
        this.b = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public WinningEntryRequestDetail a() {
        WinningEntryRequestDetail winningEntryRequestDetail = new WinningEntryRequestDetail();
        winningEntryRequestDetail.b(((WinningEntryRequestDetail) ((r7.a) this).a).getWinningEntryRequest());
        return winningEntryRequestDetail;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(WinningEntryRequestDetail winningEntryRequestDetail) {
        if (winningEntryRequestDetail.getWinningEntryRequest() != null) {
            if (((WinningEntryRequestDetail) ((r7.a) this).a).getWinningEntryRequest() == null || !((WinningEntryRequestDetail) ((r7.a) this).a).getWinningEntryRequest().equals(winningEntryRequestDetail.getWinningEntryRequest())) {
                ((WinningEntryRequestDetail) ((r7.a) this).a).b(winningEntryRequestDetail.getWinningEntryRequest());
                this.b.e(winningEntryRequestDetail.getWinningEntryRequest());
            }
        }
    }
}
