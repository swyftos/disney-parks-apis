package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.SimpleTextRecyclerModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaRecyclerModelWrapper;", "model", "", "setInitialModelWrapper", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaRecyclerModelWrapper;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSeatingAreaAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeatingAreaAdapter.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1#2:27\n*E\n"})
public final class SeatingAreaAdapter extends e<g> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeatingAreaAdapter(@NotNull Map<Integer, ? extends c<?, ?>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void setInitialModelWrapper(@NotNull SeatingAreaRecyclerModelWrapper model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List<T> list = this.items;
        list.clear();
        SimpleTextRecyclerModel seatingAreaDescriptionModel = model.getSeatingAreaDescriptionModel();
        if (seatingAreaDescriptionModel != null) {
            list.add(seatingAreaDescriptionModel);
        }
        SeatingAreaChartRecyclerModel seatingAreaChartRecyclerModel = model.getSeatingAreaChartRecyclerModel();
        if (seatingAreaChartRecyclerModel != null) {
            list.add(seatingAreaChartRecyclerModel);
        }
        List<SeatingAreaCategoryRecyclerModel> seatingAreaCategoryRecyclerModel = model.getSeatingAreaCategoryRecyclerModel();
        if (seatingAreaCategoryRecyclerModel != null) {
            list.addAll(seatingAreaCategoryRecyclerModel);
        }
        SimpleTextRecyclerModel seatingAreaDisclaimerModel = model.getSeatingAreaDisclaimerModel();
        if (seatingAreaDisclaimerModel != null) {
            list.add(seatingAreaDisclaimerModel);
        }
        notifyDataSetChanged();
    }
}
