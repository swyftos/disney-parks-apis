package com.disney.wdpro.dine.mvvm.common.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.TextViewExtensionsKt;
import com.disney.wdpro.dine.ui.databinding.DineUiFacilityDetailsRecyclerItemBinding;
import com.disney.wdpro.dine.util.DineViewUtils;
import com.google.common.base.y;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;)V", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FacilityDetailsDA implements c<ViewHolder, FacilityDetailsRecyclerModel> {
    public static final int VIEW_TYPE = 101;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiFacilityDetailsRecyclerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "restaurantName", "Landroid/widget/TextView;", "restaurantPark", "restaurantLocation", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFacilityDetailsDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityDetailsDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,50:1\n20#2:51\n*S KotlinDebug\n*F\n+ 1 FacilityDetailsDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsDA$ViewHolder\n*L\n32#1:51\n*E\n"})
    public static final class ViewHolder extends LayoutViewHolder<DineUiFacilityDetailsRecyclerItemBinding> {

        @NotNull
        private final TextView restaurantLocation;

        @NotNull
        private final TextView restaurantName;

        @NotNull
        private final TextView restaurantPark;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiFacilityDetailsRecyclerItemBinding dineUiFacilityDetailsRecyclerItemBindingInflate = DineUiFacilityDetailsRecyclerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiFacilityDetailsRecyclerItemBindingInflate, "create(...)");
            super(dineUiFacilityDetailsRecyclerItemBindingInflate);
            TextView textView = getBinding().tvDineSearchResultRestaurantOrPackageName;
            Intrinsics.checkNotNullExpressionValue(textView, "tvDineSearchResultRestaurantOrPackageName");
            this.restaurantName = textView;
            TextView textView2 = getBinding().tvDineRestaurantLocationPark;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvDineRestaurantLocationPark");
            this.restaurantPark = textView2;
            TextView textView3 = getBinding().tvDineRestaurantLocationLand;
            Intrinsics.checkNotNullExpressionValue(textView3, "tvDineRestaurantLocationLand");
            this.restaurantLocation = textView3;
        }

        public final void bind$dine_ui_release(@NotNull FacilityDetailsRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = getBinding().getRoot().getContext();
            getBinding().defaultImage.setVisibility(0);
            DineViewUtils.loadPlaceHolderImage(item.getDefaultIcon(), context, getBinding().defaultImage);
            if (!y.b(item.getFacilityImageUrl())) {
                DineViewUtils.loadRoundedImageFromUrl(item.getFacilityImageUrl(), context, getBinding().ivDineReservationImage, getBinding().defaultImage);
            }
            this.restaurantName.setText(item.getFacilityName());
            TextViewExtensionsKt.setTextWithVisibility(this.restaurantPark, item.getAncestorParkName());
            TextViewExtensionsKt.setTextWithVisibility(this.restaurantLocation, item.getAncestorLandName());
        }
    }

    @Inject
    public FacilityDetailsDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull FacilityDetailsRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
