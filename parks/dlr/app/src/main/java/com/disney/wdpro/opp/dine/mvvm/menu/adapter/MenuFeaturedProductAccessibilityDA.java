package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppDisclaimer;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.MenuFeaturedProductRecyclerModel;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\t2\f\u0010\u0007\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductDA$MenuFeaturedProductViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductDA;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuFeaturedProductRecyclerModel;", "<init>", "()V", "viewHolder", "recyclerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductDA$MenuFeaturedProductViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/MenuFeaturedProductRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuFeaturedProductAccessibilityDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuFeaturedProductAccessibilityDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductAccessibilityDA\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n1869#2,2:46\n*S KotlinDebug\n*F\n+ 1 MenuFeaturedProductAccessibilityDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductAccessibilityDA\n*L\n26#1:46,2\n*E\n"})
public final class MenuFeaturedProductAccessibilityDA implements com.disney.wdpro.commons.adapter.a<MenuFeaturedProductDA.MenuFeaturedProductViewHolder, MenuFeaturedProductRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@Nullable MenuFeaturedProductDA.MenuFeaturedProductViewHolder viewHolder, @Nullable MenuFeaturedProductRecyclerModel recyclerModel) {
        View container;
        View view;
        Context context = (viewHolder == null || (view = ((RecyclerView.g0) viewHolder).itemView) == null) ? null : view.getContext();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.f(recyclerModel != null ? recyclerModel.getTitle() : null);
        List<OppDisclaimer> iconDisclaimers = recyclerModel != null ? recyclerModel.getIconDisclaimers() : null;
        if (iconDisclaimers != null) {
            for (OppDisclaimer oppDisclaimer : iconDisclaimers) {
                dVar.m(oppDisclaimer.getTitle()).m(oppDisclaimer.getText());
            }
        }
        com.disney.wdpro.support.accessibility.d dVarAppendPriceDescriptionWithSeparator = AccessibilityUtil.appendPriceDescriptionWithSeparator(context, dVar, recyclerModel != null ? recyclerModel.getPrice() : 0);
        Intrinsics.checkNotNullExpressionValue(dVarAppendPriceDescriptionWithSeparator, "appendPriceDescriptionWithSeparator(...)");
        dVarAppendPriceDescriptionWithSeparator.m(context != null ? context.getString(R.string.opp_dine_accessibility_menu_item_index, recyclerModel != null ? Integer.valueOf(recyclerModel.getItemPositionAccessibility()) : null, recyclerModel != null ? Integer.valueOf(recyclerModel.getTotalItemsAccessibility()) : null) : null).k(R.string.accessibility_button_suffix);
        if (viewHolder == null || (container = viewHolder.getContainer()) == null) {
            return;
        }
        container.setContentDescription(dVarAppendPriceDescriptionWithSeparator.toString());
    }
}
