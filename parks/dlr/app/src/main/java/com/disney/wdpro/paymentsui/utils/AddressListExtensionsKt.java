package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.payments.models.Address;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"filterAddresses", "", "Lcom/disney/wdpro/payments/models/Address;", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddressListExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressListExtensions.kt\ncom/disney/wdpro/paymentsui/utils/AddressListExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,14:1\n1869#2,2:15\n*S KotlinDebug\n*F\n+ 1 AddressListExtensions.kt\ncom/disney/wdpro/paymentsui/utils/AddressListExtensionsKt\n*L\n7#1:15,2\n*E\n"})
public final class AddressListExtensionsKt {
    @NotNull
    public static final List<Address> filterAddresses(@NotNull List<? extends Address> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Address address : list) {
            if (!arrayList.contains(address)) {
                arrayList.add(address);
            }
        }
        return arrayList;
    }
}
