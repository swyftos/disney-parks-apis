package com.go.disney.disneycruise.common.adapter;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.CarouselTabModel;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CarouselTabsAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\b\u0017\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u001c\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\u0014\u0010\u0014\u001a\u00020\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\u0015J\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bJ\u0016\u0010\u0019\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0014J\u000e\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CarouselTabsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/go/disney/disneycruise/common/adapter/CarouselTabsAdapter$CarouselTabViewHolder;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/CarouselTabsAdapter$CarouselTabClickListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CarouselTabsAdapter$CarouselTabClickListener;)V", OnBoardMetricsAnalyticsConstants.ITEMS, "", "Lcom/go/disney/disneycruise/common/model/CarouselTabModel;", "getItemCount", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "position", "setItems", "", "selectCategoryByPosition", "prevCategoryPosition", "currentCategoryPosition", "notifyItemsChanged", "itemPosToUpdate", "getItemAtIndex", "index", "CarouselTabClickListener", "CarouselTabViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nCarouselTabsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselTabsAdapter.kt\ncom/go/disney/disneycruise/common/adapter/CarouselTabsAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n1863#2,2:139\n*S KotlinDebug\n*F\n+ 1 CarouselTabsAdapter.kt\ncom/go/disney/disneycruise/common/adapter/CarouselTabsAdapter\n*L\n80#1:139,2\n*E\n"})
public class CarouselTabsAdapter extends RecyclerView.Adapter<CarouselTabViewHolder> {
    private List<CarouselTabModel> items;
    private final CarouselTabClickListener listener;

    /* JADX INFO: compiled from: CarouselTabsAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CarouselTabsAdapter$CarouselTabClickListener;", "", "onTabClicked", "", "categoryPosition", "", "categoryName", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface CarouselTabClickListener {
        void onTabClicked(int categoryPosition, String categoryName);
    }

    public CarouselTabsAdapter(CarouselTabClickListener carouselTabClickListener) {
        Intrinsics.checkNotNullParameter(carouselTabClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = carouselTabClickListener;
        this.items = new ArrayList();
    }

    public int getItemCount() {
        return this.items.size();
    }

    public CarouselTabViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new CarouselTabViewHolder(this, parent);
    }

    public void onBindViewHolder(CarouselTabViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(position, this.items.get(position));
    }

    public final void setItems(List<CarouselTabModel> items) {
        Intrinsics.checkNotNullParameter(items, OnBoardMetricsAnalyticsConstants.ITEMS);
        List<CarouselTabModel> list = this.items;
        list.clear();
        list.addAll(items);
    }

    public final void selectCategoryByPosition(int prevCategoryPosition, int currentCategoryPosition) {
        if (this.items.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (CarouselTabModel carouselTabModel : this.items) {
            int i2 = i + 1;
            if (i == prevCategoryPosition) {
                carouselTabModel.setSelected(false);
                arrayList.add(Integer.valueOf(i));
            } else if (i == currentCategoryPosition) {
                carouselTabModel.setSelected(true);
                arrayList.add(Integer.valueOf(i));
            } else if (carouselTabModel.getIsSelected()) {
                carouselTabModel.setSelected(false);
                arrayList.add(Integer.valueOf(i));
            }
            i = i2;
        }
        notifyItemsChanged(arrayList);
    }

    protected void notifyItemsChanged(List<Integer> itemPosToUpdate) {
        Intrinsics.checkNotNullParameter(itemPosToUpdate, "itemPosToUpdate");
        Iterator<T> it = itemPosToUpdate.iterator();
        while (it.hasNext()) {
            notifyItemChanged(((Number) it.next()).intValue());
        }
    }

    public final CarouselTabModel getItemAtIndex(int index) {
        return this.items.get(index);
    }

    /* JADX INFO: compiled from: CarouselTabsAdapter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001c\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\u000f\u001a\u00020\u000b2\b\b\u0001\u0010\u0010\u001a\u00020\u000bH\u0002J\u001c\u0010\u0011\u001a\u00020\t2\b\b\u0001\u0010\u0012\u001a\u00020\u000b2\b\b\u0001\u0010\u0013\u001a\u00020\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CarouselTabsAdapter$CarouselTabViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CarouselTabsAdapter;Landroid/view/ViewGroup;)V", AppMeasurementSdk.ConditionalUserProperty.NAME, "Landroid/widget/TextView;", "bind", "", "categoryPosition", "", "category", "Lcom/go/disney/disneycruise/common/model/CarouselTabModel;", "onTabSelected", "selectedBackground", "selectedTextColor", "onTabDeselected", "unselectedBackground", "unselectedTextColor", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class CarouselTabViewHolder extends RecyclerView.ViewHolder {
        private final TextView name;
        final /* synthetic */ CarouselTabsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CarouselTabViewHolder(CarouselTabsAdapter carouselTabsAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.carousel_tab_view, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "view");
            this.this$0 = carouselTabsAdapter;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.carousel_tab_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.name = (TextView) viewFindViewById;
        }

        public final void bind(final int categoryPosition, final CarouselTabModel category) {
            String string;
            Intrinsics.checkNotNullParameter(category, "category");
            this.name.setText(category.getName());
            new ContextThemeWrapper(this.name.getContext(), category.getStyle());
            ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(category.getMarginStart()));
            marginLayoutParams.setMarginEnd(((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(category.getMarginEnd()));
            ((RecyclerView.ViewHolder) this).itemView.setLayoutParams(marginLayoutParams);
            View view = ((RecyclerView.ViewHolder) this).itemView;
            final CarouselTabsAdapter carouselTabsAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.CarouselTabsAdapter$CarouselTabViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CarouselTabsAdapter.CarouselTabViewHolder.bind$lambda$0(carouselTabsAdapter, categoryPosition, category, view2);
                }
            });
            if (category.getIsSelected()) {
                onTabSelected(category.getSelectedBackground(), category.getSelectedTextColor());
            } else {
                onTabDeselected(category.getUnselectedBackground(), category.getUnselectedTextColor());
            }
            final View view2 = ((RecyclerView.ViewHolder) this).itemView;
            CarouselTabsAdapter carouselTabsAdapter2 = this.this$0;
            ViewCompat.setAccessibilityDelegate(view2, new AccessibilityDelegateCompat() { // from class: com.go.disney.disneycruise.common.adapter.CarouselTabsAdapter$CarouselTabViewHolder$bind$2$1
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    CarouselTabModel carouselTabModel = category;
                    View view3 = view2;
                    if (carouselTabModel.getIsSelected()) {
                        return;
                    }
                    info.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, view3.getResources().getString(R$string.accessibility_menu_carousel_action_label)));
                }
            });
            String string2 = view2.getResources().getString(R$string.accessibility_menu_carousel_list_count, Integer.valueOf(categoryPosition + 1), Integer.valueOf(carouselTabsAdapter2.items.size()));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (category.getIsSelected()) {
                string = view2.getResources().getString(R$string.accessibility_menu_carousel_event_selected, category.getName());
            } else {
                string = view2.getResources().getString(R$string.accessibility_menu_carousel_event, category.getName(), string2);
            }
            view2.setContentDescription(string);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(CarouselTabsAdapter carouselTabsAdapter, int i, CarouselTabModel carouselTabModel, View view) {
            carouselTabsAdapter.listener.onTabClicked(i, carouselTabModel.getName());
        }

        private final void onTabSelected(int selectedBackground, int selectedTextColor) {
            this.name.setBackgroundResource(selectedBackground);
            TextView textView = this.name;
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), selectedTextColor));
        }

        private final void onTabDeselected(int unselectedBackground, int unselectedTextColor) {
            this.name.setBackgroundResource(unselectedBackground);
            TextView textView = this.name;
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), unselectedTextColor));
        }
    }
}
