package C8;

import O7.WinningEntryRequest;

/* JADX INFO: compiled from: WinningEntryRequestDetailStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class T extends p178n7.a<WinningEntryRequestDetail> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<WinningEntryRequest> f1231b;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.S, T] */
    public T() {
        this.f48859a = new WinningEntryRequestDetail();
        this.f1231b = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public WinningEntryRequestDetail a() {
        WinningEntryRequestDetail winningEntryRequestDetail = new WinningEntryRequestDetail();
        winningEntryRequestDetail.b(((WinningEntryRequestDetail) this.f48859a).getWinningEntryRequest());
        return winningEntryRequestDetail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(WinningEntryRequestDetail winningEntryRequestDetail) {
        if (winningEntryRequestDetail.getWinningEntryRequest() != null) {
            if (((WinningEntryRequestDetail) this.f48859a).getWinningEntryRequest() == null || !((WinningEntryRequestDetail) this.f48859a).getWinningEntryRequest().equals(winningEntryRequestDetail.getWinningEntryRequest())) {
                ((WinningEntryRequestDetail) this.f48859a).b(winningEntryRequestDetail.getWinningEntryRequest());
                this.f1231b.e(winningEntryRequestDetail.getWinningEntryRequest());
            }
        }
    }
}
