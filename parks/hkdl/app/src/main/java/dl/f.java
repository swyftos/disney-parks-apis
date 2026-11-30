package dl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlfulfillment.data.model.FulfillmentOrderDiscount;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderDiscount;", C4Constants.LogDomain.DEFAULT, "originalPrice", C4Constants.LogDomain.DEFAULT, "a", "(Ljava/util/List;D)Ljava/lang/String;", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nFulfillmentOrderProduct.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FulfillmentOrderProduct.kt\ncom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
public final class f {
    public static final String a(List<FulfillmentOrderDiscount> list, double d) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            Double discountAmount = ((FulfillmentOrderDiscount) it.next()).getDiscountAmount();
            dDoubleValue += discountAmount != null ? discountAmount.doubleValue() : 0.0d;
        }
        if (d <= 0.0d || dDoubleValue < 0.0d || dDoubleValue > d) {
            return "0.00%";
        }
        String str = String.format("%.2f%%", Arrays.copyOf(new Object[]{Double.valueOf((dDoubleValue / d) * ((double) 100))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
