package p311xa;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: xa.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExceptionPriorityExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0010\u0012\f\u0012\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"+\u0010\b\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002*\u0010\u0012\f\u0012\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lxa/K0;", "b", "(Ljava/util/List;)Lxa/K0;", "a", "(Ljava/util/List;)Ljava/lang/Exception;", "topPriorityException", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5744t {
    public static final Exception a(List<? extends Exception> list) {
        C4448t.f(list, "<this>");
        PriorityExceptionSelection priorityExceptionSelectionB = b(list);
        if (priorityExceptionSelectionB != null) {
            return priorityExceptionSelectionB.getException();
        }
        return null;
    }

    public static final PriorityExceptionSelection b(List<? extends Exception> list) {
        Object next;
        Object next2;
        C4448t.f(list, "<this>");
        List listB0 = C4423q.b0(C4423q.i0(list));
        Object obj = null;
        if (listB0.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listB0) {
            if (C5742s.Q((Exception) obj2)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (obj3 instanceof ApiException) {
                arrayList2.add(obj3);
            }
        }
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C4423q.B(arrayList3, ((ApiException) it.next()).b());
            }
            return new PriorityExceptionSelection(new ApiException(arrayList3), (Exception) C4423q.l0(arrayList2));
        }
        Iterator it2 = listB0.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!(((Exception) next) instanceof ApiException));
        Exception exc = (Exception) next;
        if (exc == null) {
            Iterator it3 = listB0.iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (!(((Exception) next2) instanceof UnavailableException));
            exc = (Exception) next2;
            if (exc == null) {
                for (Object obj4 : listB0) {
                    if (((Exception) obj4) instanceof ServerErrorException) {
                        obj = obj4;
                        break;
                    }
                }
                exc = (Exception) obj;
                if (exc == null) {
                    exc = (Exception) C4423q.l0(listB0);
                }
            }
        }
        return new PriorityExceptionSelection(exc, exc);
    }
}
