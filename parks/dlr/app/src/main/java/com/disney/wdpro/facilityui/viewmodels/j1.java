package com.disney.wdpro.facilityui.viewmodels;

import co.CategoryItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/j1;", "Lcom/disney/wdpro/facilityui/viewmodels/c2;", "", "Lco/b;", "categories", "", "Z0", "(Ljava/util/List;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapPeekViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapPeekViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/GenericMapPeekViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1#2:37\n*E\n"})
public final class j1 extends c2 {
    @Override // com.disney.wdpro.facilityui.viewmodels.c2
    public void Z0(@NotNull List<CategoryItem> categories) {
        Object next;
        Intrinsics.checkNotNullParameter(categories, "categories");
        if (categories.isEmpty()) {
            return;
        }
        Iterator<T> it = categories.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((CategoryItem) next).getIsDefaultDashboardCategory());
        CategoryItem categoryItem = (CategoryItem) next;
        if (categoryItem == null) {
            categoryItem = categories.get(0);
        }
        X0(categoryItem, false);
    }
}
