package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiAboutSpecialRequestsRecyclerItemBinding;
import com.disney.wdpro.support.widget.ExpandableView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0012\u0013\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AboutSpecialRequestsDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, AboutSpecialRequestsRecyclerModel> {
    public static final int VIEW_TYPE = 304;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ActionsListener;", "", "onAboutExpandedStateChanged", "", "isExpanded", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onAboutExpandedStateChanged(boolean isExpanded);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiAboutSpecialRequestsRecyclerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA;Landroid/view/ViewGroup;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAboutSpecialRequestsDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AboutSpecialRequestsDA.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,53:1\n20#2:54\n*S KotlinDebug\n*F\n+ 1 AboutSpecialRequestsDA.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsDA$ViewHolder\n*L\n32#1:54\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiAboutSpecialRequestsRecyclerItemBinding> {
        final /* synthetic */ AboutSpecialRequestsDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull final AboutSpecialRequestsDA aboutSpecialRequestsDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = aboutSpecialRequestsDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiAboutSpecialRequestsRecyclerItemBinding dineUiAboutSpecialRequestsRecyclerItemBindingInflate = DineUiAboutSpecialRequestsRecyclerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiAboutSpecialRequestsRecyclerItemBindingInflate, "create(...)");
            super(dineUiAboutSpecialRequestsRecyclerItemBindingInflate);
            getBinding().devAboutSpecialRequests.m(-1, getBinding().getRoot().getContext().getString(R.string.dine_ui_about_special_req), R.drawable.ic_det_arrow_down_blue, R.drawable.ic_det_arrow_up_blue, androidx.core.content.a.getColor(getBinding().getRoot().getContext(), R.color.snowball_active_blue), LayoutInflater.from(getBinding().getRoot().getContext()).inflate(R.layout.layout_dine_special_req_expanded, (ViewGroup) null, false));
            getBinding().devAboutSpecialRequests.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.adapter.a
                public final void a(ExpandableView expandableView, boolean z) {
                    AboutSpecialRequestsDA.ViewHolder._init_$lambda$0(aboutSpecialRequestsDA, expandableView, z);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(AboutSpecialRequestsDA aboutSpecialRequestsDA, ExpandableView expandableView, boolean z) {
            aboutSpecialRequestsDA.actionsListener.onAboutExpandedStateChanged(z);
        }
    }

    @Inject
    public AboutSpecialRequestsDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@Nullable ViewHolder holder, @Nullable AboutSpecialRequestsRecyclerModel item) {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }
}
