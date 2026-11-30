package com.disney.commerce.hkdlcommercelib.features.membership.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountOfferDisplayModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/DiscountUseCase;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getToggleAllCheckboxRes", C4Constants.LogDomain.DEFAULT, "currentDisplayList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemDisplayModel;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDiscountUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiscountUseCase.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/domain/DiscountUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,34:1\n1563#2:35\n1634#2,3:36\n1740#2,3:39\n2746#2,3:42\n1761#2,3:45\n1740#2,3:48\n*S KotlinDebug\n*F\n+ 1 DiscountUseCase.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/domain/DiscountUseCase\n*L\n11#1:35\n11#1:36,3\n12#1:39,3\n13#1:42,3\n14#1:45,3\n15#1:48,3\n*E\n"})
public final class DiscountUseCase {
    public static final int $stable = 0;

    @Inject
    public DiscountUseCase() {
    }

    public final int getToggleAllCheckboxRes(List<DiscountItemDisplayModel> currentDisplayList) {
        boolean z;
        boolean z2;
        if (currentDisplayList == null || currentDisplayList.isEmpty()) {
            return R.drawable.icon_checkbox_unselected;
        }
        List<DiscountItemDisplayModel> list = currentDisplayList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((DiscountItemDisplayModel) it.next()).getOfferDisplayList());
        }
        List listFlatten = CollectionsKt.flatten(arrayList);
        boolean z3 = listFlatten instanceof Collection;
        boolean z4 = false;
        if (!z3 || !listFlatten.isEmpty()) {
            Iterator it2 = listFlatten.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
                if (!((DiscountOfferDisplayModel) it2.next()).isSelected()) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (!z3 || !listFlatten.isEmpty()) {
            Iterator it3 = listFlatten.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = true;
                    break;
                }
                if (((DiscountOfferDisplayModel) it3.next()).isSelected()) {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = true;
            break;
        }
        if (!z3 || !listFlatten.isEmpty()) {
            Iterator it4 = listFlatten.iterator();
            while (it4.hasNext()) {
                if (((DiscountOfferDisplayModel) it4.next()).isSelected()) {
                    if (!z3 || !listFlatten.isEmpty()) {
                        Iterator it5 = listFlatten.iterator();
                        while (it5.hasNext()) {
                            if (!((DiscountOfferDisplayModel) it5.next()).isSelected()) {
                                z4 = true;
                                break;
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        if (z) {
            return R.drawable.icon_checkbox_selected;
        }
        if (!z2 && z4) {
            return R.drawable.icon_checkbox_selected_not_all;
        }
        return R.drawable.icon_checkbox_unselected;
    }
}
