package p311xa;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import p101h8.c;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PriorityPassInfoExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003¨\u0006\t"}, d2 = {"Lh8/c;", "", "c", "(Lh8/c;)Z", "", "b", "(Lh8/c;)Ljava/lang/String;", "a", "hasCancelableTicket", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class L0 {
    public static final boolean a(c cVar) {
        C4448t.f(cVar, "<this>");
        List<FastPassStandardEntitlementV2> listFf = cVar.ff();
        if (listFf != null && listFf.isEmpty()) {
            return false;
        }
        Iterator<T> it = listFf.iterator();
        while (it.hasNext()) {
            if (((FastPassStandardEntitlementV2) it.next()).Fn()) {
                return true;
            }
        }
        return false;
    }

    public static final String b(c cVar) {
        C4448t.f(cVar, "<this>");
        if (cVar.getFacility() instanceof AttractionV2) {
            return ((AttractionV2) cVar.getFacility()).Fn();
        }
        return null;
    }

    public static final boolean c(c cVar) {
        C4448t.f(cVar, "<this>");
        return a(cVar) && A.u(cVar, new Date(), null, 2, null);
    }
}
