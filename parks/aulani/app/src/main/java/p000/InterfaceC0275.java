package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏϏϏκϏ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u001c\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/statistics/SimpleEventMiddleware;", "Lcom/assaabloy/mobilekeys/api/internal/statistics/EventMiddleware;", "process", "Lcom/assaabloy/mobilekeys/api/internal/statistics/StatisticsEvent;", "event", "", "events", "", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
public interface InterfaceC0275 extends InterfaceC0298 {

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏϏϏκϏ$κϏϏϏϏκϏ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static final class C0276 {
        /* JADX INFO: renamed from: ѕѕ0455ѕ0455ѕѕ, reason: contains not printable characters */
        public static List<InterfaceC0309> m116504550455(InterfaceC0275 interfaceC0275, Iterable<? extends InterfaceC0309> iterable) {
            Intrinsics.checkParameterIsNotNull(iterable, C0441.m1557040F040F040F040F("0@.6;9", (char) (C0419.m1520046D046D046D() ^ 402053432), (char) (C0421.m1523046D046D046D046D() ^ (-2116079862)), (char) (C0419.m1520046D046D046D() ^ 402053594)));
            ArrayList arrayList = new ArrayList();
            Iterator<? extends InterfaceC0309> it = iterable.iterator();
            while (it.hasNext()) {
                InterfaceC0309 interfaceC0309Mo11060471047104710471 = interfaceC0275.mo11060471047104710471(it.next());
                if (interfaceC0309Mo11060471047104710471 != null) {
                    arrayList.add(interfaceC0309Mo11060471047104710471);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: ѱ04710471047104710471ѱ */
    List<InterfaceC0309> mo110504710471047104710471(Iterable<? extends InterfaceC0309> iterable);

    /* JADX INFO: renamed from: ѱ0471ѱ047104710471ѱ */
    InterfaceC0309 mo11060471047104710471(InterfaceC0309 interfaceC0309);
}
