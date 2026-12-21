package V7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.g1;

/* JADX INFO: compiled from: TicketPostProcessingLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"LV7/T;", "", "Lp8/C;", "ticketLogic", "<init>", "(Lp8/C;)V", "", "isLoggedIn", "needsUserRelatedRequest", "LV7/V;", "c", "(ZZ)LV7/V;", "a", "Lp8/C;", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class T {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f12059b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p205p8.C ticketLogic;

    /* JADX INFO: compiled from: TicketPostProcessingLogic.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LV7/T$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(C4440k c4440k) {
            this();
        }

        private a() {
        }
    }

    @p139k7.a
    public T(p205p8.C ticketLogic) {
        C4448t.f(ticketLogic, "ticketLogic");
        this.ticketLogic = ticketLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G d(T t10) throws ApiException, ServerErrorException, IOException {
        t10.ticketLogic.E0(false);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2] */
    public static final p337za.G e(p144kotlin.jvm.internal.N n10, T t10) {
        n10.f47257a = t10.ticketLogic.D0();
        return p337za.G.f62060a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TicketPostProcessingResult c(boolean isLoggedIn, boolean needsUserRelatedRequest) {
        Exception excH = null;
        Exception excH2 = !isLoggedIn ? jp.tokyodisneyresort.portalapp.utils.Q.h("TicketPostProcessingLogic", new Ka.a() { // from class: V7.Q
            @Override // Ka.a
            public final Object invoke() {
                return T.d(this.f12056a);
            }
        }) : null;
        final p144kotlin.jvm.internal.N n10 = new p144kotlin.jvm.internal.N();
        if (isLoggedIn && !needsUserRelatedRequest) {
            excH = jp.tokyodisneyresort.portalapp.utils.Q.h("TicketPostProcessingLogic", new Ka.a() { // from class: V7.S
                @Override // Ka.a
                public final Object invoke() {
                    return T.e(n10, this);
                }
            });
        }
        Exception exc = excH;
        List<TicketGroupV3> listS = this.ticketLogic.S();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listS.iterator();
        while (it.hasNext()) {
            C4423q.B(arrayList, g1.m((TicketGroupV3) it.next()));
        }
        List listB0 = C4423q.b0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = listS.iterator();
        while (it2.hasNext()) {
            C4423q.B(arrayList2, g1.l((TicketGroupV3) it2.next()));
        }
        List listB1 = C4423q.b0(arrayList2);
        this.ticketLogic.C0(listS, isLoggedIn);
        return new TicketPostProcessingResult((GetEntryRequestOfferHistoriesResponseV2) n10.f47257a, excH2, exc, listB1, listB0);
    }
}
