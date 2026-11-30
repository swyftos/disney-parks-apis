package tl;

import android.annotation.SuppressLint;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.utilities.DateTimeUtils;
import com.disney.hkdlfulfillment.data.model.FulfillmentOrderProductItem;
import com.disney.hkdlfulfillment.data.model.FulfillmentOrderProductItemPoiDatas;
import com.disney.hkdlfulfillment.data.model.ItemOption;
import com.disney.hkdlfulfillment.data.model.ItemOptionGroupList;
import com.disney.wdpro.facility.model.Facility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import js.m;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ltl/g;", C4Constants.LogDomain.DEFAULT, "a", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: tl.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ1\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ltl/g$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductItem;", "itemOptionGroupList", C4Constants.LogDomain.DEFAULT, "a", "(Ljava/util/List;)Ljava/lang/String;", "itemList", "Ljs/m;", "facilityRepository", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "hkdlCommonResourceManager", "b", "(Ljava/util/List;Ljs/m;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;)Ljava/lang/String;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nOrderHistoryMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderHistoryMapper.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryMapper$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1869#2:118\n1878#2,2:119\n1869#2:121\n1869#2:122\n1878#2,3:123\n1870#2:126\n1870#2:127\n1880#2:128\n1870#2:129\n1617#2,9:130\n1869#2:139\n1870#2:141\n1626#2:142\n774#2:143\n865#2,2:144\n1617#2,9:146\n1869#2:155\n1870#2:157\n1626#2:158\n1878#2,3:159\n1#3:140\n1#3:156\n*S KotlinDebug\n*F\n+ 1 OrderHistoryMapper.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderHistoryMapper$Companion\n*L\n17#1:118\n18#1:119,2\n32#1:121\n37#1:122\n38#1:123,3\n37#1:126\n32#1:127\n18#1:128\n17#1:129\n76#1:130,9\n76#1:139\n76#1:141\n76#1:142\n78#1:143\n78#1:144,2\n79#1:146,9\n79#1:155\n79#1:157\n79#1:158\n106#1:159,3\n76#1:140\n79#1:156\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(List<FulfillmentOrderProductItem> itemOptionGroupList) {
            if (itemOptionGroupList == null) {
                return null;
            }
            String str = C4Constants.LogDomain.DEFAULT;
            for (FulfillmentOrderProductItem fulfillmentOrderProductItem : itemOptionGroupList) {
                int i = 0;
                for (Object obj : fulfillmentOrderProductItem.b()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ItemOptionGroupList itemOptionGroupList2 = (ItemOptionGroupList) obj;
                    if (i == 0) {
                        if (str != null && str.length() > 0) {
                            str = ((Object) str) + " ";
                        }
                    } else if (str != null && !StringsKt.isBlank(str)) {
                        str = ((Object) str) + " ";
                    }
                    boolean z = false;
                    for (ItemOption itemOption : itemOptionGroupList2.a()) {
                        str = ((Object) str) + itemOption.getItemOptionName();
                        List<ItemOptionGroupList> listA = itemOption.a();
                        if (listA != null) {
                            for (ItemOptionGroupList itemOptionGroupList3 : listA) {
                                int i3 = 0;
                                for (Object obj2 : itemOptionGroupList3.a()) {
                                    int i4 = i3 + 1;
                                    if (i3 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    ItemOption itemOption2 = (ItemOption) obj2;
                                    String str2 = ((Object) str) + (i3 == 0 ? " (" : " ");
                                    String str3 = ((Object) str2) + itemOption2.getItemOptionName();
                                    str = ((Object) str3) + (i3 == itemOptionGroupList3.a().size() + (-1) ? ")" : ";");
                                    i3 = i4;
                                }
                            }
                        }
                        z = true;
                    }
                    if (z && i < fulfillmentOrderProductItem.b().size() - 1) {
                        str = ((Object) str) + ";";
                    }
                    i = i2;
                }
            }
            return str;
        }

        @SuppressLint({"VisibleForTests"})
        public final String b(List<FulfillmentOrderProductItem> itemList, m facilityRepository, HKDLCommonResourceManager hkdlCommonResourceManager) {
            String str;
            String name;
            String str2;
            Intrinsics.checkNotNullParameter(facilityRepository, "facilityRepository");
            Intrinsics.checkNotNullParameter(hkdlCommonResourceManager, "hkdlCommonResourceManager");
            try {
                Result.Companion companion = Result.Companion;
                if (itemList == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = itemList.iterator();
                while (it.hasNext()) {
                    List<FulfillmentOrderProductItemPoiDatas> listC = ((FulfillmentOrderProductItem) it.next()).c();
                    if (listC != null) {
                        arrayList.add(listC);
                    }
                }
                List listFlatten = CollectionsKt.flatten(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listFlatten) {
                    FulfillmentOrderProductItemPoiDatas fulfillmentOrderProductItemPoiDatas = (FulfillmentOrderProductItemPoiDatas) obj;
                    if (fulfillmentOrderProductItemPoiDatas.getTimeslotFrom() != null || fulfillmentOrderProductItemPoiDatas.getTimeslotUntil() != null) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    str = C4Constants.LogDomain.DEFAULT;
                    if (!zHasNext) {
                        break;
                    }
                    FulfillmentOrderProductItemPoiDatas fulfillmentOrderProductItemPoiDatas2 = (FulfillmentOrderProductItemPoiDatas) it2.next();
                    Facility facilityFindWithId = facilityRepository.findWithId(fulfillmentOrderProductItemPoiDatas2.getFacilityId());
                    if (facilityFindWithId == null || (name = facilityFindWithId.getName()) == null) {
                        name = C4Constants.LogDomain.DEFAULT;
                    }
                    if (!StringsKt.isBlank(name)) {
                        str = name + " ";
                    }
                    if (fulfillmentOrderProductItemPoiDatas2.getTimeslotFrom() != null && fulfillmentOrderProductItemPoiDatas2.getTimeslotUntil() != null) {
                        DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
                        str2 = str + "(" + DateTimeUtils.formatTime$default(dateTimeUtils, fulfillmentOrderProductItemPoiDatas2.getTimeslotFrom(), null, null, null, 14, null) + " - " + DateTimeUtils.formatTime$default(dateTimeUtils, fulfillmentOrderProductItemPoiDatas2.getTimeslotUntil(), null, null, null, 14, null) + ")";
                    } else if (fulfillmentOrderProductItemPoiDatas2.getTimeslotFrom() != null) {
                        str2 = str + "(" + DateTimeUtils.formatTime$default(DateTimeUtils.INSTANCE, fulfillmentOrderProductItemPoiDatas2.getTimeslotFrom(), null, null, null, 14, null) + ")";
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        arrayList3.add(str2);
                    }
                }
                if (arrayList3.isEmpty()) {
                    return null;
                }
                int i = 0;
                for (Object obj2 : arrayList3) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str3 = ((Object) str) + ((String) obj2);
                    if (i != arrayList3.size() - 1) {
                        str = ((Object) str3) + " ";
                    } else {
                        str = str3;
                    }
                    i = i2;
                }
                return str;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Object obj3 = Result.constructor-impl(ResultKt.createFailure(th));
                return (String) (Result.isFailure-impl(obj3) ? null : obj3);
            }
        }

        private Companion() {
        }
    }
}
