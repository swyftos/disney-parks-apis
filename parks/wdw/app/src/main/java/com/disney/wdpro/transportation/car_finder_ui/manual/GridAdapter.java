package com.disney.wdpro.transportation.car_finder_ui.manual;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import com.disney.wdpro.transportation.car_finder_ui.R;
import com.disney.wdpro.transportation.car_finder_ui.base.adapter.BaseAdapter;
import com.disney.wdpro.transportation.car_finder_ui.base.holder.BaseViewHolder;
import com.disney.wdpro.transportation.car_finder_ui.databinding.ItemGarageLotBinding;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GridModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GridType;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.util.StringUtilsKt;
import com.disney.wdpro.transportation.car_finder_ui.util.TransformationUtilsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u000fB\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/manual/GridAdapter;", "Lcom/disney/wdpro/transportation/car_finder_ui/base/adapter/BaseAdapter;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GridModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/GridAdapter$GridViewHolder;", "listener", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "GridViewHolder", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public final class GridAdapter extends BaseAdapter<GridModel, GridViewHolder> {

    @NotNull
    private final Function1<String, Unit> listener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/manual/GridAdapter$GridViewHolder;", "Lcom/disney/wdpro/transportation/car_finder_ui/base/holder/BaseViewHolder;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GridModel;", "binding", "Lcom/disney/wdpro/transportation/car_finder_ui/databinding/ItemGarageLotBinding;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/manual/GridAdapter;Lcom/disney/wdpro/transportation/car_finder_ui/databinding/ItemGarageLotBinding;)V", "bind", "", "item", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public final class GridViewHolder extends BaseViewHolder<GridModel> {

        @NotNull
        private final ItemGarageLotBinding binding;
        final /* synthetic */ GridAdapter this$0;

        @Metadata(k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GridType.values().length];
                try {
                    iArr[GridType.GARAGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GridType.PARK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public GridViewHolder(@NotNull GridAdapter gridAdapter, ItemGarageLotBinding itemGarageLotBinding) {
            Intrinsics.checkNotNullParameter(itemGarageLotBinding, "binding");
            this.this$0 = gridAdapter;
            ConstraintLayout root = itemGarageLotBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = itemGarageLotBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$2(GridModel gridModel, ItemGarageLotBinding itemGarageLotBinding, GridAdapter gridAdapter, View view) {
            String id = gridModel.getId();
            if (id != null) {
                if (gridModel.getType() == GridType.PARK) {
                    ImageView imageView = itemGarageLotBinding.iconImageView;
                    Intrinsics.checkNotNullExpressionValue(imageView, "iconImageView");
                    c.e(imageView, gridModel.getImageSelected());
                }
                gridAdapter.listener.invoke(id);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.disney.wdpro.transportation.car_finder_ui.base.holder.BaseViewHolder
        public void bind(@NotNull final GridModel item) throws NoWhenBranchMatchedException {
            int px;
            Intrinsics.checkNotNullParameter(item, "item");
            final ItemGarageLotBinding itemGarageLotBinding = this.binding;
            final GridAdapter gridAdapter = this.this$0;
            if (item.getType() == GridType.PARK) {
                ConstraintLayout root = itemGarageLotBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                c.h(root);
            }
            ConstraintLayout root2 = itemGarageLotBinding.getRoot();
            root2.setFocusable(true);
            root2.setFocusableInTouchMode(false);
            root2.setClickable(true);
            root2.setImportantForAccessibility(1);
            r0.C0(root2, true);
            TextView textView = itemGarageLotBinding.title;
            textView.setFocusable(false);
            textView.setImportantForAccessibility(2);
            int i = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()];
            if (i == 1) {
                px = TransformationUtilsKt.toPx(72);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                px = TransformationUtilsKt.toPx(36);
            }
            ImageView imageView = itemGarageLotBinding.iconImageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "iconImageView");
            c.e(imageView, item.getImage());
            itemGarageLotBinding.iconImageView.getLayoutParams().height = px;
            itemGarageLotBinding.iconImageView.getLayoutParams().width = px;
            TextView textView2 = itemGarageLotBinding.title;
            String title = item.getTitle();
            textView2.setText(title != null ? StringUtilsKt.splitToLines(title) : null);
            itemGarageLotBinding.title.setPadding(0, 8, 0, 0);
            String string = itemGarageLotBinding.getRoot().getContext().getString(R.string.accessibility_car_locator_manual_entry_button, item.getTitle(), Integer.valueOf(getAdapterPosition() + 1), Integer.valueOf(gridAdapter.getItemCount()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            itemGarageLotBinding.getRoot().setContentDescription(string);
            itemGarageLotBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GridAdapter.GridViewHolder.bind$lambda$0$2(item, itemGarageLotBinding, gridAdapter, view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GridAdapter(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        this.listener = function1;
    }

    @NotNull
    public GridViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemGarageLotBinding itemGarageLotBindingInflate = ItemGarageLotBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemGarageLotBindingInflate, "inflate(...)");
        return new GridViewHolder(this, itemGarageLotBindingInflate);
    }
}
