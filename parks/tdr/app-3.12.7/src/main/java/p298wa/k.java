package p298wa;

import C8.WinningEntryRequestDetail;
import jp.tokyodisneyresort.portalapp.flux.stores.WinningEntryRequestDetailStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.winningentryrequestdetail.WinningEntryRequestDetailActivity;
import p283v8.r;
import p296w8.T4;

/* JADX INFO: compiled from: WinningEntryRequestDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class k {
    public static void a(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity, T4 t10) {
        winningEntryRequestDetailActivity.actionCreator = t10;
    }

    public static void b(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity, r<WinningEntryRequestDetail> rVar) {
        winningEntryRequestDetailActivity.asyncDispatcher = rVar;
    }

    public static void c(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity, WinningEntryRequestDetailStoreWrapper winningEntryRequestDetailStoreWrapper) {
        winningEntryRequestDetailActivity.storeWrapper = winningEntryRequestDetailStoreWrapper;
    }
}
