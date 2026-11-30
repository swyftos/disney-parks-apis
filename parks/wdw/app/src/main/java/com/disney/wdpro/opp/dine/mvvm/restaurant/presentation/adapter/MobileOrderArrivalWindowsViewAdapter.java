package com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.adapter;

import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeBrickViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/adapter/MobileOrderArrivalWindowsViewAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "Lcom/disney/wdpro/opp/dine/ui/adapter/time_slots/ArrivalWindowTimeBrickViewHolder$ArrivalWindowViewHolderActions;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/adapter/time_slots/ArrivalWindowTimeBrickViewHolder$ArrivalWindowViewHolderActions;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "arrivalWindowTimeBrickModelList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setArrivalTimeWindows", "(Ljava/util/List;)V", "newSelectedTimeBrick", "setSelectedArrivalWindow", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;)V", "selectedTimeBrick", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderArrivalWindowsViewAdapter extends b {
    public static final int $stable = 8;

    @Nullable
    private MobileOrderArrivalWindowTimeBrickModel selectedTimeBrick;

    public MobileOrderArrivalWindowsViewAdapter(@NotNull ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions arrivalWindowViewHolderActions) {
        Intrinsics.checkNotNullParameter(arrivalWindowViewHolderActions, "actions");
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((e) this).delegateAdapters = m1Var;
        m1Var.k(MobileOrderArrivalWindowsTimeBrickDA.VIEW_TYPE, new MobileOrderArrivalWindowsTimeBrickDA(arrivalWindowViewHolderActions));
    }

    public final void setArrivalTimeWindows(@NotNull List<MobileOrderArrivalWindowTimeBrickModel> arrivalWindowTimeBrickModelList) {
        Intrinsics.checkNotNullParameter(arrivalWindowTimeBrickModelList, "arrivalWindowTimeBrickModelList");
        List<MobileOrderArrivalWindowTimeBrickModel> list = arrivalWindowTimeBrickModelList;
        if (CollectionUtils.isNullOrEmpty(list)) {
            return;
        }
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((b) this).accessibilityDelegateAdapters = m1Var;
        m1Var.k(MobileOrderArrivalWindowsTimeBrickDA.VIEW_TYPE, new MobileOrderArrivalWindowsTimeBrickAccessibilityDA(arrivalWindowTimeBrickModelList));
        ((e) this).items.clear();
        ((e) this).items.addAll(list);
        notifyDataSetChanged();
    }

    public final void setSelectedArrivalWindow(@NotNull MobileOrderArrivalWindowTimeBrickModel newSelectedTimeBrick) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(newSelectedTimeBrick, "newSelectedTimeBrick");
        MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel = this.selectedTimeBrick;
        if (mobileOrderArrivalWindowTimeBrickModel != null && (iIndexOf = ((e) this).items.indexOf(mobileOrderArrivalWindowTimeBrickModel)) != -1) {
            MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel2 = this.selectedTimeBrick;
            if (mobileOrderArrivalWindowTimeBrickModel2 != null) {
                mobileOrderArrivalWindowTimeBrickModel2.setSelected(false);
            }
            notifyItemChanged(iIndexOf);
        }
        int iIndexOf2 = ((e) this).items.indexOf(newSelectedTimeBrick);
        if (iIndexOf2 != -1) {
            ((e) this).items.set(iIndexOf2, newSelectedTimeBrick);
            this.selectedTimeBrick = newSelectedTimeBrick;
            notifyItemChanged(iIndexOf2);
        }
    }
}
