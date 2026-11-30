package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.VistaRadialLoaderDine;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailVistaLoaderViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "<init>", "()V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "recyclerModel", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationDetailVistaLoaderViewBinder extends WiredViewBinder<LoaderViewBinder.LoaderRecyclerModel> {
    @Inject
    public ReservationDetailVistaLoaderViewBinder() {
        super(R.layout.dine_ui_layout_loader_reservation_detail_vista);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull LoaderViewBinder.LoaderRecyclerModel recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        ViewGroup.LayoutParams layoutParams = ((RecyclerView.g0) viewHolder).itemView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = recyclerModel.getTopMargin();
            marginLayoutParams.bottomMargin = recyclerModel.getBottomMargin();
            marginLayoutParams.height = recyclerModel.getHeight();
        }
        VistaRadialLoader vistaRadialLoaderFindCachedViewById = viewHolder.findCachedViewById(R.id.dine_reservation_detail_vista_radial_loader);
        if (vistaRadialLoaderFindCachedViewById != null) {
            try {
                VistaRadialLoaderDine vistaRadialLoaderDine = VistaRadialLoaderDine.INSTANCE;
                String simpleName = ReservationDetailVistaLoaderViewBinder.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                vistaRadialLoaderDine.configurePartialLoader(vistaRadialLoaderFindCachedViewById, "", simpleName);
                vistaRadialLoaderFindCachedViewById.u();
            } catch (NullPointerException e) {
                e.getMessage();
            }
        }
    }
}
