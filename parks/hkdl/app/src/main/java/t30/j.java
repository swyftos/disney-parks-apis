package t30;

import android.widget.LinearLayout;
import com.disney.wdpro.paymentsui.view.StoredValueSummaryView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r30.DisplayCard;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\t\u001a\u00020\b*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0010\u001a\u00020\u000f*\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0012\u001a\u00020\u000f*\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011\u001a'\u0010\u0013\u001a\u00020\u000f*\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u0011\u0010\u0015\u001a\u00020\u000f*\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0017\u001a\u00020\u000f*\u00020\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a!\u0010\u001d\u001a\u00020\u001c*\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010\u001f\u001a\u00020\u001c*\u00020\u0019¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"", "Lr30/b;", "Lg30/b;", "type", "", "f", "(Ljava/util/List;Lg30/b;)I", "Lg30/a;", "", "g", "(Ljava/util/List;Lg30/a;)Ljava/lang/String;", "Lv30/c;", "cardList", "Lv30/c$a;", "cardCount", "", "e", "(Lv30/c;Ljava/util/List;Lv30/c$a;)Z", "c", "d", "Lcom/disney/wdpro/payments/models/c;", "h", "(Lcom/disney/wdpro/payments/models/c;)Z", "i", "(Lr30/b;)Z", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView;", "view", "card", "", "b", "(Lv30/c;Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView;Lr30/b;)V", "a", "(Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView;)V", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisplayCardExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisplayCardExtensions.kt\ncom/disney/wdpro/paymentsui/utils/DisplayCardExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1#2:86\n774#3:87\n865#3,2:88\n774#3:90\n865#3,2:91\n774#3:93\n865#3,2:94\n774#3:96\n865#3,2:97\n774#3:99\n865#3,2:100\n*S KotlinDebug\n*F\n+ 1 DisplayCardExtensions.kt\ncom/disney/wdpro/paymentsui/utils/DisplayCardExtensionsKt\n*L\n17#1:87\n17#1:88,2\n21#1:90\n21#1:91,2\n25#1:93\n25#1:94,2\n33#1:96\n33#1:97,2\n40#1:99\n40#1:100,2\n*E\n"})
public final class j {
    public static final void a(StoredValueSummaryView storedValueSummaryView) {
        Intrinsics.checkNotNullParameter(storedValueSummaryView, "<this>");
        storedValueSummaryView.setEnabled(false);
        LinearLayout linearLayout = storedValueSummaryView.getBinding().cardSummaryLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "cardSummaryLayout");
        u.e(linearLayout, false, false, 2, null);
    }

    public static final void b(v30.c cVar, StoredValueSummaryView storedValueSummaryView, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(storedValueSummaryView, "view");
        Intrinsics.checkNotNullParameter(displayCard, "card");
        if (v30.e.f(cVar)) {
            a(storedValueSummaryView);
            return;
        }
        if (displayCard.getIssuer() == g30.b.GC && !v30.e.a(cVar)) {
            a(storedValueSummaryView);
            return;
        }
        if (displayCard.getIssuer() == g30.b.SV && !v30.e.b(cVar)) {
            a(storedValueSummaryView);
            return;
        }
        if (k.b((Double) cVar.h1().getValue())) {
            a(storedValueSummaryView);
            return;
        }
        double orderAmount = cVar.getOrderAmount();
        Double dH0 = cVar.H0();
        if (k.b(Double.valueOf(k.c(orderAmount - (dH0 != null ? dH0.doubleValue() : 0.0d), 2)))) {
            a(storedValueSummaryView);
        }
    }

    public static final boolean c(v30.c cVar, List<DisplayCard> list, v30.c.Companion companion) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(list, "cardList");
        Intrinsics.checkNotNullParameter(companion, "cardCount");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!k.b(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                arrayList.add(obj);
            }
        }
        Double d = (Double) cVar.h1().getValue();
        return d != null && (k.b(Double.valueOf(d.doubleValue())) ^ true) && companion.d() > arrayList.size() && companion.b() > f(arrayList, g30.b.GC);
    }

    public static final boolean d(v30.c cVar, List<DisplayCard> list, v30.c.Companion companion) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(list, "cardList");
        Intrinsics.checkNotNullParameter(companion, "cardCount");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!k.b(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                arrayList.add(obj);
            }
        }
        Double d = (Double) cVar.h1().getValue();
        return d != null && (k.b(Double.valueOf(d.doubleValue())) ^ true) && companion.d() > arrayList.size() && companion.c() > f(arrayList, g30.b.SV);
    }

    public static final boolean e(v30.c cVar, List<DisplayCard> list, v30.c.Companion companion) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(list, "cardList");
        Intrinsics.checkNotNullParameter(companion, "cardCount");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!k.b(Double.valueOf(((DisplayCard) obj).getAppliedAmount()))) {
                arrayList.add(obj);
            }
        }
        Double d = (Double) cVar.h1().getValue();
        if (d == null || !(!k.b(Double.valueOf(d.doubleValue()))) || companion.d() <= arrayList.size()) {
            return false;
        }
        return companion.b() > f(arrayList, g30.b.GC) || companion.c() > f(arrayList, g30.b.SV);
    }

    public static final int f(List<DisplayCard> list, g30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "type");
        if (list == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            DisplayCard displayCard = (DisplayCard) obj;
            if (displayCard.getIssuer() == bVar && !k.b(Double.valueOf(displayCard.getAppliedAmount()))) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public static final String g(List<DisplayCard> list, g30.a aVar) {
        int size;
        Intrinsics.checkNotNullParameter(aVar, "type");
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                DisplayCard displayCard = (DisplayCard) obj;
                if (displayCard.getDetails().e() == aVar && !k.b(Double.valueOf(displayCard.getAppliedAmount()))) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        return String.valueOf(size);
    }

    public static final boolean h(com.disney.wdpro.payments.models.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return cVar.e() == g30.a.DVIC;
    }

    public static final boolean i(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "<this>");
        return h(displayCard.getDetails());
    }
}
