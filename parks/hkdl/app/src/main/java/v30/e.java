package v30;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r30.DisplayCard;
import t30.j;
import t30.k;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\u0003¨\u0006\t"}, d2 = {"Lv30/c;", "", "c", "(Lv30/c;)Z", "e", "d", "f", "a", "b", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1408:1\n774#2:1409\n865#2,2:1410\n1761#2,3:1412\n774#2:1415\n865#2,2:1416\n1761#2,3:1418\n774#2:1421\n865#2,2:1422\n1761#2,3:1424\n774#2:1427\n865#2,2:1428\n1761#2,3:1430\n774#2:1433\n865#2,2:1434\n774#2:1436\n865#2,2:1437\n*S KotlinDebug\n*F\n+ 1 PaymentViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelKt\n*L\n1391#1:1409\n1391#1:1410,2\n1391#1:1412,3\n1392#1:1415\n1392#1:1416,2\n1392#1:1418,3\n1397#1:1421\n1397#1:1422,2\n1397#1:1424,3\n1398#1:1427\n1398#1:1428,2\n1398#1:1430,3\n1401#1:1433\n1401#1:1434,2\n1405#1:1436\n1405#1:1437,2\n*E\n"})
public final class e {
    public static final boolean a(c cVar) {
        int iF;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        List list = (List) cVar.i0().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!k.b(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                    arrayList.add(obj);
                }
            }
            iF = j.f(arrayList, g30.b.GC);
        } else {
            iF = 0;
        }
        return iF < cVar.b0().b();
    }

    public static final boolean b(c cVar) {
        int iF;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        List list = (List) cVar.i0().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!k.b(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                    arrayList.add(obj);
                }
            }
            iF = j.f(arrayList, g30.b.SV);
        } else {
            iF = 0;
        }
        return iF < cVar.b0().c();
    }

    public static final boolean c(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return (a(cVar) && b(cVar)) || d(cVar);
    }

    public static final boolean d(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (cVar.b0().e() <= 2) {
            return true;
        }
        List list = (List) cVar.i0().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (k.b(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((DisplayCard) it.next()).getIssuer() == g30.b.GC) {
                        return false;
                    }
                }
            }
        }
        List list2 = (List) cVar.i0().getValue();
        if (list2 == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (k.b(Double.valueOf(((DisplayCard) obj2).getAppliedAmount()))) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            return true;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            if (((DisplayCard) it2.next()).getIssuer() == g30.b.SV) {
                return false;
            }
        }
        return true;
    }

    public static final boolean e(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return (a(cVar) && b(cVar) && d(cVar)) ? false : true;
    }

    public static final boolean f(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (cVar.b0().e() > 2) {
            return false;
        }
        List list = (List) cVar.i0().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (k.a(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((DisplayCard) it.next()).getIssuer() == g30.b.GC) {
                        return false;
                    }
                }
            }
        }
        List list2 = (List) cVar.i0().getValue();
        if (list2 == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (k.a(Double.valueOf(((DisplayCard) obj2).getAppliedAmount()))) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            return true;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            if (((DisplayCard) it2.next()).getIssuer() == g30.b.SV) {
                return false;
            }
        }
        return true;
    }
}
