package com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.common.ext.DinningArrivalWindowItemExtKt;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.adapter.MobileOrderDiningArrivalTimeWindowDelegateAdapter;
import com.disney.wdpro.opp.dine.ui.adapter.ArrivalWindowsViewHolder;
import com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeBrickViewHolder;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.squareup.otto.StickyEventBus;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yo.i;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0016\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/adapter/MobileOrderDiningArrivalTimeWindowDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/ui/adapter/ArrivalWindowsViewHolder;", "Lyo/i;", "Lcom/squareup/otto/StickyEventBus;", "eventBus", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "mobileOrderCopyProvider", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/ui/adapter/ArrivalWindowsViewHolder;", "viewHolder", "diningArrivalWindowItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/ui/adapter/ArrivalWindowsViewHolder;Lyo/i;)V", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Companion", "OnArrivalWindowSelectedEvent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDiningArrivalTimeWindowDelegateAdapter implements c<ArrivalWindowsViewHolder, i> {

    @Nullable
    private static i backupDiningArrivalWindowItem;

    @NotNull
    private final StickyEventBus eventBus;

    @NotNull
    private final MobileOrderCopyProvider mobileOrderCopyProvider;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/adapter/MobileOrderDiningArrivalTimeWindowDelegateAdapter$OnArrivalWindowSelectedEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "arrivalWindowTimeBrickModel", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OnArrivalWindowSelectedEvent extends t<MobileOrderArrivalWindowTimeBrickModel> {
        public static final int $stable = 8;

        public OnArrivalWindowSelectedEvent(@Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
            setResult(mobileOrderArrivalWindowTimeBrickModel);
        }
    }

    @Inject
    public MobileOrderDiningArrivalTimeWindowDelegateAdapter(@NotNull StickyEventBus stickyEventBus, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "eventBus");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "mobileOrderCopyProvider");
        this.eventBus = stickyEventBus;
        this.mobileOrderCopyProvider = mobileOrderCopyProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateViewHolder$lambda$0(MobileOrderDiningArrivalTimeWindowDelegateAdapter mobileOrderDiningArrivalTimeWindowDelegateAdapter, MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        mobileOrderDiningArrivalTimeWindowDelegateAdapter.eventBus.post(new OnArrivalWindowSelectedEvent(mobileOrderArrivalWindowTimeBrickModel));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ArrivalWindowsViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        backupDiningArrivalWindowItem = new i((List) null, false, 0L, 7, (DefaultConstructorMarker) null);
        return new ArrivalWindowsViewHolder(parent, new ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions() { // from class: w30.a
            public final void onArrivalWindowSelected(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
                MobileOrderDiningArrivalTimeWindowDelegateAdapter.onCreateViewHolder$lambda$0(this.a, mobileOrderArrivalWindowTimeBrickModel);
            }
        });
    }

    public void onBindViewHolder(@NotNull ArrivalWindowsViewHolder viewHolder, @NotNull i diningArrivalWindowItem) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(diningArrivalWindowItem, "diningArrivalWindowItem");
        if (DinningArrivalWindowItemExtKt.isEmpty(diningArrivalWindowItem)) {
            viewHolder.bind(OppDineArrivalWindowOrderUtils.mapToArrivalWindowsViewRecyclerModel(backupDiningArrivalWindowItem, this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsNoAvailableError(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsCouldNotLoadError(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsNoAvailableErrorAccessibility(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsSelect(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsCouldNotLoadErrorAccessibility()));
        } else {
            viewHolder.bind(OppDineArrivalWindowOrderUtils.mapToArrivalWindowsViewRecyclerModel(diningArrivalWindowItem, this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsNoAvailableError(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsCouldNotLoadError(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsNoAvailableErrorAccessibility(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsSelect(), this.mobileOrderCopyProvider.getFinderDetailsArrivalWindowsCouldNotLoadErrorAccessibility()));
            backupDiningArrivalWindowItem = diningArrivalWindowItem;
        }
    }
}
