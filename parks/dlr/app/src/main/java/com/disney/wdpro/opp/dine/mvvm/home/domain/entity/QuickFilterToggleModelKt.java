package com.disney.wdpro.opp.dine.mvvm.home.domain.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.filters.n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/QuickFilterToggleModel;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "toComposeModel", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/QuickFilterToggleModel;)Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class QuickFilterToggleModelKt {
    @NotNull
    public static final n toComposeModel(@NotNull QuickFilterToggleModel quickFilterToggleModel) {
        Intrinsics.checkNotNullParameter(quickFilterToggleModel, "<this>");
        return new n(quickFilterToggleModel.getId(), quickFilterToggleModel.getText(), quickFilterToggleModel.getEnabled(), quickFilterToggleModel.getRetainState());
    }
}
