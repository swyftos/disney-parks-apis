package com.disney.wdpro.opp.dine.mvvm.core.ext;

import com.disney.wdpro.fnb.commons.compose.ui.components.filters.n;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopy;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilterId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Filter;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilter;", "toMobileOrderFilter", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy$Filter;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilter;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "toFilterToggleModel", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilter;)Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FilterExtensionsKt {
    @NotNull
    public static final n toFilterToggleModel(@NotNull MobileOrderFilter mobileOrderFilter) {
        Intrinsics.checkNotNullParameter(mobileOrderFilter, "<this>");
        return new n(mobileOrderFilter.getId(), mobileOrderFilter.getName(), mobileOrderFilter.getEnable(), false, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static final MobileOrderFilter toMobileOrderFilter(@NotNull MobileOrderCopy.Filter filter, @NotNull String str) {
        Intrinsics.checkNotNullParameter(filter, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        String title = filter.getTitle();
        if (title == null) {
            title = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String str2 = title;
        Double value = filter.getValue();
        Integer order = filter.getOrder();
        return new MobileOrderFilter(str, str2, false, value, order != null ? order.intValue() : 0, !Intrinsics.areEqual(str, MobileOrderFilterId.NEAR_BY.getId()), 4, null);
    }
}
