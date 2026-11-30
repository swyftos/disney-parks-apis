package com.disney.wdpro.sag.common.ext;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.model.ShoppingBag;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\u0016\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0001¨\u0006\u0006"}, d2 = {"getFacilityId", "", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "getFacilityName", "getBagItemsSku", "separator", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSessionExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionExt.kt\ncom/disney/wdpro/sag/common/ext/SessionExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,28:1\n1563#2:29\n1634#2,3:30\n*S KotlinDebug\n*F\n+ 1 SessionExt.kt\ncom/disney/wdpro/sag/common/ext/SessionExtKt\n*L\n25#1:29\n25#1:30,3\n*E\n"})
public final class SessionExtKt {
    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    @NotNull
    public static final String getBagItemsSku(@Nullable ScanAndGoSession scanAndGoSession, @NotNull String str) {
        String strJoinToString$default;
        ShoppingBag shoppingBag;
        List<BagItem> bagItems;
        Intrinsics.checkNotNullParameter(str, "separator");
        if (scanAndGoSession == null || (shoppingBag = scanAndGoSession.getShoppingBag()) == null || (bagItems = shoppingBag.getBagItems()) == null) {
            strJoinToString$default = null;
        } else {
            List<BagItem> list = bagItems;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BagItem) it.next()).getSku());
            }
            List list2 = CollectionsKt.toList(arrayList);
            if (list2 != null) {
                strJoinToString$default = CollectionsKt.joinToString$default(list2, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            } else {
                strJoinToString$default = null;
            }
        }
        return strJoinToString$default == null ? "" : strJoinToString$default;
    }

    public static /* synthetic */ String getBagItemsSku$default(ScanAndGoSession scanAndGoSession, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE;
        }
        return getBagItemsSku(scanAndGoSession, str);
    }

    @NotNull
    public static final String getFacilityId(@Nullable ScanAndGoSession scanAndGoSession) {
        Facility facility;
        String id = (scanAndGoSession == null || (facility = scanAndGoSession.getFacility()) == null) ? null : facility.getId();
        return id == null ? "" : id;
    }

    @NotNull
    public static final String getFacilityName(@Nullable ScanAndGoSession scanAndGoSession) {
        Facility facility;
        String name = (scanAndGoSession == null || (facility = scanAndGoSession.getFacility()) == null) ? null : facility.getName();
        return name == null ? "" : name;
    }
}
