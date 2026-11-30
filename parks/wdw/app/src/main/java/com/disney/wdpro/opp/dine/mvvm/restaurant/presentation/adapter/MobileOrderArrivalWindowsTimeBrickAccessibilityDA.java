package com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeBrickViewHolder;
import com.disney.wdpro.support.accessibility.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/adapter/MobileOrderArrivalWindowsTimeBrickAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/ui/adapter/time_slots/ArrivalWindowTimeBrickViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "arrivalWindowTimeBrickModelList", "<init>", "(Ljava/util/List;)V", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/ui/adapter/time_slots/ArrivalWindowTimeBrickViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;)V", "Ljava/util/List;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderArrivalWindowsTimeBrickAccessibilityDA implements a<ArrivalWindowTimeBrickViewHolder, MobileOrderArrivalWindowTimeBrickModel> {
    public static final int $stable = 8;

    @NotNull
    private final List<MobileOrderArrivalWindowTimeBrickModel> arrivalWindowTimeBrickModelList;

    public MobileOrderArrivalWindowsTimeBrickAccessibilityDA(@NotNull List<MobileOrderArrivalWindowTimeBrickModel> list) {
        Intrinsics.checkNotNullParameter(list, "arrivalWindowTimeBrickModelList");
        this.arrivalWindowTimeBrickModelList = list;
    }

    public void onBindViewHolderAccessibility(@NotNull ArrivalWindowTimeBrickViewHolder holder, @NotNull MobileOrderArrivalWindowTimeBrickModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        d dVar = new d(context);
        dVar.m(context.getString(R.string.opp_dine_arrival_window_time_brick_accessibility_format, item.getStartTime(), item.getEndTime())).j(this.arrivalWindowTimeBrickModelList.indexOf(item) + 1, this.arrivalWindowTimeBrickModelList.size()).k(R.string.accessibility_button_suffix);
        ((RecyclerView.g0) holder).itemView.setContentDescription(dVar.p());
    }
}
