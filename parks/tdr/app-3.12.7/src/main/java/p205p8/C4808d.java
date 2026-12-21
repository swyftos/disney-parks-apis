package p205p8;

import Ka.l;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.ticket.TicketGroupUpdatePrerequisiteException;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5737p;

/* JADX INFO: renamed from: p8.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TicketGroupUpdateLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B]\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012 \u0010\n\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0018\u00010\bj\u0004\u0018\u0001`\t0\u0005\u0012\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0018\u00010\bj\u0004\u0018\u0001`\t0\u0002\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R.\u0010\n\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0018\u00010\bj\u0004\u0018\u0001`\t0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0018\u00010\bj\u0004\u0018\u0001`\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Lp8/d;", "", "Lkotlin/Function0;", "Lp8/b;", "fetchTicketGroups", "Lkotlin/Function1;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "updateTicketInfo", "updateTicketGroupUseDate", "Ljava/util/Date;", "currentDate", "<init>", "(LKa/a;LKa/l;LKa/a;LKa/a;)V", "", "", "excludedTicketEncryptNos", "initialFetchResult", "Lp8/e;", "a", "(Ljava/util/Set;Lp8/b;)Lp8/e;", "LKa/a;", "b", "LKa/l;", "c", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4808d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<TicketGroupFetchResult> fetchTicketGroups;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l<List<? extends TicketGroupTicketV3>, Exception> updateTicketInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<Exception> updateTicketGroupUseDate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<Date> currentDate;

    /* JADX INFO: renamed from: p8.d$a */
    /* JADX INFO: compiled from: TicketGroupUpdateLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class a extends C4446q implements Ka.a<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f50097a = new a();

        a() {
            super(0, Date.class, "<init>", "<init>()V", 0);
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Date invoke() {
            return new Date();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4808d(Ka.a<TicketGroupFetchResult> fetchTicketGroups, l<? super List<? extends TicketGroupTicketV3>, ? extends Exception> updateTicketInfo, Ka.a<? extends Exception> updateTicketGroupUseDate, Ka.a<? extends Date> currentDate) {
        C4448t.f(fetchTicketGroups, "fetchTicketGroups");
        C4448t.f(updateTicketInfo, "updateTicketInfo");
        C4448t.f(updateTicketGroupUseDate, "updateTicketGroupUseDate");
        C4448t.f(currentDate, "currentDate");
        this.fetchTicketGroups = fetchTicketGroups;
        this.updateTicketInfo = updateTicketInfo;
        this.updateTicketGroupUseDate = updateTicketGroupUseDate;
        this.currentDate = currentDate;
    }

    public final TicketGroupUpdateResult a(Set<String> excludedTicketEncryptNos, TicketGroupFetchResult initialFetchResult) {
        C4448t.f(excludedTicketEncryptNos, "excludedTicketEncryptNos");
        ArrayList arrayList = new ArrayList();
        TicketGroupFetchResult ticketGroupFetchResultInvoke = initialFetchResult == null ? this.fetchTicketGroups.invoke() : initialFetchResult;
        TicketGroupUpdateError error = ticketGroupFetchResultInvoke.getError();
        boolean zIsEmpty = true;
        if (error != null) {
            if (initialFetchResult == null) {
                arrayList.add(error);
            }
            zIsEmpty = true ^ ticketGroupFetchResultInvoke.b().isEmpty();
        }
        List<TicketGroupV3> listB = ticketGroupFetchResultInvoke.b();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listB) {
            if (!C5737p.e(((TicketGroupV3) obj).Fn(), this.currentDate.invoke())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C4423q.B(arrayList3, ((TicketGroupV3) it.next()).Gn());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (!excludedTicketEncryptNos.contains(((TicketGroupTicketV3) obj2).Fn())) {
                arrayList4.add(obj2);
            }
        }
        if (!arrayList4.isEmpty()) {
            Exception excInvoke = this.updateTicketInfo.invoke(arrayList4);
            if (excInvoke != null) {
                arrayList.add(new TicketGroupUpdateError(EnumC4810f.FETCH_TICKET_INFO, excInvoke));
            }
        } else if (!zIsEmpty) {
            arrayList.add(new TicketGroupUpdateError(EnumC4810f.FETCH_TICKET_INFO, new TicketGroupUpdatePrerequisiteException("Ticket groups required to request ticket information were not available.")));
        }
        if (zIsEmpty) {
            Exception excInvoke2 = this.updateTicketGroupUseDate.invoke();
            if (excInvoke2 != null) {
                arrayList.add(new TicketGroupUpdateError(EnumC4810f.UPDATE_TICKET_GROUP_USE_DATE, excInvoke2));
            }
        } else {
            arrayList.add(new TicketGroupUpdateError(EnumC4810f.UPDATE_TICKET_GROUP_USE_DATE, new TicketGroupUpdatePrerequisiteException("Ticket groups required to update ticket group use dates were not available.")));
        }
        return new TicketGroupUpdateResult(listB, arrayList);
    }

    public /* synthetic */ C4808d(Ka.a aVar, l lVar, Ka.a aVar2, Ka.a aVar3, int i10, C4440k c4440k) {
        this(aVar, lVar, aVar2, (i10 & 8) != 0 ? a.f50097a : aVar3);
    }
}
