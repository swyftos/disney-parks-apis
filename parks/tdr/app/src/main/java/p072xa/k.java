package p072xa;

import D8.WinningEntryRequestDetail;
import jp.tokyodisneyresort.portalapp.flux.stores.WinningEntryRequestDetailStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.winningentryrequestdetail.WinningEntryRequestDetailActivity;
import p066w8.q;
import p070x8.r4;

/* JADX INFO: compiled from: WinningEntryRequestDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class k {
    public static void a(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity, r4 r4Var) {
        winningEntryRequestDetailActivity.actionCreator = r4Var;
    }

    public static void b(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity, q<WinningEntryRequestDetail> qVar) {
        winningEntryRequestDetailActivity.asyncDispatcher = qVar;
    }

    public static void c(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity, WinningEntryRequestDetailStoreWrapper winningEntryRequestDetailStoreWrapper) {
        winningEntryRequestDetailActivity.storeWrapper = winningEntryRequestDetailStoreWrapper;
    }
}
