package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TableLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiSpecialRequestsChecksRecyclerItemBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0012\u0013\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DietaryRequestsDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, DietaryRequestsRecyclerModel> {
    public static final int VIEW_TYPE = 301;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ActionsListener;", "", "onDietaryRequestCheckChanged", "", "specialRequestModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onDietaryRequestCheckChanged(@NotNull SpecialRequestSelectionModel specialRequestModel);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSpecialRequestsChecksRecyclerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA;Landroid/view/ViewGroup;)V", "allergyFoodRequestsCol1", "Landroid/widget/TableLayout;", "allergyFoodRequestsCol2", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDietaryRequestsDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DietaryRequestsDA.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,72:1\n20#2:73\n*S KotlinDebug\n*F\n+ 1 DietaryRequestsDA.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsDA$ViewHolder\n*L\n29#1:73\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiSpecialRequestsChecksRecyclerItemBinding> {

        @NotNull
        private final TableLayout allergyFoodRequestsCol1;

        @NotNull
        private final TableLayout allergyFoodRequestsCol2;
        final /* synthetic */ DietaryRequestsDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull DietaryRequestsDA dietaryRequestsDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = dietaryRequestsDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiSpecialRequestsChecksRecyclerItemBinding dineUiSpecialRequestsChecksRecyclerItemBindingInflate = DineUiSpecialRequestsChecksRecyclerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiSpecialRequestsChecksRecyclerItemBindingInflate, "create(...)");
            super(dineUiSpecialRequestsChecksRecyclerItemBindingInflate);
            TableLayout tableLayout = getBinding().specialRequestTableCheck1;
            Intrinsics.checkNotNullExpressionValue(tableLayout, "specialRequestTableCheck1");
            this.allergyFoodRequestsCol1 = tableLayout;
            TableLayout tableLayout2 = getBinding().specialRequestTableCheck2;
            Intrinsics.checkNotNullExpressionValue(tableLayout2, "specialRequestTableCheck2");
            this.allergyFoodRequestsCol2 = tableLayout2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0(DietaryRequestsDA dietaryRequestsDA, SpecialRequestSelectionModel specialRequestSelectionModel) {
            Intrinsics.checkNotNullParameter(specialRequestSelectionModel, "changedModel");
            dietaryRequestsDA.actionsListener.onDietaryRequestCheckChanged(specialRequestSelectionModel);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$1(DietaryRequestsDA dietaryRequestsDA, SpecialRequestSelectionModel specialRequestSelectionModel) {
            Intrinsics.checkNotNullParameter(specialRequestSelectionModel, "changedModel");
            dietaryRequestsDA.actionsListener.onDietaryRequestCheckChanged(specialRequestSelectionModel);
            return Unit.INSTANCE;
        }

        public final void bind$dine_ui_release(@NotNull DietaryRequestsRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            List<SpecialRequestSelectionModel> specialRequests = item.getSpecialRequests();
            int size = specialRequests != null ? specialRequests.size() : 0;
            int i = (size / 2) + (size % 2);
            List<SpecialRequestSelectionModel> specialRequests2 = item.getSpecialRequests();
            if (specialRequests2 == null) {
                getBinding().getRoot().setVisibility(8);
                return;
            }
            final DietaryRequestsDA dietaryRequestsDA = this.this$0;
            getBinding().getRoot().setVisibility(0);
            SpecialRequestsViewExtensionsKt.buildSpecialRequestTableLayout$default(this.allergyFoodRequestsCol1, null, size > 1 ? specialRequests2.subList(0, i) : specialRequests2, R.dimen.margin_large, null, new Function1() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.adapter.c
                public final Object invoke(Object obj) {
                    return DietaryRequestsDA.ViewHolder.bind$lambda$0$0(dietaryRequestsDA, (SpecialRequestSelectionModel) obj);
                }
            }, 8, null);
            if (size > 1) {
                SpecialRequestsViewExtensionsKt.buildSpecialRequestTableLayout$default(this.allergyFoodRequestsCol2, null, specialRequests2.subList(i, size), R.dimen.margin_large, null, new Function1() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.adapter.d
                    public final Object invoke(Object obj) {
                        return DietaryRequestsDA.ViewHolder.bind$lambda$0$1(dietaryRequestsDA, (SpecialRequestSelectionModel) obj);
                    }
                }, 8, null);
            }
        }
    }

    @Inject
    public DietaryRequestsDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull DietaryRequestsRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
