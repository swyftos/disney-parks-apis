package com.disney.wdpro.ma.orion.ui.select_time.views.hour;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.select_time.views.OrionTimeSelectorView;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001c\u001dB)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\b2\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter$HourFilterViewHolder;", "", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter$HourFilterModel;", "hourFilters", "Lkotlin/Function1;", "", "", "onHourSelectedListener", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter$HourFilterViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter$HourFilterViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;", "Lkotlin/jvm/functions/Function1;", "getOnHourSelectedListener", "()Lkotlin/jvm/functions/Function1;", "HourFilterModel", "HourFilterViewHolder", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionHourFilterAdapter extends RecyclerView.h<HourFilterViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final List<HourFilterModel> hourFilters;

    @NotNull
    private final Function1<String, Unit> onHourSelectedListener;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter$HourFilterModel;", "", "hourText", "", "isSelected", "", "<init>", "(Ljava/lang/String;Z)V", "getHourText", "()Ljava/lang/String;", "()Z", "setSelected", "(Z)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HourFilterModel {
        public static final int $stable = 8;

        @NotNull
        private final String hourText;
        private boolean isSelected;

        public HourFilterModel(@NotNull String str, boolean z) {
            Intrinsics.checkNotNullParameter(str, "hourText");
            this.hourText = str;
            this.isSelected = z;
        }

        public static /* synthetic */ HourFilterModel copy$default(HourFilterModel hourFilterModel, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hourFilterModel.hourText;
            }
            if ((i & 2) != 0) {
                z = hourFilterModel.isSelected;
            }
            return hourFilterModel.copy(str, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHourText() {
            return this.hourText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        @NotNull
        public final HourFilterModel copy(@NotNull String hourText, boolean isSelected) {
            Intrinsics.checkNotNullParameter(hourText, "hourText");
            return new HourFilterModel(hourText, isSelected);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HourFilterModel)) {
                return false;
            }
            HourFilterModel hourFilterModel = (HourFilterModel) other;
            return Intrinsics.areEqual(this.hourText, hourFilterModel.hourText) && this.isSelected == hourFilterModel.isSelected;
        }

        @NotNull
        public final String getHourText() {
            return this.hourText;
        }

        public int hashCode() {
            return (this.hourText.hashCode() * 31) + Boolean.hashCode(this.isSelected);
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        public final void setSelected(boolean z) {
            this.isSelected = z;
        }

        @NotNull
        public String toString() {
            return "HourFilterModel(hourText=" + this.hourText + ", isSelected=" + this.isSelected + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter$HourFilterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter;Landroid/view/View;)V", "", "position", "", "bind", "(I)V", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/OrionTimeSelectorView;", "hourFilterView", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/OrionTimeSelectorView;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionHourFilterAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionHourFilterAdapter.kt\ncom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter$HourFilterViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n295#2,2:58\n*S KotlinDebug\n*F\n+ 1 OrionHourFilterAdapter.kt\ncom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter$HourFilterViewHolder\n*L\n35#1:58,2\n*E\n"})
    public final class HourFilterViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OrionTimeSelectorView hourFilterView;
        final /* synthetic */ OrionHourFilterAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HourFilterViewHolder(@NotNull final OrionHourFilterAdapter orionHourFilterAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = orionHourFilterAdapter;
            View viewFindViewById = view.findViewById(R.id.selectHourFilterView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.hourFilterView = (OrionTimeSelectorView) viewFindViewById;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ma.orion.ui.select_time.views.hour.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OrionHourFilterAdapter.HourFilterViewHolder._init_$lambda$0(orionHourFilterAdapter, this, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(OrionHourFilterAdapter orionHourFilterAdapter, HourFilterViewHolder hourFilterViewHolder, View view) {
            Object next;
            Iterator it = orionHourFilterAdapter.hourFilters.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((HourFilterModel) next).isSelected());
            HourFilterModel hourFilterModel = (HourFilterModel) next;
            HourFilterModel hourFilterModel2 = (HourFilterModel) orionHourFilterAdapter.hourFilters.get(hourFilterViewHolder.getBindingAdapterPosition());
            if (Intrinsics.areEqual(hourFilterModel, hourFilterModel2)) {
                hourFilterModel2.setSelected(true);
                orionHourFilterAdapter.notifyDataSetChanged();
                return;
            }
            if (hourFilterModel != null) {
                hourFilterModel.setSelected(false);
            }
            hourFilterModel2.setSelected(true);
            orionHourFilterAdapter.notifyDataSetChanged();
            orionHourFilterAdapter.getOnHourSelectedListener().invoke(hourFilterModel2.getHourText());
        }

        public final void bind(int position) {
            HourFilterModel hourFilterModel = (HourFilterModel) this.this$0.hourFilters.get(position);
            this.hourFilterView.setText(hourFilterModel.getHourText());
            this.hourFilterView.setChecked(hourFilterModel.isSelected());
            this.hourFilterView.setContentDescription(hourFilterModel.getHourText() + ", " + (position + 1) + " of " + this.this$0.hourFilters.size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OrionHourFilterAdapter(@NotNull List<HourFilterModel> list, @NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "hourFilters");
        Intrinsics.checkNotNullParameter(function1, "onHourSelectedListener");
        this.hourFilters = list;
        this.onHourSelectedListener = function1;
    }

    public int getItemCount() {
        return this.hourFilters.size();
    }

    @NotNull
    public final Function1<String, Unit> getOnHourSelectedListener() {
        return this.onHourSelectedListener;
    }

    public void onBindViewHolder(@NotNull HourFilterViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(position);
    }

    @NotNull
    public HourFilterViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new HourFilterViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.orion_select_time_hour_filter_view, false, 2, (Object) null));
    }
}
