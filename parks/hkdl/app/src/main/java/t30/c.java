package t30;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"", "Lcom/disney/wdpro/payments/models/a;", "a", "(Ljava/util/List;)Ljava/util/List;", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddressListExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressListExtensions.kt\ncom/disney/wdpro/paymentsui/utils/AddressListExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,14:1\n1869#2,2:15\n*S KotlinDebug\n*F\n+ 1 AddressListExtensions.kt\ncom/disney/wdpro/paymentsui/utils/AddressListExtensionsKt\n*L\n7#1:15,2\n*E\n"})
public final class c {
    public static final List<com.disney.wdpro.payments.models.a> a(List<? extends com.disney.wdpro.payments.models.a> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (com.disney.wdpro.payments.models.a aVar : list) {
            if (!arrayList.contains(aVar)) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }
}
