package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.databinding.DineUiSpecialRequestsAccessibilityHeaderDescriptionItemBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionRecyclerModel;)V", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccessibilityRequestsHeaderDescriptionDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, AccessibilityRequestsHeaderDescriptionRecyclerModel> {
    public static final int VIEW_TYPE = 302;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSpecialRequestsAccessibilityHeaderDescriptionItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAccessibilityRequestsHeaderDescriptionDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityRequestsHeaderDescriptionDA.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,34:1\n20#2:35\n*S KotlinDebug\n*F\n+ 1 AccessibilityRequestsHeaderDescriptionDA.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionDA$ViewHolder\n*L\n27#1:35\n*E\n"})
    public static final class ViewHolder extends LayoutViewHolder<DineUiSpecialRequestsAccessibilityHeaderDescriptionItemBinding> {
        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiSpecialRequestsAccessibilityHeaderDescriptionItemBinding dineUiSpecialRequestsAccessibilityHeaderDescriptionItemBindingInflate = DineUiSpecialRequestsAccessibilityHeaderDescriptionItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiSpecialRequestsAccessibilityHeaderDescriptionItemBindingInflate, "create(...)");
            super(dineUiSpecialRequestsAccessibilityHeaderDescriptionItemBindingInflate);
        }

        public final void bind(@NotNull AccessibilityRequestsHeaderDescriptionRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            TextView textView = getBinding().accessibilityRequestDescriptionTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "accessibilityRequestDescriptionTextView");
            ViewExtensionsKt.setAsVisibleOrGone(textView, item.getShouldShowDescription());
        }
    }

    @Inject
    public AccessibilityRequestsHeaderDescriptionDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull AccessibilityRequestsHeaderDescriptionRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
