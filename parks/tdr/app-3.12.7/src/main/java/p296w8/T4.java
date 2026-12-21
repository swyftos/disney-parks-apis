package p296w8;

import C8.WinningEntryRequestDetail;
import Ka.a;
import O7.WinningEntryRequest;
import java.util.Iterator;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p205p8.C;
import p283v8.i;
import p335z8.l0;

/* JADX INFO: compiled from: WinningEntryRequestDetailActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lw8/T4;", "", "Lp8/C;", "ticketLogic", "<init>", "(Lp8/C;)V", "", "showId", "", "stageId", "areaId", "entryGroupId", "Lkotlin/Function0;", "Lv8/i;", "LC8/S;", "b", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)LKa/a;", "a", "Lp8/C;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class T4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C ticketLogic;

    public T4(C ticketLogic) {
        C4448t.f(ticketLogic, "ticketLogic");
        this.ticketLogic = ticketLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i c(T4 t10, long j10, String str, String str2, String str3) {
        Object next;
        Iterator<T> it = t10.ticketLogic.Y().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            WinningEntryRequest winningEntryRequest = (WinningEntryRequest) next;
            if (winningEntryRequest.getShowId() == j10 && C4448t.a(winningEntryRequest.getStageId(), str) && C4448t.a(winningEntryRequest.getAreaId(), str2)) {
                if (C4448t.a(winningEntryRequest.getEntryGroupId(), str3)) {
                    break;
                }
            }
        }
        WinningEntryRequest winningEntryRequest2 = (WinningEntryRequest) next;
        if (winningEntryRequest2 == null) {
            winningEntryRequest2 = new WinningEntryRequest(0L, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, null, null, 524287, null);
        }
        return new i(new WinningEntryRequestDetail(winningEntryRequest2), l0.UPDATE);
    }

    public final a<i<WinningEntryRequestDetail>> b(final long showId, final String stageId, final String areaId, final String entryGroupId) {
        C4448t.f(stageId, "stageId");
        C4448t.f(areaId, "areaId");
        C4448t.f(entryGroupId, "entryGroupId");
        return new a() { // from class: w8.S4
            @Override // Ka.a
            public final Object invoke() {
                return T4.c(this.f58800a, showId, stageId, areaId, entryGroupId);
            }
        };
    }
}
