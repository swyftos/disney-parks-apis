package com.disney.wdpro.ma.view_commons.providers;

import java.util.Comparator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/providers/MASortingProvider;", "ItemType", "", "getSortingComparator", "Ljava/util/Comparator;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MASortingProvider<ItemType> {
    @NotNull
    Comparator<ItemType> getSortingComparator();
}
