package t30;

import android.content.Context;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r30.DisplayCard;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\u000b\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\r\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0013\u001a\u00020\u0012*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\u00020\u0012*\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Ljava/lang/Error;", "Lkotlin/Error;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/payments/models/m;", "processedCards", "", "Lr30/b;", "displayCards", "", "error", "a", "(Ljava/lang/Error;Landroid/content/Context;Lcom/disney/wdpro/payments/models/m;Ljava/util/List;Ljava/lang/Throwable;)Ljava/lang/Error;", "b", "(Ljava/lang/Error;Lcom/disney/wdpro/payments/models/m;Ljava/lang/Throwable;)Ljava/lang/Error;", "Lv30/c;", "Lv30/a;", "creditCardEntryViewModel", "", "c", "(Lv30/c;Lv30/a;)Z", "Lv30/g;", "storedValueEntryViewModel", "d", "(Lv30/c;Lv30/g;)Z", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrorExentions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorExentions.kt\ncom/disney/wdpro/paymentsui/utils/ErrorExentionsKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n216#2:73\n217#2:76\n1869#3,2:74\n*S KotlinDebug\n*F\n+ 1 ErrorExentions.kt\ncom/disney/wdpro/paymentsui/utils/ErrorExentionsKt\n*L\n16#1:73\n16#1:76\n17#1:74,2\n*E\n"})
public final class x {
    public static final Error a(Error error, Context context, com.disney.wdpro.payments.models.m mVar, List<DisplayCard> list, Throwable th) {
        Intrinsics.checkNotNullParameter(error, "<this>");
        Intrinsics.checkNotNullParameter(list, "displayCards");
        if (mVar == null) {
            return new r30.d(context != null ? f0.d(context, "payment_system_banner_error") : null, th);
        }
        Map<String, com.disney.wdpro.payments.models.b> mapB = mVar.b();
        Intrinsics.checkNotNullExpressionValue(mapB, "getDeclined(...)");
        for (Map.Entry<String, com.disney.wdpro.payments.models.b> entry : mapB.entrySet()) {
            for (DisplayCard displayCard : list) {
                if (Intrinsics.areEqual(entry.getKey(), displayCard.getDetails().o())) {
                    String strValueOf = String.valueOf(displayCard.getIssuer());
                    if (Intrinsics.areEqual(strValueOf, "GC")) {
                        return new r30.c(context != null ? f0.e(context, "payment_sv_decline_banner_error", "Disney Gift Card") : null, null);
                    }
                    if (Intrinsics.areEqual(strValueOf, "SV")) {
                        return new r30.c(context != null ? f0.e(context, "payment_sv_decline_banner_error", "Disney Rewards Redemption Card") : null, null);
                    }
                    return new r30.c(context != null ? f0.e(context, "payment_sv_decline_banner_error", "Credit Card") : null, null);
                }
            }
        }
        return new r30.d(context != null ? f0.d(context, "payment_system_banner_error") : null, th);
    }

    public static final Error b(Error error, com.disney.wdpro.payments.models.m mVar, Throwable th) {
        Intrinsics.checkNotNullParameter(error, "<this>");
        if (mVar == null) {
            return null;
        }
        e.INSTANCE.p();
        return new r30.d(null, th);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    public static final boolean c(v30.c cVar, v30.a aVar) {
        List list;
        List mutableList;
        List mutableList2;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "creditCardEntryViewModel");
        List list2 = (List) cVar.h0().getValue();
        if (list2 == null || (mutableList2 = CollectionsKt.toMutableList(list2)) == null) {
            list = (List) cVar.I0().getValue();
            if (list == null && (mutableList = CollectionsKt.toMutableList(list)) != null) {
                String strO = aVar.U().o();
                if (!d.t(mutableList, strO != null ? strO : "")) {
                    return false;
                }
            }
        } else {
            String strO2 = aVar.U().o();
            if (strO2 == null) {
                strO2 = "";
            }
            if (!d.t(mutableList2, strO2)) {
                list = (List) cVar.I0().getValue();
                return list == null ? false : false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public static final boolean d(v30.c cVar, v30.g gVar) {
        List list;
        List mutableList;
        List mutableList2;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(gVar, "storedValueEntryViewModel");
        List<DisplayCard> listF0 = cVar.F0();
        if (listF0 == null || (mutableList2 = CollectionsKt.toMutableList(listF0)) == null) {
            list = (List) cVar.I0().getValue();
            if (list == null && (mutableList = CollectionsKt.toMutableList(list)) != null) {
                String strO = gVar.O();
                if (!d.u(mutableList, strO != null ? strO : "")) {
                    return false;
                }
            }
        } else {
            String strO2 = gVar.O();
            if (strO2 == null) {
                strO2 = "";
            }
            if (!d.u(mutableList2, strO2)) {
                list = (List) cVar.I0().getValue();
                return list == null ? false : false;
            }
        }
        return true;
    }
}
