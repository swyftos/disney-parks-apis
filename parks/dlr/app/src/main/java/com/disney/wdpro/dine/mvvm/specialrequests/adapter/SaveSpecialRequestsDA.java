package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.databinding.DineUiSaveSpecialRequestsRecyclerItemBinding;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0012\u0013\u0014\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$Model;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$Model;)V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "Model", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SaveSpecialRequestsDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 306;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$ActionsListener;", "", "onSaveSpecialRequests", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onSaveSpecialRequests();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\t\u001a\u0004\b\u0003\u0010\n\"\u0004\b\u000b\u0010\u0005¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "isEnabled", "<init>", "(Z)V", "", "getViewType", "()I", "Z", "()Z", "setEnabled", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements com.disney.wdpro.commons.adapter.g {
        private boolean isEnabled;

        public Model() {
            this(false, 1, null);
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 306;
        }

        /* JADX INFO: renamed from: isEnabled, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        public final void setEnabled(boolean z) {
            this.isEnabled = z;
        }

        public Model(boolean z) {
            this.isEnabled = z;
        }

        public /* synthetic */ Model(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSaveSpecialRequestsRecyclerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA;Landroid/view/ViewGroup;)V", "saveButton", "Landroid/view/View;", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$Model;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSaveSpecialRequestsDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveSpecialRequestsDA.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,53:1\n20#2:54\n*S KotlinDebug\n*F\n+ 1 SaveSpecialRequestsDA.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/SaveSpecialRequestsDA$ViewHolder\n*L\n28#1:54\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiSaveSpecialRequestsRecyclerItemBinding> {

        @NotNull
        private final View saveButton;
        final /* synthetic */ SaveSpecialRequestsDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull final SaveSpecialRequestsDA saveSpecialRequestsDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = saveSpecialRequestsDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiSaveSpecialRequestsRecyclerItemBinding dineUiSaveSpecialRequestsRecyclerItemBindingInflate = DineUiSaveSpecialRequestsRecyclerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiSaveSpecialRequestsRecyclerItemBindingInflate, "create(...)");
            super(dineUiSaveSpecialRequestsRecyclerItemBindingInflate);
            HyperionButton hyperionButton = getBinding().btnSaveSpecialRequests;
            Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnSaveSpecialRequests");
            this.saveButton = hyperionButton;
            hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.adapter.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SaveSpecialRequestsDA.ViewHolder._init_$lambda$0(saveSpecialRequestsDA, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(SaveSpecialRequestsDA saveSpecialRequestsDA, View view) {
            saveSpecialRequestsDA.actionsListener.onSaveSpecialRequests();
        }

        public final void bind$dine_ui_release(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.saveButton.setEnabled(item.getIsEnabled());
        }
    }

    @Inject
    public SaveSpecialRequestsDA(@NotNull ActionsListener actionsListener) {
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
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
