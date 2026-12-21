package p205p8;

import Ka.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.exceptions.TicketInfoNotFoundException;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;

/* JADX INFO: compiled from: TicketLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aC\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "Lkotlin/Function1;", "", "", "requestAndSave", "a", "(Ljava/util/List;LKa/l;)Ljava/util/Set;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class D {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.util.ArrayList, java.util.Collection] */
    public static final Set<String> a(List<? extends TicketGroupTicketV3> tickets, l<? super List<? extends TicketGroupTicketV3>, ? extends Set<String>> requestAndSave) {
        C4448t.f(tickets, "tickets");
        C4448t.f(requestAndSave, "requestAndSave");
        N n10 = new N();
        n10.f47257a = tickets;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i10 = 0; i10 < 2; i10++) {
            if (((List) n10.f47257a).isEmpty()) {
                return linkedHashSet;
            }
            Set<String> setInvoke = requestAndSave.invoke(n10.f47257a);
            C4423q.B(linkedHashSet, setInvoke);
            Iterable iterable = (Iterable) n10.f47257a;
            ?? arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!setInvoke.contains(((TicketGroupTicketV3) obj).Fn())) {
                    arrayList.add(obj);
                }
            }
            n10.f47257a = arrayList;
        }
        if (!((Collection) n10.f47257a).isEmpty()) {
            Iterable iterable2 = (Iterable) n10.f47257a;
            ArrayList arrayList2 = new ArrayList(C4423q.v(iterable2, 10));
            Iterator it = iterable2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((TicketGroupTicketV3) it.next()).Fn());
            }
            throw new TicketInfoNotFoundException(arrayList2, linkedHashSet);
        }
        return linkedHashSet;
    }
}
