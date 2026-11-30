package com.disney.wdpro.dine.mvvm.modify.party.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.view.ext.TextViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.databinding.DineUiBinderDiningPartyHeaderBinding;
import com.disney.wdpro.dine.view.AnimateRecyclerViewHolder;
import com.disney.wdpro.support.sticky_header.f;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0010B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyStickyHeaderDA;", "Lcom/disney/wdpro/support/sticky_header/f;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyStickyHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ListSectionRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyStickyHeaderDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyStickyHeaderDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ListSectionRecyclerModel;)V", "onBindStickyHeaderViewHolder", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiningPartyStickyHeaderDA implements f<ViewHolder, ListSectionRecyclerModel> {
    public static final int VIEW_TYPE = 700;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyStickyHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dine/view/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiBinderDiningPartyHeaderBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "getParent", "()Landroid/view/ViewGroup;", "title", "Landroid/widget/TextView;", "subTitle", "shadow", "Landroid/widget/ImageView;", "getShadow$dine_ui_release", "()Landroid/widget/ImageView;", "bind", "", "model", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ListSectionRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiningPartyStickyHeaderDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiningPartyStickyHeaderDA.kt\ncom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyStickyHeaderDA$ViewHolder\n+ 2 AnimateRecyclerViewHolder.kt\ncom/disney/wdpro/dine/view/AnimateRecyclerViewHolder$Companion\n*L\n1#1,47:1\n22#2:48\n*S KotlinDebug\n*F\n+ 1 DiningPartyStickyHeaderDA.kt\ncom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyStickyHeaderDA$ViewHolder\n*L\n32#1:48\n*E\n"})
    public static final class ViewHolder extends AnimateRecyclerViewHolder<DineUiBinderDiningPartyHeaderBinding> {

        @NotNull
        private final ViewGroup parent;

        @NotNull
        private final ImageView shadow;

        @NotNull
        private final TextView subTitle;

        @NotNull
        private final TextView title;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiBinderDiningPartyHeaderBinding dineUiBinderDiningPartyHeaderBindingInflate = DineUiBinderDiningPartyHeaderBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiBinderDiningPartyHeaderBindingInflate, "create(...)");
            super(dineUiBinderDiningPartyHeaderBindingInflate);
            this.parent = viewGroup;
            TextView textView = getBinding().diningPartyHeader;
            Intrinsics.checkNotNullExpressionValue(textView, "diningPartyHeader");
            this.title = textView;
            TextView textView2 = getBinding().diningPartySubHeader;
            Intrinsics.checkNotNullExpressionValue(textView2, "diningPartySubHeader");
            this.subTitle = textView2;
            ImageView imageView = getBinding().diningPartyShadow;
            Intrinsics.checkNotNullExpressionValue(imageView, "diningPartyShadow");
            this.shadow = imageView;
        }

        public final void bind(@NotNull ListSectionRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.title.setText(model.getTitle());
            TextViewExtensionsKt.setTextWithVisibility(this.subTitle, model.getSubTitle());
        }

        @NotNull
        public final ViewGroup getParent() {
            return this.parent;
        }

        @NotNull
        /* JADX INFO: renamed from: getShadow$dine_ui_release, reason: from getter */
        public final ImageView getShadow() {
            return this.shadow;
        }
    }

    @Inject
    public DiningPartyStickyHeaderDA() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindStickyHeaderViewHolder(@NotNull ViewHolder holder, @NotNull ListSectionRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
        ViewExtensionsKt.setAsVisible(holder.getShadow());
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ListSectionRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
