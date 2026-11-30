package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppDisclaimer;
import com.disney.wdpro.opp.dine.ui.model.MenuProductRecyclerModel;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\t2\f\u0010\u0007\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductDA$MenuProductViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductDA;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductRecyclerModel;", "<init>", "()V", "viewHolder", "recyclerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductDA$MenuProductViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/MenuProductRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuProductAccessibilityDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuProductAccessibilityDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductAccessibilityDA\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1869#2,2:66\n*S KotlinDebug\n*F\n+ 1 MenuProductAccessibilityDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductAccessibilityDA\n*L\n31#1:66,2\n*E\n"})
public final class MenuProductAccessibilityDA implements com.disney.wdpro.commons.adapter.a<MenuProductDA.MenuProductViewHolder, MenuProductRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@Nullable MenuProductDA.MenuProductViewHolder viewHolder, @Nullable MenuProductRecyclerModel recyclerModel) {
        View container;
        View container2;
        View view;
        View view2;
        View view3;
        ExpandableFlowLayout titleFlowLayout;
        ExpandableFlowLayout titleFlowLayout2;
        View container3;
        View container4;
        ExpandableFlowLayout titleFlowLayout3;
        View view4;
        Context context = (viewHolder == null || (view4 = ((RecyclerView.g0) viewHolder).itemView) == null) ? null : view4.getContext();
        if (viewHolder != null && (titleFlowLayout3 = viewHolder.getTitleFlowLayout()) != null) {
            titleFlowLayout3.setImportantForAccessibility(1);
        }
        if (recyclerModel == null || !recyclerModel.isAvailable()) {
            if (viewHolder != null && (titleFlowLayout2 = viewHolder.getTitleFlowLayout()) != null) {
                titleFlowLayout2.setAccessibilityHeading(true);
            }
            if (viewHolder != null && (titleFlowLayout = viewHolder.getTitleFlowLayout()) != null) {
                titleFlowLayout.setContentDescription(recyclerModel != null ? recyclerModel.getTitle() : null);
            }
            if (viewHolder != null && (view3 = ((RecyclerView.g0) viewHolder).itemView) != null) {
                view3.setOnClickListener(null);
            }
            if (viewHolder != null && (view2 = ((RecyclerView.g0) viewHolder).itemView) != null) {
                view2.setImportantForAccessibility(2);
            }
            if (viewHolder != null && (view = ((RecyclerView.g0) viewHolder).itemView) != null) {
                view.setClickable(false);
            }
            if (viewHolder != null && (container2 = viewHolder.getContainer()) != null) {
                container2.setImportantForAccessibility(2);
            }
            if (viewHolder == null || (container = viewHolder.getContainer()) == null) {
                return;
            }
            container.setContentDescription(null);
            return;
        }
        if (viewHolder != null && (container4 = viewHolder.getContainer()) != null) {
            container4.setImportantForAccessibility(1);
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.f(recyclerModel.getTitle());
        List<OppDisclaimer> iconDisclaimers = recyclerModel.getIconDisclaimers();
        Intrinsics.checkNotNull(iconDisclaimers);
        for (OppDisclaimer oppDisclaimer : iconDisclaimers) {
            dVar.m(oppDisclaimer.getTitle());
            dVar.m(oppDisclaimer.getText());
        }
        dVar.m(recyclerModel.getDescription());
        if (recyclerModel.isDinePlanSnack()) {
            dVar.k(R.string.opp_dine_accessibility_menu_item_snack);
        }
        com.disney.wdpro.support.accessibility.d dVarAppendPriceDescriptionWithSeparator = AccessibilityUtil.appendPriceDescriptionWithSeparator(context, dVar, recyclerModel.getPrice());
        Intrinsics.checkNotNullExpressionValue(dVarAppendPriceDescriptionWithSeparator, "appendPriceDescriptionWithSeparator(...)");
        dVarAppendPriceDescriptionWithSeparator.m(context != null ? context.getString(R.string.opp_dine_accessibility_menu_item_index, Integer.valueOf(recyclerModel.getItemPositionAccessibility()), Integer.valueOf(recyclerModel.getTotalItemsAccessibility())) : null).k(R.string.accessibility_button_suffix);
        if (viewHolder == null || (container3 = viewHolder.getContainer()) == null) {
            return;
        }
        container3.setContentDescription(dVarAppendPriceDescriptionWithSeparator.toString());
    }
}
