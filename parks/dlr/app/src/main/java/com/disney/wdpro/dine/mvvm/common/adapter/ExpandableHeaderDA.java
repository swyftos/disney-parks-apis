package com.disney.wdpro.dine.mvvm.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiExpandableHeaderItemBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpandableHeaderDA implements c<ViewHolder, ExpandableHeaderRecyclerModel> {
    public static final int VIEW_TYPE = 108;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ActionsListener;", "", "onExpandableHeaderClicked", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onExpandableHeaderClicked(@NotNull ExpandableHeaderRecyclerModel item);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiExpandableHeaderItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA;Landroid/view/ViewGroup;)V", "headerText", "Landroid/widget/TextView;", "norgy", "Landroid/widget/ImageView;", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExpandableHeaderDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpandableHeaderDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,47:1\n20#2:48\n*S KotlinDebug\n*F\n+ 1 ExpandableHeaderDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderDA$ViewHolder\n*L\n20#1:48\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiExpandableHeaderItemBinding> {

        @NotNull
        private final TextView headerText;

        @NotNull
        private final ImageView norgy;
        final /* synthetic */ ExpandableHeaderDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ExpandableHeaderDA expandableHeaderDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = expandableHeaderDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiExpandableHeaderItemBinding dineUiExpandableHeaderItemBindingInflate = DineUiExpandableHeaderItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiExpandableHeaderItemBindingInflate, "create(...)");
            super(dineUiExpandableHeaderItemBindingInflate);
            TextView textView = getBinding().headerText;
            Intrinsics.checkNotNullExpressionValue(textView, "headerText");
            this.headerText = textView;
            ImageView imageView = getBinding().norgy;
            Intrinsics.checkNotNullExpressionValue(imageView, "norgy");
            this.norgy = imageView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(ExpandableHeaderDA expandableHeaderDA, ExpandableHeaderRecyclerModel expandableHeaderRecyclerModel, View view) {
            expandableHeaderDA.actionsListener.onExpandableHeaderClicked(expandableHeaderRecyclerModel);
        }

        public final void bind$dine_ui_release(@NotNull final ExpandableHeaderRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.headerText.setText(item.getHeaderText());
            this.norgy.setImageResource(item.getIsExpanded() ? R.drawable.ic_det_arrow_up_blue : R.drawable.ic_det_arrow_down_blue);
            RelativeLayout root = getBinding().getRoot();
            final ExpandableHeaderDA expandableHeaderDA = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.common.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExpandableHeaderDA.ViewHolder.bind$lambda$0(expandableHeaderDA, item, view);
                }
            });
        }
    }

    @Inject
    public ExpandableHeaderDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ExpandableHeaderRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
